package com.blueprogrammer.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class OnBootReceiver extends BroadcastReceiver {
  //private static final int PERIOD=300000;   // 5 minutes
  private static final int PERIOD30=1800000;   // 30 minutes
  private static final int PERIOD60=3600000;   // 30 minutes
  /*** 1000*60*30 = 30MIn*////
  Context mdContext=null;
  @Override
  public void onReceive(Context context, Intent intent) {
	  mdContext=context;
    /*AlarmManager mgr=(AlarmManager)context.getSystemService(Context.ALARM_SERVICE);
    Intent i=new Intent(context, OnAlarmReceiver.class);
    PendingIntent pi=PendingIntent.getBroadcast(context, 0,
                                              i, 0);
    mgr.setRepeating(AlarmManager.ELAPSED_REALTIME_WAKEUP,
                      SystemClock.elapsedRealtime()+6000,
                        PERIOD60,
                      pi);*/

    
    	
  }
 
  
  
}