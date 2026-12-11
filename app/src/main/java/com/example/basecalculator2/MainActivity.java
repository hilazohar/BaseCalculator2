package com.example.basecalculator2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etStartNum, etStep;
    private RadioGroup rgBase;
    private TextView tvError;
    private Button btnNext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etStartNum = findViewById(R.id.etStartNum);
        etStep = findViewById(R.id.etStep);
        rgBase = findViewById(R.id.rgBase);
        tvError = findViewById(R.id.tvError);
        btnNext = findViewById(R.id.btnNext);

        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                validateAndProceed();
            }
        });
    }

    private void validateAndProceed() {
        String startStr = etStartNum.getText().toString().trim();
        String stepStr = etStep.getText().toString().trim();

        if (!isValidInteger(startStr) || !isValidInteger(stepStr)) {
            tvError.setText("קלט שגוי! נא להזין מספרים שלמים תקינים");
            return;
        }

        int selectedRadioId = rgBase.getCheckedRadioButtonId();
        if (selectedRadioId == -1) {
            tvError.setText("נא לבחור בסיס ספירה");
            return;
        }

        tvError.setText("");

        int startNum = Integer.parseInt(startStr);
        int step = Integer.parseInt(stepStr);

        int base = 10;
        if (selectedRadioId == R.id.rbBin) {
            base = 2;
        } else if (selectedRadioId == R.id.rbHex) {
            base = 16;
        }

        Intent intent = new Intent(MainActivity.this, MainActivity2.class);
        intent.putExtra("START_NUM", startNum);
        intent.putExtra("STEP", step);
        intent.putExtra("BASE", base);
        startActivity(intent);
    }

    private boolean isValidInteger(String str) {
        if (str.isEmpty()) {
            return false;
        }

        int startIndex = 0;
        if (str.charAt(0) == '-') {
            if (str.length() == 1) {
                return false;
            }
            startIndex = 1;
        }

        if (str.length() - startIndex > 9) {
            return false;
        }

        for (int i = startIndex; i < str.length(); i++) {
            if (!Character.isDigit(str.charAt(i))) {
                return false;
            }
        }

        return true;
    }
}