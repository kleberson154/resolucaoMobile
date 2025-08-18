package com.adryel.desafio_tarefa03.View;


import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.Toast;

import com.adryel.desafio_tarefa03.R;


public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        String email = getIntent().getStringExtra("email");
        if (email == null || email.isEmpty()) {
            Toast.makeText(this, "Erro: email não informado!", Toast.LENGTH_SHORT).show();
            return;
        }
        Button btnCadastro = findViewById(R.id.btnCadastro);
        Button btnLista = findViewById(R.id.btnLista);

        btnCadastro.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, CadastroItemActivity.class).putExtra("email", email));
        });

        btnLista.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, ListaItemActivity.class).putExtra("email", email));
        });
    }
}
