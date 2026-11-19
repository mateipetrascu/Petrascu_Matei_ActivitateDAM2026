package com.example.laborator4;

import android.graphics.Bitmap;

public class ImagineMapa {

    private String descriere;
    private Bitmap imagine;
    private String linkDetalii;

    public ImagineMapa(
            String descriere,
            Bitmap imagine,
            String linkDetalii
    ) {
        this.descriere = descriere;
        this.imagine = imagine;
        this.linkDetalii = linkDetalii;
    }

    public String getDescriere() {
        return descriere;
    }

    public Bitmap getImagine() {
        return imagine;
    }

    public String getLinkDetalii() {
        return linkDetalii;
    }
}