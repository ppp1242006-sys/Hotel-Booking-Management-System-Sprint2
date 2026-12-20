
package com.hotel.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class BookingEndToEndTest extends BaseTest {

    @Test
    public void completeBookingFlow() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Step 1: Verify website
        Assert.assertTrue(
                driver.getCurrentUrl().contains("automationintesting")
        );

        // Step 2: Find rooms section
        WebElement roomsSection = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.id("rooms"))
        );

        // Step 3: Scroll to rooms section
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                roomsSection
        );

        // Step 4: Verify rooms section
        wait.until(
                ExpectedConditions.visibilityOf(roomsSection)
        );

        Assert.assertTrue(roomsSection.isDisplayed());

        System.out.println("Room section opened");

        // Step 5: Verify room information
        WebElement roomHeading = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h2[contains(text(),'Our Rooms')]")
                )
        );

        Assert.assertTrue(roomHeading.isDisplayed());

        System.out.println("Room information verified");

        // Step 6: Verify booking button
        WebElement bookingButton = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//a[contains(text(),'Book now')]")
                )
        );

        Assert.assertTrue(bookingButton.isDisplayed());

        System.out.println("Booking button verified");
        System.out.println("End-to-end test completed");
    }
}
