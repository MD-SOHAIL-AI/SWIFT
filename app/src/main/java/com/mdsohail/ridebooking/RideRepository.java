package com.mdsohail.ridebooking;

import android.content.Context;
import android.util.Log;

import com.google.firebase.FirebaseApp;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

/** Saves booked rides to Firestore when Firebase is set up; otherwise does nothing. */
public final class RideRepository {

    private static final String TAG = "RideRepository";
    private static final String COLLECTION = "rides";

    private RideRepository() {
    }

    public static void saveRide(Context context, String pickup, String drop) {
        if (FirebaseApp.getApps(context).isEmpty()) {
            Log.i(TAG, "Firebase not configured (no google-services.json); ride not saved");
            return;
        }
        Map<String, Object> ride = new HashMap<>();
        ride.put("pickup", pickup);
        ride.put("drop", drop);
        ride.put("status", "CONFIRMED");
        ride.put("createdAt", System.currentTimeMillis());

        FirebaseFirestore.getInstance()
                .collection(COLLECTION)
                .add(ride)
                .addOnSuccessListener(doc -> Log.i(TAG, "Ride saved: " + doc.getId()))
                .addOnFailureListener(e -> Log.w(TAG, "Ride not saved", e));
    }
}
