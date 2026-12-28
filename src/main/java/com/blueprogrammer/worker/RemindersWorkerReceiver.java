
package com.blueprogrammer.worker;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;

import com.blueprogrammer.utils.PelakyabConstants;

import java.util.concurrent.TimeUnit;

public class RemindersWorkerReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {

            PeriodicWorkRequest periodicWork = new PeriodicWorkRequest.Builder(ReminderWork.class, 15, TimeUnit.MINUTES)
                    .build();
            //WorkManager.getInstance(context).enqueue(periodicWork);
            WorkManager.getInstance(context).enqueueUniquePeriodicWork(PelakyabConstants.REMINDERWORKERTAG, ExistingPeriodicWorkPolicy.REPLACE, periodicWork);


            /*Thread t = new Thread() {
                public void run() {
                    AddYadavarRecord mosi = new AddYadavarRecord(context);
                    mosi.StartAct();
                }
            };

            t.start();*/
    }


}

