package com.blueprogrammer.roomdatabase.model;


import androidx.room.Entity;
import androidx.room.PrimaryKey;

import org.jetbrains.annotations.NotNull;

@Entity(tableName = "tblTakhalof")
public class TblTakhlof {
    @PrimaryKey
    @NotNull
    int Id;

    String Title;
    String BigShahr;
    String Dgshahr;
    String Rosta;
    int ShCode;


}
