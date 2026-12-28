package com.blueprogrammer.pelakyab.model;

public class CoockieModel {
    String Name;
    String Value;
    String NameValue;


    public CoockieModel setCoockie(String name, String value) {
        CoockieModel temp = new CoockieModel();
        temp.setName(name);
        temp.setValue(value);
        temp.setNameValue(name, value);
        return temp;
    }
    public String getName() {
        return Name;
    }
    public void setNameValue(String name, String value) {
        NameValue = name+"="+value;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getValue() {
        return Value;
    }

    public void setValue(String value) {
        Value = value;
    }
}
