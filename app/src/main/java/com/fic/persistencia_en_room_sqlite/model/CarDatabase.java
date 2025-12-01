package com.fic.persistencia_en_room_sqlite.model;


import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;


@Database(entities = {Car.class}, version = 2, exportSchema = false)
public abstract class CarDatabase extends  RoomDatabase{
    private static CarDatabase INSTANCE;
    public abstract CarDao carDao();

    public static synchronized CarDatabase getInstance(Context context){
        if(INSTANCE == null){
            INSTANCE = Room.databaseBuilder(
                    context.getApplicationContext(),
                    CarDatabase.class,
                    "car_database"
            ).fallbackToDestructiveMigration()
                    .allowMainThreadQueries()
                    .build();
        }

        return INSTANCE;
    }

}
