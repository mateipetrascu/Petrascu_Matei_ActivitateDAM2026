package com.example.laborator4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class ListaMapeActivity extends AppCompatActivity {

    private static final int CERERE_EDITARE_MAPA = 30;

    private ArrayList<Mapa> listaMape;
    private MapaAdapter adapter;
    private TextView tvGol;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_mape);

        ListView lvMape = findViewById(R.id.lvMape);
        tvGol = findViewById(R.id.tvGol);

        listaMape = getIntent().getParcelableArrayListExtra("listaMape");

        if (listaMape == null) {
            listaMape = new ArrayList<>();
        }

        adapter = new MapaAdapter(this, listaMape);
        lvMape.setAdapter(adapter);

        actualizeazaMesajGol();

        lvMape.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(this, AdaugaMapaActivity.class);

            intent.putExtra("mapa", listaMape.get(position));
            intent.putExtra("pozitie", position);

            startActivityForResult(intent, CERERE_EDITARE_MAPA);
        });

        lvMape.setOnItemLongClickListener((parent, view, position, id) -> {
            Mapa mapaStearsa = listaMape.remove(position);

            adapter.notifyDataSetChanged();
            actualizeazaMesajGol();

            Toast.makeText(
                    this,
                    "Ai șters mapa: " + mapaStearsa.getDenumire(),
                    Toast.LENGTH_SHORT
            ).show();

            return true;
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == CERERE_EDITARE_MAPA
                && resultCode == RESULT_OK
                && data != null) {

            Mapa mapaEditata = data.getParcelableExtra("mapa");
            int pozitie = data.getIntExtra("pozitie", -1);

            if (mapaEditata != null
                    && pozitie >= 0
                    && pozitie < listaMape.size()) {

                listaMape.set(pozitie, mapaEditata);

                adapter.notifyDataSetChanged();
                actualizeazaMesajGol();

                Toast.makeText(
                        this,
                        "Mapa a fost modificată.",
                        Toast.LENGTH_SHORT
                ).show();
            }
        }
    }

    private void actualizeazaMesajGol() {
        if (listaMape.isEmpty()) {
            tvGol.setVisibility(View.VISIBLE);
        } else {
            tvGol.setVisibility(View.GONE);
        }
    }

    @Override
    public void onBackPressed() {
        Intent rezultat = new Intent();
        rezultat.putParcelableArrayListExtra("listaMape", listaMape);

        setResult(RESULT_OK, rezultat);

        super.onBackPressed();
    }
}