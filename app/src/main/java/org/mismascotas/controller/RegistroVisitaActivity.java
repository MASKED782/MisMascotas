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
import org.mismascotas.model.ReglasSalud;
import org.mismascotas.model.VisitaVeterinaria;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RegistroVisitaActivity extends AppCompatActivity {
    EditText etFechaVisita, etVeterinario, etMotivo, etDiagnostico, etCosto;
    Button btnGuardarVisita;
    AppDatabase db;
    ExecutorService io;
    String mascotaId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_registro_visita);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        etFechaVisita = findViewById(R.id.etFechaVisita);
        etVeterinario = findViewById(R.id.etVeterinario);
        etMotivo = findViewById(R.id.etMotivo);
        etDiagnostico = findViewById(R.id.etDiagnostico);
        etCosto = findViewById(R.id.etCosto);
        btnGuardarVisita = findViewById(R.id.btnGuardarVisita);

        db = AppDatabase.getInstance(this);
        io = Executors.newSingleThreadExecutor();
        mascotaId = getIntent().getStringExtra("mascotaId");

        btnGuardarVisita.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String fecha = etFechaVisita.getText().toString();
                String veterinario = etVeterinario.getText().toString();
                String motivo = etMotivo.getText().toString();
                String diagnostico = etDiagnostico.getText().toString();
                String costo = etCosto.getText().toString();

                if (fecha.isEmpty() || veterinario.isEmpty() || motivo.isEmpty() || diagnostico.isEmpty() || costo.isEmpty()) {
                    Toast.makeText(RegistroVisitaActivity.this, R.string.error_campos_vacios, Toast.LENGTH_SHORT).show();
                } else if (!ReglasSalud.fechaValida(fecha)) {
                    Toast.makeText(RegistroVisitaActivity.this, R.string.error_fecha, Toast.LENGTH_SHORT).show();
                } else if (!ReglasSalud.costoValido(costo)) {
                    Toast.makeText(RegistroVisitaActivity.this, R.string.error_costo, Toast.LENGTH_SHORT).show();
                } else {
                    VisitaVeterinaria v = new VisitaVeterinaria(Integer.parseInt(mascotaId), fecha, veterinario, motivo, diagnostico, Double.parseDouble(costo));

                    io.execute(() -> {
                        db.visitaDao().insertar(v);
                        runOnUiThread(() -> {
                            Toast.makeText(RegistroVisitaActivity.this, R.string.visita_registrada, Toast.LENGTH_SHORT).show();
                            finish();
                        });
                    });
                }
            }
        });
    }
}
