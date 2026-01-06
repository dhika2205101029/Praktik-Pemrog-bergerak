package com.example.praktik.modul5;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.praktik.R;

public class LatihanMainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_latihan_main);

        Button btnOpenSecond = findViewById(R.id.btnOpenSecond);
        Button btnOpenBrowser = findViewById(R.id.btnOpenBrowser);
        Button btnCircleArea = findViewById(R.id.btnCircleArea);

        // Explicit Intent
        btnOpenSecond.setOnClickListener(v ->
                startActivity(new Intent(this, LatihanSecondActivity.class)));

        // Implicit Intent
        btnOpenBrowser.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://www.unipma.ac.id"));
            startActivity(intent);
        });

        // Ke kalkulator lingkaran
        btnCircleArea.setOnClickListener(v ->
                startActivity(new Intent(this, CircleAreaActivity.class)));
    }
}
