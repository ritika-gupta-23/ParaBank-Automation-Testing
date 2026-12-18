package bankautomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest extends basetest {

    WebDriverWait wait;

    // Common method to check login rejection
    public void checkLoginError(String testName, String username, String password) {

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        if (!username.isEmpty()) {
            driver.findElement(By.name("username")).sendKeys(username);
        }

        if (!password.isEmpty()) {
            driver.findElement(By.name("password")).sendKeys(password);
        }

        driver.findElement(By.cssSelector("input[value='Log In']")).click();

        // Wait until the website actually shows the error message
        wait.until(ExpectedConditions.textToBePresentInElementLocated(
            By.id("rightPanel"), "Error!"
        ));

        WebElement rightPanel = driver.findElement(By.id("rightPanel"));
        String actualMessage = rightPanel.getText();

        System.out.println(testName + " - Website Response: " + actualMessage);

        String message = actualMessage.toLowerCase();

        Assert.assertTrue(
            message.contains("could not be verified") ||
            message.contains("please enter a username and password") ||
            message.contains("error"),
            testName + " failed. Expected a login error."
        );

        System.out.println(testName + " Passed!");
    }

    // Test 1: Valid Login
    @Test(priority = 1)
    public void validLoginTest() {

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        Assert.assertFalse(TestData.USERNAME.isEmpty(),
            "Username not available. Registration must run first!");

        Assert.assertFalse(TestData.PASSWORD.isEmpty(),
            "Password not available. Registration must run first!");

        driver.findElement(By.name("username"))
              .sendKeys(TestData.USERNAME);

        driver.findElement(By.name("password"))
              .sendKeys(TestData.PASSWORD);

        driver.findElement(By.cssSelector("input[value='Log In']")).click();

        WebElement accountOverview = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h1[contains(text(),'Accounts Overview')]")
            )
        );

        Assert.assertTrue(accountOverview.isDisplayed());

        System.out.println("VALID LOGIN TEST PASSED!");
    }

    // Test 2: Invalid Login
    @Test(priority = 2)
    public void invalidLoginTest() {
        checkLoginError("INVALID LOGIN TEST", "wronguser123", "wrongpass123");
    }

    // Test 3: Empty Username
    @Test(priority = 3)
    public void emptyUsernameTest() {
        checkLoginError("EMPTY USERNAME TEST", "", "Test@123");
    }

    // Test 4: Empty Password
    @Test(priority = 4)
    public void emptyPasswordTest() {
        checkLoginError("EMPTY PASSWORD TEST", "wronguser123", "");
    }
}