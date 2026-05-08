package com.example.fixitnow;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    private String nombreUsuario;
    private String servicioSeleccionado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        TextView txtTitulo = findViewById(R.id.txtServicioTitulo);
        TextView txtDescripcion = findViewById(R.id.txtServicioDescripcion);
        Button btnSolicitar = findViewById(R.id.btnSolicitar);

        // Recuperamos los datos de la pantalla anterior
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            nombreUsuario = extras.getString("USER_NAME");
            servicioSeleccionado = extras.getString("SERVICE");

            txtTitulo.setText(servicioSeleccionado);

            // Lógica para cambiar la descripción según el servicio
            if (servicioSeleccionado.equals("Limpieza Completa")) {
                txtDescripcion.setText(getString(R.string.desc_limpieza));
            } else if (servicioSeleccionado.equals("Optimización de Software")) {
                txtDescripcion.setText(getString(R.string.desc_optimizacion));
            } else {
                txtDescripcion.setText(getString(R.string.desc_reparacion));
            }
        }

        btnSolicitar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DetailActivity.this, ContactActivity.class);
                intent.putExtra("USER_NAME", nombreUsuario);
                intent.putExtra("SERVICE", servicioSeleccionado);
                startActivity(intent);
            }
        });
    }
    @Override
    public boolean onSupportNavigateUp() {
        getOnBackPressedDispatcher().onBackPressed();
        return true;
    }
}