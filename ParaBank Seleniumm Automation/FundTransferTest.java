package bankautomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.Test;

public class FundTransferTest extends basetest {

    WebDriverWait wait;

    public void login() {

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.findElement(By.name("username"))
              .sendKeys(TestData.USERNAME);

        driver.findElement(By.name("password"))
              .sendKeys(TestData.PASSWORD);

        driver.findElement(By.xpath("//input[@value='Log In']"))
              .click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.linkText("Transfer Funds")
        ));

        System.out.println("Login Successful!");
    }

    @Test
    public void verifyFundTransferPage() {

        login();

        driver.findElement(By.linkText("Transfer Funds")).click();

        WebElement amountField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.id("amount")
            )
        );

        Assert.assertTrue(
            amountField.isDisplayed(),
            "Fund Transfer page not displayed!"
        );

        System.out.println("Fund Transfer Page Verified!");
    }

    @Test
    public void verifySuccessfulFundTransfer() {

        login();

        driver.findElement(By.linkText("Transfer Funds")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.id("amount")
        ));

        // The account lists are filled after the page opens, so wait for both
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
            By.cssSelector("#fromAccountId option"), 0
        ));
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
            By.cssSelector("#toAccountId option"), 1
        ));

        Select fromAccount = new Select(
            driver.findElement(By.id("fromAccountId"))
        );

        Select toAccount = new Select(
            driver.findElement(By.id("toAccountId"))
        );

        Assert.assertTrue(
            toAccount.getOptions().size() >= 2,
            "Two accounts are needed. Run the full suite so OpenAccountTest creates a second account."
        );

        String sourceAccount =
            fromAccount.getOptions().get(0).getAttribute("value");

        String destinationAccount =
            toAccount.getOptions().get(1).getAttribute("value");

        Assert.assertNotEquals(
            sourceAccount, destinationAccount,
            "Source and destination accounts must be different!"
        );

        fromAccount.selectByValue(sourceAccount);
        toAccount.selectByValue(destinationAccount);

        driver.findElement(By.id("amount")).sendKeys("10");

        driver.findElement(
            By.xpath("//input[@value='Transfer']")
        ).click();

        WebElement successMessage = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h1[contains(text(),'Transfer Complete')]")
            )
        );

        Assert.assertTrue(
            successMessage.isDisplayed(),
            "Fund Transfer Failed!"
        );

        System.out.println("Fund Transfer Successful!");
    }
}