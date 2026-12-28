package com.blueprogrammer.utils;


import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;

import com.blueprogrammer.pelakyab.BuildConfig;

public class NoteBroadcast extends BroadcastReceiver{

	private static final String NOTEDWN = "notedown";

	//notteDownUri
		//String notificationTitle="0", notificationMatn="", notificationIconAddress="", notificationDown="", idnotification="";
//		JSONArray products = null;
//		Boolean verOk=false;

		private static final String NOTIFICATION_PREF = "notnew";
	
		Context cont;


	@Override
	public void onReceive(Context context, Intent intent) {
		// TODO Auto-generated method stub
		cont = context;
		
		SharedPreferences preferences = cont.getSharedPreferences(getPackage()+NOTIFICATION_PREF, 0);
		String urldownlods = preferences.getString(NOTEDWN, "");
		Uri uriDown = Uri.parse(urldownlods);
		
		Intent notificationIntent = new Intent(Intent.ACTION_VIEW, uriDown); 
		notificationIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
		notificationIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
		context.startActivity(notificationIntent);
		SharedPreferences preferences1 =cont.getSharedPreferences(getPackage()+"notificclick", 0);
        SharedPreferences.Editor editor1 = preferences1.edit();
	    	 editor1.putInt("addclick", 1);
	         editor1.commit();
		
	}
	public String getPackage(){
	    return PelakyabConstants.PACKAGE;
	}

}
