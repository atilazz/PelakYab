package com.blueprogrammer.pelakyab.model;




public class CityHarf {
	 
    //private variables

    String Harf;
    String Ostan;
    String Shahr;
    
 
    // Empty constructor
    public CityHarf(){
 
    }
    // constructor

    public CityHarf(String harf ,String shahr, String ostan){
      
        this.Harf = harf;
        this.Shahr = shahr;
        this.Ostan = ostan;
    }
    

 
    // getting name
    public String getHarf(){
        return this.Harf;
    }
    public void setHarf(String harf){
        this.Harf = harf;
    }
 
    // setting name
  
    //getting  shahr
    public String getShahr(){
        return this.Shahr;
    }
    public void setShahr(String shahr){
        this.Shahr = shahr;
    }
  //getting ostan
    public String getOstan(){
        return this.Ostan;
    }
    public void setOstan(String Ostan){
    	this.Ostan = Ostan;
    }
 
    
}
 