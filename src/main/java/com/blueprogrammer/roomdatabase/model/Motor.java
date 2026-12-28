package com.blueprogrammer.roomdatabase.model;


import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import org.jetbrains.annotations.NotNull;

@Entity(tableName = "motor")
public class Motor {
    @ColumnInfo(name = "_id")
    @PrimaryKey
    @NotNull
    int _id;
    @NotNull
    String Ostan;
    @NotNull
    String Adad;
}
