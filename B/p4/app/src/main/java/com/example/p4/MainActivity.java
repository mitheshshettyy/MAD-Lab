package com.example.p4;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText ed1, ed2, ed3;
    Button b1, b2;
    TextView t1;
    SQLiteDatabase db;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ed1 = findViewById(R.id.editTextText);   // name
        ed2 = findViewById(R.id.editTextText2);  // age
        ed3 = findViewById(R.id.editTextText3);  // address

        t1 = findViewById(R.id.textView);

        b1 = findViewById(R.id.button);   // insert
        b2 = findViewById(R.id.button2);  // display

        // Insert button
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String name, age, address;

                name = ed1.getText().toString();
                age = ed2.getText().toString();
                address = ed3.getText().toString();

                try {
                    db = MainActivity.this.openOrCreateDatabase(
                            "sample", MODE_PRIVATE, null);

                    db.execSQL("CREATE TABLE IF NOT EXISTS TEST(name varchar(20), age varchar(20), address varchar(20));");

                    Toast.makeText(MainActivity.this,
                            "Table created successfully",
                            Toast.LENGTH_LONG).show();

                    db.execSQL(
                            "INSERT INTO TEST VALUES(?, ?, ?);",
                            new Object[]{name, age, address}
                    );

                    Toast.makeText(MainActivity.this,
                            "Data successfully added",
                            Toast.LENGTH_LONG).show();

                } catch (SQLiteException e) {
                    Toast.makeText(MainActivity.this,
                            "Could not insert data",
                            Toast.LENGTH_LONG).show();
                } finally {
                    if (db != null)
                        db.close();
                }
            }
        });

        // Display button
        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                try {
                    db = MainActivity.this.openOrCreateDatabase(
                            "sample", MODE_PRIVATE, null);

                    db.execSQL("CREATE TABLE IF NOT EXISTS TEST(name varchar(20), age varchar(20), address varchar(20));");

                    String a;
                    a = "Name\tAge\tAddress\n";

                    Cursor c = db.rawQuery("SELECT * FROM TEST", null);

                    if (c.moveToFirst()) {
                        do {
                            String name = c.getString(
                                    c.getColumnIndexOrThrow("name"));

                            String age = c.getString(
                                    c.getColumnIndexOrThrow("age"));

                            String address = c.getString(
                                    c.getColumnIndexOrThrow("address"));

                            a = a + name + "\t" + age + "\t" + address + "\n";

                        } while (c.moveToNext());
                    }

                    c.close();

                    t1.setText(a);

                } catch (SQLiteException e) {
                    Toast.makeText(MainActivity.this,
                            "Could not display data",
                            Toast.LENGTH_LONG).show();
                } finally {
                    if (db != null)
                        db.close();
                }
            }
        });
    }
}