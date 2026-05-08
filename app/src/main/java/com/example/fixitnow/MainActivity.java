package com.example.fixitnow;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText editNombre;
    private Button btnComenzar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editNombre = findViewById(R.id.editNombre);
        btnComenzar = findViewById(R.id.btnComenzar);

        btnComenzar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Obtenemos el texto y quitamos espacios al inicio/final
                String nombreIngresado = editNombre.getText().toString().trim();

                // Expresión regular: solo letras, espacios y tildes
                String filtroLetras = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$";

                // 1. Validación: ¿Está vacío?
                if (nombreIngresado.isEmpty()) {
                    Toast.makeText(MainActivity.this, getString(R.string.error_nombre_vacio), Toast.LENGTH_SHORT).show();
                }
                // 2. Validación: ¿Tiene números o símbolos?
                else if (!nombreIngresado.matches(filtroLetras)) {
                    Toast.makeText(MainActivity.this, "El nombre solo puede contener letras", Toast.LENGTH_SHORT).show();
                }
                // 3. Validación: ¿Es demasiado largo?
                else if (nombreIngresado.length() > 60) {
                    Toast.makeText(MainActivity.this, "El nombre es muy largo (máximo 60 carac.)", Toast.LENGTH_SHORT).show();
                }
                // Todo correcto: navegamos
                else {
                    Intent intent = new Intent(MainActivity.this, MenuActivity.class);
                    intent.putExtra("USER_NAME", nombreIngresado);
                    startActivity(intent);
                }
            }
        });
    }
}