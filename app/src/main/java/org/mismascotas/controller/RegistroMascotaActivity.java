package org.mismascotas.controller;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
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
import org.mismascotas.model.Mascota;
import org.mismascotas.model.ReglasMascota;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RegistroMascotaActivity extends AppCompatActivity {
    EditText etNombre, etRaza, etPeso;
    Spinner spEspecie;
    RadioGroup rgSexo;
    Button btnGuardarMascota;
    AppDatabase db;
    ExecutorService io;
    String id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_registro_mascota);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        db = AppDatabase.getInstance(this);
        io = Executors.newSingleThreadExecutor();

        etNombre = findViewById(R.id.etNombre);
        etRaza = findViewById(R.id.etRaza);
        etPeso = findViewById(R.id.etPeso);
        spEspecie = findViewById(R.id.spEspecie);
        rgSexo = findViewById(R.id.rgSexo);
        btnGuardarMascota = findViewById(R.id.btnGuardarMascota);

        id = getIntent().getStringExtra("id");
        if (id != null) {
            getSupportActionBar().setTitle(R.string.titulo_editar_mascota);
            io.execute(() -> {
                Mascota m = db.mascotaDao().buscarPorId(Integer.parseInt(id));
                runOnUiThread(() -> {
                    etNombre.setText(m.getNombre());
                    etRaza.setText(m.getRaza());
                    etPeso.setText(String.valueOf(m.getPeso()));
                    for (int i = 0; i < spEspecie.getCount(); i++) {
                        if (spEspecie.getItemAtPosition(i).toString().equals(m.getEspecie())) {
                            spEspecie.setSelection(i);
                        }
                    }
                    if (m.getSexo().equals(getString(R.string.macho))) {
                        rgSexo.check(R.id.rbMacho);
                    } else {
                        rgSexo.check(R.id.rbHembra);
                    }
                });
            });
        }

        btnGuardarMascota.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String nombre = etNombre.getText().toString();
                String raza = etRaza.getText().toString();
                String peso = etPeso.getText().toString();

                if (nombre.isEmpty() || raza.isEmpty() || peso.isEmpty()) {
                    Toast.makeText(RegistroMascotaActivity.this, R.string.error_campos_vacios, Toast.LENGTH_SHORT).show();
                } else if (!ReglasMascota.nombreValido(nombre)) {
                    Toast.makeText(RegistroMascotaActivity.this, R.string.error_nombre_corto, Toast.LENGTH_SHORT).show();
                } else if (!ReglasMascota.pesoValido(peso)) {
                    Toast.makeText(RegistroMascotaActivity.this, R.string.error_peso, Toast.LENGTH_SHORT).show();
                } else if (spEspecie.getSelectedItemPosition() == 0) {
                    Toast.makeText(RegistroMascotaActivity.this, R.string.error_especie, Toast.LENGTH_SHORT).show();
                } else if (rgSexo.getCheckedRadioButtonId() == -1) {
                    Toast.makeText(RegistroMascotaActivity.this, R.string.error_sexo, Toast.LENGTH_SHORT).show();
                } else {
                    String especie = spEspecie.getSelectedItem().toString();
                    String sexo;
                    if (rgSexo.getCheckedRadioButtonId() == R.id.rbMacho) {
                        sexo = getString(R.string.macho);
                    } else {
                        sexo = getString(R.string.hembra);
                    }

                    Mascota m = new Mascota(nombre, especie, raza, sexo, Double.parseDouble(peso));

                    if (id == null) {
                        io.execute(() -> {
                            db.mascotaDao().insertar(m);
                            runOnUiThread(() -> {
                                Toast.makeText(RegistroMascotaActivity.this, R.string.mascota_registrada, Toast.LENGTH_SHORT).show();
                                finish();
                            });
                        });
                    } else {
                        m.id = Integer.parseInt(id);
                        io.execute(() -> {
                            db.mascotaDao().actualizar(m);
                            runOnUiThread(() -> {
                                Toast.makeText(RegistroMascotaActivity.this, R.string.mascota_actualizada, Toast.LENGTH_SHORT).show();
                                finish();
                            });
                        });
                    }
                }
            }
        });
    }
}
