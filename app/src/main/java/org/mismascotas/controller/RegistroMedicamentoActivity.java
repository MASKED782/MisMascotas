package org.mismascotas.controller;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.mismascotas.R;
import org.mismascotas.model.AppDatabase;
import org.mismascotas.model.Medicamento;
import org.mismascotas.model.ReglasSalud;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RegistroMedicamentoActivity extends AppCompatActivity {
    EditText etMedicamento, etDosisMedicamento, etFrecuencia, etFechaInicio, etDias;
    Button btnGuardarMedicamento;
    AppDatabase db;
    ExecutorService io;
    String mascotaId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_registro_medicamento);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        etMedicamento = findViewById(R.id.etMedicamento);
        etDosisMedicamento = findViewById(R.id.etDosisMedicamento);
        etFrecuencia = findViewById(R.id.etFrecuencia);
        etFechaInicio = findViewById(R.id.etFechaInicio);
        etDias = findViewById(R.id.etDias);
        btnGuardarMedicamento = findViewById(R.id.btnGuardarMedicamento);

        db = AppDatabase.getInstance(this);
        io = Executors.newSingleThreadExecutor();
        mascotaId = getIntent().getStringExtra("mascotaId");

        btnGuardarMedicamento.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String nombre = etMedicamento.getText().toString();
                String dosis = etDosisMedicamento.getText().toString();
                String frecuencia = etFrecuencia.getText().toString();
                String fechaInicio = etFechaInicio.getText().toString();
                String dias = etDias.getText().toString();

                if (nombre.isEmpty() || dosis.isEmpty() || frecuencia.isEmpty() || fechaInicio.isEmpty() || dias.isEmpty()) {
                    Toast.makeText(RegistroMedicamentoActivity.this, R.string.error_campos_vacios, Toast.LENGTH_SHORT).show();
                } else if (!ReglasSalud.frecuenciaValida(frecuencia)) {
                    Toast.makeText(RegistroMedicamentoActivity.this, R.string.error_frecuencia, Toast.LENGTH_SHORT).show();
                } else if (!ReglasSalud.fechaValida(fechaInicio)) {
                    Toast.makeText(RegistroMedicamentoActivity.this, R.string.error_fecha, Toast.LENGTH_SHORT).show();
                } else if (!ReglasSalud.duracionValida(dias)) {
                    Toast.makeText(RegistroMedicamentoActivity.this, R.string.error_dias, Toast.LENGTH_SHORT).show();
                } else {
                    Medicamento m = new Medicamento(Integer.parseInt(mascotaId), nombre, dosis,
                            Integer.parseInt(frecuencia), fechaInicio, Integer.parseInt(dias));

                    io.execute(() -> {
                        db.medicamentoDao().insertar(m);
                        runOnUiThread(() -> {
                            Toast.makeText(RegistroMedicamentoActivity.this, R.string.medicamento_registrado, Toast.LENGTH_SHORT).show();
                            finish();
                        });
                    });
                }
            }
        });
    }
}
