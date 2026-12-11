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
