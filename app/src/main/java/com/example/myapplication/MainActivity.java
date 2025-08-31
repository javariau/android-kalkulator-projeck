package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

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

    }

    public void nilai(View view){
        final EditText a = findViewById(R.id.angka1);
        final EditText b = findViewById(R.id.angka2);
        final TextView hasil = findViewById(R.id.hasil);


        int nilaiA = Integer.parseInt(a.getText().toString());
        int nilaib = Integer.parseInt(b.getText().toString());
        int c = nilaiA + nilaib;

        hasil.setText("hasil:"+c);


    }

    public void bagi(View view){
        final EditText a = findViewById(R.id.angka1);
        final EditText b = findViewById(R.id.angka2);
        final TextView hasil = findViewById(R.id.hasil);


        int nilaiA = Integer.parseInt(a.getText().toString());
        int nilaib = Integer.parseInt(b.getText().toString());
        int c = nilaiA / nilaib;

        hasil.setText("hasil:"+c);
    }
}