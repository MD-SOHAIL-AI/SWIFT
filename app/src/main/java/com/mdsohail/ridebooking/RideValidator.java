package com.mdsohail.ridebooking;

/** Plain Java checks, kept separate so they can be unit tested without a device. */
public final class RideValidator {

    private RideValidator() {
    }

    /** Returns an error message, or null when the ride can be booked. */
    public static String validate(String pickup, String drop) {
        if (pickup == null || pickup.trim().isEmpty()) {
            return "Enter a pickup location";
        }
        if (drop == null || drop.trim().isEmpty()) {
            return "Enter a drop location";
        }
        if (pickup.trim().equalsIgnoreCase(drop.trim())) {
            return "Pickup and drop can't be the same";
        }
        return null;
    }
}
