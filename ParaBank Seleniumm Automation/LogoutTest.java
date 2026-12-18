
package bankautomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LogoutTest extends basetest {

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
            By.linkText("Log Out")
        ));

        System.out.println("Login Successful!");
    }

    @Test
    public void verifyLogout() {

        login();

        driver.findElement(By.linkText("Log Out")).click();

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );

        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.name("username")
        ));

        Assert.assertTrue(
            driver.findElement(By.name("username")).isDisplayed(),
            "Logout Failed!"
        );

        System.out.println("Logout Successful!");
    }
}
