package com.example.laborator4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class ImagineMapaAdapter extends BaseAdapter {

    private Context context;
    private List<ImagineMapa> listaImagini;

    public ImagineMapaAdapter(
            Context context,
            List<ImagineMapa> listaImagini
    ) {
        this.context = context;
        this.listaImagini = listaImagini;
    }

    @Override
    public int getCount() {
        return listaImagini.size();
    }

    @Override
    public ImagineMapa getItem(int position) {
        return listaImagini.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(
            int position,
            View convertView,
            ViewGroup parent
    ) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(
                    R.layout.item_imagine_mapa,
                    parent,
                    false
            );
        }

        ImageView ivImagine =
                convertView.findViewById(R.id.ivImagineMapa);

        TextView tvDescriere =
                convertView.findViewById(R.id.tvDescriereMapa);

        ImagineMapa imagineMapa = getItem(position);

        ivImagine.setImageBitmap(imagineMapa.getImagine());

        tvDescriere.setText(imagineMapa.getDescriere());

        return convertView;
    }
}