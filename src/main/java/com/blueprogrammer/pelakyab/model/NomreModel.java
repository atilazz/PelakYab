package com.blueprogrammer.pelakyab.model;

public class NomreModel {

    public static final String TABLE_NAME = "NomreManfi";
    int id;
    public static final String ID = "id";
    int fatherId;
    public static final String FATHER_ID = "fatherId";
    String shomareGovahiname;
    public static final String SHOMARE_GOVAHI = "shomareGovahiname";
    String tedadNomreManfi;
    public static final String TEDAD_NOMRE = "tedadNomreManfi";
    String tedadTakhalof;
    public static final String TEDAD_TAKHALOF = "tedadTakhalof";
    String tarikhZakhire;
    public static final String TARIKHE_ZAKHIRE = "tarikhZakhire";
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
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public static String getID() {
        return ID;
    }

    public String getShomareGovahiname() {
        return shomareGovahiname;
    }

    public void setShomareGovahiname(String shomareGovahiname) {
        this.shomareGovahiname = shomareGovahiname;
    }

    public String getTedadNomreManfi() {
        return tedadNomreManfi;
    }

    public void setTedadNomreManfi(String tedadNomreManfi) {
        this.tedadNomreManfi = tedadNomreManfi;
    }

    public String getTedadTakhalof() {
        return tedadTakhalof;
    }

    public void setTedadTakhalof(String tedadTakhalof) {
        this.tedadTakhalof = tedadTakhalof;
    }

    public String getTarikhZakhire() {
        return tarikhZakhire;
    }

    public void setTarikhZakhire(String tarikhZakhire) {
        this.tarikhZakhire = tarikhZakhire;
    }

    public String getTarikhUpdateRahvar() {
        return tarikhUpdateRahvar;
    }

    public void setTarikhUpdateRahvar(String tarikhUpdateRahvar) {
        this.tarikhUpdateRahvar = tarikhUpdateRahvar;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }


        // Create table SQL query
    public static final String CREATE_TABLE =
            "CREATE TABLE IF NOT EXISTS " + TABLE_NAME + "("
                    + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + SHOMARE_GOVAHI + " TEXT,"
                    + FATHER_ID + " INTEGER DEFAULT 0,"
                    + TEDAD_NOMRE + " TEXT,"
                    + TEDAD_TAKHALOF + " TEXT,"
                    + TARIKHE_ZAKHIRE + " TEXT,"
                    + TARIKHE_RAHVAR + " TEXT,"
                    + COLUMN_TIMESTAMP + " DATETIME DEFAULT CURRENT_TIMESTAMP"
                    + ")";
}
