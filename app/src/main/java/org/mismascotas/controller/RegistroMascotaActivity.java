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

public class RegistroMascotaActivity extends AppCompatActivity {
    EditText etNombre, etRaza, etPeso;
    Spinner spEspecie;
    RadioGroup rgSexo;
    Button btnGuardarMascota;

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

        etNombre = findViewById(R.id.etNombre);
        etRaza = findViewById(R.id.etRaza);
        etPeso = findViewById(R.id.etPeso);
        spEspecie = findViewById(R.id.spEspecie);
        rgSexo = findViewById(R.id.rgSexo);
        btnGuardarMascota = findViewById(R.id.btnGuardarMascota);

        btnGuardarMascota.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String nombre = etNombre.getText().toString();
                String raza = etRaza.getText().toString();
                String peso = etPeso.getText().toString();

                if (nombre.isEmpty() || raza.isEmpty() || peso.isEmpty()) {
                    Toast.makeText(RegistroMascotaActivity.this, R.string.error_campos_vacios, Toast.LENGTH_SHORT).show();
                } else if (spEspecie.getSelectedItemPosition() == 0) {
                    Toast.makeText(RegistroMascotaActivity.this, R.string.error_especie, Toast.LENGTH_SHORT).show();
                } else if (rgSexo.getCheckedRadioButtonId() == -1) {
                    Toast.makeText(RegistroMascotaActivity.this, R.string.error_sexo, Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(RegistroMascotaActivity.this, R.string.mascota_registrada, Toast.LENGTH_SHORT).show();
                    finish();
                }
            }
        });
    }
}
