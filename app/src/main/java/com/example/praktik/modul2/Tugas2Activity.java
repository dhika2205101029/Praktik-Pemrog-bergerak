package com.example.praktik.modul2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.praktik.R;

public class Tugas2Activity extends AppCompatActivity {

    EditText etNama, etEmail;
    Button btnSimpan, btnBatal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tugas_modul2);

        etNama = findViewById(R.id.etNama);
        etEmail = findViewById(R.id.etEmail);
        btnSimpan = findViewById(R.id.btnSimpan);
        btnBatal = findViewById(R.id.btnBatal);

        btnSimpan.setOnClickListener(v -> {
            String nama = etNama.getText().toString();
            String email = etEmail.getText().toString();

            Toast.makeText(this,
                    "Data Disimpan:\n" + nama + "\n" + email,
                    Toast.LENGTH_SHORT).show();
        });

        btnBatal.setOnClickListener(v -> {
            etNama.setText("");
            etEmail.setText("");
        });
    }
}
