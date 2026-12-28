package com.blueprogrammer.utils;


import android.annotation.SuppressLint;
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
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Vibrator;
import android.provider.Settings;

import androidx.annotation.NonNull;
import androidx.core.app.JobIntentService;
import androidx.core.app.NotificationCompat;

import com.blueprogrammer.pelakyab.BuildConfig;
import com.blueprogrammer.pelakyab.ChkNet;
import com.blueprogrammer.pelakyab.JSONParser;
import com.blueprogrammer.pelakyab.R;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Random;

import static android.graphics.Color.parseColor;

public class AppService extends JobIntentService {
    public AppService() {

    }
    static final int JOB_ID = 6539;
    JSONParser jParser = new JSONParser();
    JSONParser jParser2 = new JSONParser();
    JSONParser jsonParser = new JSONParser();
    private String url_notification="https://blueprogrammer.ir/c2dm/ersalnote.php";
    //private String url_notification="https://blueprogrammer.ir/c2dm/test-checkNot.php.php";
    private String url_addimei="https://blueprogrammer.ir/c2dm/notiClick.php";
    private String url_addshow ="https://blueprogrammer.ir/c2dm/notiShow.php";
    private static final String ID_PRODUCTS = "Notification";
    //private static final String IDAPP = "idapp";
    private static final String NOTETITLE = "notetitlle";
    private static final String NOTEMATN = "notematn";
    private static final String NOTEICON = "noteicon";
    private static final String NOTEDWN = "notedown";
    private static final String IDNOT = "idnote";
    private static final String VERSION = "version";
    private static final String AppId = "920105";

    //notteDownUri
    String notificationTitle="0", notificationMatn="", notificationIconAddress="", notificationDown="", idnotification="", vernotification="";
    JSONArray products = null;
    private static final String TAG_SUCCESS = "success";
    Boolean verOk=false;

    private static final String NOTIFICATION_PREF = "notnew";
    private static final String NOTIFICATION_ID = "noti_id";
    private static final String NEW_NOTIFICATION = "newver";

    private static final String CLICK_ADS = "addclick";
    private static final String SHOW_ADS = "addshow";
    Boolean checkprem = false;


    static void enqueueWork(Context context, Intent work) {
        enqueueWork(context, AppService.class, JOB_ID, work);
    }

    @Override
    protected void onHandleWork(@NonNull Intent intent) {
        try {

            new CheckNewVer().execute();

        }catch (Exception e){
            e.printStackTrace();
        }
	  /*File log=new File(Environment.getExternalStorageDirectory(),
              "AlarmLog.txt");
	  try {
	      BufferedWriter out=new BufferedWriter(new FileWriter(log.getAbsolutePath(),
	                                                           log.exists()));

	      out.write(new Date().toString());
	      out.write("\n");
	      out.close();
	    }
	    catch (IOException e) {

	    }*/
    }


    @Override
    public int onStartCommand (Intent intent, int flags, int startId){
        try {
            // several lines of awesome code

            new CheckNewVer().execute();
        }catch (Exception e){
            e.printStackTrace();
        }

        return START_STICKY;
    }



    @SuppressLint("NotificationTrampoline")
    private void showNotification() {
        try {
            SharedPreferences preferences = getSharedPreferences(PelakyabConstants.PACKAGE + NOTIFICATION_PREF, 0);
            int newVersion = preferences.getInt(NEW_NOTIFICATION, 0);
            //Log.w("AppService", "Befor test");
            //Log.w("newVersion", String.valueOf(newVersion));
            if (ChkNet.isNetAva(this)) {
                if (newVersion == 1) {
                    //Log.w("AppService", "after test");
                    String notiTittle = preferences.getString(NOTETITLE, "");
                    String inforation = preferences.getString(NOTEMATN, "");
                    String urlicon = preferences.getString(NOTEICON, "");
                    String urldownlods = preferences.getString(NOTEDWN, "");
                    int idNotif = preferences.getInt(NOTIFICATION_ID, 0);
                    int noteVersion = Integer.valueOf(preferences.getString(VERSION, ""));
                    final SharedPreferences preferences2 = getSharedPreferences(PelakyabConstants.PACKAGE, 0);
                    int versionApp = Integer.valueOf(preferences2.getString("version", "0"));
                    if (noteVersion > versionApp) {
                        CharSequence contentTitle = notiTittle;
                        CharSequence contentText = inforation;
                        Uri uriDown = Uri.parse(urldownlods);

                        Intent notificationIntent = new Intent(Intent.ACTION_VIEW, uriDown);
                        Intent notificationBroad = new Intent(getApplicationContext(), NoteBroadcast.class);
                        notificationIntent.putExtra("ID", idNotif);
                        notificationIntent.addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);

                        //PendingIntent contentIntent = PendingIntent.getActivity(getBaseContext(), 33, notificationIntent, PendingIntent.FLAG_UPDATE_CURRENT);
                        PendingIntent contentIntent = PendingIntent.getBroadcast(getApplicationContext(), 0, notificationBroad, PendingIntent.FLAG_UPDATE_CURRENT);
                        Bitmap largeIcon = getBitmapFromURL(getDensityName(urlicon));
                        //Bitmap largeIcon = BitmapFactory.decodeResource(getResources(), R.drawable.ic_launcher);
                        long[] pattern = {0, 100, 1000, 300, 200, 100, 500, 200, 100};


                        Notification notification;
                        String channelID = "pelakyab_appservice_channel_83";
                        NotificationManager notificationManager = (NotificationManager) getApplicationContext().getSystemService(Context.NOTIFICATION_SERVICE);
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                            String CHANNEL_ID = channelID;
                            CharSequence name = "PelakYabbAppService";
                            String Description = "This is my channell";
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
                        notification = new NotificationCompat.Builder(this, channelID)
                                .setContentTitle(contentTitle)
                                .setSmallIcon(R.drawable.ic_luncher_white)
                                .setVibrate(pattern)
                                .setWhen(System.currentTimeMillis())
                                .setContentText(contentText.toString())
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


                        getBaseContext();
                        String ns = Context.NOTIFICATION_SERVICE;
                        preferences = getSharedPreferences(getPackage() + NOTIFICATION_PREF, 0);
                        SharedPreferences.Editor editor = preferences.edit();


                        NotificationManager mNotificationManager = (NotificationManager) getBaseContext().getSystemService(ns);
                        //mNotificationManager.cancel(idNotif);
                        //if(dateCompare()){
                        mNotificationManager.notify(idNotif, notification);
                        Vibrator v = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
                        v.vibrate(pattern, -1);
                        editor.putInt(NEW_NOTIFICATION, 0);
                        editor.commit();
                        //}

                        SharedPreferences preferences1 = getSharedPreferences(getPackage() + "notificclick", 0);
                        SharedPreferences.Editor editor1 = preferences1.edit();
                        editor1.putInt(SHOW_ADS, 1);
                        editor1.commit();
                        new AddClickDeviceId().execute();
                    } else if (!checkprem && noteVersion < versionApp) {
                        CharSequence contentTitle = notiTittle;
                        CharSequence contentText = inforation;
                        Uri uriDown = Uri.parse(urldownlods);

                        Intent notificationIntent = new Intent(Intent.ACTION_VIEW, uriDown);
                        Intent notificationBroad = new Intent(getApplicationContext(), NoteBroadcast.class);
                        notificationIntent.putExtra("ID", idNotif);
                        notificationIntent.addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);

                        //PendingIntent contentIntent = PendingIntent.getActivity(getBaseContext(), 33, notificationIntent, PendingIntent.FLAG_UPDATE_CURRENT);
                        PendingIntent contentIntent = PendingIntent.getBroadcast(getApplicationContext(), 0, notificationBroad, PendingIntent.FLAG_UPDATE_CURRENT);
                        Bitmap largeIcon = getBitmapFromURL(getDensityName(urlicon));
                        //Bitmap largeIcon = BitmapFactory.decodeResource(getResources(), R.drawable.ic_launcher);
                        long[] pattern = {0, 100, 1000, 300, 200, 100, 500, 200, 100};


                        Notification notification;
                        String channelID = "pelakyab_appservice_channel_899";
                        NotificationManager notificationManager = (NotificationManager) getApplicationContext().getSystemService(Context.NOTIFICATION_SERVICE);
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                            String CHANNEL_ID = channelID;
                            CharSequence name = "PelakYabbAppServices";
                            String Description = "This is my channell";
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
                        notification = new NotificationCompat.Builder(this, channelID)
                                .setContentTitle(contentTitle)
                                .setSmallIcon(R.drawable.ic_luncher_white)
                                .setVibrate(pattern)
                                .setWhen(System.currentTimeMillis())
                                .setContentText(contentText.toString())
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


                        getBaseContext();
                        String ns = Context.NOTIFICATION_SERVICE;
                        preferences = getSharedPreferences(getPackage() + NOTIFICATION_PREF, 0);
                        SharedPreferences.Editor editor = preferences.edit();


                        NotificationManager mNotificationManager = (NotificationManager) getBaseContext().getSystemService(ns);
                        //mNotificationManager.cancel(idNotif);
                        //if(dateCompare()){
                        mNotificationManager.notify(idNotif, notification);
                        Vibrator v = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
                        v.vibrate(pattern, -1);
                        editor.putInt(NEW_NOTIFICATION, 0);
                        editor.commit();
                        //}
                        SharedPreferences preferences1 = getSharedPreferences(getPackage() + "notificclick", 0);
                        SharedPreferences.Editor editor1 = preferences1.edit();
                        editor1.putInt(SHOW_ADS, 1);
                        editor1.commit();
                        new AddClickDeviceId().execute();
                    }
                } else {
                    //Log.w("CheckNewVer", "go to run else");
                    new CheckNewVer().execute();
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }

    }

    public Boolean dateCompare() {
        SharedPreferences preferences = getSharedPreferences(getPackage()+"notnew", 0);
        String dateghabl=  preferences.getString("date", "1982-05-22");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date now = new Date();
        String noewdate = sdf.format(now);
        Date date1 = null,date2 = null;
        try {
            date1 = sdf.parse(dateghabl);
            date2 = sdf.parse(noewdate);
        } catch (ParseException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        return date1.before(date2);
    }
    class CheckNewVer extends AsyncTask<String, String, String> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();

        }
        protected String doInBackground(String... args) {


            HashMap<String, String> params = new HashMap<>();

            url_notification=url_notification+"?AppID="+AppId+"&unused="+randomString()+"";
            // getting JSON string from URL
            JSONObject json = jParser.makeHttpRequest(url_notification, "GET", params);
            //Log.w("doInBackground", "Befor Check");
            if(json!=null){
                try {
                    int success = json.getInt(TAG_SUCCESS);
                    //Log.w("success", String.valueOf(success));
                    if (success == 1) {
                        products = json.getJSONArray(ID_PRODUCTS);
                        //for (int i = 0; i < products.length(); i++) {
                        JSONObject c = products.getJSONObject(0);
                        notificationTitle = c.getString(NOTETITLE);
                        notificationMatn = c.getString(NOTEMATN);
                        notificationIconAddress = c.getString(NOTEICON);
                        notificationDown = c.getString(NOTEDWN);
                        idnotification= c.getString(IDNOT);
                        vernotification= c.getString(VERSION);

                        SharedPreferences preferences = getSharedPreferences(getPackage()+NOTIFICATION_PREF, 0);
                        int newVersion = preferences.getInt(NOTIFICATION_ID, 0);
                        if(newVersion!=Integer.valueOf(idnotification)){
                            verOk=true;
                            SharedPreferences.Editor editor = preferences.edit();
                            //0 for adad 1 for ads and 2 for nothing

                            editor.putInt(NEW_NOTIFICATION, 1);
                            editor.putInt(NOTIFICATION_ID, Integer.valueOf(idnotification));
                            editor.putString(NOTETITLE, notificationTitle);
                            editor.putString(NOTEMATN, notificationMatn);
                            editor.putString(NOTEICON, notificationIconAddress);
                            editor.putString(NOTEDWN, notificationDown);
                            editor.putString(VERSION, vernotification);

                            editor.commit();


                            showNotification();
                        }

                        //}
                    }else{
                        SharedPreferences preferences = getSharedPreferences(getPackage()+NOTIFICATION_PREF, 0);
                        SharedPreferences.Editor editor = preferences.edit();
                        editor.putInt(NEW_NOTIFICATION, 2);
                        editor.commit();
                    }

                }catch (JSONException e) {
                    e.printStackTrace();
                }
            }else{
            }
            return null;
        }

        protected void onPostExecute(String file_url) {

        }

    }
    public String getPackage(){
        return PelakyabConstants.PACKAGE;
    }
    public Bitmap getBitmapFromURL(String strURL) {
        try {
            URL url = new URL(strURL);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setDoInput(true);
            connection.connect();
            InputStream input = connection.getInputStream();
            Bitmap myBitmap = BitmapFactory.decodeStream(input);
            return myBitmap;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
    String randomString()
    {
        int len =30;
        final String AB = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890+&*-=+";
        Random rnd = new Random();
        StringBuilder sb = new StringBuilder( len );
        for( int i = 0; i < len; i++ )
            sb.append( AB.charAt( rnd.nextInt(AB.length()) ) );
        return sb.toString();
    }
    class AddClickDeviceId extends AsyncTask<String, String, String> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
        }
        protected String doInBackground(String... args) {

            //TelephonyManager telephonyManager = (TelephonyManager)getSystemService(Context.TELEPHONY_SERVICE);
            //Log.w("IMEI" , telephonyManager.getDeviceId().toString()+" "+getDeviceName());

            String IMEI =  Settings.Secure.ANDROID_ID;
            String NAME = getDeviceName();

            // Building Parameters
            SharedPreferences preferences = getSharedPreferences(getPackage()+NOTIFICATION_PREF, 0);
            int noti_id = preferences.getInt(NOTIFICATION_ID, 0);


            HashMap<String, String> map = new HashMap<String, String>();
            map.put("imei",IMEI);
            map.put("name",NAME);
            map.put("notid",String.valueOf(noti_id));
            map.put("appid",AppId);
            SharedPreferences preferences1 = getSharedPreferences(getPackage()+"notificclick", 0);
            int adsclick = preferences1.getInt(CLICK_ADS, 0);
            int adsshow = preferences1.getInt(SHOW_ADS, 0);
            if(adsclick==1){
                url_addimei=url_addimei+"?unused="+randomString()+"";
            }
            if(adsshow==1){
                url_addimei=url_addshow+"?unused="+randomString()+"";
            }

            JSONObject json1 = jParser2.makeHttpRequest(url_addimei,
                    "POST", map);
            if(json1!=null){
                //Log.w("Create Response", json.toString());
                try {
                    int success = json1.getInt(TAG_SUCCESS);
                    if (success == 1) {
                        preferences = getSharedPreferences(getPackage()+"notificclick", 0);
                        SharedPreferences.Editor editor = preferences.edit();
                        if(adsclick==1){
                            editor.putInt(CLICK_ADS, 0);
                            editor.commit();
                        }
                        if(adsshow==1){
                            editor.putInt(SHOW_ADS, 0);
                            editor.commit();
                        }

                    } else {
                        //Log.w("Create Response", json.getString(TAG_MESSAGE));
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            return null;
        }

        protected void onPostExecute(String file_url) {
        }

    }
    public String getDeviceName() {
        String manufacturer = Build.MANUFACTURER;
        String model = Build.MODEL;
        if (model.startsWith(manufacturer)) {
            return capitalize(model);
        } else {
            return capitalize(manufacturer) + " " + model;
        }
    }
    private String capitalize(String s) {
        if (s == null || s.length() == 0) {
            return "";
        }
        char first = s.charAt(0);
        if (Character.isUpperCase(first)) {
            return s;
        } else {
            return Character.toUpperCase(first) + s.substring(1);
        }
    }

    private String getDensityName(String address) {
        int length = "https://blueprogrammer.ir/c2dm/logo/".length();
        int length2 = address.length();
        float density = getResources().getDisplayMetrics().density;
        String addr =address;
        if (density >= 4.0) {
            //return "xxxhdpi";
            addr = address.substring(0, length-1) + "xxxhdpi/" + address.substring(length-1, length2);
            //addr = address.substring(0, length) + "xxxhdpi/" + address.substring(length, length2);
            return addr;
        }else
        if (density >= 3.0) {
            addr = address.substring(0, length-1) + "xxhdpi/" + address.substring(length-1, length2);
            //addr = address.substring(0, length) + "xxhdpi/" + address.substring(length, length2);
            return addr;
        }else
        if (density >= 2.0) {
            addr = address.substring(0, length-1) + "xhdpi/" + address.substring(length-1, length2);
            //addr = address.substring(0, length) + "xhdpi/" + address.substring(length, length2);
            return addr;

        }else
        if (density >= 1.5) {
            addr = address.substring(0, length-1) + "hdpi/" + address.substring(length-1, length2);
            //addr = address.substring(0, length) + "hdpi/" + address.substring(length, length2);
            return addr;

        }else
        if (density >= 1.0) {
            addr = address.substring(0, length-1) + "mdpi/" + address.substring(length-1, length2);
            //addr = address.substring(0, length) + "mdpi/" + address.substring(length, length2);
            return addr;
        }else
            return addr = address.substring(0, length-1) + "ldpi/" + address.substring(length-1, length2);
    }
}