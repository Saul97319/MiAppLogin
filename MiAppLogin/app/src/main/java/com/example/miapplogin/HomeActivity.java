package com.ejemplo.miapplogin;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    private TextView tvBienvenida;
    private Button btnCerrarSesion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        initViews();
        cargarDatosUsuario();
        setupListeners();
    }

    private void initViews() {
        tvBienvenida = findViewById(R.id.tvBienvenida);
        btnCerrarSesion = findViewById(R.id.btnCerrarSesion);
    }

    private void cargarDatosUsuario() {
        // Recuperamos el correo que enviamos desde el Splash o el Login
        String usuario = getIntent().getStringExtra("USUARIO");

        if (usuario != null && !usuario.isEmpty()) {
            tvBienvenida.setText("¡Bienvenido,\n" + usuario + "!");
        }
    }

    private void setupListeners() {
        btnCerrarSesion.setOnClickListener(v -> confirmarCierreSesion());
    }

    private void confirmarCierreSesion() {
        new AlertDialog.Builder(this)
                .setTitle("Cerrar Sesión")
                .setMessage("¿Seguro que deseas cerrar sesión?")
                .setPositiveButton("Sí", (dialog, which) -> irALogin())
                .setNegativeButton("Cancelar", null)
                .show();
    }

    private void irALogin() {
        // RETO 3: Limpiar las SharedPreferences al cerrar sesión
        SharedPreferences prefs = getSharedPreferences("MisPreferencias", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putBoolean("isLogged", false); // Volvemos la bandera a falso
        editor.apply();

        Intent intent = new Intent(HomeActivity.this, LoginActivity.class);
        // Limpiar el back stack para que el usuario no pueda regresar al Home con el botón atrás [cite: 395, 396]
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK); // [cite: 398, 399]
        startActivity(intent);
    }

    // Si el usuario presiona el botón físico de Atrás en su celular, le preguntamos si quiere salir
    @Override
    public void onBackPressed() {
        confirmarCierreSesion();
    }
}
