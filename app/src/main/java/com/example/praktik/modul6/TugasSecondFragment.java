package com.example.praktik.modul6;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.praktik.R;

public class TugasSecondFragment extends Fragment {

    public TugasSecondFragment() {
        super(R.layout.tugas_fragment_second);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Button btn = view.findViewById(R.id.btn_to_C);
        btn.setOnClickListener(v ->
                getParentFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragment_container_tugas, new TugasThirdFragment())
                        .addToBackStack(null)
                        .commit()
        );
    }
}
