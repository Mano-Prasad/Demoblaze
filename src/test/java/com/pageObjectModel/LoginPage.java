package com.pageObjectModel;

import com.base.BaseClass;
import com.interfaceElements.LoginPageInterfaceElements;
import com.pageObjectManager.PageObjectManager;
import com.utility.FileReaderManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;

public class LoginPage extends BaseClass implements LoginPageInterfaceElements {
    public LoginPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = login_xpath)
    private static WebElement login;

    @FindBy(xpath = userName_xpath)
    private static WebElement userName;

    @FindBy(xpath = password_xpath)
    private static WebElement password;

    @FindBy(xpath = loginButton_xpath)
    private static WebElement loginButton;

    public void verifyLogin() {
        clickElement(login);
        explicitWait(userName, "visibilityOf", Duration.ofSeconds(30));
        passInput(userName, PageObjectManager.getPageObjectManager().getFileReaderManager().getConfigProperty("userName"));
        explicitWait(password, "visibilityOf", Duration.ofSeconds(30));
        passInput(password, PageObjectManager.getPageObjectManager().getFileReaderManager().getConfigProperty("password"));
        clickElement(loginButton);
        takeFullPageScreenShot();
    }


}
