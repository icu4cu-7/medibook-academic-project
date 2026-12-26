package com.example.finalyearproject;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SimpleAdapter;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.HashMap;

public class OrderDetailsActivity extends AppCompatActivity {

    private static final String TAG = "OrderDetailsActivity";

    private ArrayList<HashMap<String, String>> list;
    private SimpleAdapter sa;
    private ListView lst;
    private Button btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_details);

        btn = findViewById(R.id.buttonODBack);
        lst = findViewById(R.id.listViewOD);

        btn.setOnClickListener(view -> startActivity(new Intent(OrderDetailsActivity.this, HomeActivity.class)));

        loadOrderDetails();
    }

    private void loadOrderDetails() {
        Database db = new Database(getApplicationContext(), "healthcare", null, 1);
        SharedPreferences sharedPreferences = getSharedPreferences("shared_prefs", Context.MODE_PRIVATE);
        String username = sharedPreferences.getString("username", "");
        ArrayList<String> dbData = db.getOrderData(username);

        if (dbData.isEmpty()) {
            Log.e(TAG, "No orders found for user: " + username);
            return;
        }

        list = new ArrayList<>();

        for (String arrData : dbData) {
            Log.d(TAG, "Raw order data: " + arrData);
            String[] strData = arrData.split(java.util.regex.Pattern.quote("KSH"));

            if (strData.length < 8) {
                Log.e(TAG, "Unexpected order data format: " + arrData);
                continue; // Skip incorrect data
            }

            HashMap<String, String> item = new HashMap<>();
            item.put("line1", strData[0]);
            item.put("line2", strData[1]);
            item.put("line3", "KSH " + strData[6] +"/=");
            item.put("line4", (strData[7].equals("medicine")) ? "Del " + strData[4] : "Delivery Date: " + strData[4] + " " + strData[5]);
            item.put("line5", "Deliverables: " + strData[7]);
            list.add(item);
        }

        sa = new SimpleAdapter(this, list, R.layout.multi_lines,
                new String[]{"line1", "line2", "line3", "line4", "line5"},
                new int[]{R.id.line_a, R.id.line_b, R.id.line_c, R.id.line_d, R.id.line_e});
        lst.setAdapter(sa);
    }
}
