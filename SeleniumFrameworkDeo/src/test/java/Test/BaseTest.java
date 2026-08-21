package Test;

import io.qameta.allure.testng.AllureTestNg;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import java.net.MalformedURLException;
import java.net.URL;

import org.testng.annotations.Listeners;
import utilities.Assert_Report_LogUtil;
import utilities.DBUtil;
import utilities.fileUtil;

@Listeners({AllureTestNg.class})
public class BaseTest{
    protected WebDriver driver;
    fileUtil fileutil=new fileUtil("environment.properties");
    DBUtil dbutil=null;


    @BeforeTest
    public void init() throws   MalformedURLException {

        //Establish DB Connection
        dbutil=new DBUtil();

        //Create browser instance
        String BrowserName=fileutil.GetProperty("browsername");

        if(BrowserName.toUpperCase().equals("CHROME"))
        {
            ChromeOptions co=new ChromeOptions();
            co.addArguments("--incognito");
            driver=new ChromeDriver(co);
            Assert_Report_LogUtil.AssertBoolean(driver,driver instanceof ChromeDriver,"Chrome Browser instance opened","Chrome Browser instance not opened");
        }
        else if(BrowserName.toUpperCase().equals("FIREFOX"))
        {
            driver=new FirefoxDriver();
            Assert_Report_LogUtil.AssertBoolean(driver,driver instanceof FirefoxDriver,"Firefox Browser instance opened","Firefox Browser instance not opened");


        }
        else if(BrowserName.toUpperCase().equals("EDGE"))
        {
            driver=new EdgeDriver();
            Assert_Report_LogUtil.AssertBoolean(driver,driver instanceof EdgeDriver,"Edge Browser instance opened","Edge Browser instance not opened");
        }
        else if(BrowserName.toUpperCase().equals("REMOTE"))
        {
            MutableCapabilities cap=new MutableCapabilities();
            //Generic Capabilities
            cap.setCapability("browserName","Chrome");
            cap.setCapability("browserVersion","128.0");
            cap.setCapability("platformName","Windows 10");

            //Lambdatest Capabilities
            MutableCapabilities lt=new MutableCapabilities();
            lt.setCapability("Project","SauceDemoProject");

            cap.setCapability("LT:Options",lt);
            String GRID_URL="https://shruthibabu:LT:RdktNa8KD7VAJo6hD05VbEavZuxNTk7A22ITIndcBkVrB1Q@hub.lambdatest.com/wd/hub";
            driver=new RemoteWebDriver(new URL(GRID_URL),cap);
            Assert_Report_LogUtil.AssertBoolean(driver,driver instanceof RemoteWebDriver,"RemoteChromeBrowser instance opened","RemoteChromeBrowser instance not opened");
        }
        driver.manage().window().maximize();

    }

    @AfterTest
    public void teardown()
    {
        driver.quit();
        dbutil.closeConnection();
    }

    public void gotoURL(String url)
    {
        driver.get(url);
    }


}
