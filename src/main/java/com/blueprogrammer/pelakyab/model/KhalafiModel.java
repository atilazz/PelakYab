package com.blueprogrammer.pelakyab.model;

import java.io.Serializable;

public class KhalafiModel implements Serializable {

    public static final String COLUMN_ID = "id";
    public static final String TABLE_NAME = "GozareshKhalafi";
    public static final String COLUMN_ID_FATHER = "idpar";
    String sharhTakhalof;
    public static final String SHARH_TAKHALOF = "sharhTakhalof";
    String noaTakhalof;
    public static final String NOA_TAKHALOF = "noaTakhalof";
    String kodeTakhalof;
    public static final String KOD_TAKHALOF = "kodeTakhalof";
    String mablaghTakhalof;
    public static final String MABLAGH_TAKHALOF = "mablaghTakhalof";
    String mahalTakhalof;
    public static final String MAHALE_TAKHALOF = "mahalTakhalof";
    String shahrTakhalof;
    public static final String SHAHRE_TAKHALOF = "shahrTakhalof";
    String tarikhTakhalof;
    public static final String TARIKHE_TAKHALOF = "tarikhTakhalof";
    String serialTakhalof;
    public static final String SERIAL_TAKHALOF = "serialTakhalof";
    String barcodeTakhalof;
    public static final String BARCODE_TAKHALOF = "barcodeTakhalof";
    String pelakTakhalof;
    public static final String PELAK_TAKHALOF = "pelakTakhalof";
    String shPardakhtTakhalof;
    public static final String SHOMAREPARDAKHT_TAKHALOF = "shPardakhtTakhalof";
    String shGhabzTakhalof;
    public static final String SHOMAREGHABZ_TAKHALOF = "shGhabzTakhalof";
    int id;
    int idFather;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdFather() {  return idFather;  }
    public void setIdFather(int idFather) { this.idFather = idFather; }
    public String getSharhTakhalof() {
        return sharhTakhalof;
    }

    public void setSharhTakhalof(String sharhTakhalof) {
        this.sharhTakhalof = sharhTakhalof;
    }

    public String getNoaTakhalof() {
        return noaTakhalof;
    }

    public void setNoaTakhalof(String noaTakhalof) {
        this.noaTakhalof = noaTakhalof;
    }

    public String getKodeTakhalof() {
        return kodeTakhalof;
    }

    public void setKodeTakhalof(String kodeTakhalof) {
        this.kodeTakhalof = kodeTakhalof;
    }

    public String getMablaghTakhalof() {
        return mablaghTakhalof;
    }

    public void setMablaghTakhalof(String mablaghTakhalof) {
        this.mablaghTakhalof = mablaghTakhalof;
    }

    public String getMahalTakhalof() {
        return mahalTakhalof;
    }

    public void setMahalTakhalof(String mahalTakhalof) {
        this.mahalTakhalof = mahalTakhalof;
    }

    public String getShahrTakhalof() {
        return shahrTakhalof;
    }

    public void setShahrTakhalof(String shahrTakhalof) {
        this.shahrTakhalof = shahrTakhalof;
    }

    public String getTarikhTakhalof() {
        return tarikhTakhalof;
    }

    public void setTarikhTakhalof(String tarikhTakhalof) {
        this.tarikhTakhalof = tarikhTakhalof;
    }

    public String getSerialTakhalof() {
        return serialTakhalof;
    }

    public void setSerialTakhalof(String serialTakhalof) {
        this.serialTakhalof = serialTakhalof;
    }

    public String getBarcodeTakhalof() {
        return barcodeTakhalof;
    }

    public void setBarcodeTakhalof(String barcodeTakhalof) {
        this.barcodeTakhalof = barcodeTakhalof;
    }

    public String getPelakTakhalof() {
        return pelakTakhalof;
    }

    public void setPelakTakhalof(String pelakTakhalof) {
        this.pelakTakhalof = pelakTakhalof;
    }

    public String getShPardakhtTakhalof() {
        return shPardakhtTakhalof;
    }

    public void setShPardakhtTakhalof(String shPardakhtTakhalof) {
        this.shPardakhtTakhalof = shPardakhtTakhalof;
    }

    public String getShGhabzTakhalof() {
        return shGhabzTakhalof;
    }

    public void setShGhabzTakhalof(String shGhabzTakhalof) {
        this.shGhabzTakhalof = shGhabzTakhalof;
    }




    // Create table SQL query
    public static final String CREATE_TABLE =
            "CREATE TABLE IF NOT EXISTS " + TABLE_NAME + "("
                    + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + COLUMN_ID_FATHER + " INTEGER ,"
                    + SHARH_TAKHALOF + " TEXT,"
                    + NOA_TAKHALOF + " TEXT,"
                    + KOD_TAKHALOF + " TEXT,"
                    + MABLAGH_TAKHALOF + " TEXT,"
                    + MAHALE_TAKHALOF + " TEXT,"
                    + SHAHRE_TAKHALOF + " TEXT,"
                    + TARIKHE_TAKHALOF + " TEXT,"
                    + SERIAL_TAKHALOF + " TEXT,"
                    + BARCODE_TAKHALOF + " TEXT,"
                    + PELAK_TAKHALOF + " TEXT,"
                    + SHOMAREPARDAKHT_TAKHALOF + " TEXT,"
                    + SHOMAREGHABZ_TAKHALOF + " TEXT"
                    + ")";
}
