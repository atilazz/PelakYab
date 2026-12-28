package com.blueprogrammer.pelakyab.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ListNomreModel implements Serializable {
    transient List<NomreModel> listNomre ;

    public List<NomreModel> getListNomre() {
        return listNomre;
    }

    public void setListNomre(List<NomreModel> listKhalafi) {
        this.listNomre = listKhalafi;
    }
    public void setNomre(NomreModel nomreM) {
        if(this.listNomre!=null)
            this.listNomre.add(nomreM);
        else
        {
            this.listNomre =  new ArrayList<>();
            this.listNomre.add(nomreM);
        }
    }
}
