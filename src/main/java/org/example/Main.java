package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Main {
    public static void main(String[] args) {


        System.setProperty("webdriver.chrome.driver",System.getProperty("user.dir")+"/src/main/Drivers/chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.facebook.com/");

        driver.findElement(By.name("email")).sendKeys("test");
        driver.findElement(By.name("pass")).sendKeys("test");

        WebElement element = driver.findElement(By.name("login"));
        element.click();

        WebElement element2 = driver.findElement(By.xpath("/html/body/div[3]/div[2]/div/div/div/div/div[4]/span[2]/a"));
        element2.click();

        WebElement error = driver.findElement(By.className("_9ay7"));
        String errorText = error.getText();

        System.out.println(errorText);




//        System.out.println("Hello world!");
    }




}