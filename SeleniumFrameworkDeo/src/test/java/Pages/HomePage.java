package Pages;

import BaseClass.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.reporters.jq.BasePanel;
import utilities.Assert_Report_LogUtil;

public class HomePage extends BaseClass {

    //WebDriver driver;

    By cart=By.xpath("//a[@class='shopping_cart_link']");
    By productTitle=By.xpath("//span[text()='Products']");
    public HomePage(WebDriver driver)
    {
        super(driver);
    }

    public void AddtoCart(String productname)
    {
        try {
            By addtoCart = By.xpath("//div[contains(text(),'" + productname + "')]/ancestor::div[@class='inventory_item_label']/following-sibling::div//button[text()='Add to cart']");
            click(driver, addtoCart);
            Assert_Report_LogUtil.logAllurePassStep("AddtoCart button is clicked");
        }catch(Exception e)
        {
            Assert_Report_LogUtil.logAllureFailStep(driver,"AddtoCart button is clicked",e);
        }

    }

    public int verifyProductTitle()
    {

            return driver.findElements(productTitle).size();

    }

    public void ClickCart()
    {
        click(driver,cart);
    }



}
