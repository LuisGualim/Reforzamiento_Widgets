package com.lg.relojcalendariointents;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnReloj = findViewById(R.id.btnReloj);
        Button btnCalendario = findViewById(R.id.btnCalendario);
        Button btnIntents = findViewById(R.id.btnIntents);

        btnReloj.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, RelojActivity.class))
        );

        btnCalendario.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, CalenadarioActivity.class))
        );

        btnIntents.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, IntentsActivity.class))
        );
    }
}