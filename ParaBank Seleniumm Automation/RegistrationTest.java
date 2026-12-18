
package bankautomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class RegistrationTest extends basetest {

    @Test(priority = 1)
    public void verifyRegistrationPage() {

        driver.findElement(By.linkText("Register")).click();

        WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement firstName =
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("customer.firstName")));

        Assert.assertTrue(firstName.isDisplayed());

        Assert.assertTrue(
            driver.findElement(By.id("customer.lastName")).isDisplayed());

        Assert.assertTrue(
            driver.findElement(By.id("customer.username")).isDisplayed());

        System.out.println("Registration Page Test Passed");
    }

    @Test(priority = 2)
    public void verifySuccessfulRegistration() {

        driver.findElement(By.linkText("Register")).click();

        String username = "user" + System.currentTimeMillis();
        String password = "Test@123";

        driver.findElement(By.id("customer.firstName"))
              .sendKeys("Rahul");

        driver.findElement(By.id("customer.lastName"))
              .sendKeys("Sharma");

        driver.findElement(By.id("customer.address.street"))
              .sendKeys("123 Main Street");

        driver.findElement(By.id("customer.address.city"))
              .sendKeys("Mumbai");

        driver.findElement(By.id("customer.address.state"))
              .sendKeys("Maharashtra");

        driver.findElement(By.id("customer.address.zipCode"))
              .sendKeys("400001");

        driver.findElement(By.id("customer.phoneNumber"))
              .sendKeys("9876543210");

        driver.findElement(By.id("customer.ssn"))
              .sendKeys("123456789");

        driver.findElement(By.id("customer.username"))
              .sendKeys(username);

        driver.findElement(By.id("customer.password"))
              .sendKeys(password);

        driver.findElement(By.id("repeatedPassword"))
              .sendKeys(password);

        driver.findElement(
            By.cssSelector("input[value='Register']")
        ).click();

        WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement successMessage =
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("rightPanel")));

        String result = successMessage.getText();

        Assert.assertTrue(
            result.contains("Your account was created successfully"),
            "Registration was not successful. Actual message: " + result
        );
        TestData.USERNAME = username;
        TestData.PASSWORD = password;

        System.out.println("Username Saved Successfully!");

        // Save credentials automatically
        //TestData.USERNAME = username;
       // TestData.PASSWORD = password;

        System.out.println("Registration Successful!");
        System.out.println("Username Saved: " + TestData.USERNAME);
        System.out.println("Password Saved Successfully!");

    }
}
