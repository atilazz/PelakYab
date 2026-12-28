package com.blueprogrammer.utils;

import android.content.Context;
import android.content.SharedPreferences;

import com.blueprogrammer.pelakyab.BuildConfig;

public class SharedHelper {

    private static String FRAGMANETBAC= "fragmentname";


    public static void setBackFragName(Context cnx, String fragmentName){
        SharedPreferences pres = cnx.getSharedPreferences(
                cnx.getPackageName(), Context.MODE_PRIVATE);
        pres.edit().putString(FRAGMANETBAC, fragmentName).apply();

    }
    public static String getBackFragName(Context cnx){
        SharedPreferences pres = cnx.getSharedPreferences(
                cnx.getPackageName(), Context.MODE_PRIVATE);
        String s = pres.getString(FRAGMANETBAC, "");
        setBackFragName(cnx, "");
        return s;

    }

}
