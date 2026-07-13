package com.pageObjectManager;

import com.pageObjectModel.AddressPage;
import com.pageObjectModel.CheckoutPage;
import com.pageObjectModel.LoginPage;
import com.pageObjectModel.SearchProductPage;
import com.utility.FileReaderManager;

public class PageObjectManager {

    private static LoginPage loginPage;
    private static FileReaderManager fileReaderManager;
    private static PageObjectManager pageObjectManager;
    private static SearchProductPage searchProductPage;
    private static CheckoutPage checkoutPage;
private static AddressPage addressPage;

    public static PageObjectManager getPageObjectManager() {
        if(pageObjectManager == null){
            pageObjectManager = new PageObjectManager();
        }
        return pageObjectManager;
    }

    public FileReaderManager getFileReaderManager() {
      if(fileReaderManager == null) {
      fileReaderManager = new FileReaderManager();
      }
        return fileReaderManager;
    }
    public LoginPage getLoginPage(){

        if(loginPage == null ){
            loginPage = new LoginPage();
        }
        return loginPage;
    }

    public SearchProductPage getSearchProductPage() {
        if(searchProductPage == null){
            searchProductPage = new SearchProductPage();
        }
        return searchProductPage;
    }

    public CheckoutPage getCheckoutPage() {
        if (checkoutPage == null){
            checkoutPage = new CheckoutPage();
        }
        return checkoutPage;
    }

    public AddressPage getAddressPage() {
        if (addressPage == null){
            addressPage = new AddressPage();
        }
        return addressPage;
    }


}
