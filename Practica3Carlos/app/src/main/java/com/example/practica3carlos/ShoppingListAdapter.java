package com.example.practica3carlos;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;

public class ShoppingListAdapter extends BaseAdapter {

    private Context context;
    private ArrayList<Item> lista;

    public ShoppingListAdapter(Context context, ArrayList<Item> lista) {
        this.context = context;
        this.lista = lista;
    }

    @Override
    public int getCount() {
        return lista.size();
    }

    @Override
    public Object getItem(int position) {
        return lista.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        View vista = convertView;

        if (vista == null) {
            vista = LayoutInflater.from(context)
                    .inflate(R.layout.item_shopping, parent, false);
        }

        ImageView imagen = vista.findViewById(R.id.imgArticulo);
        TextView nombre = vista.findViewById(R.id.txtNombre);
        TextView cantidad = vista.findViewById(R.id.txtCantidad);
        Button eliminar = vista.findViewById(R.id.btnEliminar);

        Item item = lista.get(position);

        imagen.setImageResource(R.drawable.ic_shopping);
        nombre.setText(item.getNombre());
        cantidad.setText("Cantidad: " + item.getCantidad());

        eliminar.setOnClickListener(v -> {
            lista.remove(position);
            notifyDataSetChanged();
        });

        return vista;
    }
}