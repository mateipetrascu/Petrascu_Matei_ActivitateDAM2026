package com.example.laborator4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class MapaAdapter extends ArrayAdapter<Mapa> {

    public MapaAdapter(@NonNull Context context, @NonNull ArrayList<Mapa> listaMape) {
        super(context, 0, listaMape);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView,
                        @NonNull ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_mapa, parent, false);
        }

        Mapa mapa = getItem(position);

        TextView tvDenumire = convertView.findViewById(R.id.tvDenumireMapa);
        TextView tvDetalii = convertView.findViewById(R.id.tvDetaliiMapa);

        if (mapa != null) {
            tvDenumire.setText(mapa.getDenumire());

            tvDetalii.setText(
                    "Foi: " + mapa.getNumarFoi()
                            + " | Culoare: " + mapa.getCuloare()
                            + "\nMaterial: " + mapa.getMaterial()
                            + " | Importanță: " + mapa.getImportanta() + "/5"
            );
        }

        return convertView;
    }
}