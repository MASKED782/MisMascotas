package org.mismascotas.controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.mismascotas.R;
import org.mismascotas.model.AppDatabase;
import org.mismascotas.model.Mascota;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class DetalleMascotaActivity extends AppCompatActivity {
    TextView tvDetalleNombre, tvDetalleEspecie, tvDetalleRaza, tvDetalleSexo, tvDetallePeso;
    Button btnEditarMascota;
    AppDatabase db;
    ExecutorService io;
    String id;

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

        db = AppDatabase.getInstance(this);
        io = Executors.newSingleThreadExecutor();

        tvDetalleNombre = findViewById(R.id.tvDetalleNombre);
        tvDetalleEspecie = findViewById(R.id.tvDetalleEspecie);
        tvDetalleRaza = findViewById(R.id.tvDetalleRaza);
        tvDetalleSexo = findViewById(R.id.tvDetalleSexo);
        tvDetallePeso = findViewById(R.id.tvDetallePeso);
        btnEditarMascota = findViewById(R.id.btnEditarMascota);

        id = getIntent().getStringExtra("id");

        btnEditarMascota.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(DetalleMascotaActivity.this, RegistroMascotaActivity.class);
                i.putExtra("id", id);
                startActivity(i);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        io.execute(() -> {
            Mascota m = db.mascotaDao().buscarPorId(Integer.parseInt(id));
            runOnUiThread(() -> {
                tvDetalleNombre.setText(m.getNombre());
                tvDetalleEspecie.setText(m.getEspecie());
                tvDetalleRaza.setText(m.getRaza());
                tvDetalleSexo.setText(m.getSexo());
                tvDetallePeso.setText(String.valueOf(m.getPeso()));
            });
        });
    }
}
