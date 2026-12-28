package com.blueprogrammer.utilityjobs;


import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;


public class YadOnBootReceiver extends BroadcastReceiver {
  private static final int PERIOD=1800000;   // 30 minutes
    private static final int PERIOD60=3600000;   // 60 minutes
  // 30 MIN === 1000*60*30
  Context mdContext=null;
  @Override
  public void onReceive(Context context, Intent intent) {
          /*mdContext=context;
        AlarmManager mgr=(AlarmManager)context.getSystemService(Context.ALARM_SERVICE);
        Intent i=new Intent(context, YadOnAlarmReceiver.class);
        PendingIntent pi=PendingIntent.getBroadcast(context, 0,
                                                  i, 0);
        mgr.setRepeating(AlarmManager.ELAPSED_REALTIME_WAKEUP,
                          SystemClock.elapsedRealtime(),
                PERIOD60,
                          pi);

        Thread t = new Thread() {
          public void run() {
                AddYadavarRecord mosi = new AddYadavarRecord(mdContext);
                mosi.StartAct();
          }
        };

        t.start();*/
  }

   /* public static void schedule() {
        final long INTERVAL = 900000L;
        final long FLEX = 300000L;
        jobId = new JobRequest
                .Builder(LocationUpdateJob.TAG)
                .setPeriodic(INTERVAL, 300000L)
                .setPersisted(true)
                .setUpdateCurrent(true)
                .build()
                .schedule();
    }*/
  
}