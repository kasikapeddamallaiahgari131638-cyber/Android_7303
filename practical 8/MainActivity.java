
package com.example.listviewexample;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView list;
    ArrayAdapter<String> arrayAdapter;
    ArrayList<String> arrayList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Finding ListView
        list = findViewById(R.id.listview);

        // Creating ArrayList
        arrayList = new ArrayList<>();

        // Adding Data
        arrayList.add("Apple");
        arrayList.add("Mango");
        arrayList.add("Guava");
        arrayList.add("Banana");
        arrayList.add("Pineapple");
        arrayList.add("Kiwi");

        // Creating Adapter with 4 Parameters
        arrayAdapter = new ArrayAdapter<>(
                MainActivity.this,
                R.layout.custom,
                R.id.c_t_data,
                arrayList
        );

        // Setting Data to Adapter
        list.setAdapter(arrayAdapter);

        // Listener on Clicked Item on List
        list.setOnItemClickListener(
                new AdapterView.OnItemClickListener() {

            @Override
            public void onItemClick(
                    AdapterView<?> parent,
                    View view,
                    int position,
                    long id) {

                String item = parent.getItemAtPosition(position).toString();

                Toast.makeText(
                        MainActivity.this,
                        item,
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }
}
