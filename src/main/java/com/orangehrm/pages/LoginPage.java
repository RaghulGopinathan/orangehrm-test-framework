package com.orangehrm.pages;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    //Drivers
    private WebDriver driver;
    private ActionDriver actionDriver;

    //Locators
    private By loginHeaderField = By.xpath("//h5[text()='Login']");
    private By usernameField = By.name("username");
    private By passwordField = By.name("password");
    private By loginBtnField = By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--main orangehrm-login-button']");
    private By errorMessageField = By.xpath("//p[text()='Invalid credentials']");
    private By homePageHeader = By.xpath("//h6[text()='Dashboard']");
    private By dropDownIcon = By.xpath("//i[@class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']");
    private By logoutBtnField = By.xpath("//a[text()='Logout']");

    public LoginPage(){

        driver = BaseClass.getDriver();
        this.actionDriver=BaseClass.getActionDriver();
    }

    //Actions involved in this page

    public boolean getPageTitle(){
        String title = actionDriver.getPageTitle();
        boolean pageTile = title.equals("OrangeHRM");
        boolean pageHeader = actionDriver.isDisplayed(loginHeaderField);
        return pageTile && pageHeader;

    }

    public boolean login(String username, String password){
        actionDriver.enterText(usernameField,username);
        actionDriver.enterText(passwordField,password);
        actionDriver.click(loginBtnField);
        return actionDriver.isDisplayed(homePageHeader);
    }

    public boolean logout(String username, String password){
        login(username,password);
        actionDriver.click(dropDownIcon);
        actionDriver.click(logoutBtnField);
        return actionDriver.isDisplayed(loginHeaderField);
    }

    public boolean invalidLogin(String username, String password){
        actionDriver.enterText(usernameField,username);
        actionDriver.enterText(passwordField,password);
        actionDriver.click(loginBtnField);
        return actionDriver.compareText(errorMessageField,"Invalid credentials");
    }
}
