package org.mismascotas.controller;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.mismascotas.R;

public class DetalleMascotaActivity extends AppCompatActivity {
    TextView tvDetalleNombre, tvDetalleEspecie, tvDetalleRaza, tvDetalleSexo, tvDetallePeso;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detalle_mascota);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        tvDetalleNombre = findViewById(R.id.tvDetalleNombre);
        tvDetalleEspecie = findViewById(R.id.tvDetalleEspecie);
        tvDetalleRaza = findViewById(R.id.tvDetalleRaza);
        tvDetalleSexo = findViewById(R.id.tvDetalleSexo);
        tvDetallePeso = findViewById(R.id.tvDetallePeso);

        String nombre = getIntent().getStringExtra("nombre");
        String especie = getIntent().getStringExtra("especie");
        String raza = getIntent().getStringExtra("raza");
        String sexo = getIntent().getStringExtra("sexo");
        String peso = getIntent().getStringExtra("peso");

        tvDetalleNombre.setText(nombre);
        tvDetalleEspecie.setText(especie);
        tvDetalleRaza.setText(raza);
        tvDetalleSexo.setText(sexo);
        tvDetallePeso.setText(peso);
    }
}
