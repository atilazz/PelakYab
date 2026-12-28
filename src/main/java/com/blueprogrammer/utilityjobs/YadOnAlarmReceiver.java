
package com.blueprogrammer.utilityjobs;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;


public class YadOnAlarmReceiver extends BroadcastReceiver {
  @Override
  public void onReceive(Context context, Intent intent) {
      /*try {
          Intent intent3 = new Intent(context, YadService.class);
          intent3.putExtra("IDname", intent.getStringExtra("IDname"));
          intent3.putExtra("ID", intent.getStringExtra("ID"));
          intent3.putExtra("RANDOM", intent.getStringExtra("RANDOM"));
          //intent3.putExtra("TYPE", intent.getStringExtra("TYPE"));

          YadService.enqueueWork(context, intent3);
      }catch (Exception e){
            e.printStackTrace();
      }*/
  }
}