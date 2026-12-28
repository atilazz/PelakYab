package com.blueprogrammer.utils;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlarmManager;
import android.app.Dialog;
import android.app.PendingIntent;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.text.Html;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AlertDialog;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.core.view.ViewCompat;
import androidx.multidex.BuildConfig;

import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.pelakyab.activity.MainPelak;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputLayout;
import com.jakewharton.processphoenix.ProcessPhoenix;


import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

import static android.content.Context.INPUT_METHOD_SERVICE;

/**
 * Created by Atilazz on 01/20/2018.
 */

public class PelakyabConstants {
    public static final String appKey = "qmploeltccfkbeftqlltoeimphhejmtarfpqdmnogshcpnaqjeqktcafjlbtndpakbrcmo";

    public static final String appoDealappKey = "4fdad121881f222f14fb29afc5f429910c4eab8df2f61234";
    public static final String ADDMOBKEY = "ca-app-pub-4516060417228577~5784478561";
    public static final String ADDMOBBANNERID = "ca-app-pub-4516060417228577/7041790694";
    public static final String ADDMOBBANNERID1 = "ca-app-pub-4516060417228577/1850536438";
    public static final String ADDMOBBANNERID2 = "ca-app-pub-4516060417228577/3353182187";
    public static final String ASDMOBINTERTITIAL = "ca-app-pub-4516060417228577/4035271830";
    public static final String addMobNativeBanner = "ca-app-pub-4516060417228577/8801344868";
    //public static final String addMobRewarded = "ca-app-pub-4516060417228577/1526549523";
    //public static final String addMobNativeBanner = "ca-app-pub-3940256099942544/2247696110";
    public static final String BUNDLE_RECYCLER_LAYOUT = "com.blueprogrammer.pelakyabRestore";
    public static final String REMINDERWORKERTAG = "RemindersJob";
    public static final String REMINDERWORKERTAGWED = "RemindersJobWed";


    public static InterstitialAd mInterstitialAd;
    public static Boolean  shouldLoadAds = false;
    public static final String rewardVideoZoneId = "5a631797f70bec000188a597";

    //manifest ro ham dorost kon dastresie bazar ro
    public static final Boolean google = false;
    public static final Boolean cafebazar = false;
    public static final Boolean myket= true;
    public static final Boolean iranapps= false;
    private static String uniqueID = null;
    private static final String PREF_UNIQUE_ID = "PREF_UNIQUE_ID";
    public static AdView adview;
    public static AdRequest adRequests;
    //public static String font = "fonts/PelakYAbFont.ttf";
    public static String khalafiUrl = "https://blpsoft.com/l/6i3FL";
    public static String nomreUrl = "https://blpsoft.com/l/eTEPe";
    public static String khalafiUrlNocaptcha = "https://etore.me/pages/how-to-pay-bills-fines.html";
    public static String pardakhtUrl = "https://sadad.shaparak.ir/billpayment";
    public static String avareziUrl = "https://itoll.ir/";
    public static String masirYabi = "http://www.141.ir/sitepages/routing.aspx";
    public static final int APPCODEVERSION=BuildConfig.VERSION_CODE;
    public static String PACKAGE ="com.blueprogrammer.pelakyab";
    

    /************** AndroidManifest Ro Ham Dorost Kon***************/
    private static RewardedAd rewardedAd;



    public static void overrideFonts(final View v, String fonts) {
        Context context = v.getContext();
        fonts = getMainFont(v.getContext());
        /*if(!fonts.contains("/"))
            fonts="fonts/"+fonts;*/
        try {
            if (v instanceof ViewGroup) {
                ViewGroup vg = (ViewGroup) v;
                if (vg instanceof TextInputLayout)
                    ((TextInputLayout) vg).setTypeface(Typeface.createFromAsset(context.getAssets(), fonts));
                for (int i = 0; i < vg.getChildCount(); i++) {
                    View child = vg.getChildAt(i);
                    overrideFonts(child, fonts);
                }
            } else if (v instanceof EditText) {
                ((EditText) v).setTypeface(Typeface.createFromAsset(context.getAssets(), fonts));
            } else if (v instanceof Button) {
                ((Button) v).setTypeface(Typeface.createFromAsset(context.getAssets(), fonts));
            } else if (v instanceof TextView) {
                ((TextView) v).setTypeface(Typeface.createFromAsset(context.getAssets(), fonts));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void showSnackBar(View snkView, String text ,String color){
        final Snackbar snackbar = Snackbar.make(snkView, PelakyabConstants.fromHtml(text), Snackbar.LENGTH_INDEFINITE);
        snackbar.setAction("بستن", view -> snackbar.dismiss());

        snackbar.setActionTextColor(Color.WHITE);
        View snackBarView = snackbar.getView();
        TextView textView = snackBarView.findViewById(com.google.android.material.R.id.snackbar_text);
        Button actionView =  snackBarView.findViewById(com.google.android.material.R.id.snackbar_action);
        textView.setMaxLines(5);
        textView.setTypeface(Typeface.createFromAsset(snkView.getContext().getAssets(), getMainFont(snkView.getContext())));
        actionView.setTypeface(Typeface.createFromAsset(snkView.getContext().getAssets(), getMainFont(snkView.getContext())));
        actionView.setBackgroundColor(Color.TRANSPARENT);
        textView.setGravity(Gravity.CENTER_HORIZONTAL);
        snackBarView.setBackgroundColor(Color.parseColor(color));
        ViewCompat.setLayoutDirection(snackbar.getView(),ViewCompat.LAYOUT_DIRECTION_RTL);
        snackbar.show();
    }
    public static Spannable setTypeface(Context cntx, String text, String font) {
        final SpannableString s = new SpannableString(text);
        font = getMainFont(cntx);
        s.setSpan(new CustTypeFace(Typeface.createFromAsset(cntx.getAssets(), font)), 0, s.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        return s;
    }
    public static void showSnackBar(final Context cntx, View snkView, String text , String color){
        final Snackbar snackbar = Snackbar.make(snkView, PelakyabConstants.fromHtml(text), 10000);
        snackbar.setAction(R.string.open, view -> {
            cntx.startActivity(new Intent(android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.parse("package:" + cntx.getPackageName())));
            snackbar.dismiss();
        });

        snackbar.setActionTextColor(Color.WHITE);
        View snackBarView = snackbar.getView();
        TextView textView = snackBarView.findViewById(com.google.android.material.R.id.snackbar_text);
       Button actionView =  snackBarView.findViewById(com.google.android.material.R.id.snackbar_action);
        textView.setMaxLines(5);
        textView.setTypeface(Typeface.createFromAsset(snkView.getContext().getAssets(), getMainFont(snkView.getContext())));
        actionView.setTypeface(Typeface.createFromAsset(snkView.getContext().getAssets(), getMainFont(snkView.getContext())));
        actionView.setBackgroundColor(Color.TRANSPARENT);
        textView.setGravity(Gravity.CENTER_HORIZONTAL);
        snackBarView.setBackgroundColor(Color.parseColor(color));
        ViewCompat.setLayoutDirection(snackbar.getView(),ViewCompat.LAYOUT_DIRECTION_INHERIT);
        snackbar.show();
    }
    public static Spanned fromHtml(String text){

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            return Html.fromHtml(text, Html.FROM_HTML_MODE_LEGACY);
        } else {
            return Html.fromHtml(text);
        }
    }


    
    public static void changeStatusBarColor(Activity act, String color) {
        Window window = act.getWindow();
        if(color.equals(""))
            color ="#3db1a5";
		/*if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN){
			getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
					WindowManager.LayoutParams.FLAG_FULLSCREEN);
		}*/
		/*if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT){
			window.addFlags(WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS);
		}*/
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            window.setStatusBarColor(Color.parseColor(color));
           // window.setNavigationBarColor(Color.parseColor("#00000000"));
        }
        //hideSystemUI(act);
    }
    public static void changeStatusBarColor(Activity act, String color, boolean forPay) {
        Window window = act.getWindow();
        if(color.equals(""))
            color = "#2F2F2F";

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            window.setStatusBarColor(Color.parseColor(color));
            if (!forPay)
                window.setNavigationBarColor(Color.parseColor("#00000000"));
        }

    }
    public static void hideSystemUI(Activity act) {

        View decorView = act.getWindow().getDecorView();
        decorView.setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_IMMERSIVE
                        // Set the content to appear under the system bars so that the
                        // content doesn't resize when the system bars hide and show.
                        | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                        | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                        // Hide the nav bar and status bar
                        | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_FULLSCREEN);
        //| View.SYSTEM_UI_FLAG_FULLSCREEN);
    }




    public static void showMessageOKCancel(Context cntx, String message, DialogInterface.OnClickListener okListener, DialogInterface.OnClickListener noListener) {
        AlertDialog dialog;

        try {
            if (noListener == null) {
                dialog = new AlertDialog.Builder(cntx, R.style.AppCompatAlertDialogStyle)
                        .setMessage(fromHtml(message))
                        .setPositiveButton(R.string.okk, okListener)
                        .create();
            } else {
                dialog = new AlertDialog.Builder(cntx, R.style.AppCompatAlertDialogStyle)
                        .setMessage(fromHtml(message))
                        .setPositiveButton(R.string.yes, okListener)
                        .setNegativeButton(R.string.noo, noListener)
                        .create();
            }

        dialog.show();
        dialog.setCanceledOnTouchOutside(false);
        if (Objects.requireNonNull(dialog.getWindow()).getDecorView() != null)
            overrideFonts(dialog.getWindow().getDecorView(), getMainFont(cntx));
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    public static void showMRatingDailog(Context cntx, String message, DialogInterface.OnClickListener okListener, DialogInterface.OnClickListener noListener) {
        AlertDialog dialog;
        try {
            if (noListener == null) {
                dialog = new AlertDialog.Builder(cntx, R.style.AppCompatAlertDialogStyle)
                        .setMessage(fromHtml(message))
                        .setPositiveButton(R.string.ratenow, okListener)
                        .create();
            } else {
                dialog = new AlertDialog.Builder(cntx, R.style.AppCompatAlertDialogStyle)
                        .setMessage(fromHtml(message))
                        .setPositiveButton(R.string.ratenow, okListener)
                        .setNegativeButton(R.string.ratelater, noListener)
                        .create();
            }

            dialog.show();
            dialog.setCanceledOnTouchOutside(false);
            Objects.requireNonNull(dialog.getWindow()).getDecorView();
            overrideFonts(dialog.getWindow().getDecorView(), getMainFont(cntx));
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public static void hideKeyboardFrom(Activity acti) {
        if (acti != null) {
            InputMethodManager imm = (InputMethodManager) acti.getSystemService(
                    INPUT_METHOD_SERVICE);
            View v = acti.getCurrentFocus();

            if (v == null) {
            } else {
                imm.hideSoftInputFromWindow(v.getWindowToken(), InputMethodManager.HIDE_NOT_ALWAYS);
            }
        }

    }

    public static void hideKeyboardFromActivity(Activity acti) {
        acti.getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_HIDDEN);
        View view = acti.getCurrentFocus();
        if (view != null) {
            InputMethodManager imm = (InputMethodManager) acti.getSystemService(Context.INPUT_METHOD_SERVICE);
            assert imm != null;
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }

    }
    public static void deleteCache(Context context) {
        try {
            File dir = context.getCacheDir();
            deleteDir(dir);
        } catch (Exception e) { e.printStackTrace();}
    }
    public static boolean deleteDir(File dir) {
        if (dir != null && dir.isDirectory()) {
            String[] children = dir.list();
            for (int i = 0; i < Objects.requireNonNull(children).length; i++) {
                boolean success = deleteDir(new File(dir, children[i]));
                if (!success) {
                    return false;
                }
            }
            return dir.delete();
        } else if(dir!= null && dir.isFile()) {
            return dir.delete();
        } else {
            return false;
        }
    }
    public static void showAdMobAdBanner(final Context cntx, final View rootview, int adId){
        final FrameLayout layout;
        adview = new AdView(cntx);
        switch (adId){
            case 1:
                layout = rootview.findViewById(R.id.ad1);
                break;
            case 2:
                layout = rootview.findViewById(R.id.ad2);
                break;
            default:
                layout = rootview.findViewById(R.id.ad);
                break;
        }
        adview.setAdUnitId(ADDMOBBANNERID);
        layout.addView(adview);
        AdRequest adRequest = new AdRequest.Builder().build();
        AdSize adSize = getAdSize(cntx);
        adview.setAdSize(adSize);
        adview.loadAd(adRequest);
        adview.setAdListener(new AdListener() {
            @Override
            public void onAdLoaded() {
                layout.setVisibility(View.VISIBLE);
            }
            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                layout.setVisibility(View.GONE);
                /*String errorDomain = loadAdError.getDomain();
                int errorCode = loadAdError.getCode();
                String errorMessage = loadAdError.getMessage();
                ResponseInfo responseInfo = loadAdError.getResponseInfo();
                AdError cause = loadAdError.getCause();
                Log.d("onAdFailedToLoad", "code is : " + loadAdError.toString());*/
            }
            @Override
            public void onAdOpened() {
            }
            @Override
            public void onAdClosed() {
            }
        });
        // }
    }

    private static AdSize getAdSize(Context cntx) {
        // Step 2 - Determine the screen width (less decorations) to use for the ad width.
        Display display = ((Activity)cntx).getWindowManager().getDefaultDisplay();
        DisplayMetrics outMetrics = new DisplayMetrics();
        display.getMetrics(outMetrics);

        float widthPixels = outMetrics.widthPixels;
        float density = outMetrics.density;

        int adWidth = (int) (widthPixels / density);

        // Step 3 - Get adaptive ad size and return for setting on the ad view.
        return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(cntx, adWidth);
    }



    public static void showAdMobAdInterstitialAd(Activity act){
        try {
            //if (ProcessLifecycleOwner.get().getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                if (mInterstitialAd != null) {
                    mInterstitialAd.show(act);
                } else {
                    Log.d("TAG", "The interstitial wasn't loaded yet.");
                }
            //}
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public static void loadAdMobAdInterstitialAd(Context cntx){
        //if(CompareDate()) {
            FullScreenContentCallback fullScreenContentCallback = new FullScreenContentCallback() {
                @Override
                public void onAdDismissedFullScreenContent() {
                    mInterstitialAd = null;
                    // Proceed to the next level.
                    loadAdMobAdInterstitialAd(cntx);
                }
            };
            InterstitialAd.load(
                    cntx,
                    PelakyabConstants.ASDMOBINTERTITIAL,
                    new AdRequest.Builder().build(),
                    new InterstitialAdLoadCallback() {
                        @Override
                        public void onAdLoaded(@NonNull InterstitialAd ad) {
                            mInterstitialAd = ad;
                            mInterstitialAd.setFullScreenContentCallback(fullScreenContentCallback);
                        }
                        @Override
                        public void onAdFailedToLoad(@NonNull LoadAdError adError) {
                            mInterstitialAd=null;
                            //loadAdMobAdInterstitialAd(cntx);
                        }
                    });
       // }

    }

    /*public static void loadAdMobRewardedAd(Activity cntx){

        rewardedAd = new RewardedAd(cntx,
                PelakyabConstants.addMobRewarded);
        if(CompareDate()) {
            RewardedAdLoadCallback adLoadCallback = new RewardedAdLoadCallback() {
                @Override
                public void onRewardedAdLoaded() {
                    // Ad successfully loaded.
                }
                @Override
                public void onRewardedAdFailedToLoad(LoadAdError adError) {
                    // Ad failed to load.
                }
            };
            rewardedAd.loadAd(new AdRequest.Builder().build(), adLoadCallback);
        }
    }
    public static boolean showAdMobRewardedAd(Activity activityContext){
        if(ProcessLifecycleOwner.get().getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            if (rewardedAd.isLoaded()) {
                RewardedAdCallback adCallback = new RewardedAdCallback() {
                    @Override
                    public void onRewardedAdOpened() {
                        // Ad opened.
                        Log.d("tets", "onRewardedAdOpened");
                    }
                    @Override
                    public void onRewardedAdClosed() {
                        // Ad closed.
                        Log.d("tets", "onRewardedAdClosed");
                    }
                    @Override
                    public void onUserEarnedReward(@NonNull RewardItem reward) {
                        // User earned reward.
                        Log.d("tets", "onUserEarnedReward");
                    }
                    @Override
                    public void onRewardedAdFailedToShow(AdError adError) {
                        // Ad failed to display.
                        Log.d("tets", "onRewardedAdFailedToShow");
                    }
                };
                rewardedAd.show(activityContext, adCallback);
                return true;
            } else {
                Log.d("TAG", "The rewarded ad wasn't loaded yet.");
                return false;
            }
        }
        return false;
    }*/





    @SuppressLint("HardwareIds")
    public synchronized static String id(Context context) {
        /*if (uniqueID == null) {
            SharedPreferences sharedPrefs = context.getSharedPreferences(
                    PREF_UNIQUE_ID, Context.MODE_PRIVATE);
            uniqueID = sharedPrefs.getString(PREF_UNIQUE_ID, null);      if (uniqueID == null) {
                uniqueID = UUID.randomUUID().toString();
                SharedPreferences.Editor editor = sharedPrefs.edit();
                editor.putString(PREF_UNIQUE_ID, uniqueID);
                editor.commit();
            }

        }    return uniqueID;*/

        return  Settings.Secure.getString(context.getContentResolver(),
                Settings.Secure.ANDROID_ID);

    }
    /*public static boolean checkPrm(Context cntx){
        CkPrm checkPRM = new CkPrm(cntx);
        return checkPRM.testpremium();
    }*/
    public static void showKhalafiDialog(final Activity act, int khalafi) {
        AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(act);
        LayoutInflater inflater = act.getLayoutInflater();
        View dialogView;
        if(khalafi==1)
            dialogView = inflater.inflate(R.layout.dialog_how_to_khalaufi, null);
        else if(khalafi==2)
            dialogView = inflater.inflate(R.layout.dialog_how_to_nomre, null);
        else
            dialogView = inflater.inflate(R.layout.dialog_yadavar_help, null);

        dialogBuilder.setView(dialogView);
        dialogBuilder
                .setNeutralButton(act.getString(R.string.okk), null)
                .create();
        final AlertDialog dialog = dialogBuilder.create();
        dialog.show();
        dialog.setCancelable(true);
        overrideFonts(dialog.getWindow().getDecorView(), getMainFont(act));
    }
    public static String getTimeAndDate(boolean reverse) {
        JavaSource_Calendar jb = new JavaSource_Calendar();

        DateFormat dfTime = new SimpleDateFormat("HH:mm", Locale.getDefault());
        if (reverse)
            return jb.getIranianDate() + " - " + dfTime.format(Calendar.getInstance().getTime());
        else
            return dfTime.format(Calendar.getInstance().getTime()) + " - " + jb.getIranianDate();
    }
    public static String formatNumber(String number) {

            String temp = number.replaceAll("[^\\d.]", "");
            if(!temp.equals("")) {
                DecimalFormat formatter = new DecimalFormat("#,###,###");
                return formatter.format(Integer.valueOf(temp));
            }else
                return  "0";

    }

    public static void showDialogPadakht(final Activity act, String price, final String ghabz, final String pardakht, View.OnClickListener payLisener) {
        AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(act);
        LayoutInflater inflater = act.getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_pardakht, null);
        dialogBuilder.setView(dialogView);
        dialogBuilder
                .setMessage("مبلغ قابل پرداخت: " + price)
                //.setNeutralButton("پرداخت", okListener)
                .create();
        final AlertDialog dialog = dialogBuilder.create();
        dialog.show();
        dialog.setCancelable(true);
        TextView txtShomrepardakht = dialog.findViewById(R.id.txtshomarepardakht);
        TextView txtShomareghabz = dialog.getWindow().findViewById(R.id.txtshomareghabz);
        Button btnGhaz = dialog.getWindow().findViewById(R.id.btncopyghabz);
        Button btnPardakht = dialog.getWindow().findViewById(R.id.btncopypardakht);
        Button btnPay = dialog.getWindow().findViewById(R.id.btnpardakht);
        Button btnBikhial = dialog.getWindow().findViewById(R.id.btnbikhial);
        TextView warningpardakhttext = dialog.getWindow().findViewById(R.id.warningpardakhttext);
        String warningtext = "توجه داشته باشید که پس از پرداخت قبض خلافی، اطلاعات خلافی های شما " +
                "<font Color=#F6041F><b>"+"  حداقل یک هفته و حداکثر تا دوماه " +"</b></font>"
                +" بعد توسط پلیس بروز خواهد شد. هر زمان اطلاعات بروز شد خلافی های پرداختی شما حذف خواهند شد. پس با توجه به این موضوع اقدام به پرداخت کنید و پس از پرداخت از مشخصات رسید پرداختی حتما"
                +"<font Color=#F6041F><b>"+" عکس بگیرید " +"</b></font>"
                +" و دخیره کنید.";

        warningpardakhttext.setText(fromHtml(warningtext));
        btnGhaz.setOnClickListener(v -> {
            ClipboardManager clipboard = (ClipboardManager) act.getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("شماره قبض", ghabz);
            clipboard.setPrimaryClip(clip);
            Snackbar.make(v, "شماره قبض کپی شد", Snackbar.LENGTH_LONG)
                    .setAction("بستن", null).show();
        });
        btnPardakht.setOnClickListener(v -> {
            ClipboardManager clipboard = (ClipboardManager) act.getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("شماره پرداخت", pardakht);
            clipboard.setPrimaryClip(clip);
            Snackbar.make(v, "شماره پرداخت کپی شد", Snackbar.LENGTH_LONG)
                    .setAction("بستن", null).show();

        });
        btnBikhial.setOnClickListener(v -> dialog.dismiss());
        btnPay.setOnClickListener(payLisener);
        txtShomrepardakht.setText("شماره پرداخت: " + pardakht);
        txtShomareghabz.setText("شماره قبص: " + ghabz);
        overrideFonts(dialog.getWindow().getDecorView(), "fonts/vazir.ttf");
    }

    public static void openAppRating(Context context) {
        // you can also use PelakyabConstants.PACKAGE
        String appId = context.getPackageName();
        Intent rateIntent = new Intent(Intent.ACTION_VIEW,
                Uri.parse("market://details?id=" + appId));
        boolean marketFound = false;

        // find all applications able to handle our rateIntent
        final List<ResolveInfo> otherApps = context.getPackageManager()
                .queryIntentActivities(rateIntent, 0);
        for (ResolveInfo otherApp: otherApps) {
            // look for Google Play application
            if (otherApp.activityInfo.applicationInfo.packageName
                    .equals("com.android.vending")) {

                ActivityInfo otherAppActivity = otherApp.activityInfo;
                ComponentName componentName = new ComponentName(
                        otherAppActivity.applicationInfo.packageName,
                        otherAppActivity.name
                );
                // make sure it does NOT open in the stack of your activity
                rateIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                // task reparenting if needed
                rateIntent.addFlags(Intent.FLAG_ACTIVITY_RESET_TASK_IF_NEEDED);
                // if the Google Play was already open in a search result
                //  this make sure it still go to the app page you requested
                rateIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                // this make sure only the Google Play app is allowed to
                // intercept the intent
                rateIntent.setComponent(componentName);
                context.startActivity(rateIntent);
                marketFound = true;
                break;

            }
        }

        // if GP not present on device, open web browser
        if (!marketFound) {

            CustomTabsIntent.Builder customIntent = new CustomTabsIntent.Builder();
            String packageName = "com.android.chrome";
            customIntent.build().intent.setPackage(packageName);
            customIntent.build().launchUrl(context, Uri.parse("https://play.google.com/store/apps/details?id="+appId));
        }
    }

    public static boolean CompareDate(){
        if(cafebazar) {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            try {
                Date strDate = sdf.parse("2021-02-26");
                Date today = sdf.parse(sdf.format(new Date()));
                if (today.after(strDate)) {
                    return true;
                } else if (today.equals(strDate)) {
                    return false;
                } else {
                    return false;
                }
            }catch (Exception e){
                e.printStackTrace();
                return true;
            }
        }else{
            return true;
        }
    }
    public static boolean CompareDateRate(){
        if(!google) {

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            try {
                Date strDate = sdf.parse("2021-04-13");
                Date today = sdf.parse(sdf.format(new Date()));
                if (today.after(strDate)) {
                    return true;
                } else if (today.equals(strDate)) {
                    return false;
                } else {
                    return false;
                }
            }catch (Exception e){
                e.printStackTrace();
                return true;
            }
        }{
            return true;
        }
    }
    public static String faToEn(String num) {
        return num
                .replace("۰", "0")
                .replace("۱", "1")
                .replace("۲", "2")
                .replace("۳", "3")
                .replace("۴", "4")
                .replace("۵", "5")
                .replace("۶", "6")
                .replace("۷", "7")
                .replace("۸", "8")
                .replace("۹", "9");
    }


    public static String getLocalIpAddress(){

        try {
            try (java.util.Scanner s = new java.util.Scanner(new java.net.URL("https://api.ipify.org").openStream(), "UTF-8").useDelimiter("\\A")) {
                System.out.println("My current IP address is " + s.next());
            } catch (java.io.IOException e) {
                e.printStackTrace();
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }

    public static String getKhalafiUrl(boolean khalafi) {
        //Connect & check for the location field
        HttpURLConnection connection = null;
        URL address=null;
        try {
            if(khalafi)
                address=new URL(PelakyabConstants.khalafiUrl);
            else
                address=new URL(PelakyabConstants.nomreUrl);
            connection = (HttpURLConnection) address.openConnection(Proxy.NO_PROXY);
            connection.setInstanceFollowRedirects(false);
            connection.connect();
            String expandedURL = connection.getHeaderField("Location");
            if(expandedURL != null) {
                URL expanded = new URL(expandedURL);
                address= expanded;
            }
        } catch (IOException e) {
            //System.out.println("Problem while expanding {}"+ address+ e);
            if(khalafi)
                return "http://service.rahvar120.ir/page/infractions-police";
            else
                return "http://service.rahvar120.ir/page/negativePoint-police";
        } finally {

        }
        return address+"";
    }

    public static void changLocale(Context context) {
        String lang =readLanguagePref(context);
        if(lang.equals("first")){
            lang="en";
        }
        String languageToLoad  = lang; // your language

        /*Locale locale = new Locale(languageToLoad);
        Locale.setDefault(locale);
        Configuration config = new Configuration();
        config.locale = locale;
        Configuration configuration = context.getResources().getConfiguration();
        configuration.setLocale(locale);

        context.getResources().updateConfiguration(config,
                context.getResources().getDisplayMetrics());*/

    }


    public static void showDialogLang(Activity  activity) {
        final Dialog dialog = new Dialog(activity);
        String langAsl = readLanguagePref(activity);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(false);
        dialog.setContentView(R.layout.customdialoglang);
        Objects.requireNonNull(dialog.getWindow()).setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));

        FrameLayout mDialogNo = dialog.findViewById(R.id.frmiran);
        mDialogNo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(langAsl.equals("fa")){
                    dialog.dismiss();
                }else {
                    dialog.dismiss();
                    setLanguagePref(activity, "fa");
                    restart(activity, "fa");
                }

            }
        });
        FrameLayout mDialogOk = dialog.findViewById(R.id.frmenglish);
        mDialogOk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(langAsl.equals("en")){
                    dialog.dismiss();
                }else {
                    dialog.dismiss();
                    setLanguagePref(activity, "en");
                    restart(activity, "en");
                }
            }
        });

        dialog.show();
    }

    public static void setLanguagePref(Context act, String lang) {
        SharedPreferences pres = act.getSharedPreferences(
                PelakyabConstants.PACKAGE, Context.MODE_PRIVATE);
        pres.edit().putString("lang", lang).apply();


    }
    public static String readLanguagePref(Context act) {
        SharedPreferences pres = act.getSharedPreferences(
                PelakyabConstants.PACKAGE, Context.MODE_PRIVATE);
        return pres.getString("lang", "first");
    }

    public static String getMainFont(Context act){
        SharedPreferences pres = act.getSharedPreferences(
                PelakyabConstants.PACKAGE, Context.MODE_PRIVATE);
        String lang = pres.getString("lang", "first");
        if(Objects.equals(lang, "fa")){
            return "fonts/vazir.ttf";
        }else{
            return "fonts/Roboto.ttf";
        }
    }
    public static void restart(Activity context,String lang){
        /*PackageManager packageManager = context.getPackageManager();
        Intent intent = packageManager.getLaunchIntentForPackage(context.getPackageName());
        assert intent != null;
        ComponentName componentName = intent.getComponent();
        Intent mainIntent = Intent.makeRestartActivityTask(componentName);
        context.startActivity(mainIntent);
        Runtime.getRuntime().exit(0);*/
        ProcessPhoenix.triggerRebirth(context);

/*

        Intent intent = new Intent(context, MainPelak.class);
        context.startActivity(intent);
        context.finishAffinity();*/
        /*Configuration config = context.getResources().getConfiguration();


        if (config.locale.getLanguage().equals(lang)) {
            context.recreate();  //this is used for recreate activity
            Locale locale = new Locale(lang);
            Locale.setDefault(locale);
            config.locale = locale;
            context.getResources().updateConfiguration(config, context.getResources().getDisplayMetrics());

        }*/
    }


    public static String readFirstOpenappLocale(Context act) {
        SharedPreferences pres = act.getSharedPreferences(
                PelakyabConstants.PACKAGE, Context.MODE_PRIVATE);
        return pres.getString("langdef", "F11");
    }

    public static void setFirstOpenappLocale(Context act, String lang) {
        SharedPreferences pres = act.getSharedPreferences(
                PelakyabConstants.PACKAGE, Context.MODE_PRIVATE);
        pres.edit().putString("langdef", lang).apply();


    }







}
