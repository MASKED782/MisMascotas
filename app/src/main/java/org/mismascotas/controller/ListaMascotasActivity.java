package org.mismascotas.controller;

import android.content.Intent;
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
import org.mismascotas.model.Mascota;
import org.mismascotas.view.MascotaAdapter;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ListaMascotasActivity extends AppCompatActivity {
    MascotaAdapter adapter;
    TextView tvListaVacia;
    AppDatabase db;
    ExecutorService io;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lista_mascotas);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        db = AppDatabase.getInstance(this);
        io = Executors.newSingleThreadExecutor();

        tvListaVacia = findViewById(R.id.tvListaVacia);

        RecyclerView rv = findViewById(R.id.rvMascotas);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new MascotaAdapter(new ArrayList<>(), m -> {
            Intent i = new Intent(this, DetalleMascotaActivity.class);
            i.putExtra("id", String.valueOf(m.id));
            startActivity(i);
        });
        rv.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        io.execute(() -> {
            List<Mascota> lista = db.mascotaDao().listar();
            runOnUiThread(() -> {
                adapter.setDatos(lista);
                if (lista.isEmpty()) {
                    tvListaVacia.setVisibility(View.VISIBLE);
                } else {
                    tvListaVacia.setVisibility(View.GONE);
                }
            });
        });
    }
}
