package com.example.examen_eventos;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;

public class LoginActivity extends AppCompatActivity {

    private EditText emailInput, passInput;
    private Button btnLogin, btnRegister;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Inicializo Firebase
        mAuth = FirebaseAuth.getInstance();

        // Si ya hay usuario, pa' dentro directamente
        if (mAuth.getCurrentUser() != null) {
            irAlMain();
        }

        emailInput = findViewById(R.id.etEmail);
        passInput = findViewById(R.id.etPass);
        btnLogin = findViewById(R.id.btnLogin);
        btnRegister = findViewById(R.id.btnRegister);

        btnLogin.setOnClickListener(v -> loginUser());
        btnRegister.setOnClickListener(v -> registerUser());
    }

    private void registerUser() {
        String email = emailInput.getText().toString();
        String pass = passInput.getText().toString();

        // Comprobamos la política de contraseñas chunga que piden
        if (!esPasswordSegura(pass)) {
            Toast.makeText(this, "La contraseña debe tener 8 chars, mayús, minús y números", Toast.LENGTH_LONG).show();
            return;
        }

        mAuth.createUserWithEmailAndPassword(email, pass)
                .addOnCompleteListener(this, task -> {
                    if (task.isSuccessful()) {
                        // Todo ok, entramos
                        irAlMain();
                    } else {
                        Toast.makeText(LoginActivity.this, "Fallo al registrar. Igual ya existe.", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void loginUser() {
        // Lógica de login normal
        String email = emailInput.getText().toString();
        String pass = passInput.getText().toString();

        if(email.isEmpty() || pass.isEmpty()) return;

        mAuth.signInWithEmailAndPassword(email, pass)
                .addOnCompleteListener(this, task -> {
                    if (task.isSuccessful()) {
                        irAlMain();
                    } else {
                        Toast.makeText(LoginActivity.this, "Usuario o contraseña mal", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    // Función para validar que la pass cumple los requisitos del enunciado
    private boolean esPasswordSegura(String password) {
        // Regex mágica: 8 chars, 1 mayus, 1 minus, 1 numero
        String pattern = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z]).{8,}$";
        return password.matches(pattern);
    }

    private void irAlMain() {
        startActivity(new Intent(this, MainActivity.class));
        finish(); // Para que no pueda volver atrás al login
    }
}