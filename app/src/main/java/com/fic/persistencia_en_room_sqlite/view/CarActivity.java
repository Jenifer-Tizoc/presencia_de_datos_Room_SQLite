package com.fic.persistencia_en_room_sqlite.view;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.fic.persistencia_en_room_sqlite.R;
import com.fic.persistencia_en_room_sqlite.controller.CarController;
import com.fic.persistencia_en_room_sqlite.model.Car;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class CarActivity extends AppCompatActivity {

    private CarAdapter carAdapter;
    private  CarController carController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_car);

        RecyclerView recyclerViewCars = findViewById(R.id.rvCar);
        recyclerViewCars.setLayoutManager(new LinearLayoutManager(this));

        carAdapter = new CarAdapter();
        recyclerViewCars.setAdapter(carAdapter);

        carController = new CarController(this);
        List<Car> cars = carController.getAllCar();
        carAdapter.setData(cars);

        FloatingActionButton fabAddCar = findViewById(R.id.fabAddCar);

        fabAddCar.setOnClickListener(view -> {
            startActivity(new Intent(CarActivity.this, AddCarActivity.class));
        });

    }

    private void showAddCarActivity(){
        Intent intent = new Intent(CarActivity.this,AddCarActivity.class);
        startActivity(intent);
    }
}