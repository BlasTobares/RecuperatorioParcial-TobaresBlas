package com.example.recuperatorioparcial_tobaresblas;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.recuperatorioparcial_tobaresblas.databinding.ActivityMainBinding;
import com.example.recuperatorioparcial_tobaresblas.viewmodel.CambioViewModel;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private CambioViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        viewModel = new ViewModelProvider(this).get(CambioViewModel.class);

        viewModel.getDolarInputActivado().observe(this, enabled -> {

            binding.etDolares.setEnabled(enabled);
            binding.etEuros.setEnabled(!enabled);
        });

        /* -- Aqui se limpiarian los campos de los EditText

        viewModel.getLimpiarDolar().observe(this, limpiar -> {
            binding.etDolares.setText("");
        });

        viewModel.getLimpiarEuro().observe(this, limpiar -> {
            binding.etEuros.setText("");
        });
        */

        viewModel.getResultado().observe(this, resultado -> {
            binding.tvResultado.setText("Resultado: " + resultado);
        });

        viewModel.getMensaje().observe(this, mensaje -> {
            Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show();
        });

        binding.rgConversion.setOnCheckedChangeListener((group, checkedId) ->
                viewModel.setDireccion(checkedId)
        );

        binding.btnConvertir.setOnClickListener(v ->
                viewModel.convertir(
                        binding.rgConversion.getCheckedRadioButtonId(),
                        binding.etDolares.getText().toString(),
                        binding.etEuros.getText().toString()
                )
        );

        viewModel.setDireccion(binding.rgConversion.getCheckedRadioButtonId());
    }
}
