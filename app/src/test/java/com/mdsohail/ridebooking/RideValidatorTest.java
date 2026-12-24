package com.mdsohail.ridebooking;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

public class RideValidatorTest {

    @Test
    public void validRide_hasNoError() {
        assertNull(RideValidator.validate("Gandhipuram", "Airport"));
    }

    @Test
    public void emptyPickup_isRejected() {
        assertEquals("Enter a pickup location", RideValidator.validate("", "Airport"));
    }

    @Test
    public void emptyDrop_isRejected() {
        assertEquals("Enter a drop location", RideValidator.validate("Gandhipuram", " "));
    }

    @Test
    public void samePickupAndDrop_isRejected() {
        assertEquals("Pickup and drop can't be the same",
                RideValidator.validate("Airport", "airport"));
    }
}
