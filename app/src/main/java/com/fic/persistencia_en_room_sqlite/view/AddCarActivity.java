package com.fic.persistencia_en_room_sqlite.view;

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

        btnSave.setOnClickListener(view ->{
            String brand = etBrand.getText().toString();
            String type = etTypeCar.getText().toString();
            saveCar(brand,type);

        });

    }

    private void saveCar(String brand, String type) {
        CarController carController = new CarController(this);
        boolean results = carController.addCar(brand,type);
        if(results){
            Toast.makeText(this, "Carro guardado correctamente", Toast.LENGTH_SHORT).show();
            etBrand.setText("");
            etTypeCar.setText("");
        } else {
            Toast.makeText(this, "Error al guardar", Toast.LENGTH_SHORT).show();
        }
    }
}