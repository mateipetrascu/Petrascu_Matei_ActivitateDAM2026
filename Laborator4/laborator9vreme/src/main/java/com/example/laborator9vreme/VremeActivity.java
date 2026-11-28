package com.example.laborator9vreme;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class VremeActivity extends AppCompatActivity {
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_vreme);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Spinner spPerioada = findViewById(R.id.spPerioada);

        String[] perioade = {"1 zi", "5 zile"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                perioade
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spPerioada.setAdapter(adapter);
        EditText etOras = findViewById(R.id.etOras);
        TextView tvRezultat = findViewById(R.id.tvRezultatVreme);

        findViewById(R.id.btnCautaVreme).setOnClickListener(v -> {
            String oras = etOras.getText().toString().trim();

            if (oras.isEmpty()) {
                tvRezultat.setText("Introdu un oraș.");
                return;
            }

            int numarZile = spPerioada.getSelectedItemPosition() == 0 ? 1 : 5;
            cautaOras(oras, numarZile);
        });

    }

    private void cautaOras(String oras, int numarZile) {
        TextView tvRezultat = findViewById(R.id.tvRezultatVreme);

        tvRezultat.setText("Se caută orașul...");

        executor.execute(() -> {
            java.net.HttpURLConnection conexiune = null;

            try {
                String orasCodificat = java.net.URLEncoder.encode(
                        oras, "UTF-8"
                );

                String adresa =
                        "https://dataservice.accuweather.com/locations/v1/cities/search?q="
                                + orasCodificat;

                java.net.URL url = new java.net.URL(adresa);

                conexiune = (java.net.HttpURLConnection) url.openConnection();
                conexiune.setConnectTimeout(10000);
                conexiune.setReadTimeout(10000);
                conexiune.setRequestProperty(
                        "Authorization",
                        "Bearer " + BuildConfig.ACCUWEATHER_API_KEY
                );

                int codRaspuns = conexiune.getResponseCode();

                if (codRaspuns != 200) {
                    handler.post(() -> tvRezultat.setText(
                            "Eroare de la server: " + codRaspuns
                    ));
                    return;
                }

                StringBuilder raspuns = new StringBuilder();

                try (java.io.BufferedReader reader = new java.io.BufferedReader(
                        new java.io.InputStreamReader(
                                conexiune.getInputStream(),
                                java.nio.charset.StandardCharsets.UTF_8
                        )
                )) {
                    String linie;

                    while ((linie = reader.readLine()) != null) {
                        raspuns.append(linie);
                    }
                }

                org.json.JSONArray orase =
                        new org.json.JSONArray(raspuns.toString());

                if (orase.length() == 0) {
                    handler.post(() -> tvRezultat.setText(
                            "Nu am găsit orașul."
                    ));
                    return;
                }

                String codOras = orase.getJSONObject(0).getString("Key");

                // Am terminat prima cerere, pentru codul orașului.
                conexiune.disconnect();

// Pregătim cererea pentru 1 zi sau 5 zile.
                String adresaVreme =
                        "https://dataservice.accuweather.com/forecasts/v1/daily/"
                                + numarZile + "day/" + codOras + "?metric=true";

                java.net.URL urlVreme = new java.net.URL(adresaVreme);

                conexiune = (java.net.HttpURLConnection) urlVreme.openConnection();
                conexiune.setConnectTimeout(10000);
                conexiune.setReadTimeout(10000);
                conexiune.setRequestProperty(
                        "Authorization",
                        "Bearer " + BuildConfig.ACCUWEATHER_API_KEY
                );

                int codVreme = conexiune.getResponseCode();

                if (codVreme != 200) {
                    handler.post(() -> tvRezultat.setText(
                            "Codul orașului: " + codOras
                                    + "\nEroare la prognoză: " + codVreme
                    ));
                    return;
                }

                StringBuilder raspunsVreme = new StringBuilder();

                try (java.io.BufferedReader reader = new java.io.BufferedReader(
                        new java.io.InputStreamReader(
                                conexiune.getInputStream(),
                                java.nio.charset.StandardCharsets.UTF_8
                        )
                )) {
                    String linie;

                    while ((linie = reader.readLine()) != null) {
                        raspunsVreme.append(linie);
                    }
                }

                org.json.JSONObject json =
                        new org.json.JSONObject(raspunsVreme.toString());

                org.json.JSONArray prognoze = json.getJSONArray("DailyForecasts");

                StringBuilder rezultat = new StringBuilder();
                rezultat.append("Codul orașului: ").append(codOras).append("\n\n");

                for (int i = 0; i < prognoze.length(); i++) {
                    org.json.JSONObject zi = prognoze.getJSONObject(i);

                    String data = zi.getString("Date").substring(0, 10);

                    org.json.JSONObject temperatura = zi.getJSONObject("Temperature");

                    double minima = temperatura.getJSONObject("Minimum").getDouble("Value");
                    double maxima = temperatura.getJSONObject("Maximum").getDouble("Value");

                    rezultat.append(data)
                            .append("\nMinimă: ").append(minima).append(" °C")
                            .append("\nMaximă: ").append(maxima).append(" °C")
                            .append("\n\n");
                }

                String textFinal = rezultat.toString();
                handler.post(() -> tvRezultat.setText(textFinal));

            } catch (Exception e) {
                handler.post(() -> tvRezultat.setText(
                        "Nu am putut căuta orașul. Verifică internetul."
                ));
            } finally {
                if (conexiune != null) {
                    conexiune.disconnect();
                }
            }
        });
    }

}