package com.example.powtorzeniedolistview2;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private ListView listView;
    private ArrayAdapter arrayAdapter;
    private ArrayList arrayListToDo = new ArrayList<>();
    private Button buttonDodaj;
    private EditText editText;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        listView = findViewById(R.id.listViewToDo);
        buttonDodaj = findViewById(R.id.buttonDodaj);
        editText = findViewById(R.id.editTextDodaj);

        arrayListToDo.add("Sprzątanie kuchni");
        arrayListToDo.add("Zrobiebie zakupów");
        arrayListToDo.add("Pouczyć się");
        arrayAdapter = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_list_item_1,arrayListToDo);
        listView.setAdapter(arrayAdapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Toast.makeText(MainActivity.this, listView.getItemAtPosition(i).toString(), Toast.LENGTH_SHORT).show();
            }
        });

        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long l) {
                arrayListToDo.remove(i);
                arrayAdapter.notifyDataSetChanged();
                return false;
            }
        });

        buttonDodaj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String zadanieZpola = editText.getText().toString();
                arrayListToDo.add(zadanieZpola);
                arrayAdapter.notifyDataSetChanged();
            }
        });
    }
}