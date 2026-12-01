package org.mismascotas.controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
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
import org.mismascotas.model.Mascota;
import org.mismascotas.model.Medicamento;
import org.mismascotas.model.Vacuna;
import org.mismascotas.model.VisitaVeterinaria;
import org.mismascotas.view.MedicamentoAdapter;
import org.mismascotas.view.VacunaAdapter;
import org.mismascotas.view.VisitaAdapter;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class DetalleMascotaActivity extends AppCompatActivity {
    TextView tvDetalleNombre, tvDetalleEspecie, tvDetalleRaza, tvDetalleSexo, tvDetallePeso, tvSinVacunas, tvSinVisitas, tvSinMedicamentos;
    Button btnEditarMascota, btnEliminarMascota, btnVerHistorial, btnVerConsejos, btnRegistrarVacuna, btnRegistrarVisita, btnRegistrarMedicamento;
    VacunaAdapter adapter;
    VisitaAdapter visitaAdapter;
    MedicamentoAdapter medicamentoAdapter;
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
        tvSinVacunas = findViewById(R.id.tvSinVacunas);
        btnEditarMascota = findViewById(R.id.btnEditarMascota);
        btnEliminarMascota = findViewById(R.id.btnEliminarMascota);
        btnRegistrarVacuna = findViewById(R.id.btnRegistrarVacuna);
        tvSinVisitas = findViewById(R.id.tvSinVisitas);
        btnRegistrarVisita = findViewById(R.id.btnRegistrarVisita);
        tvSinMedicamentos = findViewById(R.id.tvSinMedicamentos);
        btnRegistrarMedicamento = findViewById(R.id.btnRegistrarMedicamento);
        btnVerHistorial = findViewById(R.id.btnVerHistorial);
        btnVerConsejos = findViewById(R.id.btnVerConsejos);

        id = getIntent().getStringExtra("id");

        RecyclerView rv = findViewById(R.id.rvVacunas);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new VacunaAdapter(new ArrayList<>());
        rv.setAdapter(adapter);

        RecyclerView rvVisitas = findViewById(R.id.rvVisitas);
        rvVisitas.setLayoutManager(new LinearLayoutManager(this));
        visitaAdapter = new VisitaAdapter(new ArrayList<>());
        rvVisitas.setAdapter(visitaAdapter);

        RecyclerView rvMedicamentos = findViewById(R.id.rvMedicamentos);
        rvMedicamentos.setLayoutManager(new LinearLayoutManager(this));
        medicamentoAdapter = new MedicamentoAdapter(new ArrayList<>());
        rvMedicamentos.setAdapter(medicamentoAdapter);

        btnEditarMascota.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(DetalleMascotaActivity.this, RegistroMascotaActivity.class);
                i.putExtra("id", id);
                startActivity(i);
            }
        });

        btnEliminarMascota.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                io.execute(() -> {
                    Mascota m = db.mascotaDao().buscarPorId(Integer.parseInt(id));
                    db.vacunaDao().eliminarPorMascota(Integer.parseInt(id));
                    db.visitaDao().eliminarPorMascota(Integer.parseInt(id));
                    db.medicamentoDao().eliminarPorMascota(Integer.parseInt(id));
                    db.mascotaDao().eliminar(m);
                    runOnUiThread(() -> {
                        Toast.makeText(DetalleMascotaActivity.this, R.string.mascota_eliminada, Toast.LENGTH_SHORT).show();
                        finish();
                    });
                });
            }
        });

        btnRegistrarVacuna.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(DetalleMascotaActivity.this, RegistroVacunaActivity.class);
                i.putExtra("mascotaId", id);
                startActivity(i);
            }
        });

        btnRegistrarVisita.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(DetalleMascotaActivity.this, RegistroVisitaActivity.class);
                i.putExtra("mascotaId", id);
                startActivity(i);
            }
        });

        btnRegistrarMedicamento.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(DetalleMascotaActivity.this, RegistroMedicamentoActivity.class);
                i.putExtra("mascotaId", id);
                startActivity(i);
            }
        });

        btnVerHistorial.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(DetalleMascotaActivity.this, HistorialActivity.class);
                i.putExtra("mascotaId", id);
                startActivity(i);
            }
        });

        btnVerConsejos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(DetalleMascotaActivity.this, ConsejosActivity.class);
                i.putExtra("especie", tvDetalleEspecie.getText().toString());
                startActivity(i);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        io.execute(() -> {
            Mascota m = db.mascotaDao().buscarPorId(Integer.parseInt(id));
            List<Vacuna> vacunas = db.vacunaDao().listarPorMascota(Integer.parseInt(id));
            List<VisitaVeterinaria> visitas = db.visitaDao().listarPorMascota(Integer.parseInt(id));
            List<Medicamento> medicamentos = db.medicamentoDao().listarPorMascota(Integer.parseInt(id));
            runOnUiThread(() -> {
                tvDetalleNombre.setText(m.getNombre());
                tvDetalleEspecie.setText(m.getEspecie());
                tvDetalleRaza.setText(m.getRaza());
                tvDetalleSexo.setText(m.getSexo());
                tvDetallePeso.setText(String.valueOf(m.getPeso()));
                adapter.setDatos(vacunas);
                if (vacunas.isEmpty()) {
                    tvSinVacunas.setVisibility(View.VISIBLE);
                } else {
                    tvSinVacunas.setVisibility(View.GONE);
                }
                visitaAdapter.setDatos(visitas);
                if (visitas.isEmpty()) {
                    tvSinVisitas.setVisibility(View.VISIBLE);
                } else {
                    tvSinVisitas.setVisibility(View.GONE);
                }
                medicamentoAdapter.setDatos(medicamentos);
                if (medicamentos.isEmpty()) {
                    tvSinMedicamentos.setVisibility(View.VISIBLE);
                } else {
                    tvSinMedicamentos.setVisibility(View.GONE);
                }
            });
        });
    }
}
