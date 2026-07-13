package com.pageObjectModel;

import com.base.BaseClass;
import com.interfaceElements.SearchProductPageInterfaceElements;
import org.junit.Assert;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;

public class SearchProductPage extends BaseClass implements SearchProductPageInterfaceElements {

    @FindBy(xpath = laptopCategories_xpath)
    private static WebElement laptopCategories;

    @FindBy(linkText = sonyVaio5Laptop_linkText)
    private static WebElement laptopProduct;

    @FindBy(xpath = addToCart_xpath)
    private static WebElement addToCart;

    public SearchProductPage() {
        PageFactory.initElements(driver, this);
    }

    public void verifySearchProductPage() {

        explicitWait(laptopCategories, "elementToBeClickable", Duration.ofSeconds(30));
        javaScriptExecutor(laptopCategories, "scroll", "");
        explicitWait(laptopCategories, "elementToBeClickable", Duration.ofSeconds(30));
        clickElement(laptopCategories);

        try {
            explicitWait(laptopProduct, "elementToBeClickable", Duration.ofSeconds(30));
            clickElement(laptopProduct);
        }
        catch(StaleElementReferenceException e){

            navigationMethods("refresh");
        }
        explicitWait(addToCart, "elementToBeClickable", Duration.ofSeconds(30));
        clickElement(addToCart);

        explicitWait(null, "alertIsPresent", Duration.ofSeconds(30));

        String getText = alert("getText", "");
        System.out.println(getText);
         alert("accept", "");
    }


}
