package com.blueprogrammer.pelakyab.model;

public class ResponseModel {




    boolean stutus = false;
    String response = "";
    public ResponseModel(boolean stutu, String respons){
        this.response = respons;
        this.stutus = stutu;
    }
    public ResponseModel(){
        this.response = "";
        this.stutus = false;
    }

    public boolean isStutus() {
        return stutus;
    }

    public void setStutus(boolean stutus) {
        this.stutus = stutus;
    }

    public String getResponse() {
        return response;
    }

    public void setResponse(String response) {
        this.response = response;
    }
}
