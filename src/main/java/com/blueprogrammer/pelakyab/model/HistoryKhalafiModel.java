package com.blueprogrammer.pelakyab.model;

import java.util.ArrayList;
import java.util.List;

public class HistoryKhalafiModel {

    public static final List<HistoryKhalafiModel> ITEMS = new ArrayList<>();

    public static final String TABLE_NAME = "HistoryKhalafi";
    int id;
    public static final String ID = "id";
    int fatherId;
    public static final String FATHER_ID = "fatherId";
    String majmoeGheimat;
    public static final String MAJMOE = "majmoeGheimat";
    String tedadeKol;
    public static final String TEDAD_KOL = "tedadeKol";
    String tarikhZakhire;
    public static final String TARIKHE_ZAKHIRE = "tarikhZakhire";
    String pelak;
    public static final String PELAK = "pelak";
    String tarikhUpdateRahvar;
    public static final String TARIKHE_RAHVAR = "tarikhUpdateRahvar";
    public String timestamp;
    public static final String COLUMN_TIMESTAMP = "timestamp";

    public int getFatherId() {
        return fatherId;
    }

    public void setFatherId(int fatherId) {
        this.fatherId = fatherId;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public String getMajmoeGheimat() {
        return majmoeGheimat;
    }

    public void setMajmoeGheimat(String majmoeGheimat) {
        this.majmoeGheimat = majmoeGheimat;
    }

    public String getTedadeKol() {
        return tedadeKol;
    }

    public void setTedadeKol(String tedadeKol) {
        this.tedadeKol = tedadeKol;
    }

    public String getTarikhZakhire() {
        return tarikhZakhire;
    }

    public void setTarikhZakhire(String tarikhZakhire) {
        this.tarikhZakhire = tarikhZakhire;
    }

    public String getPelak() {
        return pelak;
    }

    public void setPelak(String pelak) {
        this.pelak = pelak;
    }

    public String getTarikhUpdateRahvar() {
        return tarikhUpdateRahvar;
    }

    public void setTarikhUpdateRahvar(String tarikhUpdateRahvar) {
        this.tarikhUpdateRahvar = tarikhUpdateRahvar;
    }

    // Create table SQL query
    public static final String CREATE_TABLE =
            "CREATE TABLE IF NOT EXISTS " + TABLE_NAME + "("
                    + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + FATHER_ID + " INTEGER DEFAULT 0,"
                    + MAJMOE + " TEXT,"
                    + TEDAD_KOL + " TEXT,"
                    + TARIKHE_ZAKHIRE + " TEXT,"
                    + PELAK + " TEXT,"
                    + TARIKHE_RAHVAR + " TEXT,"
                    + COLUMN_TIMESTAMP + " DATETIME DEFAULT CURRENT_TIMESTAMP"
                    + ")";

}
