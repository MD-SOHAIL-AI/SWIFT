package com.mdsohail.ridebooking;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/** Home screen: enter pickup and drop, then book a ride. */
public class MainActivity extends AppCompatActivity {

    public static final String EXTRA_PICKUP = "pickup";
    public static final String EXTRA_DROP = "drop";

    private EditText pickupInput;
    private EditText dropInput;
    private TextView errorText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        pickupInput = findViewById(R.id.pickupInput);
        dropInput = findViewById(R.id.dropInput);
        errorText = findViewById(R.id.errorText);
        Button bookRideButton = findViewById(R.id.bookRideButton);

        bookRideButton.setOnClickListener(v -> bookRide());
    }

    private void bookRide() {
        String pickup = pickupInput.getText().toString().trim();
        String drop = dropInput.getText().toString().trim();

        String error = RideValidator.validate(pickup, drop);
        if (error != null) {
            errorText.setText(error);
            errorText.setVisibility(View.VISIBLE);
            return;
        }

        errorText.setVisibility(View.GONE);
        RideRepository.saveRide(this, pickup, drop);
        Intent intent = new Intent(this, RideConfirmedActivity.class);
        intent.putExtra(EXTRA_PICKUP, pickup);
        intent.putExtra(EXTRA_DROP, drop);
        startActivity(intent);
    }
}
