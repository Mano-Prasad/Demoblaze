package com.pageObjectModel;

import com.base.BaseClass;
import com.interfaceElements.AddressPageInterfaceElements;
import com.pageObjectManager.PageObjectManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;

public class AddressPage extends BaseClass implements AddressPageInterfaceElements {

    @FindBy(xpath = name_xpath)
    private static WebElement name;

    @FindBy(xpath = country_xpath)
    private WebElement country;

    @FindBy(xpath = city_xpath)
    private WebElement city;

    @FindBy(xpath = creditCard_xpath)
    private static WebElement creditCard;

    @FindBy(xpath = month_xpath)
    private static WebElement month;

    @FindBy(xpath = year_xpath)
    private static WebElement year;

    @FindBy(xpath = purchaseButton_xpath)
    private static WebElement purchaseButton;

    @FindBy(xpath = thankYouText_xpath)
    WebElement thankYouText;

    @FindBy(xpath = entireDetails_xpath)
    WebElement entireDetails;

    @FindBy(xpath = okButton_xpath)
    WebElement okButton;

    @FindBy(xpath = logoutButton_xpath)
    WebElement logouButton;

    public AddressPage() {
        PageFactory.initElements(driver, this);
    }

    public void verifyAddressPage() {

        implicitWait(Duration.ofSeconds(30));
        //  explicitWait(name,"visibilityOf", Duration.ofSeconds(30));
        passInput(name, PageObjectManager.getPageObjectManager().getFileReaderManager().getConfigProperty("name"));

        passInput(country, PageObjectManager.getPageObjectManager().getFileReaderManager().getConfigProperty("country"));

        passInput(city, PageObjectManager.getPageObjectManager().getFileReaderManager().getConfigProperty("city"));

        passInput(creditCard, PageObjectManager.getPageObjectManager().getFileReaderManager().getConfigProperty("creditCard"));

        passInput(month, PageObjectManager.getPageObjectManager().getFileReaderManager().getConfigProperty("month"));

        passInput(year, PageObjectManager.getPageObjectManager().getFileReaderManager().getConfigProperty("year"));

        explicitWait(purchaseButton, "elementToBeClickable", Duration.ofSeconds(30));
        clickElement(purchaseButton);

        String thankYou = getText(thankYouText);
        System.out.println(thankYou);

        String entireDetl = getText(entireDetails);
        System.out.println(entireDetl);

        takeFullPageScreenShot();

        clickElement(okButton);

        explicitWait(logouButton, "isVisible", Duration.ofSeconds(30));
        clickElement(logouButton);
    }


}
