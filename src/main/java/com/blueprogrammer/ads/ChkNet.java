package com.blueprogrammer.ads;

import android.app.Activity;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

public class ChkNet{
	
    
    
    static Activity mdcontext;
   
    public static boolean isNetAva(Activity mdcontext)
    {
    	
    	Boolean check = false;
    	
        //System.out.println("isNetworkAvailable2 called");
    	NetworkInfo info = ((ConnectivityManager) mdcontext.getSystemService(Context.CONNECTIVITY_SERVICE))
                .getActiveNetworkInfo();
        if (info == null || !info.isAvailable() || !info.isConnected())
            //return false;
        	return check;
        
        else return true;
        
    }
    public static boolean isNetAva(Context mdcontext)
    {
    	
    	Boolean check = false;
    	
        //System.out.println("isNetworkAvailable2 called");
    	NetworkInfo info = ((ConnectivityManager) mdcontext.getSystemService(Context.CONNECTIVITY_SERVICE))
                .getActiveNetworkInfo();
        if (info == null || !info.isAvailable() || !info.isConnected())
            //return false;
        	return check;
        
        else return true;
        
    }
}
	