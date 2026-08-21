package BaseClass;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class BaseClass {

    protected WebDriver driver;

    public BaseClass(WebDriver driver)
    {
        this.driver=driver;
    }


    //public void gotoURL(String url)
    //{
    //    driver.get(url);
    //}

    public void enterText(WebDriver driver, By locator,String txt)
    {
        driver.findElement(locator).sendKeys(txt);
    }
    public void click(WebDriver driver, By locator)
    {
        driver.findElement(locator).click();
    }
    public void clickDropdownOption(WebDriver driver, By locator,String value)
    {
        WebElement dropdown=driver.findElement(locator);
        Select select=new Select(dropdown);
        select.selectByValue(value);
    }
    public void ScrollTillElementVisible(WebDriver driver,By locator)
    {
        WebElement elem=driver.findElement(locator);
        JavascriptExecutor js=(JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView{block:'center'}",elem);

    }

}
