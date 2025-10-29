package com.example.myintentapp;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText  e1,e2,e3;
    Button b1;
    public static final String Efn ="com.example.MyIntentApp.Efn";
    public static final String Eus ="com.example.MyIntentApp.Eus";
    public static final String Ed ="com.example.MyIndentApp.Ed";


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



        e1 = (EditText) findViewById(R.id.pt1);
        e2 = (EditText) findViewById(R.id.pt2);
        e3 = (EditText) findViewById(R.id.pt3);
        b1 = (Button) findViewById(R.id.button);


        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String s1 = e1.getText().toString();
                String s2 = e2.getText().toString();
                String s3 = e3.getText().toString();

                Intent i = new Intent(MainActivity.this ,DisplayActivity.class);

                i.putExtra(Efn,s1);
                i.putExtra(Eus,s2);
                i.putExtra(Ed,s3);

                startActivity(i);

            }
        });
    }
}