package com.blueprogrammer.worker;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.os.Environment;
import android.os.Vibrator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.pelakyab.activity.MainPelak;
import com.blueprogrammer.pelakyab.model.YadAvarInfo;
import com.blueprogrammer.roomdatabase.AppDatabase;
import com.blueprogrammer.utils.JavaSource_Calendar;
import com.blueprogrammer.utils.PelakyabConstants;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Executors;

import static android.graphics.Color.parseColor;


public class ReminderWork extends Worker implements LifecycleOwner{
    public static final String TAG = "RemindersJob";
    AppDatabase appDb;
    public ReminderWork(@NonNull Context context, @NonNull WorkerParameters workerParams) {
        super(context, workerParams);
    }

    @SuppressLint("WrongThread")
    @NonNull
    @Override
    public Result doWork() {
        try {
            appDb = AppDatabase.getInstance(getApplicationContext());
            appDb.showDao().getAllYavadar().observe(this, new Observer<List<YadAvarInfo>>() {
                @Override
                public void onChanged(@Nullable List<YadAvarInfo> list) {
                    List<YadAvarInfo> result = list;
                    for(YadAvarInfo yadavar : result){
                        String [] data=yadavar.yadavarDate.split("/");
                        int Year=Integer.parseInt(data[0]);
                        int Month=Integer.parseInt(data[1]);
                        int Day=Integer.parseInt(data[2]);
                        JavaSource_Calendar prev = new JavaSource_Calendar();
                        prev.setGregorianDate(Year, Month, Day);
                        JavaSource_Calendar m = new JavaSource_Calendar();
                        if(m.getGregorianDate().equals(prev.getGregorianDate())){
                            showNotification(yadavar);
                        }
                    }
                }
            });
            return Result.success();
        }catch (Exception er){
            return Result.failure();
        }
    }
    private void showNotification(YadAvarInfo yadavarINF) {
        try {

            YadAvarInfo mosi = yadavarINF;
            if (mosi.lastServiceKm != null && !mosi.lastServiceKm.isEmpty()) {
                String nameString = yadavarINF.Title;
                String inforation = "زمان  " + nameString + " فرا رسیده";
                int idNotif = Integer.parseInt(mosi.Id);
                CharSequence contentTitle = nameString;
                CharSequence contentText = inforation;
                Intent notificationIntent = new Intent(getApplicationContext(), MainPelak.class);
                notificationIntent.putExtra("ID", idNotif);
                notificationIntent.addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                //PendingIntent contentIntent = PendingIntent.getActivity(getBaseContext(), 33, notificationIntent, PendingIntent.FLAG_UPDATE_CURRENT);
                PendingIntent contentIntent = PendingIntent.getActivity(getApplicationContext(), 66, notificationIntent, PendingIntent.FLAG_UPDATE_CURRENT);
                //Bitmap largeIcon = Bitmap.createBitmap(R.drawable.ic_launcher);
                Bitmap largeIcon = BitmapFactory.decodeResource(getApplicationContext().getResources(), R.drawable.ic_launcher);
                long[] pattern = {0, 100, 1000, 300, 200, 100, 500, 200, 100};
                Notification notification;
                String channelID = "pelakyab_yad_channel_2853";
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
                        .setContentTitle(contentTitle)
                        .setContentText(contentText.toString())
                        .setSmallIcon(R.drawable.ic_luncher_white)
                        .setVibrate(pattern)
                        .setWhen(System.currentTimeMillis())
                        .setLargeIcon(largeIcon)
                        .setChannelId(channelID)
                        .setColor(parseColor("#eb008b"))
                        .setStyle(new NotificationCompat.BigTextStyle()
                                .bigText(PelakyabConstants.fromHtml(contentText.toString())))
                        .setContentIntent(contentIntent)
                        .build();
                notification.flags = Notification.FLAG_INSISTENT;
                notification.flags |= Notification.FLAG_AUTO_CANCEL;
                notification.flags |= Notification.FLAG_ONLY_ALERT_ONCE;
                //notification.flags |= Notification.DEFAULT_VIBRATE;
                notification.defaults |= Notification.DEFAULT_LIGHTS;
                getApplicationContext();
                String ns = Context.NOTIFICATION_SERVICE;
                NotificationManager mNotificationManager = (NotificationManager) getApplicationContext().getSystemService(ns);
                mNotificationManager.cancel(idNotif);
                //if(dateCompare()){
                mNotificationManager.notify(idNotif, notification);
                Vibrator v = (Vibrator) getApplicationContext().getSystemService(Context.VIBRATOR_SERVICE);
                v.vibrate(pattern, -1);
                UpdateNote(idNotif);
            }
        }catch (Exception e){
            e.printStackTrace();
        }



    }

    private void UpdateNote(int id) {
        try {
            Executors.newSingleThreadExecutor().execute(() -> {
                appDb.showDao().updateYadavar(id);
            });
        }catch (Exception e){
            e.printStackTrace();
        }
    }





    /*public void sendNotification(Context context) {
        showNotification(context, "تست نوت", "برای آزادی", new Intent(context, MainPelak.class));

    }

    public void showNotification(Context context, String title, String body, Intent intent) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);

        int notificationId = 1;
        String channelId = "channel-01";
        String channelName = "Channel Name";
        int importance = NotificationManager.IMPORTANCE_HIGH;

        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            NotificationChannel mChannel = new NotificationChannel(
                    channelId, channelName, importance);
            notificationManager.createNotificationChannel(mChannel);
        }

        NotificationCompat.Builder mBuilder = new NotificationCompat.Builder(context, channelId)
                .setSmallIcon(R.mipmap.ic_launcher)
                .setContentTitle(title)
                .setContentText(body);

        TaskStackBuilder stackBuilder = TaskStackBuilder.create(context);
        stackBuilder.addNextIntent(intent);
        PendingIntent resultPendingIntent = stackBuilder.getPendingIntent(
                0,
                PendingIntent.FLAG_UPDATE_CURRENT
        );
        mBuilder.setContentIntent(resultPendingIntent);

        notificationManager.notify(notificationId, mBuilder.build());
    }*/

    public void generateNoteOnSD(Context context) {
        try {
            File root = new File(Environment.getExternalStorageDirectory(), "Note");
            if (!root.exists()) {
                root.mkdirs();
            }
            File gpxfile = new File(root, "Pelakyab.txt");
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd  HH:mm:ss");
            String timeStamp = sdf.format(new Date());


            FileWriter fstream = new FileWriter(gpxfile, true);
            BufferedWriter out = new BufferedWriter(fstream);
            out.write(timeStamp+"\n");
            out.newLine();
//close buffer writer
            out.close();


            //Toast.makeText(context, "Saved", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    @NonNull
    @Override
    public Lifecycle getLifecycle() {
        return null;
    }
}
