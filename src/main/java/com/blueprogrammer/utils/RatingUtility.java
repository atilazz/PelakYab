package com.blueprogrammer.utils;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.util.Log;
import android.widget.Toast;

import com.blueprogrammer.pelakyab.BuildConfig;
import com.blueprogrammer.pelakyab.R;
import com.google.android.play.core.review.ReviewInfo;
import com.google.android.play.core.review.ReviewManager;
import com.google.android.play.core.review.ReviewManagerFactory;
import com.google.android.play.core.tasks.Task;

public class RatingUtility {

    public static void rateApp(Activity act, boolean forcegoogle){
        if(PelakyabConstants.cafebazar) {
            if (appInstalledOrNot(act,"com.farsitel.bazaar")) {
                Intent localIntent = new Intent("android.intent.action.EDIT", Uri.parse("bazaar://details?id=" + PelakyabConstants.PACKAGE));
                act.startActivity(localIntent);
            } else {
                Uri uri = Uri.parse("http://cafebazaar.ir/app/"+PelakyabConstants.PACKAGE+"/?l=fa");
                Intent intent = new Intent(Intent.ACTION_VIEW, uri);
                act.startActivity(intent);
            }
        }else if(PelakyabConstants.google ){
            openAppRating(act);
        }
        else if(PelakyabConstants.myket){
            lunchMyket(act);
        }else if(PelakyabConstants.iranapps){
            Intent localIntent = new Intent("android.intent.action.EDIT", Uri.parse("iranapps://app/" + PelakyabConstants.PACKAGE+"?a=comment&r=5"));
            act.startActivity(localIntent);
        }
        else{
            launchMarket(act);
        }
    }
    public static boolean appInstalledOrNot(Activity act, String uri) {
        PackageManager pm = act.getPackageManager();
        boolean app_installed = false;
        try {
            pm.getPackageInfo(uri, PackageManager.GET_ACTIVITIES);
            app_installed = true;
        }
        catch (PackageManager.NameNotFoundException e) {
            app_installed = false;
        }
        return app_installed ;
    }

    private static void launchMarket(Activity act) {
        Uri uri = Uri.parse("market://details?id=" + act.getPackageName());
        Intent myAppLinkToMarket = new Intent(Intent.ACTION_VIEW, uri);
        try {
            act.startActivity(myAppLinkToMarket);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(act, " مارکتی پیدا نشد", Toast.LENGTH_LONG).show();
        }
    }
    private static void lunchMyket(Activity act){
        String url= "myket://comment?id="+act.getPackageName();
        Intent intent = new Intent();
        intent.setAction(Intent.ACTION_VIEW);
        intent.setData(Uri.parse(url));
        try {
            act.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            e.printStackTrace();
            Toast.makeText(act, " مایکت رانصب کنید", Toast.LENGTH_LONG).show();
        }

    }
    public static void openAppRating(Context context) {
        ReviewManager manager = ReviewManagerFactory.create(context.getApplicationContext());
        Task<ReviewInfo> request = manager.requestReviewFlow();
        request.addOnCompleteListener(task -> {
            try {
                if (task.isSuccessful()) {
                    // We can get the ReviewInfo object
                    ReviewInfo reviewInfo = task.getResult();
                    Task<Void> flow = manager.launchReviewFlow((Activity) context, reviewInfo);
                    flow.addOnCompleteListener(task2 -> {
                        // The flow has finished. The API does not indicate whether the user
                        // reviewed or not, or even whether the review dialog was shown. Thus, no
                        // matter the result, we continue our app flow.
                        Log.d("Review", "Succedd");
                    });
                } else {
                    // There was some problem, continue regardless of the result.
                    Intent webIntent = new Intent(Intent.ACTION_VIEW,
                            Uri.parse("https://play.google.com/store/apps/details?id="+PelakyabConstants.PACKAGE));
                    context.startActivity(webIntent);
                }
            } catch (Exception ex) {
                Log.d("Review", "Khata rokh dade");
            }
        });






/*
        String appId = PelakyabConstants.PACKAGE;
        Intent rateIntent = new Intent(Intent.ACTION_VIEW,
                Uri.parse("market://details?id=" + appId));
        boolean marketFound = false;
        final List<ResolveInfo> otherApps = context.getPackageManager()
                .queryIntentActivities(rateIntent, 0);
        for (ResolveInfo otherApp: otherApps) {
            if (otherApp.activityInfo.applicationInfo.packageName
                    .equals("com.android.vending")) {
                   ActivityInfo otherAppActivity = otherApp.activityInfo;
                ComponentName componentName = new ComponentName(
                        otherAppActivity.applicationInfo.packageName,
                        otherAppActivity.name
                );
                rateIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                rateIntent.addFlags(Intent.FLAG_ACTIVITY_RESET_TASK_IF_NEEDED);
                rateIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                rateIntent.setComponent(componentName);
                context.startActivity(rateIntent);
                marketFound = true;
                break;
            }
        }
        if (!marketFound) {
            Intent webIntent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://play.google.com/store/apps/details?id="+appId));
            context.startActivity(webIntent);
        }*/
    }

    public static void sendUs(Activity act){
        Intent telegramIntent = new Intent(Intent.ACTION_VIEW);
        telegramIntent.setData(Uri.parse("https://t.me/caradmini"));
        try {
            if (telegramIntent != null) {
                act.startActivity(telegramIntent);
            }
        } catch (ActivityNotFoundException ex) {
            Intent email = new Intent(Intent.ACTION_SEND);
            email.putExtra(Intent.EXTRA_EMAIL, new String[]{"eng.mostafarostami@gmail.com"});
            email.putExtra(Intent.EXTRA_TEXT, "نرم افزار خلافی خودرو");
            email.setType("message/rfc822");
            try {
                act.startActivity(Intent.createChooser(email, act.getString(R.string.pleaseselectonapp)));
            } catch (ActivityNotFoundException exx) {
                Toast.makeText(act, "ايميل شما نصب نيست", Toast.LENGTH_SHORT).show();
            }
        }
    }


}
