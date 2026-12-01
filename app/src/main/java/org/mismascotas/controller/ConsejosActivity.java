package org.mismascotas.controller;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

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
import org.mismascotas.model.Consejo;
import org.mismascotas.model.ConsejosIniciales;
import org.mismascotas.view.ConsejoAdapter;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ConsejosActivity extends AppCompatActivity {
    Spinner spEspecieConsejo;
    Button btnVerConsejos;
    ConsejoAdapter adapter;
    AppDatabase db;
    ExecutorService io;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_consejos);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        spEspecieConsejo = findViewById(R.id.spEspecieConsejo);
        btnVerConsejos = findViewById(R.id.btnVerConsejos);

        db = AppDatabase.getInstance(this);
        io = Executors.newSingleThreadExecutor();

        RecyclerView rv = findViewById(R.id.rvConsejos);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ConsejoAdapter(new ArrayList<>());
        rv.setAdapter(adapter);

        io.execute(() -> {
            if (db.consejoDao().contar() == 0) {
                db.consejoDao().insertarTodos(ConsejosIniciales.lista());
            }
        });

        String especie = getIntent().getStringExtra("especie");
        if (especie != null) {
            for (int i = 0; i < spEspecieConsejo.getCount(); i++) {
                if (spEspecieConsejo.getItemAtPosition(i).toString().equals(especie)) {
                    spEspecieConsejo.setSelection(i);
                    cargarConsejos(especie);
                }
            }
        }

        btnVerConsejos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (spEspecieConsejo.getSelectedItemPosition() == 0) {
                    Toast.makeText(ConsejosActivity.this, R.string.error_especie, Toast.LENGTH_SHORT).show();
                } else {
                    cargarConsejos(spEspecieConsejo.getSelectedItem().toString());
                }
            }
        });
    }

    private void cargarConsejos(String especie) {
        io.execute(() -> {
            List<Consejo> consejos = db.consejoDao().listarPorEspecie(especie);
            runOnUiThread(() -> adapter.setDatos(consejos));
        });
    }
}
