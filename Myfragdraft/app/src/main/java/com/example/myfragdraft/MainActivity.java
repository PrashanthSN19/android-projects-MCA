package com.example.myfragdraft;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;

public class MainActivity extends AppCompatActivity {

    Button homebt, officebt, libbt;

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

        homebt = findViewById(R.id.button4);
        officebt = findViewById(R.id.button5);
        libbt = findViewById(R.id.button6);

        FragmentManager fm = getSupportFragmentManager();

        homebt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fm.beginTransaction().replace(R.id.fragmentContainerView, homefrag.class, null)
                        .setReorderingAllowed(true)
                        .addToBackStack("name")
                        .commit();

            }

        });
        libbt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fm.beginTransaction().replace(R.id.fragmentContainerView, libraryfrag.class, null)
                        .setReorderingAllowed(true)
                        .addToBackStack("name")
                        .commit();

            }

        });
        officebt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fm.beginTransaction().replace(R.id.fragmentContainerView, officefrag.class, null)
                        .setReorderingAllowed(true)
                        .addToBackStack("name")
                        .commit();

            }

        });





    }
}