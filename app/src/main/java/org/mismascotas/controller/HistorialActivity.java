package org.mismascotas.controller;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.mismascotas.R;
import org.mismascotas.model.AppDatabase;
import org.mismascotas.model.EventoHistorial;
import org.mismascotas.model.HistorialMedico;
import org.mismascotas.model.Mascota;
import org.mismascotas.view.HistorialAdapter;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class HistorialActivity extends AppCompatActivity {
    TextView tvNombreHistorial, tvSinHistorial;
    HistorialAdapter adapter;
    AppDatabase db;
    ExecutorService io;
    String mascotaId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_historial);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        tvNombreHistorial = findViewById(R.id.tvNombreHistorial);
        tvSinHistorial = findViewById(R.id.tvSinHistorial);

        db = AppDatabase.getInstance(this);
        io = Executors.newSingleThreadExecutor();
        mascotaId = getIntent().getStringExtra("mascotaId");

        RecyclerView rv = findViewById(R.id.rvHistorial);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new HistorialAdapter(new ArrayList<>());
        rv.setAdapter(adapter);

        io.execute(() -> {
            int id = Integer.parseInt(mascotaId);
            Mascota m = db.mascotaDao().buscarPorId(id);
            List<EventoHistorial> eventos = HistorialMedico.armar(
                    db.vacunaDao().listarPorMascota(id),
                    db.visitaDao().listarPorMascota(id),
                    db.medicamentoDao().listarPorMascota(id));
            runOnUiThread(() -> {
                tvNombreHistorial.setText(m.getNombre());
                adapter.setDatos(eventos);
                if (eventos.isEmpty()) {
                    tvSinHistorial.setVisibility(View.VISIBLE);
                } else {
                    tvSinHistorial.setVisibility(View.GONE);
                }
            });
        });
    }
}
