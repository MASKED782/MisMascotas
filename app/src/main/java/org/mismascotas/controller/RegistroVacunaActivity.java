package org.mismascotas.controller;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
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
import org.mismascotas.model.Vacuna;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RegistroVacunaActivity extends AppCompatActivity {
    EditText etVacuna, etFecha, etLote;
    Spinner spDosis;
    Button btnGuardarVacuna;
    AppDatabase db;
    ExecutorService io;
    String mascotaId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_registro_vacuna);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        etVacuna = findViewById(R.id.etVacuna);
        etFecha = findViewById(R.id.etFecha);
        etLote = findViewById(R.id.etLote);
        spDosis = findViewById(R.id.spDosis);
        btnGuardarVacuna = findViewById(R.id.btnGuardarVacuna);

        db = AppDatabase.getInstance(this);
        io = Executors.newSingleThreadExecutor();
        mascotaId = getIntent().getStringExtra("mascotaId");

        btnGuardarVacuna.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String vacuna = etVacuna.getText().toString();
                String fecha = etFecha.getText().toString();
                String lote = etLote.getText().toString();

                if (vacuna.isEmpty() || fecha.isEmpty() || lote.isEmpty()) {
                    Toast.makeText(RegistroVacunaActivity.this, R.string.error_campos_vacios, Toast.LENGTH_SHORT).show();
                } else if (!ReglasSalud.fechaValida(fecha)) {
                    Toast.makeText(RegistroVacunaActivity.this, R.string.error_fecha, Toast.LENGTH_SHORT).show();
                } else if (spDosis.getSelectedItemPosition() == 0) {
                    Toast.makeText(RegistroVacunaActivity.this, R.string.error_dosis, Toast.LENGTH_SHORT).show();
                } else {
                    String dosis = spDosis.getSelectedItem().toString();
                    Vacuna v = new Vacuna(Integer.parseInt(mascotaId), vacuna, dosis, fecha, lote);

                    io.execute(() -> {
                        db.vacunaDao().insertar(v);
                        runOnUiThread(() -> {
                            Toast.makeText(RegistroVacunaActivity.this, R.string.vacuna_registrada, Toast.LENGTH_SHORT).show();
                            finish();
                        });
                    });
                }
            }
        });
    }
}
