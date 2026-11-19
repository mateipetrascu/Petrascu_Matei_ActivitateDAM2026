package com.example.laborator4;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class GaleriaMapeActivity extends AppCompatActivity {

    private ListView lvGalerieMape;

    private List<ImagineMapa> listaImagini;

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    private final Handler handler =
            new Handler(Looper.getMainLooper());

    private final String[] descrieri = {
            "Mape colorate pentru documente",
            "Mape colorate cu etichete",
            "Mape pentru organizare",
            "Biblioraft albastru",
            "Dosar cu mecanism"
    };

    private final String[] linkuriImagini = {
            "https://m.media-amazon.com/images/I/61orBLCjI2L._AC_UF894%2C1000_QL80_.jpg",
            "https://h1.azureedge.net/img/product/1027044-B.jpg",
            "https://1.bp.blogspot.com/-c6ekA-47YV4/VubZYW0NHlI/AAAAAAAAJ2g/hTBgHpMGtfos9DTS-T441nu7McC83xg-g/s1600/berkas.jpg",
            "https://static.staples.pt/resources/medias/shop/products/thumbnails/shop-image-2000/shop-754827--1.jpg",
            "https://centrum.lv/files/GgKXr6Mw5_vq1eo8zkHCnZoAQNnGcBVQ.jpg"
    };

    private final String[] linkuriDetalii = {
            "https://theteacherboxcatalog.com/19454-smeadr-letter-size-file-folders-assorted-colors-box-of-100-smd11993-smeadr.html",
            "https://solutionburo.com/chemises-a-dossier",
            "https://farmasi.uin-malang.ac.id/2017/07/26/berkas-kelengkapan/",
            "https://www.staples.pt/pt/pt/firmo-pasta-de-arquivo-2-argolas-52-x-296-x-321-mm-lombada-estreita-40-mm-cartao-azul-754827",
            "https://centrum.lv/en/catalogue/office-supplies/document-files/ring-clip-files/clip-file-a4-two-rings-blue-width-45cm-forofis/"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_galeria_mape);

        lvGalerieMape = findViewById(R.id.lvGalerieMape);

        listaImagini = new ArrayList<>();

        descarcaImagini();
    }

    private void descarcaImagini() {
        executor.execute(() -> {

            for (int i = 0; i < linkuriImagini.length; i++) {
                try {
                    URL url = new URL(linkuriImagini[i]);

                    HttpURLConnection conexiune =
                            (HttpURLConnection) url.openConnection();

                    conexiune.connect();

                    InputStream inputStream =
                            conexiune.getInputStream();

                    Bitmap bitmap =
                            BitmapFactory.decodeStream(inputStream);

                    inputStream.close();
                    conexiune.disconnect();

                    if (bitmap != null) {
                        ImagineMapa imagineMapa = new ImagineMapa(
                                descrieri[i],
                                bitmap,
                                linkuriDetalii[i]
                        );

                        listaImagini.add(imagineMapa);
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            handler.post(() -> {
                ImagineMapaAdapter adapter =
                        new ImagineMapaAdapter(
                                GaleriaMapeActivity.this,
                                listaImagini
                        );

                lvGalerieMape.setAdapter(adapter);
                lvGalerieMape.setOnItemClickListener(
                        (parent, view, position, id) -> {

                            ImagineMapa imagineSelectata =
                                    listaImagini.get(position);

                            Intent intent = new Intent(
                                    GaleriaMapeActivity.this,
                                    DetaliiMapaActivity.class
                            );

                            intent.putExtra(
                                    "linkDetalii",
                                    imagineSelectata.getLinkDetalii()
                            );

                            startActivity(intent);
                        }
                );
            });
        });
    }
}