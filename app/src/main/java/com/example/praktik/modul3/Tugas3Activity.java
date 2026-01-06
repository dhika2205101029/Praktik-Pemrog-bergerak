package com.example.praktik.modul3;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.praktik.R;

public class Tugas3Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tugas_modul3);

        EditText etNama = findViewById(R.id.etNama);
        EditText etEmail = findViewById(R.id.etEmail);
        Button btnSimpan = findViewById(R.id.btnSimpan);

        btnSimpan.setOnClickListener(v -> {
            Toast.makeText(this,
                    "Nama: " + etNama.getText() +
                            "\nEmail: " + etEmail.getText(),
                    Toast.LENGTH_SHORT).show();
        });
    }
}
