package com.pageObjectModel;

import com.base.BaseClass;
import com.interfaceElements.CheckoutPageInterfaceElements;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;

public class CheckoutPage extends BaseClass implements CheckoutPageInterfaceElements {

    @FindBy(xpath = cartButton_xpath)
    private static WebElement cartButton;

    @FindBy(xpath = placeOrder_xpath)
    private static WebElement placeOrder;

    @FindBy(xpath = productsList_xpath)
    private static WebElement productsList;

    public CheckoutPage() {
        PageFactory.initElements(driver, this);
    }

    public void verifyCheckouPage() {
        explicitWait(cartButton, "visibilityOf", Duration.ofSeconds(30));
        clickElement(cartButton);
        explicitWait(productsList, "visibilityOf", Duration.ofSeconds(30));
        takeFullPageScreenShot();

        explicitWait(placeOrder, "visibilityOf", Duration.ofSeconds(30));
        clickElement(placeOrder);
    }

}
