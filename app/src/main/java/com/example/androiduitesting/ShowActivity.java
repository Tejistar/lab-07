package com.example.androiduitesting;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

//import static com.example.androiduitesting.MainActivity.clickedCity;

import androidx.appcompat.app.AppCompatActivity;


public class ShowActivity extends AppCompatActivity {
    City city;
    Button backButton;
    TextView cityTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.showactivity);
        cityTextView = findViewById(R.id.textView);

        retrieveMessage();

        backButton = findViewById(R.id.button);
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
    private void retrieveMessage(){
        String cityName = getIntent().getStringExtra("CITY");

        // Set the retrieved city name as the text for the TextView
        if (cityName != null && !cityName.isEmpty()) {
            cityTextView.setText(cityName);
        } else {
            // Optional: Handle the case where no city name was passed
            cityTextView.setText("City not found");
        }
        //TextView theTextview = findViewById(R.id.textView);
        //theTextview.setText(getIntent().getStringExtra("CITY"));
    }
}
