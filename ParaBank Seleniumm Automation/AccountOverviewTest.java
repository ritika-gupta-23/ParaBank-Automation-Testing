
package bankautomation;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AccountOverviewTest extends basetest {

    // Login Method
    public void login() {

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(15)
        );

        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.name("username")
        ));

        driver.findElement(By.name("username"))
              .sendKeys(TestData.USERNAME);

        driver.findElement(By.name("password"))
              .sendKeys(TestData.PASSWORD);

        driver.findElement(
            By.xpath("//input[@value='Log In']")
        ).click();

        // Wait for either successful login or an error message
        wait.until(d -> {

            boolean success = !d.findElements(
                By.xpath("//h1[contains(normalize-space(),'Accounts Overview')]")
            ).isEmpty();

            String page = d.getPageSource().toLowerCase();

            boolean error = page.contains("an internal error")
                         || page.contains("username and password could not be verified");

            return success || error;
        });

        // Check whether login was successful
        boolean loginSuccess = !driver.findElements(
            By.xpath("//h1[contains(normalize-space(),'Accounts Overview')]")
        ).isEmpty();

        if (!loginSuccess) {
            throw new AssertionError(
                "Login failed. Check your credentials or ParaBank server."
            );
        }

        System.out.println("Login Successful!");
    }

    // Test 1: Verify Account Overview Page
    @Test
    public void verifyAccountOverviewPage() {

        login();

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );

        WebElement heading = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h1[contains(normalize-space(),'Accounts Overview')]")
            )
        );

        Assert.assertTrue(
            heading.isDisplayed(),
            "Account Overview page not displayed!"
        );

        System.out.println("Account Overview Page Verified!");
    }

    // Test 2: Verify Account Table
    @Test
    public void verifyAccountTable() {

        login();

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );

        WebElement table = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.id("accountTable")
            )
        );

        Assert.assertTrue(
            table.isDisplayed(),
            "Account Table not displayed!"
        );

        System.out.println("Account Table Verified!");
    }

    // Test 3: Verify Account Number
    @Test
    public void verifyAccountNumber() {

        login();

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );

        List<WebElement> rows = wait.until(
            ExpectedConditions.visibilityOfAllElementsLocatedBy(
                By.cssSelector("#accountTable tbody tr")
            )
        );

        Assert.assertTrue(
            rows.size() > 0,
            "No account records found!"
        );

        String accountNumber = rows.get(0)
                                   .findElement(By.tagName("td"))
                                   .getText();

        Assert.assertFalse(
            accountNumber.trim().isEmpty(),
            "Account Number is empty!"
        );

        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Number Verified!");
    }

    // Test 4: Verify Account Balance
    @Test
    public void verifyAccountBalance() {

        login();

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );

        List<WebElement> rows = wait.until(
            ExpectedConditions.visibilityOfAllElementsLocatedBy(
                By.cssSelector("#accountTable tbody tr")
            )
        );

        Assert.assertTrue(
            rows.size() > 0,
            "No account records found!"
        );

        List<WebElement> columns = rows.get(0)
                                       .findElements(By.tagName("td"));

        Assert.assertTrue(
            columns.size() >= 2,
            "Account balance column not found!"
        );

        String balance = columns.get(1).getText();

        Assert.assertFalse(
            balance.trim().isEmpty(),
            "Account Balance is empty!"
        );

        System.out.println("Account Balance: " + balance);
        System.out.println("Account Balance Verified!");
    }
}
