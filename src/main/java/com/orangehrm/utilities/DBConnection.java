package com.orangehrm.utilities;

import com.aventstack.extentreports.ExtentReports;
import com.orangehrm.base.BaseClass;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

public class DBConnection {

    private static String DB_URL = BaseClass.getProp().getProperty("db_url");
    private static String DB_USERNAME = BaseClass.getProp().getProperty("db_username");
    private static String DB_PASSWORD = BaseClass.getProp().getProperty("db_password");
    private static Logger logger = LogManager.getLogger(DBConnection.class);

    private static Connection startDBConnection(){
        logger.info("Initializing DB connection");
        try{
            Connection con = DriverManager.getConnection(DB_URL,DB_USERNAME,DB_PASSWORD);
            logger.info("DB Connection successful..");
            return con;
        }
        catch (Exception e)
        {
            logger.error("DB Connection Failed, Exception occurred: "+e.getMessage());
            System.out.println(e.getMessage());
            return null;
        }

    }

    public static Map<String,String> getEmployeeDetails(String empNumber)
    {
        String query = "select emp_firstname,emp_middle_name,emp_lastname from hs_hr_employee where emp_number="+empNumber+";";
        Map<String,String> empDetails = new HashMap<>();

        try(Connection con = startDBConnection();
            Statement statement = con.createStatement();
            ResultSet resultSet = statement.executeQuery(query);){

            if(resultSet.next())
            {
                String firstName = resultSet.getString("emp_firstname");
                String middleName = resultSet.getString("emp_middle_name");
                String lastName = resultSet.getString("emp_lastname");

                empDetails.put("emp_firstname",firstName);
                empDetails.put("emp_middle_name",middleName!=null?middleName:"");
                empDetails.put("emp_lastname",lastName);

                logger.info("Employee details fetched");
            }
        }
        catch (Exception e){
            logger.error("Unable to fetch Employee details, Exception occurred:"+e.getMessage());
            System.out.println(e.getMessage());
        }

        return empDetails;
    }
}
