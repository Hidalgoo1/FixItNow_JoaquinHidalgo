package com.example.fixitnow;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ContactActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        TextView txtMensaje = findViewById(R.id.txtMensajeFinal);
        Button btnVolver = findViewById(R.id.btnVolverInicio);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String nombre = extras.getString("USER_NAME");
            String servicio = extras.getString("SERVICE");

            txtMensaje.setText("¡Muchas gracias, " + nombre + "!\n\nHemos registrado tu pedido de " + servicio + ". Nos comunicaremos con vos a la brevedad.");
        }

        btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // boton para volver al main
                Intent intent = new Intent(ContactActivity.this, MainActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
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