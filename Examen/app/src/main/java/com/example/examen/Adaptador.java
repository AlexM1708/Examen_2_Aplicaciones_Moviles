package com.example.examen;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;

public class Adaptador extends BaseAdapter {
    Context context;
    ArrayList<Modelo> list;

    public Adaptador(Context context, ArrayList<Modelo> list) {
        this.context = context;
        this.list = list;
    }

    @Override
    public int getCount() { return list.size(); }

    @Override
    public Object getItem(int position) { return list.get(position); }

    @Override
    public long getItemId(int position) { return position; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = LayoutInflater.from(context).inflate(R.layout.list_item, parent, false);

        ImageView image = view.findViewById(R.id.imageView);
        TextView title = view.findViewById(R.id.textTitle);
        TextView subtitle = view.findViewById(R.id.textSubtitle);

        Modelo item = list.get(position);

        image.setImageResource(item.getImage());
        title.setText(item.getTitle());
        subtitle.setText(item.getSubtitle());

        return view;
    }
}
