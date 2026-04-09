package com.example.grykomputerowe;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    ListView listView;
    EditText nazwaGry,pegi,cena;
    Spinner spinnerPlatforma;
    CheckBox checkBoxCzyPrzemoc;
    Button button;
    ArrayList <Gra> arrayList = new ArrayList<>();
    ArrayAdapter arrayAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        listView = findViewById(R.id.listView);
        nazwaGry = findViewById(R.id.editTextNazwaGry);
        pegi = findViewById(R.id.editTextPegi);
        spinnerPlatforma = findViewById(R.id.spinner);
        cena = findViewById(R.id.editTextNumberCena);
        button = findViewById(R.id.button);
        checkBoxCzyPrzemoc = findViewById(R.id.checkBox);
        arrayList.add(new Gra("GTA V",18,"Wszystkie",true,69.99));
        arrayList.add(new Gra("CSGO 2",18,"Komputer",true,50));
        arrayList.add(new Gra("Fortnite",14,"Wszystkie",true,70));
        arrayList.add(new Gra("LOL",12,"Komputer",true,20));
        arrayAdapter = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_list_item_1, arrayList);
        listView.setAdapter(arrayAdapter);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String nazwa = nazwaGry.getText().toString();
                int pegiGry = Integer.parseInt(pegi.getText().toString());
                String platforma = spinnerPlatforma.getSelectedItem().toString();
                double cenaGry = Double.parseDouble(cena.getText().toString());
                boolean przemoc = checkBoxCzyPrzemoc.isChecked();

                arrayList.add(new Gra(nazwa,pegiGry,platforma,przemoc,cenaGry));
                arrayAdapter.notifyDataSetChanged();
            }
        });
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                arrayList.get(i).zmniejszCene();
                arrayAdapter.notifyDataSetChanged();


            }
        });

    }
}