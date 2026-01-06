package com.example.praktik.modul5;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.praktik.R;

public class CircleAreaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_circle_area);

        EditText inputRadius = findViewById(R.id.inputRadius);
        Button btnCalculate = findViewById(R.id.btnCalculate);
        TextView textResult = findViewById(R.id.textResult);

        btnCalculate.setOnClickListener(v -> {
            String rStr = inputRadius.getText().toString();

            if (rStr.isEmpty()) {
                inputRadius.setError("Masukkan jari-jari");
                return;
            }

            double r = Double.parseDouble(rStr);
            double luas = Math.PI * r * r;
            textResult.setText("Luas: " + String.format("%.2f", luas));
        });
    }
}
