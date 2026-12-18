package bankautomation;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OpenAccountTest extends basetest {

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
            By.xpath("//h1[contains(text(),'Accounts Overview')]")
        ));

        System.out.println("Login Successful!");
    }

    public void goToOpenAccountPage() {

        driver.findElement(By.linkText("Open New Account")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.id("type")
        ));

        // The "from account" list is loaded after the page opens, so wait for it
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
            By.cssSelector("#fromAccountId option"), 0
        ));
    }

    @Test
    public void verifyOpenAccountPage() {

        login();
        goToOpenAccountPage();

        Assert.assertTrue(
            driver.getPageSource().contains("What type of Account would you like to open?"),
            "Open Account page not displayed!"
        );

        System.out.println("Open Account Page Verified!");
    }

    @Test
    public void verifyAccountTypeSelection() {

        login();
        goToOpenAccountPage();

        Select accountType = new Select(driver.findElement(By.id("type")));

        accountType.selectByVisibleText("SAVINGS");

        Assert.assertEquals(
            accountType.getFirstSelectedOption().getText().trim(),
            "SAVINGS"
        );

        System.out.println("Savings Account Type Selected!");
    }

    @Test
    public void verifySuccessfulAccountOpening() {

        login();
        goToOpenAccountPage();

        Select accountType = new Select(driver.findElement(By.id("type")));
        accountType.selectByVisibleText("SAVINGS");

        Select fromAccount = new Select(
            driver.findElement(By.id("fromAccountId"))
        );
        fromAccount.selectByIndex(0);

        driver.findElement(
            By.xpath("//input[@value='Open New Account']")
        ).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.id("newAccountId")
        ));

        String newAccountNumber = driver.findElement(
            By.id("newAccountId")
        ).getText();

        Assert.assertFalse(
            newAccountNumber.trim().isEmpty(),
            "New account number was not generated!"
        );

        System.out.println("New Account Opened Successfully!");
        System.out.println("New Account Number: " + newAccountNumber);
    }
}