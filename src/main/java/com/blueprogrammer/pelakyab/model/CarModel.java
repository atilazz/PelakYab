package com.blueprogrammer.pelakyab.model;

import java.io.Serializable;

public class CarModel implements Serializable {
    public CarModel(String name){
        this.setName(name);
    }
    public CarModel(){

    }
    public static final String TABLE_NAME = "CarTbl";
    int id;
    public static final String ID = "id";
    String Name;
    public static final String NAME = "Name";
    String shMotor;
    public static final String SHMOTOR = "shMotor";
    String shShasi;
    public static final String SHSHASI = "shShasi";
    String shVin;
    public static final String SHVIN = "shVin";
    String shMeli;
    public static final String SHOMAREMELI = "shMeli";
    String pelak;
    public static final String PELAK = "pelak";
    String shGovahi;
    public static final String SHGOVAHINAME = "shGovahi";
    String shBarcode;
    public static final String SHBARCODE = "shBarcode";
    String typeSokht1;
    public static final String TYPESOKHT1 = "typeSokht1";
    String typeSokht2;
    public static final String TYPESOKHT2 = "typeSokht2";
    int zarfiatBak1;
    public static final String ZARFIATBAK1 = "zarfiatBak1";
    int zarfiatBak2;
    public static final String ZARFIATBAK2 = "zarfiatBak2";
    int doganeSoz;
    public static final String DOGANESOZ = "doganeSoz";
    String shBime;
    public static final String SHBIME = "shBime";
    String tozihat;
    public static final String TOZIHAT = "tozihat";
    String ax;
    public static final String AX = "ax";
    public String timestamp;
    public static final String COLUMN_TIMESTAMP = "timestamp";

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getShMotor() {
        return shMotor;
    }

    public void setShMotor(String shMotor) {
        this.shMotor = shMotor;
    }

    public String getShShasi() {
        return shShasi;
    }

    public void setShShasi(String shShasi) {
        this.shShasi = shShasi;
    }

    public String getShVin() {
        return shVin;
    }

    public void setShVin(String shVin) {
        this.shVin = shVin;
    }

    public String getShMeli() {
        return shMeli;
    }

    public void setShMeli(String shMeli) {
        this.shMeli = shMeli;
    }

    public String getPelak() {
        return pelak;
    }

    public void setPelak(String pelak) {
        this.pelak = pelak;
    }

    public String getShGovahi() {
        return shGovahi;
    }

    public void setShGovahi(String shGovahi) {
        this.shGovahi = shGovahi;
    }

    public String getShBarcode() {
        return shBarcode;
    }

    public void setShBarcode(String shBarcode) {
        this.shBarcode = shBarcode;
    }

    public String getTypeSokht1() {
        return typeSokht1;
    }

    public void setTypeSokht1(String typeSokht1) {
        this.typeSokht1 = typeSokht1;
    }

    public String getTypeSokht2() {
        return typeSokht2;
    }

    public void setTypeSokht2(String typeSokht2) {
        this.typeSokht2 = typeSokht2;
    }

    public int getZarfiatBak1() {
        return zarfiatBak1;
    }

    public void setZarfiatBak1(int zarfiatBak1) {
        this.zarfiatBak1 = zarfiatBak1;
    }

    public int getZarfiatBak2() {
        return zarfiatBak2;
    }

    public void setZarfiatBak2(int zarfiatBak2) {
        this.zarfiatBak2 = zarfiatBak2;
    }

    public int getDoganeSoz() {
        return doganeSoz;
    }

    public void setDoganeSoz(int doganeSoz) {
        this.doganeSoz = doganeSoz;
    }

    public String getShBime() {
        return shBime;
    }

    public void setShBime(String shBime) {
        this.shBime = shBime;
    }

    public String getTozihat() {
        return tozihat;
    }

    public void setTozihat(String tozihat) {
        this.tozihat = tozihat;
    }

    public String getAx() {
        return ax;
    }

    public void setAx(String ax) {
        this.ax = ax;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public static final String CREATE_TABLE =
            "CREATE TABLE IF NOT EXISTS " + TABLE_NAME + "("
                    + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + NAME + " TEXT,"
                    + PELAK + " TEXT,"
                    + SHMOTOR + " TEXT,"
                    + SHSHASI+ " TEXT,"
                    + SHVIN+ " TEXT,"
                    + SHGOVAHINAME+ " TEXT,"
                    + SHBARCODE+ " TEXT,"
                    + SHOMAREMELI + " TEXT,"
                    + TYPESOKHT1 + " TEXT,"
                    + TYPESOKHT2 + " TEXT,"
                    + ZARFIATBAK1 + " INTEGER,"
                    + ZARFIATBAK2 + " INTEGER,"
                    + DOGANESOZ + " INTEGER,"
                    + SHBIME + " TEXT,"
                    + TOZIHAT + " TEXT,"
                    + AX + " TEXT,"
                    + COLUMN_TIMESTAMP + " DATETIME DEFAULT CURRENT_TIMESTAMP"
                    + ")";
}
