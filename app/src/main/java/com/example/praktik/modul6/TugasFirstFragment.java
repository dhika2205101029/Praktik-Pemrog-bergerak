package com.example.praktik.modul6;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.praktik.R;

public class TugasFirstFragment extends Fragment {

    public TugasFirstFragment() {
        super(R.layout.tugas_fragment_first);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Button btn = view.findViewById(R.id.btn_to_B);
        btn.setOnClickListener(v ->
                getParentFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragment_container_tugas, new TugasSecondFragment())
                        .addToBackStack(null)
                        .commit()
        );
    }
}
