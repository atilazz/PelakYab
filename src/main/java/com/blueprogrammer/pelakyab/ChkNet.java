package com.blueprogrammer.pelakyab;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;

public class ChkNet{
	


    public static boolean isNetAva(Activity mdcontext)
    {
        SharedPreferences preferences = mdcontext.getSharedPreferences("com.blueprogrammer.pelakyab", 0);
        Boolean check = preferences.getBoolean("net", false);

        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) {
            NetworkInfo info = ((ConnectivityManager) mdcontext.getSystemService(Context.CONNECTIVITY_SERVICE))
                    .getActiveNetworkInfo();
            if (info != null && info.isConnected())
                return true;
            else
                return check;
        }else{
            final ConnectivityManager connectivityManager = (ConnectivityManager)mdcontext.
                    getSystemService(Context.CONNECTIVITY_SERVICE);
            final Network network = connectivityManager.getActiveNetwork();
            final NetworkCapabilities capabilities = connectivityManager
                    .getNetworkCapabilities(network);
            return capabilities != null
                    && capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) && capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED);
        }

    }
    public static boolean isNetAva(Context mdcontext)
    {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) {
            NetworkInfo info = ((ConnectivityManager) mdcontext.getSystemService(Context.CONNECTIVITY_SERVICE))
                    .getActiveNetworkInfo();
            if (info != null && info.isConnected())
                return true;
            else
                return false;
        }else{
            final ConnectivityManager connectivityManager = (ConnectivityManager)mdcontext.
                    getSystemService(Context.CONNECTIVITY_SERVICE);
            final Network network = connectivityManager.getActiveNetwork();
            final NetworkCapabilities capabilities = connectivityManager
                    .getNetworkCapabilities(network);
            return capabilities != null
                    && capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) && capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED);
        }
        
    }
}
	