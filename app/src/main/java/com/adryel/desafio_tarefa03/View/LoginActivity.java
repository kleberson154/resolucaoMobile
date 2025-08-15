package com.adryel.desafio_tarefa03.View;


import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.Nullable;

import com.adryel.desafio_tarefa03.DB.BancoHelper;
import com.adryel.desafio_tarefa03.R;

public class LoginActivity extends Activity {
    @Override
    @SuppressLint("MissingInflatedId")
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login_activity);

        BancoHelper dbHelper = new BancoHelper(this);

        EditText email = findViewById(R.id.editTextEmail);
        EditText password = findViewById(R.id.editTextPassword);
         Button loginButton = findViewById(R.id.buttonEntrar);

        loginButton.setOnClickListener(v -> {
            String emailInput = email.getText().toString();
            String passwordInput = password.getText().toString();

            if (emailInput.isEmpty() || passwordInput.isEmpty()) {
                if (emailInput.isEmpty()) {
                    email.setError("Email is required");
                }
                if (passwordInput.isEmpty()) {
                    password.setError("Password is required");
                }
            } else {
                if (dbHelper.existeUsuario(emailInput)){
                    if (dbHelper.login(emailInput, passwordInput)) {
                        startActivity(new Intent(LoginActivity.this, MainActivity.class).putExtra("email", emailInput).putExtra("password", passwordInput));
                        finish();
                    } else {
                        password.setError("Invalid password");
                    }
                }else {
                    dbHelper.createUser(emailInput, passwordInput);
                    startActivity(new Intent(LoginActivity.this, MainActivity.class).putExtra("email", emailInput).putExtra("password", passwordInput));
                    finish();
                }
            }
        });
    }
}
