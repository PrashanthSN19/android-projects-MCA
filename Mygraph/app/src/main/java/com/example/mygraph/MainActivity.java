package com.example.mygraph;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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

        ImageView iv = findViewById(R.id.imageView4);



        Bitmap bm = Bitmap.createBitmap(720, 1280, Bitmap.Config.ARGB_8888);
        iv.setBackgroundDrawable(new BitmapDrawable(bm));


        Canvas canvas = new Canvas(bm);
        Paint paint = new Paint();
        paint.setColor(Color.BLUE);
        paint.setTextSize(50);




        canvas.drawText("rectangle",420,150,paint);
        canvas.drawRect(400,200,650,700,paint);

        canvas.drawText("Circle", 120, 150, paint);
        canvas.drawCircle(200, 350, 150, paint);

        canvas.drawText("Square", 120, 800, paint);
        canvas.drawRect(50, 850, 350, 1150, paint);

        canvas.drawText("Line", 480, 800, paint);
        canvas.drawLine(520, 850, 520, 1150, paint);  // Fixed line drawing

        canvas.drawText("Triangle", 420, 1000, paint);
        canvas.drawPath(new Path() {{
            moveTo(500, 1000); lineTo(400, 1200); lineTo(600, 1200); close();
        }}, paint);

    }
}
