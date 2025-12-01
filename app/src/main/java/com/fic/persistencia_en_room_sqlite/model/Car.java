package com.fic.persistencia_en_room_sqlite.model;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "Car")
public class Car {
    @PrimaryKey(autoGenerate = true)
    public int id;

    @ColumnInfo(name = "brand")
    public String brand;

    @ColumnInfo(name = "type_car")
    public String type;

    @ColumnInfo(name = "model_of_car")
    public String modelOfCar;

}
