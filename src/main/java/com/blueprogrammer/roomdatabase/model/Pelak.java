package com.blueprogrammer.roomdatabase.model;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import org.jetbrains.annotations.NotNull;

//public class Pelak implements Serializable {
@Entity(tableName = "pelak")
public class Pelak {
    @ColumnInfo(name = "_id")
    @NotNull
    @PrimaryKey
    int id;
    @NotNull
    String Ostan;
    @NotNull
    String Shahr;
    @NotNull
    String Harf;
    @NotNull
    int Adad;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getOstan() {
        return Ostan;
    }

    public void setOstan(String ostan) {
        Ostan = ostan;
    }

    public String getShahr() {
        return Shahr;
    }

    public void setShahr(String shahr) {
        Shahr = shahr;
    }

    public String getHarf() {
        return Harf;
    }

    public void setHarf(String harf) {
        Harf = harf;
    }

    public int getAdad() {
        return Adad;
    }

    public void setAdad(int adad) {
        Adad = adad;
    }


}
