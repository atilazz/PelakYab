package com.blueprogrammer.pelakyab;

import android.app.Application;
import android.content.Context;
import android.os.LocaleList;

import androidx.annotation.NonNull;

import androidx.multidex.MultiDex;

import com.akexorcist.localizationactivity.ui.LocalizationApplication;
import com.blueprogrammer.utils.PelakyabConstants;


import java.util.Locale;


/**
 * Created by Atilazz on 08/06/2017.
 */

public class MyApp extends LocalizationApplication {




    @Override
    public void onCreate() {

        super.onCreate();
       /* //Lingver.init(this, "fa");
        PelakyabConstants.changLocale(getBaseContext());*/
        if(PelakyabConstants.google) {
            if (PelakyabConstants.readFirstOpenappLocale(getApplicationContext()).equals("F11")) {
                PelakyabConstants.setFirstOpenappLocale(getApplicationContext(), "F2");
                String lang = getResources().getConfiguration().locale.getLanguage();
                if (lang.equals("fa")) {
                    PelakyabConstants.setLanguagePref(getBaseContext(), lang);
                }
            }
        }else{
            PelakyabConstants.setLanguagePref(getBaseContext(), "fa");
        }
    }
    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(base);
        MultiDex.install(this);
    }


    @NonNull
    @Override
    public Locale getDefaultLanguage(@NonNull Context context) {
        return new Locale(PelakyabConstants.readLanguagePref(context));
    }
}