package com.example.praktik.modul5;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.praktik.R;

public class Tugas5Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tugas_modul5);

        EditText angka1 = findViewById(R.id.angka1);
        EditText angka2 = findViewById(R.id.angka2);
        TextView hasil = findViewById(R.id.hasil);

        findViewById(R.id.btnTambah).setOnClickListener(v -> {
            int a = Integer.parseInt(angka1.getText().toString());
            int b = Integer.parseInt(angka2.getText().toString());
            hasil.setText("Hasil: " + (a + b));
        });

        findViewById(R.id.btnKurang).setOnClickListener(v -> {
            int a = Integer.parseInt(angka1.getText().toString());
            int b = Integer.parseInt(angka2.getText().toString());
            hasil.setText("Hasil: " + (a - b));
        });
    }
}
