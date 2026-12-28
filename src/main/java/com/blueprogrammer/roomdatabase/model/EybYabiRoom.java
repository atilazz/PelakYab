package com.blueprogrammer.roomdatabase.model;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import org.jetbrains.annotations.NotNull;

@Entity(tableName = "EybYabi")
public class EybYabiRoom {
    @ColumnInfo(name = "_id")
    @PrimaryKey
    int id;
    @NotNull
    String Eyb;
    @NotNull
    String Raf;
}