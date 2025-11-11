package com.example.examen;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ListView;
import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    ArrayList<Modelo> list;
    Adaptador adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);

        list = new ArrayList<>();
        list.add(new Modelo(R.drawable.deporte1, "uno", "deportes 1"));
        list.add(new Modelo(R.drawable.deporte2, "dos", "deportes 2"));
        list.add(new Modelo(R.drawable.deporte3, "tres", "deportes 3"));

        adapter = new Adaptador(this, list);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if (position == 0) {
                    Intent intent = new Intent(MainActivity.this, SegundaActividad.class);
                    startActivity(intent);
                }
            }
        });
    }
}