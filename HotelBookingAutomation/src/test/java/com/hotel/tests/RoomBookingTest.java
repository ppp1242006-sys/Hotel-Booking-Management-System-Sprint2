package com.hotel.tests; 
import org.openqa.selenium.By; 
import org.openqa.selenium.WebElement; 
import org.testng.Assert; 
import org.testng.annotations.Test; 
import java.util.List; 
public class RoomBookingTest extends BaseTest {  
	@Test(priority = 1)   
	public void verifyRoomCards() { 
		List<WebElement> rooms = driver.findElements( 
				By.cssSelector(".room-card")  
				);    
		System.out.println(   
				"Total rooms: " + rooms.size()  
				);    
		Assert.assertTrue(    
				rooms.size() > 0, 
				"No room cards displayed" 
				); 
		}    
	@Test(priority = 2)
	public void verifyRoomInformation() {

	    WebElement roomHeading = driver.findElement(
	    		By.xpath("//h2[contains(text(),'Wrong Room Heading')]")
	    		);

	    Assert.assertTrue(
	            roomHeading.isDisplayed(),
	            "Room heading not displayed"
	    );

	    System.out.println("Room heading verified");
	}
	@Test(priority = 3)
	public void verifyBookButton() {

	    List<WebElement> buttons = driver.findElements(
	            By.xpath("//a[contains(text(),'Book now')]")
	    );

	    Assert.assertTrue(
	            buttons.size() > 0,
	            "Book button not found"
	    );

	    System.out.println("Book button verified");
	}
}  
