package com.example.examen;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class FragmentoSaludito extends Fragment {
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragmento_saludito, container, false);

        Button btnSaludo = view.findViewById(R.id.btnSaludito);
        btnSaludo.setOnClickListener(v ->
                Toast.makeText(getContext(), "Hola", Toast.LENGTH_SHORT).show()
        );

        return view;
    }
}
