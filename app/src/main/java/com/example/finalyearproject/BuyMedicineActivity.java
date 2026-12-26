package com.example.finalyearproject;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SimpleAdapter;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.HashMap;

public class BuyMedicineActivity extends AppCompatActivity {
    private String[][] packages =
            {
                    {"HealthVit Chromium Picolinate 200mcg Capsule", "", "", "", "305"},
                    {"Uprise-03 100IU Capsule", "", "", "", "50"},
                    {"Vitamin B Complex Capsules", "", "", "", "448"},
                    {"Inlife Vitamin E Wheat Germ Oil Capsule", "", "", "", "539"},
                    {"Dolo 650 Tablet", "", "", "", "30"},
                    {"Crocin 650 Advance Tablet", "", "", "", "50"},
                    {"Strepsils Medicated Lozenges for Sore Throat", "", "", "", "40"},
                    {"Tata 1mg Calcium + Vitamin B3", "", "", "", "30"},
                    {"Feronia - XT Tablet", "", "", "", "130"},
            };
    private String[] package_details = {
            "Chromium is an essential trace Mineral that plays an important role in helping Insulin regulation",
            "Building and Keeping the bones and teeth strong\n"+
                    "Reducing Fatigue/Stress and Muscular pains\n"+
                    "Boosting Immunity and Increasing resistance against Infections",
            "Provides relief from Vitamin B deficiencies\n"+
                    "Helps in Formation of Red Blood cells\n"+
                    "Maintains Healthy Nervous System",
            "It promotes health as well as benefit.\n"+
                    "It helps reduce skin blemish and pigmentation.\n"+
                    "It acts as a safeguard to the skin from harsh UVA and UVB sun rays",
            "Dolo 650 Tablet helps relieve pain and fever by blocking the release of certain chemical",
            "Helps relieve fever and bring down High Temperature\n"+
                    "Suitable for people with heart condition or high blood temperature\n",
            "Relieves the symptoms of bacterial throat infection and soothes the recovery process\n"+
                    "Provides a warm and Comforting feeling during sore throat",
            "Reduces the risk of calcium deficiency, Rickets, and Osteporosis\n"+
                  "Promotes mobility and flexity of joints",
            "Helps to reduce the iron deficiency due to chronic blood loss or low intake of iron"
            };
    HashMap<String, String> item;
    ArrayList<HashMap<String, String>> list;
    SimpleAdapter sa;
    ListView lst;
    Button btnBack, btnGoToCart;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_buy_medicine);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        lst = findViewById(R.id.listViewBM);
        btnBack = findViewById(R.id.buttonBMBack);
        btnGoToCart = findViewById(R.id.buttonBMGoToCart);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(BuyMedicineActivity.this,HomeActivity.class));
            }
        });

        btnGoToCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(BuyMedicineActivity.this, CartBuyMedicinesActivity.class));
            }
        });

        list = new ArrayList<>();
        for(int i=0;i<packages.length;i++)
        {
            item =  new HashMap<String, String>();
            item.put("line1", packages[i][0]);
            item.put("line2", packages[i][1]);
            item.put("line3", packages[i][2]);
            item.put("line4", packages[i][3]);
            item.put("line5", "Total Cost: "+packages[i][4]+"/-");
            list.add(item);
        }

        sa = new SimpleAdapter(this, list, R.layout.multi_lines,
                new String[]{"line1", "line2", "line3", "line4", "line5"},
                new int[]{R.id.line_a, R.id.line_b, R.id.line_c, R.id.line_d, R.id.line_e});
        lst.setAdapter(sa);

        lst.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Intent it = new Intent(BuyMedicineActivity.this, BuyMedicineDetailsActivity.class);
                it.putExtra("text1", packages[i][0]);
                it.putExtra("text2",package_details[i]);
                it.putExtra("text3", packages[i][4]);
                startActivity(it);
            }
        });
    }
}