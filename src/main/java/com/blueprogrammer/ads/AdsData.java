package com.blueprogrammer.ads;
public class AdsData {
	 
    //private variables
    
    String _Address ;
    String _TYPE;
    String _CLICK;
    String _TIME;
    
    
 
    // Empty constructor
    public AdsData(){
 
    }
    // constructor

    public AdsData(String Address , String TYPE, String click, String times){
      
        this._Address = Address;
        this._CLICK = click;
        this._TYPE= TYPE;
        this._TIME= times;
    }
    

 
    // getting and setting Address
    public String getAddress(){
        return this._Address;
    }
    public void setAddress(String Address){
        this._Address = Address;
    }
    // getting and setting click
    public String getClick(){
        return this._CLICK;
    }
    public void setClick(String click){
        this._CLICK = click;
    }
 // getting and setting Time
    public String getTime(){
        return this._TIME;
    }
    public void setTime(String times){
        this._TIME = times;
    }
 
    
  
    //getting TYPE
    public String getTYPE(){
        return this._TYPE;
    }
    public void setTYPE(String TYPE){
    	this._TYPE = TYPE;
    }
 
    
}
 