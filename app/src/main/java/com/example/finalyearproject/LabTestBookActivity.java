package com.example.finalyearproject;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LabTestBookActivity extends AppCompatActivity {
    EditText edname,edaddress,edcontact,edpincode;
    Button btnBooking;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lab_test_book);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        edname = findViewById(R.id.editTextLTBFullName);
        edaddress = findViewById(R.id.editTextLTBAddress);
        edcontact = findViewById(R.id.editTextLTBContactNumber);
        btnBooking = findViewById(R.id.buttonLTBBooking);
        edpincode = findViewById(R.id.editTextLTBPinCode);

        Intent intent = getIntent();
        String[] price = intent.getStringExtra("price").toString().split(java.util.regex.Pattern.quote(":"));
        String date = intent.getStringExtra("date");
        String time = intent.getStringExtra("time");


        btnBooking.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SharedPreferences sharedPreferences = getSharedPreferences("shared_prefs", Context.MODE_PRIVATE);
                String username = sharedPreferences.getString("username", "").toString();

                Intent intent = getIntent();
                String priceString = intent.getStringExtra("price");

                if (priceString == null || priceString.isEmpty()) {
                    Toast.makeText(getApplicationContext(), "Error: No Price Received", Toast.LENGTH_SHORT).show();
                    return;
                }

                float price;
                try {
                    price = Float.parseFloat(priceString);
                    Toast.makeText(getApplicationContext(), "Converted Price: " + price, Toast.LENGTH_SHORT).show();
                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(), "Error: Invalid Price Data", Toast.LENGTH_SHORT).show();
                    return;
                }

                String date = intent.getStringExtra("date");
                String time = intent.getStringExtra("time");

                // Validate and convert pincode safely
                int pincode;
                try {
                    pincode = Integer.parseInt(edpincode.getText().toString());
                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(), "Error: Invalid Pincode", Toast.LENGTH_SHORT).show();
                    return;
                }

                Database db = new Database(getApplicationContext(), "healthcare", null, 1);
                boolean success = db.addOrder(username,
                        edname.getText().toString(),
                        edaddress.getText().toString(),
                        edcontact.getText().toString(),
                        pincode, // Now safely converted to int
                        date, time, price, "lab"); // Price stored as a String

                if (success) {
                    db.removeCart(username, "lab");
                    Toast.makeText(getApplicationContext(), "Your Booking is done Successfully", Toast.LENGTH_LONG).show();
                    startActivity(new Intent(LabTestBookActivity.this, HomeActivity.class));
                } else {
                    Toast.makeText(getApplicationContext(), "Failed to book. Please try again.", Toast.LENGTH_LONG).show();
                }
            }
        });



    }
}