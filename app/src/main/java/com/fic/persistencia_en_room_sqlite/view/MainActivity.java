package com.fic.persistencia_en_room_sqlite.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.fic.persistencia_en_room_sqlite.R;

public class MainActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btnAddCar).setOnClickListener(v -> {
            startActivity(new Intent(this, AddCarActivity.class));
        });
        findViewById(R.id.btnViewCars).setOnClickListener(v -> {
            startActivity(new Intent(this, CarActivity.class));
        });
    }
}
