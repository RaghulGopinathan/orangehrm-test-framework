package com.orangehrm.base;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.listeners.TestListener;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;
import org.testng.asserts.SoftAssert;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

@Listeners(TestListener.class)
public class BaseClass {

    protected static Properties prop; //define this variable as static or else BasicTest2 will fail
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    private static ThreadLocal<ActionDriver> actionDriver = new ThreadLocal<>();
    private static ThreadLocal<SoftAssert> softAssert = ThreadLocal.withInitial(SoftAssert::new);//Instead of manually intializing softAssert we can use this
    //private static ThreadLocal<SoftAssert> softAssert = new ThreadLocal<>(); softAssert.set(new SoftAssert()); both are one and the same

    public static Logger logger;

    @BeforeSuite
    public void loadConfig() throws IOException {
        logger= LogManager.getLogger(BaseClass.class);
        //Initialize properties
        prop = new Properties();
        FileInputStream fileInputStream = new FileInputStream("src/main/resources/config.properties");
        prop.load(fileInputStream);

        // Values from Jenkins (environment variables or -D options) replace the file's values
        for (String key : prop.stringPropertyNames()) {
            String sysValue = System.getProperty(key);                                   // e.g. -Dpassword=...
            String envValue = System.getenv(key.toUpperCase().replace('.', '_'));        // e.g. PASSWORD=...
            if (sysValue != null && !sysValue.isBlank()) {
                prop.setProperty(key, sysValue);
            } else if (envValue != null && !envValue.isBlank()) {
                prop.setProperty(key, envValue);
            }
        }

        logger.info("Properties file loaded successfully!");
    }

    @BeforeMethod
    public void setup() throws IOException {
        logger.info("Thread created for "+this.getClass().getSimpleName()+",Id: "+Thread.currentThread().threadId());
        launchBrowser();
        configBrowser();
        staticWait(5);
        logger.info("Webdriver setup completed for "+this.getClass().getSimpleName());
    }

    public static SoftAssert getSoftAssert(){
        return softAssert.get();

    }
    private void launchBrowser(){
        //Launch browser
        String browser = prop.getProperty("browser");

        EdgeOptions options = new EdgeOptions();
        options.addArguments("--headless");

        if (browser.equalsIgnoreCase("chrome"))
        {
            driver.set(new ChromeDriver());
        }
        else
        {
            driver.set(new EdgeDriver(options));
        }



        setActionDriver(new ActionDriver(getDriver()));
        logger.info("Browser Launch completed for "+this.getClass().getSimpleName());
    }

    private void configBrowser(){
        getDriver().manage().window().maximize();
        try {
            getDriver().get(prop.getProperty("url_local"));
        }
        catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
        getActionDriver().waitForPageLoad(5);
        logger.info("Browser Configuration complete for "+this.getClass().getSimpleName());

    }

    @AfterMethod
    public void teardown(){
        if (getDriver()!=null)
        {
            try {
                getDriver().quit();
            }
            catch (Exception e)
            {
                System.out.println("Unable to quit driver: "+e.getMessage());
            }
        }
        driver.remove();
        actionDriver.remove();
        logger.info("Teardown completed for "+this.getClass().getSimpleName());
    }

    public void staticWait(int seconds){
        LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(seconds));
    }


    public static ActionDriver getActionDriver(){
        return actionDriver.get();
    }

    public static void setActionDriver(ActionDriver actionDriver){
        BaseClass.actionDriver.set(actionDriver);
    }

    public static WebDriver getDriver(){
        return driver.get();
    }
    public static Properties getProp(){
        return prop;
    }


}
