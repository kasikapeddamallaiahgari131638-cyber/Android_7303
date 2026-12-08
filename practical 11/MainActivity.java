
package com.example.listviewdemo;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ListView listView;

    String[] languages = {
        "Java",
        "Python",
        "C",
        "C++",
        "Kotlin",
        "JavaScript",
        "PHP",
        "Swift",
        "Ruby",
        "HTML"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize ListView
        listView = findViewById(R.id.listView);

        // Create ArrayAdapter
        ArrayAdapter<String> adapter =
            new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                languages
            );

        // Set adapter to ListView
        listView.setAdapter(adapter);

        // Handle item click
        listView.setOnItemClickListener((parent, view, position, id) -> {

            String selectedItem = languages[position];

            Toast.makeText(
                MainActivity.this,
                "Selected: " + selectedItem,
                Toast.LENGTH_SHORT
            ).show();

        });
    }
}
