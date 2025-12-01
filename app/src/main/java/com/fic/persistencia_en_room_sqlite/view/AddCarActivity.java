package com.fic.persistencia_en_room_sqlite.view;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.fic.persistencia_en_room_sqlite.R;
import com.fic.persistencia_en_room_sqlite.controller.CarController;

public class AddCarActivity extends AppCompatActivity {
    private EditText etBrand;
    private EditText etTypeCar;
    private EditText etModelOfCar;
    private Button btnSave;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_car);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        initViews();

        btnSave.setOnClickListener(view -> {
            String brand = etBrand.getText().toString();
            String type = etTypeCar.getText().toString();
            String modelOfCar = etModelOfCar.getText().toString();
            saveCar(brand,type,modelOfCar);
        });

    }

    private void saveCar(String brand, String type, String modelOfCar){
        CarController carController = new CarController(this);
        boolean result = carController.addCar(brand,type,modelOfCar);

        if(result){
            Toast.makeText(this,"Carro guardado correctamente", Toast.LENGTH_SHORT).show();
            clearForm();
            showCarActivity();
        }else{
            Toast.makeText(this, "Error al guardar", Toast.LENGTH_SHORT).show();

        }
    }

    private void showCarActivity(){
        Intent intent =  new Intent(AddCarActivity.this, CarActivity.class);
        startActivity(intent);
    }

    private void clearForm(){
        etBrand.setText("");
        etTypeCar.setText("");
        etModelOfCar.setText("");
    }

    private void initViews(){
        etBrand = findViewById(R.id.etBrand);
        etTypeCar = findViewById(R.id.etTypeCar);
        etModelOfCar = findViewById(R.id.etModelOfCar);
        btnSave = findViewById(R.id.btnSave);
    }

}