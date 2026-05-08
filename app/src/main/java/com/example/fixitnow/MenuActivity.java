package com.example.fixitnow;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {

    private String nombreUsuario;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        // Volver a la pantalla anterior
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        TextView txtSaludo = findViewById(R.id.txtSaludo);
        Button btnLimpieza = findViewById(R.id.btnLimpieza);
        Button btnOptimizar = findViewById(R.id.btnOptimizar);
        Button btnReparacion = findViewById(R.id.btnReparacion);

        // Nombre del usuario ingresado en el main
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            nombreUsuario = extras.getString("USER_NAME");
            txtSaludo.setText("Hola, " + nombreUsuario + "!");
        }

        // Listeners para los botones de servicios
        btnLimpieza.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                irADetalle(getString(R.string.servicio_limpieza_nombre));
            }
        });

        btnOptimizar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                irADetalle(getString(R.string.btn_servicio_optimizacion));
            }
        });

        btnReparacion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                irADetalle(getString(R.string.btn_servicio_reparacion));
            }
        });
    }

    // Método para centralizar la navegación y evitar repetir código
    private void irADetalle(String servicio) {
        Intent intent = new Intent(MenuActivity.this, DetailActivity.class);
        intent.putExtra("USER_NAME", nombreUsuario);
        intent.putExtra("SERVICE", servicio);
        startActivity(intent);
    }

    // Lógica para que la flecha de volver funcione
    @Override
    public boolean onSupportNavigateUp() {
        getOnBackPressedDispatcher().onBackPressed();
        return true;
    }
}