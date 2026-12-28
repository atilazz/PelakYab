package com.blueprogrammer.roomdatabase.model;


import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import org.jetbrains.annotations.NotNull;

@Entity(tableName = "YadavarServ")
public class YadavarServiceRoom {
    @NotNull
    @ColumnInfo(name = "Id")
    @PrimaryKey
    int id;
    String Title;
    String Important;
    String lastServiceKm;
    String nextServiceKm;
    String nextServiceMonth;
    String yadavarDate;
    @NotNull
    @ColumnInfo(name = "active", defaultValue = "0")
    int active;
    String random;

}
