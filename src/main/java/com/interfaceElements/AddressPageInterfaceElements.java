package com.interfaceElements;

public interface AddressPageInterfaceElements {

    String name_xpath = "//div[@class='modal-content']//descendant::input[@id='name']";
    String country_xpath = "//div[@class='modal-footer']//preceding::input[@id='country']";

    String city_xpath = "//input[@id='country']//following::input[@id='city']";

    String creditCard_xpath = "//input[@id='country']//following::input[@id='card']";
    String month_xpath = "//input[@id='year']//preceding::input[@id='month']";
    String year_xpath = "//div[@class='form-group']//child::input[@id='year']";
    String purchaseButton_xpath = "//input[@id='year']//following::button[text()='Purchase']";

    String thankYouText_xpath ="//h2[text()='Thank you for your purchase!']";
    String entireDetails_xpath = "//p[@class='lead text-muted ']";
    String okButton_xpath = "//div[@class='sa-confirm-button-container']//child::button";

    String logoutButton_xpath = "//a[text()='Log out']";

}
