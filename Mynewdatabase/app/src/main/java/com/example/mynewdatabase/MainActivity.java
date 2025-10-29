package com.example.mynewdatabase;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.*;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText name, contact;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);



        // Initialize Views (separate)
        name = findViewById(R.id.editTextNumberSigned);
        contact = findViewById(R.id.editTextNumberSigned2);

        // Database
        db = openOrCreateDatabase("ProfileDB", MODE_PRIVATE, null);
        db.execSQL("CREATE TABLE IF NOT EXISTS student(name TEXT, contact TEXT)");

        // Button Listeners
        findViewById(R.id.button).setOnClickListener(v -> insert());
        findViewById(R.id.button2).setOnClickListener(v -> showAll());
        findViewById(R.id.button3).setOnClickListener(v -> update());
        findViewById(R.id.button4).setOnClickListener(v -> delete());
        findViewById(R.id.button5).setOnClickListener(v -> deleteAll());
        findViewById(R.id.button7).setOnClickListener(v -> reset());
    }

    // Insert
    void insert()
    {
        if (empty()) return;
        db.execSQL("INSERT INTO student VALUES(?,?)",
                new String[]
                        {name.getText().toString(), contact.getText().toString()
        });
        toast("Added");
        reset();
    }

    // Update
    void update() {
        if (empty()) return;
        db.execSQL("UPDATE student SET contact=? WHERE name=?",
                new String[]{contact.getText().toString(), name.getText().toString()});
        toast("Updated");
        reset();
    }

    // Delete One
    void delete() {
        if (name.getText().toString().isEmpty()) { toast("Enter Name"); return; }
        db.execSQL("DELETE FROM student WHERE name=?",
                new String[]{name.getText().toString()});
        toast("Deleted");
        reset();
    }

    // Delete All
    void deleteAll() {
        db.execSQL("DELETE FROM student");
        toast("Deleted");
        reset();

    }

    // Show All Records
    void showAll() {
        Cursor c = db.rawQuery("SELECT * FROM student", null);
        if (c.getCount() == 0) { toast("No Records"); return; }
        StringBuilder data = new StringBuilder();
        while (c.moveToNext())
            data.append("Name: ").append(c.getString(0)).append("\nContact: ").append(c.getString(1)).append("\n\n");
        new AlertDialog.Builder(this).setTitle("Students").setMessage(data.toString()).show();

    }

    // Reset fields
    void reset() { name.setText(""); contact.setText(""); }

    // Empty check
    boolean empty() {
        if (name.getText().toString().isEmpty() || contact.getText().toString().isEmpty())
        {
            toast("Enter all details");
            return true;
        }
        return false;
    }

    // Toast
    void toast(String msg) { Toast.makeText(this, msg, Toast.LENGTH_SHORT).show(); }
}
