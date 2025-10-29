package com.example.mykarnataka;

import android.os.Bundle;
import android.widget.Adapter;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class MainActivity extends AppCompatActivity {
    String [] allplaces= {"Agumbe","Bangalore","Chitradurga","Davangere","E-Hosur","Funworld","Goa","Hubli","Ivole","Jog-falls","Kolar","Lal-Bagh",
            "Agumbe","Bangalore","Chitradurga","Davangere","E-Hosur","Funworld","Goa","Hubli","Ivole","Jog-falls","Kolar","Lal-Bagh",
            "Agumbe","Bangalore","Chitradurga","Davangere","E-Hosur","Funworld","Goa","Hubli","Ivole","Jog-falls","Kolar","Lal-Bagh"};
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



        ListView lv= findViewById(R.id.placeslist);
        Adapter ad= new ArrayAdapter<String>(this, R.layout.layout,allplaces);
        lv.setAdapter((ListAdapter) ad);
    }
}
