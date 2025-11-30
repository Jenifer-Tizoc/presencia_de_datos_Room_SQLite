package com.fic.persistencia_en_room_sqlite.model;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "Cars")
public class Car {
    @PrimaryKey(autoGenerate = true)
    public int id;

    @ColumnInfo(name = "brand")
    public String brand;

    @ColumnInfo(name = "type")
    public String type;

}
