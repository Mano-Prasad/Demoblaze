package com.interfaceElements;

import com.base.BaseClass;

public interface LoginPageInterfaceElements  {

    String login_xpath = "//div[@id='navbarExample']//descendant::a[text()='Log in']";
    String userName_xpath = "(//div[@class='modal-footer'])[3]//preceding::input[@id='loginusername']";
    String password_xpath = "//input[@id='loginpassword']";
    String loginButton_xpath = "//button[@class='btn btn-secondary']//following-sibling::button[text()='Log in']";



}
