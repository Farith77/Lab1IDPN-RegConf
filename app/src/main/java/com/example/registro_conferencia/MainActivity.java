package com.example.registro_conferencia;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class MainActivity extends AppCompatActivity {

    private EditText editTextName, editTextLastname, editTextEmail, editTextPhone, editTextGS;
    private Button buttonRegistrar, buttonMostrar;

    private static final String FILE_NAME = "usuarios.txt"; // nombre del archivo

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        // Vincular componentes con sus IDs
        editTextName = findViewById(R.id.editText_name);
        editTextLastname = findViewById(R.id.editText_lastname);
        editTextEmail = findViewById(R.id.editTextEmail);
        editTextPhone = findViewById(R.id.editTextPhone);
        editTextGS = findViewById(R.id.editTextGS);

        buttonRegistrar = findViewById(R.id.button_registrar);
        buttonMostrar = findViewById(R.id.button_mostrar);

    }

    // Método para registrar datos en archivo
    public void registrarDatos(View view) {
        String nombre = editTextName.getText().toString();
        String apellido = editTextLastname.getText().toString();
        String email = editTextEmail.getText().toString();
        String telefono = editTextPhone.getText().toString();
        String gs = editTextGS.getText().toString();

        String registro = nombre + " " + apellido + " | " + email + " | " + telefono + " | " + gs + "\n";

        FileOutputStream fos = null;
        try {
            fos = openFileOutput(FILE_NAME, MODE_APPEND); // append para no sobrescribir
            fos.write(registro.getBytes());
            fos.close();
            Log.d("MainActivity", "Datos guardados correctamente.");
        } catch (IOException e) {
            e.printStackTrace();
            Log.e("MainActivity", "Error al guardar datos: " + e.getMessage());
        }
    }

    // Método para leer datos del archivo
    public void mostrarDatos(View view) {
        FileInputStream fis = null;
        try {
            fis = openFileInput(FILE_NAME);
            int c;
            StringBuilder contenido = new StringBuilder();

            while ((c = fis.read()) != -1) {
                contenido.append((char) c);
            }

            fis.close();
            Log.d("MainActivity", "Contenido del archivo:\n" + contenido.toString());
        } catch (IOException e) {
            e.printStackTrace();
            Log.e("MainActivity", "Error al leer archivo: " + e.getMessage());
        }
    }
}