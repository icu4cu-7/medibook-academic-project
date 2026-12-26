package com.example.finalyearproject;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class BuyMedicineBookActivity extends AppCompatActivity {
    EditText edname,edaddress,edcontact,edpincode;
    Button btnBooking;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_buy_medicine_book);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        edname = findViewById(R.id.editTextBMBFullName);
        edaddress = findViewById(R.id.editTextBMBAddress);
        edcontact = findViewById(R.id.editTextBMBContactNumber);
        btnBooking = findViewById(R.id.buttonBMBBooking);
        edpincode = findViewById(R.id.editTextBMBPinCode);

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
                //String time = intent.getStringExtra("time");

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
                        pincode,
                        date, "", price, "medicine"); // Price stored as a String

                if (success) {
                    db.removeCart(username, "medicine");
                    Toast.makeText(getApplicationContext(), "Your Booking is done Successfully", Toast.LENGTH_LONG).show();
                    startActivity(new Intent(BuyMedicineBookActivity.this, HomeActivity.class));
                } else {
                    Toast.makeText(getApplicationContext(), "Failed to book. Please try again.", Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}








/*
package com.example.finalyearproject;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class BuyMedicineBookActivity extends AppCompatActivity {
    EditText edname, edaddress, edcontact, edpincode;
    Button btnBooking;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_buy_medicine_book);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        edname = findViewById(R.id.editTextBMBFullName);
        edaddress = findViewById(R.id.editTextBMBAddress);
        edcontact = findViewById(R.id.editTextBMBContactNumber);
        btnBooking = findViewById(R.id.buttonBMBBooking);
        edpincode = findViewById(R.id.editTextBMBPinCode);

        btnBooking.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SharedPreferences sharedPreferences = getSharedPreferences("shared_prefs", Context.MODE_PRIVATE);
                String username = sharedPreferences.getString("username", "");

                Intent intent = getIntent();
                String priceString = intent.getStringExtra("price");

                if (priceString == null || priceString.isEmpty()) {
                    Toast.makeText(getApplicationContext(), "Error: No Price Received", Toast.LENGTH_SHORT).show();
                    return;
                }

                float price;
                try {
                    price = Float.parseFloat(priceString);
                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(), "Error: Invalid Price Data", Toast.LENGTH_SHORT).show();
                    return;
                }

                String date = intent.getStringExtra("date");
                if (date == null || date.isEmpty()) {
                    Toast.makeText(getApplicationContext(), "Error: No Date Received", Toast.LENGTH_SHORT).show();
                    return;
                }

                String pincodeText = edpincode.getText().toString().trim();
                if (pincodeText.isEmpty()) {
                    Toast.makeText(getApplicationContext(), "Error: Pincode is required", Toast.LENGTH_SHORT).show();
                    return;
                }

                int pincode;
                try {
                    pincode = Integer.parseInt(pincodeText);
                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(), "Error: Invalid Pincode", Toast.LENGTH_SHORT).show();
                    return;
                }

                Database db = new Database(getApplicationContext(), "healthcare", null, 1);
                boolean success = db.addOrder(username,
                        edname.getText().toString(),
                        edaddress.getText().toString(),
                        edcontact.getText().toString(),
                        pincode,
                        date, "",price, "medicine");

                if (success) {
                    db.removeCart(username, "medicine");
                    Toast.makeText(getApplicationContext(), "Your Booking is done Successfully", Toast.LENGTH_LONG).show();
                    startActivity(new Intent(BuyMedicineBookActivity.this, HomeActivity.class));
                } else {
                    Toast.makeText(getApplicationContext(), "Failed to book. Please try again.", Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}
*/