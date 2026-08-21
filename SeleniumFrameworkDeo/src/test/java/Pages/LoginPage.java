package Pages;

import BaseClass.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utilities.Assert_Report_LogUtil;

public class LoginPage extends BaseClass{
    By username=By.xpath("//input[@id='user-name']");
    By password=By.xpath("//input[@id='password']");
    By Login=By.xpath("//input[@id='login-button']");

    public LoginPage(WebDriver driver)
    {
        super(driver);
    }

    public void LogintoSauceDemo(String Username, String Password)
    {
        try {
            enterText(driver, username, "standard_user");
            enterText(driver, password, "secret_sauce");
            click(driver, Login);
            Assert_Report_LogUtil.logAllurePassStep("Username and Password entered and login button clicked");
        }catch(Exception e)
        {
            Assert_Report_LogUtil.logAllureFailStep(driver,"Issue occured while entering Username and Password/while clicking login button",e);
        }

    }
}
