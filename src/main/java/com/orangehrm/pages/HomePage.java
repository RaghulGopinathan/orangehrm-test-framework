package com.orangehrm.pages;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.base.BaseClass;
import com.orangehrm.utilities.DBConnection;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.Map;

public class HomePage {

    //Drivers
    private WebDriver driver;
    private ActionDriver actionDriver;
    private LoginPage loginPage;


    //Locators
    private By dashboardHeader = By.xpath("//h6[text()='Dashboard']");
    private By homepageSearch = By.xpath("//div[@class='oxd-main-menu-search']//input");
    private By pim = By.xpath("//span[text()='PIM']");
    private By employeeListHeader= By.xpath("//h5[text()='Employee Information']");
    private By employeeIdTextBox = By.xpath("//label[text()='Employee Id']/../following-sibling::div/input");
    private By employeeListSearch = By.xpath("//button[@type='submit']");
    private By searchResult = By.xpath("//div[@class='oxd-table-cell oxd-padding-cell'][3]//div");
    private By adminTab = By.xpath("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name' and text()='Admin']");
    private By adminTitle = By.xpath("//span[@class='oxd-topbar-header-breadcrumb']//h6[text()='Admin']");
    //Constructor
    public HomePage(){
        driver = BaseClass.getDriver();
        actionDriver=BaseClass.getActionDriver();
    }

    public boolean verifyAdminTab(){
        actionDriver.click(adminTab);
        return actionDriver.isDisplayed(adminTitle);
    }

    //DB Verification Test
    public boolean searchEmployee(String empId){
        actionDriver.click(pim);
        actionDriver.isDisplayed(employeeListHeader);
        actionDriver.enterText(employeeIdTextBox,empId);
        actionDriver.click(employeeListSearch);
        String UIResult = actionDriver.getText(searchResult);

        Map<String,String> employeeDetails = DBConnection.getEmployeeDetails(empId);
        String DBResult = employeeDetails.get("emp_firstname");

        if (UIResult.equals(DBResult))
            return true;
        else
            return false;
    }


}
