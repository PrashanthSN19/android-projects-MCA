package com.example.myfragnew;

import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity {

    Button homeBtn, officeBtn, libraryBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);


        homeBtn = findViewById(R.id.button);
        officeBtn = findViewById(R.id.button2);
        libraryBtn = findViewById(R.id.button3);

        // Load default fragment
        loadFragment(new HomeFragment());

        homeBtn.setOnClickListener(v -> loadFragment(new HomeFragment()));
        officeBtn.setOnClickListener(v -> loadFragment(new OfficeFragment()));
        libraryBtn.setOnClickListener(v -> loadFragment(new LibraryFragment()));
    }

    private void loadFragment(Fragment fragment) {
        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.replace(R.id.fragmentContainerView4, fragment);
        ft.commit();

    }
}