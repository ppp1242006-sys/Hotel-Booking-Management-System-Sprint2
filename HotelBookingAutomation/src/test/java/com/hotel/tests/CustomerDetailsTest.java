
package com.hotel.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CustomerDetailsTest extends BaseTest {

    @Test(priority = 1)
    public void verifyContactFields() {

        Assert.assertTrue(
                driver.findElement(By.id("contact")).isDisplayed()
        );

        System.out.println("Contact section displayed");
    }

    @Test(priority = 2)
    public void enterCustomerName() {

        WebElement name = driver.findElement(By.id("name"));

        name.sendKeys("Rahul Sharma");

        Assert.assertEquals(
                name.getAttribute("value"),
                "Rahul Sharma"
        );
    }

    @Test(priority = 3)
    public void enterCustomerEmail() {

        WebElement email = driver.findElement(By.id("email"));

        email.sendKeys("rahul@gmail.com");

        Assert.assertEquals(
                email.getAttribute("value"),
                "rahul@gmail.com"
        );
    }

    @Test(priority = 4)
    public void enterCustomerPhone() {

        WebElement phone = driver.findElement(By.id("phone"));

        phone.sendKeys("9876543210");

        Assert.assertEquals(
                phone.getAttribute("value"),
                "9876543210"
        );
    }

    @Test(priority = 5)
    public void enterSubjectAndMessage() {

        driver.findElement(By.id("subject"))
                .sendKeys("Room Booking Enquiry");

        driver.findElement(By.id("description"))
                .sendKeys("I want to enquire about room availability.");

        System.out.println("Customer details entered");
    }
}
