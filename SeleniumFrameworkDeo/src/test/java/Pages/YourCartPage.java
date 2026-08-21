package Pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import BaseClass.BaseClass;

public class YourCartPage extends BaseClass {
    By CheckoutButton=By.xpath("//button[text()='Checkout']");
    public YourCartPage(WebDriver driver)
    {
        super(driver);
    }

    public void clickButton()
    {
        click(driver, CheckoutButton);
    }

}
