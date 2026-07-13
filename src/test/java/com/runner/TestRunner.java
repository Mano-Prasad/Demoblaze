package com.runner;

import com.base.BaseClass;
import org.openqa.selenium.By;

import java.time.Duration;

public class TestRunner extends BaseClass {

    public static void main(String[] args){
        browserLaunch("Chrome");
        implicitWait(Duration.ofSeconds(30));
        launchURL("https://testautomationpractice.blogspot.com/");

        String pageTitle = getPageTitle();
        System.out.println(pageTitle);

        System.out.println(getPageURL());

        clickElement(driver.findElement(By.id("confirmBtn")));

        String gettext = alert("Gettext", null);

        System.out.println(gettext);

        alert("accept", null);

        terminateBrowser();

    }
}
