
package bankautomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.Test;

public class BillPaymentTest extends basetest {

    public void login() {

        driver.findElement(By.name("username"))
              .sendKeys(TestData.USERNAME);

        driver.findElement(By.name("password"))
              .sendKeys(TestData.PASSWORD);

        driver.findElement(
            By.xpath("//input[@value='Log In']")
        ).click();

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(15)
        );

        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.linkText("Bill Pay")
        ));

        System.out.println("Login Successful!");
    }

    @Test
    public void verifyBillPaymentPage() {

        login();

        driver.findElement(By.linkText("Bill Pay")).click();

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );

        WebElement payeeName = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.name("payee.name")
            )
        );

        Assert.assertTrue(
            payeeName.isDisplayed(),
            "Bill Payment page not displayed!"
        );

        System.out.println("Bill Payment Page Verified!");
    }

    @Test
    public void verifySuccessfulBillPayment() {

        login();

        driver.findElement(By.linkText("Bill Pay")).click();

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );

        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.name("payee.name")
        ));

        driver.findElement(By.name("payee.name"))
              .sendKeys("Rahul Sharma");

        driver.findElement(By.name("payee.address.street"))
              .sendKeys("MG Road");

        driver.findElement(By.name("payee.address.city"))
              .sendKeys("Mumbai");

        driver.findElement(By.name("payee.address.state"))
              .sendKeys("Maharashtra");

        driver.findElement(By.name("payee.address.zipCode"))
              .sendKeys("400001");

        driver.findElement(By.name("payee.phoneNumber"))
              .sendKeys("9876543210");

        driver.findElement(By.name("payee.accountNumber"))
              .sendKeys("123456");

        driver.findElement(By.name("verifyAccount"))
              .sendKeys("123456");

        driver.findElement(By.name("amount"))
              .sendKeys("10");

        WebElement fromAccount = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.name("fromAccountId")
            )
        );

        fromAccount.click();

        driver.findElement(
            By.xpath("//input[@value='Send Payment']")
        ).click();

        WebElement successMessage = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h1[contains(text(),'Bill Payment Complete')]")
            )
        );

        Assert.assertTrue(
            successMessage.isDisplayed(),
            "Bill Payment Failed!"
        );

        System.out.println("Bill Payment Successful!");
    }
}
