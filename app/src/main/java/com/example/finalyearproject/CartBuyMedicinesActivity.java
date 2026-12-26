package com.example.finalyearproject;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;

public class CartBuyMedicinesActivity extends AppCompatActivity {
    HashMap<String, String> item;
    ArrayList<HashMap<String, String>> list;
    SimpleAdapter sa;
    TextView tvTotal;
    ListView lst;
    private DatePickerDialog datePickerDialog;
    private Button dateButton, btnCheckout, btnBack;
    private String[][] packages = {};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cart_buy_medicines);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        dateButton = findViewById(R.id.buttonBMCartDatePicker);
        btnCheckout = findViewById(R.id.buttonBMCartChekout);
        btnBack = findViewById(R.id.buttonBMCartBack);
        tvTotal = findViewById(R.id.textViewBMCartTotalCost);
        lst = findViewById(R.id.listViewBMCart);

        SharedPreferences sharedPreferences = getSharedPreferences("shared_prefs", Context.MODE_PRIVATE);
        String username = sharedPreferences.getString("username", "").toString();

        Database db = new Database(getApplicationContext(), "healthcare", null, 1);

        float totalAmount = 0;
        ArrayList<String> dbData = db.getCartData(username, "medicine");

        packages = new String[dbData.size()][5];

        for (int i = 0; i < dbData.size(); i++) {
            String arrData = dbData.get(i);
            String[] strData = arrData.split(java.util.regex.Pattern.quote(" KSH"));
            packages[i][0] = strData[0];
            packages[i][4] = "Cost: " + strData[1] + "/=";
            totalAmount += Float.parseFloat(strData[1]);
        }

        tvTotal.setText("Total Cost: " + totalAmount + " KSH");

        list = new ArrayList<>();
        for (String[] packageItem : packages) {
            item = new HashMap<>();
            item.put("line1", packageItem[0]);
            item.put("line2", packageItem[1]);
            item.put("line3", packageItem[2]);
            item.put("line4", packageItem[3]);
            item.put("line5", packageItem[4]);
            list.add(item);
        }

        sa = new SimpleAdapter(this, list,
                R.layout.multi_lines,
                new String[]{"line1", "line2", "line3", "line4", "line5"},
                new int[]{R.id.line_a, R.id.line_b, R.id.line_c, R.id.line_d, R.id.line_e});
        lst.setAdapter(sa);

        btnBack.setOnClickListener(view ->
                startActivity(new Intent(CartBuyMedicinesActivity.this, BuyMedicineActivity.class))
        );

        btnCheckout.setOnClickListener(view -> {
            String priceText = tvTotal.getText().toString().replaceAll("[^0-9.]", "").trim();

            if (priceText.isEmpty()) {
                Toast.makeText(getApplicationContext(), "Error: Missing Price", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                float price = Float.parseFloat(priceText);
                Intent it = new Intent(CartBuyMedicinesActivity.this, BuyMedicineBookActivity.class);
                it.putExtra("price", String.valueOf(price));
                it.putExtra("date", dateButton.getText().toString());
                startActivity(it);
            } catch (NumberFormatException e) {
                Toast.makeText(getApplicationContext(), "Error: Invalid Price Format", Toast.LENGTH_SHORT).show();
            }
        });

        initDatePicker();
        dateButton.setOnClickListener(view -> datePickerDialog.show());
    }

    // Move initDatePicker() outside of onCreate()
    private void initDatePicker() {
        DatePickerDialog.OnDateSetListener dateSetListener = (datePicker, year, month, day) -> {
            month = month + 1;
            dateButton.setText(day + "/" + month + "/" + year);
        };

        Calendar cal = Calendar.getInstance();
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH);
        int day = cal.get(Calendar.DAY_OF_MONTH);

        int style = AlertDialog.THEME_HOLO_DARK;
        datePickerDialog = new DatePickerDialog(this, style, dateSetListener, year, month, day);
        datePickerDialog.getDatePicker().setMinDate(cal.getTimeInMillis() + 86400000);
    }
}
