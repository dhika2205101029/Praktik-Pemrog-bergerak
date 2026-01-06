package com.example.praktik.modul6;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.praktik.R;

public class Tugas6Activity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tugas_modul6);

        if (savedInstanceState == null) {
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container_tugas, new TugasFirstFragment())
                    .commit();
        }
    }
}
