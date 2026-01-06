package com.example.praktik.modul6;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.praktik.R;

public class LatihanThirdFragment extends Fragment {
    public LatihanThirdFragment() { super(R.layout.latihan_fragment_third); }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        Button btn = view.findViewById(R.id.btn_to_fourth);
        btn.setOnClickListener(v ->
                getParentFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragment_container_view, new LatihanFourthFragment())
                        .addToBackStack(null)
                        .commit()
        );
    }
}
