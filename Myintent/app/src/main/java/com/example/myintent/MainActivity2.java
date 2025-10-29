package com.example.myintent;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
public class MainActivity2 extends AppCompatActivity {
    TextView tv1, tv2;
    ImageButton ibutton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        tv2 = findViewById(R.id.textView4);
        ibutton = findViewById(R.id.imageButton);


        Intent i = getIntent();
        String msg = i.getStringExtra(MainActivity.Efn);
        tv2.setText(msg);



        ibutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                moveback();
            }
        });
    }
    public void moveback()
    {
        Intent i2;
        i2= new Intent(this, MainActivity.class);
        startActivity(i2);
    }
}

