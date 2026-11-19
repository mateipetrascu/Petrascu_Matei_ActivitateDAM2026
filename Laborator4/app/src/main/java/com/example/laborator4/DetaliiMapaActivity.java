package com.example.laborator4;

import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.appcompat.app.AppCompatActivity;

public class DetaliiMapaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalii_mapa);

        WebView wvDetalii =
                findViewById(R.id.wvDetaliiMapa);

        String linkDetalii =
                getIntent().getStringExtra("linkDetalii");

        wvDetalii.setWebViewClient(new WebViewClient());

        wvDetalii.getSettings().setJavaScriptEnabled(true);

        if (linkDetalii != null) {
            wvDetalii.loadUrl(linkDetalii);
        }
    }
}