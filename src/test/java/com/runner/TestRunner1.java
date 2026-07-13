package com.runner;

import com.base.BaseClass;
import com.pageObjectManager.PageObjectManager;

import java.time.Duration;


public class TestRunner1 extends BaseClass {


    public static void main(String[] args) {
// LOGIN
        browserLaunch(PageObjectManager.getPageObjectManager().getFileReaderManager().getConfigProperty("browserName"));
        implicitWait(Duration.ofSeconds(30));
        launchURL(PageObjectManager.getPageObjectManager().getFileReaderManager().getConfigProperty("appURL"));
        PageObjectManager.getPageObjectManager().getLoginPage().verifyLogin();

// SEARCH AND PRODUCT PAGE
        PageObjectManager.getPageObjectManager().getSearchProductPage().verifySearchProductPage();

// CHECKOUT PAGE
        PageObjectManager.getPageObjectManager().getCheckoutPage().verifyCheckouPage();

// ADDRESS PAGE
        PageObjectManager.getPageObjectManager().getAddressPage().verifyAddressPage();
    }
}

