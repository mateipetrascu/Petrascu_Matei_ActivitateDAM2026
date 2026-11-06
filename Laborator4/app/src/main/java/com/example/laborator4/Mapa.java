package com.example.laborator4;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

public class Mapa implements Parcelable {

    private String denumire;
    private int numarFoi;
    private boolean areBuzunar;
    private String culoare;
    private String material;
    private float importanta;
    private boolean impermeabila;

    public Mapa(String denumire, int numarFoi, boolean areBuzunar,
                String culoare, String material, float importanta,
                boolean impermeabila) {
        this.denumire = denumire;
        this.numarFoi = numarFoi;
        this.areBuzunar = areBuzunar;
        this.culoare = culoare;
        this.material = material;
        this.importanta = importanta;
        this.impermeabila = impermeabila;
    }

    protected Mapa(Parcel in) {
        denumire = in.readString();
        numarFoi = in.readInt();
        areBuzunar = in.readByte() != 0;
        culoare = in.readString();
        material = in.readString();
        importanta = in.readFloat();
        impermeabila = in.readByte() != 0;
    }

    public static final Creator<Mapa> CREATOR = new Creator<Mapa>() {
        @Override
        public Mapa createFromParcel(Parcel in) {
            return new Mapa(in);
        }

        @Override
        public Mapa[] newArray(int size) {
            return new Mapa[size];
        }
    };

    public String getDenumire() {
        return denumire;
    }

    public int getNumarFoi() {
        return numarFoi;
    }

    public boolean isAreBuzunar() {
        return areBuzunar;
    }

    public String getCuloare() {
        return culoare;
    }

    public String getMaterial() {
        return material;
    }

    public float getImportanta() {
        return importanta;
    }

    public boolean isImpermeabila() {
        return impermeabila;
    }

    @NonNull
    @Override
    public String toString() {
        return "MAPA: " + denumire
                + "\nNumăr foi: " + numarFoi
                + "\nAre buzunar: " + (areBuzunar ? "Da" : "Nu")
                + "\nCuloare: " + culoare
                + "\nMaterial: " + material
                + "\nImportanță: " + importanta + "/5"
                + "\nImpermeabilă: " + (impermeabila ? "Da" : "Nu");
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(denumire);
        dest.writeInt(numarFoi);
        dest.writeByte((byte) (areBuzunar ? 1 : 0));
        dest.writeString(culoare);
        dest.writeString(material);
        dest.writeFloat(importanta);
        dest.writeByte((byte) (impermeabila ? 1 : 0));
    }
}