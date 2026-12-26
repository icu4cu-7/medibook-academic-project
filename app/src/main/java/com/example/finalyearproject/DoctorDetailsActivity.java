package com.example.finalyearproject;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.HashMap;

public class DoctorDetailsActivity extends AppCompatActivity {
    private String[][] doctor_details1 =
            {
                    {"Doctor Name: Francis Ndambuki", "Hospital Address : Nairobi", "Exp : 7yrs", "Mobile no: 0781235432 ", "600"},
                    {"Doctor Name: Joyce Amani", "Hospital Address : Nairobi", "Exp : 4yrs", "Mobile no: 0791346543 ", "800"},
                    {"Doctor Name: Simon Kange'the", "Hospital Address : Nairobi", "Exp : 19yrs", "Mobile no: 0780209430 ", "900"},
                    {"Doctor Name: Sean Pierce", "Hospital Address : Nairobi", "Exp : 9yrs", "Mobile no: 0701235932 ", "670"},
                    {"Doctor Name: Felix Kamau", "Hospital Address : Nairobi", "Exp : 2yrs", "Mobile no: 070025482 ", "990"},
            };
    private String[][] doctor_details2 =
            {
                    {"Doctor Name: John Jacobs", "Hospital Address : Nairobi", "Exp : 20yrs", "Mobile no: 0780255452 ", "650"},
                    {"Doctor Name: Vladimirovich", "Hospital Address : Nairobi", "Exp : 25yrs", "Mobile no: 0790345693 ", "900"},
                    {"Doctor Name: Ajay Singh", "Hospital Address : Nairobi", "Exp : 9yrs", "Mobile no: 0780205435", "900"},
                    {"Doctor Name: Madeline Pierce", "Hospital Address : Nairobi", "Exp : 39yrs", "Mobile no: 0707206973", "670"},
                    {"Doctor Name: Emmanuel Kiptoo", "Hospital Address : Nairobi", "Exp : 35yrs", "Mobile no: 074525582", "1500"},
            };
    private String[][] doctor_details3 =
            {
                    {"Doctor Name: Francesco Vincenzo", "Hospital Address : Nairobi", "Exp : 31yrs", "Mobile no: 0781235432 ", "500"},
                    {"Doctor Name: Ainata Bonmatti", "Hospital Address : Nairobi", "Exp : 2yrs", "Mobile no: 0791346543 ", "850"},
                    {"Doctor Name: Su Qi", "Hospital Address : Nairobi", "Exp : 12yrs", "Mobile no: 0780209430 ", "900"},
                    {"Doctor Name: John Ogolo", "Hospital Address : Nairobi", "Exp : 21yrs", "Mobile no: 0701235932 ", "650"},
                    {"Doctor Name: Ofweneke ", "Hospital Address : Nairobi", "Exp : 20yrs", "Mobile no: 070025482 ", "850"},
            };
    private String[][] doctor_details4 =
            {
                    {"Doctor Name: Francis Chira", "Hospital Address : Nairobi", "Exp : 7yrs", "Mobile no: 0781235732 ", "680"},
                    {"Doctor Name: Joy Syombua", "Hospital Address : Nairobi", "Exp : 4yrs", "Mobile no: 0791346548 ", "800"},
                    {"Doctor Name: Simon Letoluo", "Hospital Address : Nairobi", "Exp : 19yrs", "Mobile no: 0780209439  ", "940"},
                    {"Doctor Name: Tasarov Vladimirovich", "Hospital Address : Nairobi", "Exp : 19yrs", "Mobile no: 0701235932 ", "590"},
                    {"Doctor Name: Felix Kamau", "Hospital Address : Nairobi", "Exp : 20yrs", "Mobile no: 070025482 ", "1100"},
            };
    private String[][] doctor_details5 =
            {
                    {"Doctor Name: Francois Veratti", "Hospital Address : Nairobi", "Exp : 8yrs", "Mobile no: 0781235432 ", "600"},
                    {"Doctor Name: Maria Zakharova", "Hospital Address : Nairobi", "Exp : 5yrs", "Mobile no: 0791346543 ", "800"},
                    {"Doctor Name: Simon Wamatangi", "Hospital Address : Nairobi", "Exp : 18yrs", "Mobile no: 0780209430 ", "900"},
                    {"Doctor Name: Michael Kimani", "Hospital Address : Nairobi", "Exp : 37yrs", "Mobile no: 0701235932 ", "670"},
                    {"Doctor Name: Percival Rose", "Hospital Address : Nairobi", "Exp : 28yrs", "Mobile no: 070025482 ", "990"},
            };
    TextView tv;
    Button btn;
    String[][] doctor_details = {};
    HashMap<String,String> item;
    ArrayList<HashMap<String, String>> list;
    SimpleAdapter sa;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_doctor_details);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tv = findViewById(R.id.textViewODTitle);
        btn = findViewById(R.id.buttonODBack);

        Intent it = getIntent();
        String title = it.getStringExtra("title");
        tv.setText(title);

        if (title.compareTo("Family Physicians") == 0)
        {
            doctor_details = doctor_details1;
        }
        else if (title.compareTo("Dietician") == 0)
        {
            doctor_details = doctor_details2;
        }
        else if (title.compareTo("Dentist") == 0)
        {
            doctor_details = doctor_details3;
        }
        else if (title.compareTo("Surgeon") == 0)
        {
            doctor_details = doctor_details4;
        }
        else
        {
            doctor_details = doctor_details5;
        }


        btn.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View view) {
            startActivity(new Intent(DoctorDetailsActivity.this,FindDoctorActivity.class));
        }
        });

        list = new ArrayList<>();
        for(int i = 0; i<doctor_details.length; i++)
        {
            item = new HashMap<String, String>();
            item.put("line1", doctor_details[i][0]);
            item.put("line2", doctor_details[i][1]);
            item.put("line3", doctor_details[i][2]);
            item.put("line4", doctor_details[i][3]);
            item.put("line5", "Cons Fees: "+doctor_details[i][4]+"/-");
            list.add(item);
        }
        sa = new SimpleAdapter(this, list,
                R.layout.multi_lines,
                new String[]{"line1","line2","line3","line4","line5"},
                new int[]{R.id.line_a,R.id.line_b,R.id.line_c,R.id.line_d,R.id.line_e});
        ListView lst = findViewById(R.id.ListViewOD);
        lst.setAdapter(sa);

        lst.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Intent it = new Intent(DoctorDetailsActivity.this,BookAppointmentActivity.class);
                it.putExtra("text1",title);
                it.putExtra("text2",doctor_details[i][0]);
                it.putExtra("text3",doctor_details[i][1]);
                it.putExtra("text4",doctor_details[i][3]);
                it.putExtra("text5",doctor_details[i][4]);
                startActivity(it);
            }
        });
    }
}