package com.blueprogrammer.roomdatabase;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.blueprogrammer.roomdatabase.model.EybYabiRoom;
import com.blueprogrammer.roomdatabase.model.Motor;
import com.blueprogrammer.roomdatabase.model.Pelak;
import com.blueprogrammer.roomdatabase.model.TblTakhlof;
import com.blueprogrammer.roomdatabase.model.YadavarServiceRoom;

@Database(entities = {Pelak.class, Motor.class, YadavarServiceRoom.class, TblTakhlof.class,  EybYabiRoom.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    public abstract AppDataAccess showDao() ;
    private static AppDatabase appDatabase;
        public  synchronized static AppDatabase getInstance(Context context) {
            if (appDatabase == null) {
                appDatabase = Room.databaseBuilder(context.getApplicationContext(), AppDatabase.class, "appDB")
                        .createFromAsset("plkDB")
                        .addMigrations(MIGRATION_1_2)
                        .build();
            }
            return appDatabase;

    }
    public AppDatabase getAppDatabase() {
        return appDatabase;
    }

    static final Migration MIGRATION_1_2 = new Migration(1, 2) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            // Room uses an own database hash to uniquely identify the database
            // Since version 1 does not use Room, it doesn't have the database hash associated.
            // By implementing a Migration class, we're telling Room that it should use the data
            // from version 1 to version 2.
            // If no migration is provided, then the tables will be dropped and recreated.
            // Since we didn't alter the table, there's nothing else to do here.
        }
    };
    /*private static AppDatabase buildDatabase(final Context context) {
        return Room.databaseBuilder(context.getApplicationContext(),
                AppDatabase.class,
                "myAppiy")
                .allowMainThreadQueries()
                .build();
    }*/
}