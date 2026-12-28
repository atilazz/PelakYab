package com.blueprogrammer.pelakyab.model;




public class MotorPelak {

    //private variables

    String Adad;
    String Ostan;


    // Empty constructor
    public MotorPelak(){

    }
    // constructor

    public MotorPelak(String harf , String ostan){
      
        this.Adad = harf;
        this.Ostan = ostan;
    }
    

 
    // getting name
    public String getHarf(){
        return this.Adad;
    }
    public void setHarf(String harf){
        this.Adad = harf;
    }
 
    // setting name
  
    //getting  shahr
  //getting ostan
    public String getOstan(){
        return this.Ostan;
    }
    public void setOstan(String Ostan){
    	this.Ostan = Ostan;
    }
 
    
}
 