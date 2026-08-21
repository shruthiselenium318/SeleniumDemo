package Pages;
import BaseClass.BaseClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutYourInfoPage extends BaseClass{
    By Firstname= By.xpath("//input[@id='first-name']");
    By Lastname= By.xpath("//input[@id='last-name']");
    By Pincode= By.xpath("//input[@id='postal-code']");
    By continueButton=By.xpath("//input[@id='continue']");
    public CheckoutYourInfoPage(WebDriver driver)
    {
        super(driver);
    }

    public void EnterCustomerInfo(String firstname,String lastname,String pincode)
    {
        enterText(driver, Firstname,firstname);
        enterText(driver, Lastname,lastname);
        enterText(driver, Pincode,pincode);
    }

    public void clickContinue()
    {
        click(driver,continueButton);
    }

}
