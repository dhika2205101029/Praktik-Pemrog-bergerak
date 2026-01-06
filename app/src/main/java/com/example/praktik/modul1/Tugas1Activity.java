package com.example.praktik.modul1;

import android.os.Build;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.praktik.R;

public class Tugas1Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_modul1);

        TextView tvInfo = findViewById(R.id.tvInfo);

        String info =
                "Nama Aplikasi : Pemrograman Bergerak\n" +
                        "Versi Android : " + Build.VERSION.RELEASE + "\n" +
                        "SDK Level     : " + Build.VERSION.SDK_INT + "\n" +
                        "Device        : " + Build.MODEL;

        tvInfo.setText(info);
    }
}
