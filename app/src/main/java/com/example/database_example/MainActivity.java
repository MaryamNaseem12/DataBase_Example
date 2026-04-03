package com.example.database_example;

import androidx.appcompat.app.AppCompatActivity;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        MyDBHelper dbHelper = new MyDBHelper(this);

        // 2️⃣ Open database
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        // 3️⃣ Insert data
        ContentValues values = new ContentValues();
        values.put("name", "Ali");
        values.put("phone_no", "03001234567");

        long rowId = db.insert("contacts", null, values);

        if (rowId != -1) {
            Toast.makeText(this, "Data Inserted Successfully", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Insert Failed", Toast.LENGTH_SHORT).show();
        }
    }
}
