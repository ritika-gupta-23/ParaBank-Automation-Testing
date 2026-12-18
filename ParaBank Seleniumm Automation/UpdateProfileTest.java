package bankautomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.Test;

public class UpdateProfileTest extends basetest {

    WebDriverWait wait;

    public void login() {

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.findElement(By.name("username"))
              .sendKeys(TestData.USERNAME);

        driver.findElement(By.name("password"))
              .sendKeys(TestData.PASSWORD);

        driver.findElement(
            By.xpath("//input[@value='Log In']")
        ).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.linkText("Update Contact Info")
        ));

        System.out.println("Login Successful!");
    }

    private void fill(String fieldName, String value) {
        WebElement field = driver.findElement(By.name(fieldName));
        field.clear();
        field.sendKeys(value);
    }

    @Test
    public void verifyUpdateProfilePage() {

        login();

        driver.findElement(By.linkText("Update Contact Info")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.name("customer.address.street")
        ));

        Assert.assertTrue(
            driver.findElement(
                By.name("customer.address.street")
            ).isDisplayed(),
            "Update Profile page not displayed!"
        );

        System.out.println("Update Profile Page Verified!");
    }

    @Test
    public void verifyUpdateProfile() {

        login();

        driver.findElement(By.linkText("Update Contact Info")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.name("customer.address.street")
        ));

        // First and last name are filled by ParaBank; fill them only if empty
        WebElement firstName = driver.findElement(By.name("customer.firstName"));
        if (firstName.getAttribute("value").trim().isEmpty()) {
            firstName.sendKeys("Test");
        }

        WebElement lastName = driver.findElement(By.name("customer.lastName"));
        if (lastName.getAttribute("value").trim().isEmpty()) {
            lastName.sendKeys("User");
        }

        fill("customer.address.street", "MG Road");
        fill("customer.address.city", "Mumbai");
        fill("customer.address.state", "Maharashtra");
        fill("customer.address.zipCode", "400001");
        fill("customer.phoneNumber", "9876543210");

        driver.findElement(
            By.xpath("//input[@value='Update Profile']")
        ).click();

        // Wait for the success text inside the right panel
        wait.until(ExpectedConditions.textToBePresentInElementLocated(
            By.id("rightPanel"), "Profile Updated"
        ));

        Assert.assertTrue(
            driver.findElement(By.id("rightPanel")).getText().contains("Profile Updated"),
            "Profile Update Failed!"
        );

        System.out.println("Profile Updated Successfully!");
    }
}