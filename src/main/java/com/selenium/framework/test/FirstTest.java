package com.selenium.framework.test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class FirstTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(1000));

        driver.get("https://admin-demo.nopcommerce.com/login");

        var titleWebPage = driver.getTitle();

        System.out.printf("Title: %s", titleWebPage);

        driver.quit();
    }
}
