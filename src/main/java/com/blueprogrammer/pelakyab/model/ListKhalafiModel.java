package com.blueprogrammer.pelakyab.model;

import java.io.Serializable;
import java.util.List;

public class ListKhalafiModel implements Serializable {
    List<KhalafiModel> listKhalafi;
    transient HistoryKhalafiModel listhHistory;

    public List<KhalafiModel> getListKhalafi() {
        return listKhalafi;
    }
    public HistoryKhalafiModel getListHistory() {
        return listhHistory;
    }
    public void setListKhalafi(List<KhalafiModel> listKhalafi) {
        this.listKhalafi = listKhalafi;
    }
    public void setListhHistory(HistoryKhalafiModel listHist) {this.listhHistory = listHist; }
}
