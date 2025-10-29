package com.example.myintentapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class DisplayActivity extends AppCompatActivity {
    TextView t1,t2,t3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.secondactivity);



        t1 = (TextView) findViewById(R.id.textView2);
        t2 = (TextView) findViewById(R.id.textView3);
        t3 = (TextView) findViewById(R.id.textView4);

        Intent i = getIntent();

        String s1 =i.getStringExtra(MainActivity.Efn);
        String s2 =i.getStringExtra(MainActivity.Eus);
        String s3 =i.getStringExtra(MainActivity.Ed);

        t1.setText(s2);
        t2.setText(s1);
        t3.setText(s3);

    }

}
