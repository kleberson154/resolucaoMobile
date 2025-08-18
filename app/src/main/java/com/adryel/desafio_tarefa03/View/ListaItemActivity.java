package com.adryel.desafio_tarefa03.View;


import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.*;

import com.adryel.desafio_tarefa03.Controller.ItemController;
import com.adryel.desafio_tarefa03.Model.Item;
import com.adryel.desafio_tarefa03.R;

import java.util.ArrayList;

public class ListaItemActivity extends Activity {
    ListView listView;
    ItemController controller;
    ArrayAdapter<String> adapter;
    ArrayList<Item> itens;
    ArrayList<String> titulos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_item);
        String email = getIntent().getStringExtra("email");
        if (email == null || email.isEmpty()) {
            Toast.makeText(this, "Erro: email não informado!", Toast.LENGTH_SHORT).show();
            return;
        }
        Button btnVoltar = findViewById(R.id.btnVoltar);
        listView = findViewById(R.id.listViewItens);
        controller = new ItemController(this);
        atualizarLista(email);

        listView.setOnItemLongClickListener((adapterView, view, i, l) -> {
            Item item = itens.get(i);
            controller.deletar(item.getId());
            Toast.makeText(this, "Item removido!", Toast.LENGTH_SHORT).show();
            atualizarLista(email);
            return false;
        });

        btnVoltar.setOnClickListener(v -> {
            startActivity(new Intent(ListaItemActivity.this, MainActivity.class).putExtra("email", email));
        });
    }


    private void atualizarLista(String email) {
        itens = controller.listar(email);
        titulos = new ArrayList<>();
        for (Item item : itens) {
            titulos.add(item.getNome() + ": " + item.getCategoria() + (item.isPronto() ? " ✔️" : " ❌"));
        }
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, titulos);
        listView.setAdapter(adapter);
    }
}
