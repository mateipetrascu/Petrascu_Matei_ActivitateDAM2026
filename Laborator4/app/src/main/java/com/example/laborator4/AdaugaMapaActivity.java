package com.example.laborator4;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AdaugaMapaActivity extends AppCompatActivity {

    private EditText etDenumire;
    private EditText etNumarFoi;
    private CheckBox cbBuzunar;
    private RadioButton rbAlbastra;
    private Spinner spMaterial;
    private RatingBar rbImportanta;
    private Switch swImpermeabila;

    private int pozitie = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adauga_mapa);

        etDenumire = findViewById(R.id.etDenumire);
        etNumarFoi = findViewById(R.id.etNumarFoi);
        cbBuzunar = findViewById(R.id.cbBuzunar);
        rbAlbastra = findViewById(R.id.rbAlbastra);
        spMaterial = findViewById(R.id.spMaterial);
        rbImportanta = findViewById(R.id.rbImportanta);
        swImpermeabila = findViewById(R.id.swImpermeabila);

        String[] materiale = {"Carton", "Plastic", "Textil"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                materiale
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spMaterial.setAdapter(adapter);

        Mapa mapaDeEditat = getIntent().getParcelableExtra("mapa");
        pozitie = getIntent().getIntExtra("pozitie", -1);

        if (mapaDeEditat != null) {
            completeazaCampuri(mapaDeEditat);
        }

        Button btnSalveaza = findViewById(R.id.btnSalveazaMapa);

        btnSalveaza.setOnClickListener(v -> salveazaMapa());
    }

    private void completeazaCampuri(Mapa mapa) {
        etDenumire.setText(mapa.getDenumire());
        etNumarFoi.setText(String.valueOf(mapa.getNumarFoi()));
        cbBuzunar.setChecked(mapa.isAreBuzunar());

        rbAlbastra.setChecked("Albastră".equals(mapa.getCuloare()));

        for (int i = 0; i < spMaterial.getCount(); i++) {
            if (spMaterial.getItemAtPosition(i).toString()
                    .equals(mapa.getMaterial())) {
                spMaterial.setSelection(i);
                break;
            }
        }

        rbImportanta.setRating(mapa.getImportanta());
        swImpermeabila.setChecked(mapa.isImpermeabila());
    }

    private void salveazaMapa() {
        String denumire = etDenumire.getText().toString().trim();
        String textFoi = etNumarFoi.getText().toString().trim();

        if (denumire.isEmpty() || textFoi.isEmpty()) {
            Toast.makeText(
                    this,
                    "Completează denumirea și numărul de foi.",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        int numarFoi;

        try {
            numarFoi = Integer.parseInt(textFoi);
        } catch (NumberFormatException e) {
            Toast.makeText(
                    this,
                    "Numărul de foi trebuie să fie valid.",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        String culoare = rbAlbastra.isChecked()
                ? "Albastră"
                : "Roșie";

        String material = spMaterial.getSelectedItem().toString();

        Mapa mapa = new Mapa(
                denumire,
                numarFoi,
                cbBuzunar.isChecked(),
                culoare,
                material,
                rbImportanta.getRating(),
                swImpermeabila.isChecked()
        );

        Intent rezultat = new Intent();
        rezultat.putExtra("mapa", mapa);
        rezultat.putExtra("pozitie", pozitie);

        setResult(RESULT_OK, rezultat);

        Toast.makeText(
                this,
                pozitie == -1
                        ? "Mapa a fost adăugată."
                        : "Mapa a fost modificată.",
                Toast.LENGTH_SHORT
        ).show();

        finish();
    }
}