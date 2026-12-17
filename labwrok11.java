package com.hp.listview;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {


    ListView list;
    ArrayAdapter<String> arrayAdapter;
    ArrayList<String> arrayList;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        list = findViewById(R.id.listview);

        arrayList = new ArrayList<>();
        arrayList.add("Apple");
        arrayList.add("Mango");
        arrayList.add("Guava");
        arrayList.add("Banana");
        arrayList.add("Pineapple");
        arrayList.add("Kiwi");

       // arrayAdapter = new ArrayAdapter<>(
         //       MainActivity.this,
           //     android.R.layout.simple_list_item_1,
             //   arrayList
        //);

         arrayAdapter = new ArrayAdapter<>(
            MainActivity.this,
           R.layout.custom,
           R.id.c_t_data,
           arrayList
        );

        list.setAdapter(arrayAdapter);

        list.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long l) {
                String item = parent.getItemAtPosition(position).toString();
                Toast.makeText(MainActivity.this,item, Toast.LENGTH_SHORT).show();
            }
        });
    }
}