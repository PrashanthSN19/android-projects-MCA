package com.example.myunderstanding2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class MainActivity extends AppCompatActivity {

    Toolbar customToolbar;
    ImageView imageViewWonder;
    Button buttonPrevious, buttonNext;

    // Array of drawable image resource IDs (Add your 7 wonders images to res/drawable folder)
    int[] wonders = {
            //R.drawable.great_wall,
            //R.drawable.christ_redeemer,
            //R.drawable.machu_picchu,
            //R.drawable.petra,
            //R.drawable.chichen_itza,
            //R.drawable.colosseum,
            //R.drawable.taj_mahal
    };

    int currentIndex = 0; // To track current image

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Setup Toolbar
        customToolbar = findViewById(R.id.customToolbar);
        setSupportActionBar(customToolbar);

        imageViewWonder = findViewById(R.id.imageViewWonder);
        buttonPrevious = findViewById(R.id.buttonPrevious);
        buttonNext = findViewById(R.id.buttonNext);

        // Set the first image
        imageViewWonder.setImageResource(wonders[currentIndex]);

        // Handle Next button
        buttonNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                currentIndex = (currentIndex + 1) % wonders.length;
                imageViewWonder.setImageResource(wonders[currentIndex]);
            }
        });

        // Handle Previous button
        buttonPrevious.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                currentIndex = (currentIndex - 1 + wonders.length) % wonders.length;
                imageViewWonder.setImageResource(wonders[currentIndex]);
            }
        });
    }
}
