package com.example.dec28_2;

import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    Button btnDialog1, btnDialog2, btnDialog3, btnDialog4, btnDialog5;
    AlertDialog.Builder adb;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        btnDialog1 = findViewById(R.id.btnDialog1);
        btnDialog2 = findViewById(R.id.btnDialog2);
        btnDialog3 = findViewById(R.id.btnDialog3);
        btnDialog4 = findViewById(R.id.btnDialog4);
        btnDialog5 = findViewById(R.id.btnDialog5);
    }

    public void first(View view) {
        adb = new AlertDialog.Builder(this);
        adb.setTitle("Message");
        adb.setMessage("This is a message");

        AlertDialog ad = adb.create();
        ad.show();
    }

    public void second(View view) {
        adb = new AlertDialog.Builder(this);
        adb.setTitle("Message");
        adb.setMessage("This is a message");
        adb.setIcon(R.drawable.ic_launcher_foreground);

        AlertDialog ad = adb.create();
        ad.show();
    }

    public void third(View view) {
        adb = new AlertDialog.Builder(this);
        adb.setTitle("Message");
        adb.setMessage("This is a message");
        adb.setIcon(R.drawable.ic_launcher_foreground);

        adb.setPositiveButton("ok", (dialog, which) -> dialog.cancel());

        AlertDialog ad = adb.create();
        ad.show();
    }

    public void fourth(View view) {
        adb = new AlertDialog.Builder(this);
        adb.setTitle("Fourth example: random background color");
        adb.setMessage("This is a two button alert");
        adb.setIcon(R.drawable.ic_launcher_foreground);

        adb.setPositiveButton("Random Color", (dialog, which) -> {
            Random rnd = new Random();
            int color = Color.rgb(rnd.nextInt(256), rnd.nextInt(256), rnd.nextInt(256));
            findViewById(R.id.main).setBackgroundColor(color);
        });

        adb.setNegativeButton("Close", (dialog, which) -> dialog.cancel());

        AlertDialog ad = adb.create();
        ad.show();
    }

    public void fifth(View view) {
        adb = new AlertDialog.Builder(this);
        adb.setTitle("Fifth example: background & reset");
        adb.setMessage("This is a three button alert");
        adb.setIcon(R.drawable.ic_launcher_foreground);

        adb.setPositiveButton("Random Color", (dialog, which) -> {
            Random rnd = new Random();
            int color = Color.rgb(rnd.nextInt(256), rnd.nextInt(256), rnd.nextInt(256));
            findViewById(R.id.main).setBackgroundColor(color);
        });

        adb.setNeutralButton("Reset", (dialog, which) -> {
            findViewById(R.id.main).setBackground(null);
        });

        adb.setNegativeButton("Close", (dialog, which) -> dialog.cancel());

        AlertDialog ad = adb.create();
        ad.show();
    }
}
