package com.blueprogrammer.pelakyab.model;




public class AdsDataType {
	 
    //private variables
    
    int _DRWAABLE ;
    String _ADDRESS;
    int _COLOR ;
    
 
    // Empty constructor
    public AdsDataType(){
 
    }
    // constructor

    public AdsDataType(int draw ,String Address){
      
        this._DRWAABLE = draw;
        this._ADDRESS = Address;
    }
    

 
    // getting Drawable
    public int getDrawable(){
        return this._DRWAABLE;
    }
    public void setDrawable(int draw){
        this._DRWAABLE = draw;
    }
 
  
    //getting  address
    public String getAddress(){
        return this._ADDRESS;
    }
    public void setAddress(String Address){
        this._ADDRESS = Address;
    }
  
    //getting  color
    public int getColor(){
        return this._COLOR;
    }
    public void setColor(int color){
        this._COLOR = color;
    }
    
}
 