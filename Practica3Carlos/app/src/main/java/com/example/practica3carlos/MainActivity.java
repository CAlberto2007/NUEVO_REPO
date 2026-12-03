package com.example.practica3carlos;


import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import java.util.ArrayList;

public class MainActivity extends Activity {

    private ArrayList<Item> lista;
    private ShoppingListAdapter adapter;
    private EditText edtNombre, edtCantidad;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtNombre = findViewById(R.id.edtNombre);
        edtCantidad = findViewById(R.id.edtCantidad);

        Button btnAgregar = findViewById(R.id.btnAgregar);
        ListView listView = findViewById(R.id.listView);

        lista = new ArrayList<>();
        adapter = new ShoppingListAdapter(this, lista);

        listView.setAdapter(adapter);

        btnAgregar.setOnClickListener(v -> agregarArticulo());
    }

    private void agregarArticulo() {

        String nombre = edtNombre.getText().toString().trim();
        String textoCantidad = edtCantidad.getText().toString().trim();

        if (nombre.isEmpty() || textoCantidad.isEmpty()) {
            Toast.makeText(this, "Rellena todos los campos",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int cantidad = Integer.parseInt(textoCantidad);

            if (cantidad <= 0) {
                Toast.makeText(this, "La cantidad debe ser mayor que 0",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            lista.add(new Item(nombre, cantidad));
            adapter.notifyDataSetChanged();

            edtNombre.setText("");
            edtCantidad.setText("");

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Cantidad no válida",
                    Toast.LENGTH_SHORT).show();
        }
    }
}