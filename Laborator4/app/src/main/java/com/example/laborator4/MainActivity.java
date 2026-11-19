package com.example.laborator4;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private static final int CERERE_ADAUGARE_MAPA = 10;
    private static final int CERERE_LISTA_MAPE = 20;

    private TextView tvRezultat;
    private ArrayList<Mapa> listaMape;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvRezultat = findViewById(R.id.tvRezultat);
        listaMape = new ArrayList<>();

        Button btnAdaugaMapa = findViewById(R.id.btnAdaugaMapa);
        Button btnVeziMape = findViewById(R.id.btnVeziMape);

        btnAdaugaMapa.setOnClickListener(v -> {
            Intent intent = new Intent(this, AdaugaMapaActivity.class);
            startActivityForResult(intent, CERERE_ADAUGARE_MAPA);
        });

        btnVeziMape.setOnClickListener(v -> {
            Intent intent = new Intent(this, ListaMapeActivity.class);
            intent.putParcelableArrayListExtra("listaMape", listaMape);

            startActivityForResult(intent, CERERE_LISTA_MAPE);
        });

        Button btnGalerieMape =
                findViewById(R.id.btnGalerieMape);

        btnGalerieMape.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    GaleriaMapeActivity.class
            );

            startActivity(intent);
        });

        afiseazaUltimaMapa();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode != RESULT_OK || data == null) {
            return;
        }

        if (requestCode == CERERE_ADAUGARE_MAPA) {
            Mapa mapa = data.getParcelableExtra("mapa");

            if (mapa != null) {
                listaMape.add(mapa);
                afiseazaUltimaMapa();
            }
        }

        if (requestCode == CERERE_LISTA_MAPE) {
            ArrayList<Mapa> listaActualizata =
                    data.getParcelableArrayListExtra("listaMape");

            if (listaActualizata != null) {
                listaMape = listaActualizata;
                afiseazaUltimaMapa();
            }
        }
    }

    private void afiseazaUltimaMapa() {
        if (listaMape.isEmpty()) {
            tvRezultat.setText("Încă nu ai adăugat nicio mapă.");
        } else {
            Mapa ultimaMapa = listaMape.get(listaMape.size() - 1);
            tvRezultat.setText(ultimaMapa.toString());
        }
    }
}