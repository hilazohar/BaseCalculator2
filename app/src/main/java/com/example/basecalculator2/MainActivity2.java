package com.example.basecalculator2;



import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class  MainActivity2 extends AppCompatActivity implements AdapterView.OnItemSelectedListener {

    private Spinner spSeries;
    private TextView tvDetails;
    private Button btnBack;

    private int[] seriesValues = new int[20];
    private String[] displayList = new String[20];

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        spSeries = findViewById(R.id.spSeries);
        tvDetails = findViewById(R.id.tvDetails);
        btnBack = findViewById(R.id.btnBack);

        Intent intent = getIntent();
        int startNum = intent.getIntExtra("START_NUM", 0);
        int step = intent.getIntExtra("STEP", 1);
        int base = intent.getIntExtra("BASE", 10);

        for (int i = 0; i < 20; i++) {
            int val = startNum + (i * step);
            seriesValues[i] = val;

            if (base == 2) {
                displayList[i] = Integer.toBinaryString(val);
            } else if (base == 16) {
                displayList[i] = Integer.toHexString(val).toUpperCase();
            } else {
                displayList[i] = String.valueOf(val);
            }
        }

        spSeries.setOnItemSelectedListener(this);

        ArrayAdapter<String> adp = new ArrayAdapter<>(
                this,
                androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,
                displayList
        );
        spSeries.setAdapter(adp);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

