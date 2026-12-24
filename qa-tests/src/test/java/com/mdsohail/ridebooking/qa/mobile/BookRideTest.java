package com.mdsohail.ridebooking.qa.mobile;

import com.mdsohail.ridebooking.qa.base.BaseMobileTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BookRideTest extends BaseMobileTest {

    @Test(description = "Booking a ride opens the confirmed screen with both places")
    public void bookRide_showsConfirmation() {
        byId("pickupInput").sendKeys("Gandhipuram");
        byId("dropInput").sendKeys("Coimbatore Airport");
        byId("bookRideButton").click();

        Assert.assertEquals(byId("confirmedTitleText").getText(), "Ride confirmed");
        Assert.assertEquals(byId("confirmedPickupText").getText(), "Pickup: Gandhipuram");
        Assert.assertEquals(byId("confirmedDropText").getText(), "Drop: Coimbatore Airport");
    }

    @Test(description = "Booking with no pickup shows an error and stays on the home screen")
    public void emptyPickup_showsError() {
        byId("dropInput").sendKeys("Coimbatore Airport");
        byId("bookRideButton").click();

        Assert.assertEquals(byId("errorText").getText(), "Enter a pickup location");
    }

    @Test(description = "Cancel ride goes back to the home screen")
    public void cancelRide_returnsHome() {
        byId("pickupInput").sendKeys("Gandhipuram");
        byId("dropInput").sendKeys("Coimbatore Airport");
        byId("bookRideButton").click();
        byId("cancelRideButton").click();

        Assert.assertTrue(byId("bookRideButton").isDisplayed());
    }
}
