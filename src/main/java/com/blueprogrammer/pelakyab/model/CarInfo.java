package com.blueprogrammer.pelakyab.model;




public class CarInfo {


    public String _id;
    public String Name;
    public String Pelak;
    public String shShasi;
    public String shMotor;
    public String shVin;
    public String shGovahi;
    public String shBarcode;
    public String shMeli;

    public CarInfo(String _id, String name, String pelak, String shShasi, String shMotor, String shVin, String shGovahi, String shBarcode, String shMeli) {
        this._id = _id;
        this.Name = name;
        this.Pelak = pelak;
        this.shShasi = shShasi;
        this.shMotor = shMotor;
        this.shVin = shVin;
        this.shGovahi = shGovahi;
        this.shBarcode = shBarcode;
        this.shMeli = shMeli;
    }
    public CarInfo(){}

    public static final String ID = "";

}

