package com.blueprogrammer.roomdatabase;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Query;


import com.blueprogrammer.pelakyab.model.CityHarf;
import com.blueprogrammer.pelakyab.model.EybInfo;
import com.blueprogrammer.pelakyab.model.JarayemData;
import com.blueprogrammer.pelakyab.model.YadAvarInfo;
import com.blueprogrammer.roomdatabase.model.Pelak;

import java.util.List;

@Dao
public interface AppDataAccess {

    /*@Insert(onConflict = OnConflictStrategy.IGNORE)
    void insertSingleApp (AllData app);*/
    /*@Insert (onConflict = OnConflictStrategy.IGNORE)
    void insertMultipleApps (List<AllData> appList);
    @Query("SELECT * FROM AllData WHERE id = :movieId")
    AllData fetchAppById (int movieId);*/
    //@Query("SELECT DISTINCT Ostan FROM pelak")
    //@Query("SELECT DISTINCT Ostan, Adad FROM pelak  UNION SELECT DISTINCT Ostan, Adad FROM pelak where Ostan in (SELECT DISTINCT Ostan FROM pelak) ORDER BY  Ostan")

    @Query("SELECT DISTINCT Ostan FROM pelak")
    LiveData<List<String>> getAllOstanData();
    @Query("SELECT DISTINCT Adad FROM pelak where Ostan = :ostan")
    LiveData<List<Integer>> getAdadOstan(String ostan);
    @Query("SELECT DISTINCT Adad FROM pelak where Ostan = :ostan")
    List<Integer> getAdadOstans(String ostan);
    @Query("SELECT Harf,Shahr,Ostan FROM pelak where Adad= :adad")
    LiveData<List<CityHarf>> getAllCityDataArray(int adad);
    @Query("SELECT Harf,Shahr FROM pelak where Adad= :adad and Ostan= :Ost")
    LiveData<List<CityHarf>> getAllCityDataArraySearch(int adad, String Ost);
    @Query("SELECT Ostan FROM motor where Adad like :adad")
    LiveData<String> getMotorPelakOstan(String  adad);
    @Query("SELECT DISTINCT Ostan FROM pelak WHERE Adad= :adad")
    String getOstan(int adad);

    //EYB YABi/

    @Query("SELECT _id, Eyb FROM EybYabi ORDER BY Eyb")
    LiveData<List<EybInfo>> getEybDataList();
    @Query("SELECT _id, Eyb, Raf FROM EybYabi where _id = :id")
    LiveData<List<EybInfo>>  getEybDataWithId(int id);
    @Query("SELECT _id, Eyb FROM EybYabi where (Eyb like :name ) LIMIT 40")
    LiveData<List<EybInfo>> getEybDataWithLike(String name);
    /*@Query("SELECT * FROM pelak WHERE Adad = :Adad")
    List<Pelak> fetchAppByFav ();*/


    /*tblTakhalof*/
    @Query("SELECT * FROM tblTakhalof")
    LiveData<List<JarayemData>> getJarayem();
    //'%" + name + "%'
    @Query("SELECT * FROM tblTakhalof where (Title like  :name)")
    LiveData<List<JarayemData>> getJarayemWithlike(String name);


   /* *//*Vehicle TBL*//*
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    void insertCar (CarInfo car);
    *//* update with primary key*//*
    @Update(onConflict = OnConflictStrategy.IGNORE)
    void updateCar (CarInfo car);
    @Query("SELECT * FROM Vehicle where _id= :id")
    List<CarInfo> getAllCarDataArray(int id);*/


    /* YadAvar */
    @Query("UPDATE YadavarServ SET active=0 where id= :idd")
    void updateYadavar(int idd);
    @Query("SELECT * FROM YadavarServ where random= :random  and active=1")
    YadAvarInfo getYavadar(String random);
    @Query("SELECT * FROM YadavarServ where id= :id")
    LiveData<YadAvarInfo> getYavadarWithID(int id);
    @Query("SELECT * FROM YadavarServ where active=1")
    LiveData<List<YadAvarInfo>> getAllYavadar();
    @Query("UPDATE YadavarServ SET yadavarDate= :dateString where random= :yadavarrandom ")
    void updateYadavarWithRandome(String dateString, String yadavarrandom);
    @Query("SELECT Title FROM YadavarServ where active=0")
    LiveData<List<String>> getServices();
    @Query("Insert into YadavarServ (Title) VALUES(:data)")
    void insertYadAvarTitle(String data);
    @Query("UPDATE  YadavarServ SET "
            +"lastServiceKm= :input_km_asl"
            +", nextServiceKm= :inputkm"
            +", nextServiceMonth= :inputmah"
            +", yadavarDate= :yadavarDateString"
            +", active=1 , random = :randomString where Title= :title")
    void updateYadavar(String input_km_asl,String inputkm, String inputmah, String yadavarDateString, String randomString, String title);






    /*@Update(onConflict = OnConflictStrategy.IGNORE)
    void updateApp (AllData data);*/
    /*@Delete
    void deleteMovie (AllData movies);*/
    /*@Query("DELETE FROM AllData")
    void deleteAll();*/
}
