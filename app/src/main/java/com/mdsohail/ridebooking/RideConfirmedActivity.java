package com.mdsohail.ridebooking;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/** Shows the booked ride and lets the user cancel it. */
public class RideConfirmedActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ride_confirmed);

        String pickup = getIntent().getStringExtra(MainActivity.EXTRA_PICKUP);
        String drop = getIntent().getStringExtra(MainActivity.EXTRA_DROP);

        TextView pickupText = findViewById(R.id.confirmedPickupText);
        TextView dropText = findViewById(R.id.confirmedDropText);
        Button cancelRideButton = findViewById(R.id.cancelRideButton);

        pickupText.setText(getString(R.string.pickup_label, pickup));
        dropText.setText(getString(R.string.drop_label, drop));
        cancelRideButton.setOnClickListener(v -> finish());
    }
}
