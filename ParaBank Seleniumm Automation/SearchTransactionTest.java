package bankautomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchTransactionTest extends basetest {

    WebDriverWait wait;

    // Common Login Method
    public void login() {

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.findElement(By.name("username"))
              .sendKeys(TestData.USERNAME);

        driver.findElement(By.name("password"))
              .sendKeys(TestData.PASSWORD);

        driver.findElement(
            By.cssSelector("input[value='Log In']")
        ).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//h1[contains(text(),'Accounts Overview')]")
        ));

        System.out.println("Login Successful!");
    }

    // Test 1: Verify Find Transactions Page
    @Test(priority = 1)
    public void verifyFindTransactionsPage() {

        login();

        driver.findElement(By.linkText("Find Transactions")).click();

        WebElement heading = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h1[contains(text(),'Find Transactions')]")
            )
        );

        Assert.assertTrue(heading.isDisplayed());

        Assert.assertTrue(
            driver.findElement(By.id("accountId")).isDisplayed()
        );

        System.out.println("Find Transactions Page Verified!");
    }

    // Test 2: Search Transaction By Amount
    @Test(priority = 2)
    public void verifySearchByAmount() {

        login();

        driver.findElement(By.linkText("Find Transactions")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.id("accountId")
        ));

        // Wait until the account list is filled
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
            By.cssSelector("#accountId option"), 0
        ));

        Select account = new Select(
            driver.findElement(By.id("accountId"))
        );

        account.selectByIndex(0);

        // Amount field: matched by id or by name
        By amountLocator = By.xpath(
            "//input[@id='amount' or @id='criteria.amount' or @name='criteria.amount']"
        );

        WebElement amountField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(amountLocator)
        );

        amountField.sendKeys("10");

        // The submit button that comes right after the amount field
        By findButton = By.xpath(
            "//input[@id='amount' or @id='criteria.amount' or @name='criteria.amount']"
            + "/following::*[(self::button or self::input) and @type='submit'][1]"
        );

        wait.until(ExpectedConditions.elementToBeClickable(findButton)).click();

        WebElement resultHeading = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h1[contains(text(),'Transaction Results')]")
            )
        );

        Assert.assertTrue(resultHeading.isDisplayed());

        System.out.println("Transaction Search Completed Successfully!");
    }
}