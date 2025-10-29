package com.example.mylocation;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements LocationListener {



    TextView t1, t2;
    @SuppressLint("MissingPermission")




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


        t1 = findViewById(R.id.textView2);
        t2 = findViewById(R.id.textView3);

        LocationManager lm = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
        Criteria c = new Criteria();

        String s = lm.getBestProvider(c, true);
        // changed 'false' to 'true' for enabled providers only






        if (s != null && !s.equals(""))
        {
            Location l = lm.getLastKnownLocation(s);
            lm.requestLocationUpdates(s, 2000, 1, this);


            if (l != null)
            {
                onLocationChanged(l);
            }
            else
            {
                Toast.makeText(this, "Location can't be retrieved...!", Toast.LENGTH_LONG).show();
           }
       }
    }

    @Override
    public void onLocationChanged(Location location)
    {
        t1.setText("Latitude:\n" + location.getLatitude());
        t2.setText("Longitude:\n" + location.getLongitude());
    }
}
