package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import BaseClass.BaseClass;



public class CheckoutOverViewPage extends BaseClass {
    By finishButton= By.xpath("//button[@id='finish']");
    public CheckoutOverViewPage(WebDriver driver)
    {
        super(driver);
    }

    public void clickFinish()
    {
        click(driver, finishButton);
    }

}
