package com.example.mydatabase;

import android.database.sqlite.SQLiteDatabase;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.app.AlertDialog.Builder;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText t1, t2;
    Button btInsert, btDelete, btUpdate, btDisplay, btDeleteAll, btReset;
    SQLiteDatabase db;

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

        // Initialize Views
        t1 = findViewById(R.id.editTextNumberSigned);
        t2 = findViewById(R.id.editTextNumberSigned2);
        btInsert = findViewById(R.id.button);
        btDisplay = findViewById(R.id.button2);
        btUpdate = findViewById(R.id.button3);
        btDelete = findViewById(R.id.button4);
        btDeleteAll = findViewById(R.id.button5);
        btReset = findViewById(R.id.button7);

        // Database setup
        db = openOrCreateDatabase("ProfileDB", MODE_PRIVATE, null);
        db.execSQL("CREATE TABLE IF NOT EXISTS student(name VARCHAR, contact VARCHAR);");

        btInsert.setOnClickListener(view -> {
            String fullName = t1.getText().toString();
            String contact = t2.getText().toString();
            if (fullName.isEmpty() || contact.isEmpty()) {
                showMessage("Error", "Please enter both name and contact");
                return;
            }
            db.execSQL("INSERT INTO student VALUES('" + fullName + "','" + contact + "');");
            showMessage("Success", "Record Added");
            cleartext();
        });

        btDisplay.setOnClickListener(view -> {
            Cursor c = db.rawQuery("SELECT * FROM student", null);
            if (c.getCount() == 0) {
                showMessage("Error", "No records found");
                return;
            }
            StringBuilder buffer = new StringBuilder();
            while (c.moveToNext()) {
                buffer.append("Name: ").append(c.getString(0)).append("\n");
                buffer.append("Contact: ").append(c.getString(1)).append("\n\n");
            }
            showMessage("Student Details", buffer.toString());
        });

        btUpdate.setOnClickListener(view -> {
            String fullName = t1.getText().toString();
            String contact = t2.getText().toString();
            Cursor c = db.rawQuery("SELECT * FROM student WHERE name='" + fullName + "'", null);
            if (c.getCount() == 0) {
                showMessage("Error", "No record found");
                return;
            }
            db.execSQL("UPDATE student SET contact='" + contact + "' WHERE name='" + fullName + "';");
            showMessage("Success", "Record Updated");
            cleartext();
        });

        btDelete.setOnClickListener(view -> {
            String fullName = t1.getText().toString();
            Cursor c = db.rawQuery("SELECT * FROM student WHERE name='" + fullName + "'", null);
            if (c.getCount() == 0) {
                showMessage("Error", "No record found");
                return;
            }
            db.execSQL("DELETE FROM student WHERE name='" + fullName + "';");
            showMessage("Success", "Record Deleted");
            cleartext();
        });

        btDeleteAll.setOnClickListener(view -> {
            db.execSQL("DELETE FROM student;");
            showMessage("Deleted", "All records have been deleted");
            cleartext();
        });

        btReset.setOnClickListener(view -> cleartext());
    }

    public void showMessage(String title, String msg) {
        Builder builder = new Builder(this);
        builder.setCancelable(true);
        builder.setTitle(title);
        builder.setMessage(msg);
        builder.show();
    }

    public void cleartext() {
        t1.setText("");
        t2.setText("");
        t1.requestFocus();
    }
}
