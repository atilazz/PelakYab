package com.blueprogrammer.pelakyab.model;


public class MechanicItem
{
    private boolean isLastSeen;
    private int row;
    private String title;
    private int type;
    
    public MechanicItem() {
        super();
    }
    
    public MechanicItem(final int row, final String title, final int type, final boolean isLastSeen) {
        super();
        this.row = row;
        this.title = title;
        this.type = type;
        this.isLastSeen = isLastSeen;
    }
    
    public int getRow() {
        return this.row;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public int getType() {
        return this.type;
    }
    
    public boolean isLastSeen() {
        return this.isLastSeen;
    }
    
    public void setLastSeen(final boolean isLastSeen) {
        this.isLastSeen = isLastSeen;
    }
    
    public void setType(final int type) {
        this.type = type;
    }
}




