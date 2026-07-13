package com.runner;

import com.utility.ReadExcelData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class DataDrivenRunner {

     static WebDriver driver = new ChromeDriver();

    public static void main(String[] args) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.manage().window().maximize();
        driver.get("https://www.youtube.com/");

        String particularData = new ReadExcelData().getParticularData(5,0);
        driver.findElement(By.xpath("//div[@id='container']//descendant::input[@name='search_query']"))
                .sendKeys(particularData);
        driver.findElement(By.xpath("//button[@title='Search']")).click();
    }
}