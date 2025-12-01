package com.fic.persistencia_en_room_sqlite.controller;

import android.content.Context;
import android.util.Log;

import com.fic.persistencia_en_room_sqlite.model.Car;
import com.fic.persistencia_en_room_sqlite.model.CarDao;
import com.fic.persistencia_en_room_sqlite.model.CarDatabase;


import java.util.List;


public class CarController {
    private final CarDao carDao;
    public CarController(Context context){
        CarDatabase dataBase = CarDatabase.getInstance(context);
        carDao = dataBase.carDao();
    }


    public boolean addCar(String brand, String type, String modelOfCar) {
        try{
            Car car = new Car();
            car.brand=brand;
            car.type=type;
            car.modelOfCar=modelOfCar;

            carDao.insert(car);

            Log.i("CAR_SAVE", "EL carro se guardo correctamente");
            return true;
        } catch (Exception e) {
            Log.e("CAR_ERROR", e.getMessage());
            return false;
        }
    }
    //get all books
    public List<Car> getAllCar(){
        return carDao.getAllCar();
    }

    //update
    public void updateCar(Car car){
        carDao.update(car);
    }

    public void deleteCar(Car car){
        carDao.delete(car);
    }
}
