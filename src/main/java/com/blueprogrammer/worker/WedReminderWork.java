package com.blueprogrammer.worker;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.os.Vibrator;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

import com.blueprogrammer.pelakyab.BuildConfig;
import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.pelakyab.activity.MainPelak;
import com.blueprogrammer.utils.PelakyabConstants;

import java.util.Calendar;

import static android.graphics.Color.parseColor;


public class WedReminderWork extends Worker {
    public static final String TAG = PelakyabConstants.REMINDERWORKERTAGWED;

    public WedReminderWork(@NonNull Context context, @NonNull WorkerParameters workerParams) {
        super(context, workerParams);
    }

    @NonNull
    @Override
    public Result doWork() {
        try {
            //job1
            Calendar now = Calendar.getInstance();
            now.setTimeInMillis(System.currentTimeMillis());
            int day = now.get(Calendar.DAY_OF_WEEK);
            if (day == Calendar.WEDNESDAY) {
                shownoifWendsday();
            }else {
                final SharedPreferences preferences = getApplicationContext().getSharedPreferences(PelakyabConstants.PACKAGE, 0);
                SharedPreferences.Editor editor = preferences.edit();
                editor.putBoolean("Wedn", true);
                editor.commit();

            }

            return Result.success();
        }catch (Exception er){
            return Result.failure();
        }
    }

    private  void shownoifWendsday(){
        Calendar now = Calendar.getInstance();
        now.setTimeInMillis(System.currentTimeMillis());
        int Hour = now.get(Calendar.HOUR_OF_DAY);
            final SharedPreferences preferences = getApplicationContext().getSharedPreferences(PelakyabConstants.PACKAGE, 0);
            Boolean Wedn = preferences.getBoolean("Wedn", false);
            if (Wedn) {
                if (Hour == 19 || Hour == 20 || Hour == 21) {
                    SharedPreferences.Editor editor = preferences.edit();
                    editor.putBoolean("Wedn", false);
                    editor.commit();
                    String titleString = "ثبت کیلومتر";
                    String matnString = "کیلومتر خودرو خود را بروز کنید";
                    Intent notificationIntent = new Intent(getApplicationContext(), MainPelak.class);
                    notificationIntent.putExtra("ID", 23);
                    notificationIntent.putExtra("ClassName", "SabtYadavarFragment");
                    notificationIntent.addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                    //PendingIntent contentIntent = PendingIntent.getActivity(getBaseContext(), 33, notificationIntent, PendingIntent.FLAG_UPDATE_CURRENT);
                    PendingIntent contentIntent = PendingIntent.getActivity(getApplicationContext(), 66, notificationIntent, PendingIntent.FLAG_UPDATE_CURRENT);
                    //Bitmap largeIcon = Bitmap.createBitmap(R.drawable.ic_launcher);
                    Bitmap largeIcon = BitmapFactory.decodeResource(getApplicationContext().getResources(), R.drawable.ic_launcher);
                    long[] pattern = {0, 100, 1000, 300, 200, 100, 500, 200, 100};
                    Notification notification;
                    String channelID = "pelakyab_yad_channel_23";
                    NotificationManager notificationManager = (NotificationManager) getApplicationContext().getSystemService(Context.NOTIFICATION_SERVICE);
                    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                        String CHANNEL_ID = channelID;
                        CharSequence name = "PelakYabbService";
                        String Description = "This is my channel";
                        int importance = NotificationManager.IMPORTANCE_HIGH;
                        NotificationChannel mChannel = new NotificationChannel(CHANNEL_ID, name, importance);
                        mChannel.setDescription(Description);
                        mChannel.enableLights(true);
                        mChannel.setLightColor(Color.GREEN);
                        mChannel.enableVibration(true);
                        mChannel.setVibrationPattern(new long[]{100, 200, 300, 400, 500, 400, 300, 200, 400});
                        mChannel.setShowBadge(false);
                        notificationManager.createNotificationChannel(mChannel);
                    }
                    notification = new NotificationCompat.Builder(getApplicationContext(), channelID)
                            .setContentTitle(titleString)
                            .setSmallIcon(R.drawable.ic_luncher_white)
                            .setVibrate(pattern)
                            .setWhen(System.currentTimeMillis())
                            .setContentText(matnString)
                            .setLargeIcon(largeIcon)
                            .setChannelId(channelID)
                            .setColor(parseColor("#eb008b"))
                            .setStyle(new NotificationCompat.BigTextStyle()
                                    .bigText(PelakyabConstants.fromHtml(matnString)))
                            .setContentIntent(contentIntent)
                            .build();
                    notification.flags = Notification.FLAG_INSISTENT;
                    notification.flags |= Notification.FLAG_AUTO_CANCEL;
                    notification.flags |= Notification.FLAG_ONLY_ALERT_ONCE;
                    //notification.flags |= Notification.DEFAULT_VIBRATE;
                    notification.defaults |= Notification.DEFAULT_LIGHTS;
                    String ns = Context.NOTIFICATION_SERVICE;
                    NotificationManager mNotificationManager = (NotificationManager) getApplicationContext().getSystemService(ns);
                    mNotificationManager.cancel(23);
                    //if(dateCompare()){
                    mNotificationManager.notify(23, notification);
                    Vibrator v = (Vibrator) getApplicationContext().getSystemService(Context.VIBRATOR_SERVICE);
                    v.vibrate(pattern, -1);
                }
            }


    }


}
