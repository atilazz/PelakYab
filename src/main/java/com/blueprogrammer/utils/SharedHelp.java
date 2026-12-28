package com.blueprogrammer.utils;


import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;

import com.blueprogrammer.pelakyab.BuildConfig;

public class SharedHelp {


    public static void setId(Activity acti, String ids) {
        SharedPreferences preferences = acti.getSharedPreferences(acti.getPackageName(), Context.MODE_PRIVATE);
        preferences.edit().putString("idAds", ids).apply();

    }
    public static String getId(Activity acti) {
        SharedPreferences preferences = acti.getSharedPreferences(acti.getPackageName(), Context.MODE_PRIVATE);
        return preferences.getString("idAds", "ad");

    }
    public static void restId(Activity acti) {
        SharedPreferences preferences = acti.getSharedPreferences(acti.getPackageName(), Context.MODE_PRIVATE);
        preferences.edit().putString("idAds", "ad1").apply();
    }
}

