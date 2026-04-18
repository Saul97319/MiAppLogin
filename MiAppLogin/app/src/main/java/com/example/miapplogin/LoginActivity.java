package com.ejemplo.miapplogin;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;

public class LoginActivity extends AppCompatActivity {

    private TextInputEditText etUsuario, etPassword;
    private Button btnLogin;

    // Credenciales de prueba (Cambiadas a formato correo para el reto)
    private static final String USUARIO_VALIDO = "admin@correo.com";
    private static final String PASSWORD_VALIDA = "1234";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        initViews();
        setupListeners();
    }

    private void initViews() {
        etUsuario = findViewById(R.id.etUsuario);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
    }

    private void setupListeners() {
        btnLogin.setOnClickListener(v -> validarLogin());
    }

    private void validarLogin() {
        String correo = etUsuario.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        // 1. Validar campos vacíos
        if (TextUtils.isEmpty(correo)) {
            etUsuario.setError("El correo es requerido");
            etUsuario.requestFocus();
            return;
        }

        // RETO 1: Validar formato de correo usando Patterns.EMAIL_ADDRESS
        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            etUsuario.setError("Ingresa un correo electrónico válido");
            etUsuario.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(password)) {
            etPassword.setError("La contraseña es requerida");
            etPassword.requestFocus();
            return;
        }

        // 2. Validar credenciales
        if (correo.equals(USUARIO_VALIDO) && password.equals(PASSWORD_VALIDA)) {
            iniciarSesion(correo);
        } else {
            Toast.makeText(this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show();
        }
    }

    private void iniciarSesion(String correo) {
        // RETO 2: Guardar sesión activa con SharedPreferences
        SharedPreferences prefs = getSharedPreferences("MisPreferencias", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();

        // Guardamos la bandera que el SplashActivity buscará
        editor.putBoolean("isLogged", true);
        editor.putString("usuario", correo);
        editor.apply();

        // Navegar al Home
        Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
        startActivity(intent);
        finish(); // Cerramos Login para que el usuario no regrese al presionar "Atrás"
    }
}
