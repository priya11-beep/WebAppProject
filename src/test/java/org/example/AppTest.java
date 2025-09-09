package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AppTest 

{
    @Test
    public void openGoogle() {
        // Set driver (make sure chromedriver.exe is in PATH or use WebDriverManager)
        // Automatically sets up ChromeDriver binary
        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");
        System.out.println("Title is: " + driver.getTitle());
        driver.quit();
    }
}
