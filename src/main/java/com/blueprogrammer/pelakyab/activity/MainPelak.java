package com.blueprogrammer.pelakyab.activity;


import android.Manifest;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.StrictMode;
import android.provider.Settings;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.Animation.AnimationListener;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.work.BackoffPolicy;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;

import com.blueprogrammer.newfichear.DatabaseHelper;
import com.blueprogrammer.pelakyab.BuildConfig;
import com.blueprogrammer.pelakyab.ChkNet;
import com.blueprogrammer.pelakyab.JSONParser;
import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.pelakyab.adapter.NavDrawerListAdapter;
import com.blueprogrammer.pelakyab.fragment.AllTarikhcheFrg;
import com.blueprogrammer.pelakyab.fragment.CarListFrg;
import com.blueprogrammer.pelakyab.fragment.ErtebatBaMaFrg;
import com.blueprogrammer.pelakyab.fragment.EybYabiFrg;
import com.blueprogrammer.pelakyab.fragment.KhalafiFrg;
import com.blueprogrammer.pelakyab.fragment.KhalafiFrg1;
import com.blueprogrammer.pelakyab.fragment.ListNerkhNomreManfiFragment;
import com.blueprogrammer.pelakyab.fragment.NerkheJarayemFragment;
import com.blueprogrammer.pelakyab.fragment.NewPelakFrg;
import com.blueprogrammer.pelakyab.fragment.NomreManfiFrg;

import com.blueprogrammer.pelakyab.fragment.PayAvarezTemp;
import com.blueprogrammer.pelakyab.fragment.PelakFragment;
import com.blueprogrammer.pelakyab.fragment.PelakMotorFrg;
import com.blueprogrammer.pelakyab.fragment.SabtKmFragment;
import com.blueprogrammer.pelakyab.fragment.YadAvarFragment;
import com.blueprogrammer.pelakyab.model.NavDrawerItem;
import com.blueprogrammer.pelakyab.model.NewVersionBean;
import com.blueprogrammer.roomdatabase.AppDatabase;
import com.blueprogrammer.utils.DialogForAll;
import com.blueprogrammer.utils.PelakyabConstants;
import com.blueprogrammer.utils.SharedHelper;
import com.blueprogrammer.worker.ReminderWork;
import com.blueprogrammer.worker.WedReminderWork;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.play.core.appupdate.AppUpdateInfo;
import com.google.android.play.core.appupdate.AppUpdateManager;
import com.google.android.play.core.appupdate.AppUpdateManagerFactory;
import com.google.android.play.core.install.InstallState;
import com.google.android.play.core.install.InstallStateUpdatedListener;
import com.google.android.play.core.install.model.AppUpdateType;
import com.google.android.play.core.install.model.InstallStatus;
import com.google.android.play.core.install.model.UpdateAvailability;
import com.google.android.play.core.tasks.Task;
import com.google.firebase.crashlytics.FirebaseCrashlytics;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import static android.content.Intent.FLAG_ACTIVITY_NEW_TASK;
//import ir.adad.client.Adad;



public class MainPelak extends HeaderFooter {

	AppUpdateManager appUpdateManager;
	private static final int MY_UPDATE_REQUEST_CODE = 18596;
	//public String fonts = "BMitraBd.ttf";
	ExpandableListView expListView;
	boolean installed;
	Snackbar snackbar;
	ViewGroup ctrattack;
	private int positionSelect = 0;
	ViewGroup vg;
	private int first = 0;
	private DrawerLayout mDrawerLayout;
	private ListView mDrawerList;
	private ActionBarDrawerToggle mDrawerToggle;
	private String[] navMenuTitles;
	private TypedArray navMenuIcons;
	ImageView btnset;
	public String fonts1 = "BMitraBd.ttf";
	private ArrayList<NavDrawerItem> navDrawerItems;
	private NavDrawerListAdapter adapter;
	//final String[] perms = {"android.permission.READ_PHONE_STATE", "android.permission.WRITE_EXTERNAL_STORAGE"};
	final int MY_PERMISSIONS_REQUEST_READ_CONTACTS = 244;
	final int MY_PERMISSIONS_REQUEST_WRITE_EXTERNAL_STORAGE = 242;
	JSONParser jParser = new JSONParser();
	JSONParser jsonParser = new JSONParser();
	boolean showne = false;
	Boolean checkprem = false;
	private String url_addimei = "https://blueprogrammer.ir/PelakYab/addimei.php";

	private static final String TAG_SUCCESS = "success";
	String impVersion = "0", impInformation = "", urldownlods = "";
	JSONArray products = null;
	boolean per = false, actor = false, about = false;
	String appVersion;




	@Override
	public void onCreate(Bundle savedInstanceState) {
		//PelakyabConstants.changLocale(getBaseContext());
		setTheme(R.style.AppTheme);
		super.onCreate(savedInstanceState);


		PelakyabConstants.changeStatusBarColor(this, "#3db1a5");
		ctrattack = findViewById(R.id.snackcordin);


		List<String> testDeviceIds = Arrays.asList("DB2E2E19008FEC94953076F79C74B68B", "8DA0D99758B2D4D6DFE71E7841F181EC");
		RequestConfiguration configuration =
				new RequestConfiguration.Builder().setTestDeviceIds(testDeviceIds).build();
		MobileAds.setRequestConfiguration(configuration);

		AppDatabase.getInstance(getApplication());

		PelakyabConstants.loadAdMobAdInterstitialAd(getApplicationContext());

		try {
			PeriodicWorkRequest periodicWork = new PeriodicWorkRequest.Builder(ReminderWork.class, 15, TimeUnit.MINUTES)
					.setBackoffCriteria(BackoffPolicy.LINEAR, PeriodicWorkRequest.MIN_BACKOFF_MILLIS, TimeUnit.MILLISECONDS)
					.build();
			//WorkManager.getInstance(getApplicationContext()).enqueue(periodicWork);
			WorkManager.getInstance(getApplicationContext()).enqueueUniquePeriodicWork(PelakyabConstants.REMINDERWORKERTAG, ExistingPeriodicWorkPolicy.KEEP, periodicWork);

			PeriodicWorkRequest periodicWorkwdn = new PeriodicWorkRequest.Builder(WedReminderWork.class, 60, TimeUnit.MINUTES)
					.setBackoffCriteria(BackoffPolicy.LINEAR, PeriodicWorkRequest.MIN_BACKOFF_MILLIS, TimeUnit.MILLISECONDS)
					.build();
			WorkManager.getInstance(getApplicationContext()).enqueueUniquePeriodicWork(PelakyabConstants.REMINDERWORKERTAGWED, ExistingPeriodicWorkPolicy.REPLACE, periodicWorkwdn);
		}catch (Exception e){
			e.printStackTrace();
		}

		if(PelakyabConstants.readLanguagePref(getApplicationContext()).equals("first")){
			PelakyabConstants.showDialogLang(this);
		}
		new Thread() {
			public void run() {
				FirebaseCrashlytics.getInstance().setCrashlyticsCollectionEnabled(true);
				FirebaseCrashlytics crashlyticss = FirebaseCrashlytics.getInstance();
			}
		}.start();




		vg = findViewById(R.id.lldata);
		ViewGroup.inflate(this, R.layout.activity_fixed_tabs, vg);

		StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
		StrictMode.setThreadPolicy(policy);
		//}


		new Thread() {
			public void run() {
				DatabaseHelper db = new DatabaseHelper(getApplicationContext());
				db.getreadableDB();
			}
		}.start();




		appVersion = BuildConfig.VERSION_NAME;
		appVersion = appVersion.replace(".", "");
		final SharedPreferences preferences2 = getSharedPreferences(getPackageName(), 0);
		Editor editor = preferences2.edit();
		editor.putString("version", appVersion);
		editor.apply();




		//installed  =   appInstalledOrNot("com.blueprogrammer.biyab");
		init();

		InputMethodManager imm = (InputMethodManager) getSystemService(
				Context.INPUT_METHOD_SERVICE);
		View v = getCurrentFocus();
		if (v == null) {

		} else {
			imm.hideSoftInputFromWindow(v.getWindowToken(), InputMethodManager.HIDE_NOT_ALWAYS);
		}

		//Typeface face = Typeface.createFromAsset(getAssets(), "fonts/" + fonts + "");
		ImageView btnsendemail = findViewById(R.id.btnsendemail);
		final SharedPreferences preferences = getSharedPreferences(getPackageName(), 0);
		Boolean check = preferences.getBoolean("nett1", false);




		String menuFragment = getIntent().getStringExtra("ClassName");
		if (menuFragment != null) {
			if (menuFragment.equals("SabtYadavarFragment")) {
				final FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
				Fragment fragment = new SabtKmFragment();
				ft.setCustomAnimations(R.anim.grow_from_middle, R.anim.shrink_to_middle);
				ft.replace(R.id.frame_container, fragment, "SabtKmFragment");
				SharedHelper.setBackFragName(getApplicationContext(), "YadAvarFragment");
				ft.commit();
			} else {
				displayView(0, false);
			}
		} else {
			displayView(0, false);
		}



		//MobileAds.initialize(this, PelakyabConstants.ADDMOBKEY);


		new Thread() {
			public void run() {
				MobileAds.initialize(getApplicationContext(), initializationStatus -> {
				});
			}
		}.start();

		//Tapsell.initialize(getApplicationContext(), PelakyabConstants.appKey);

		checkMyUpdate();



		new Thread() {
			public void run() {
				sendBroadcast(new Intent(getApplicationContext(), com.blueprogrammer.utils.OnBootReceiver.class));
				sendBroadcast(new Intent(getApplicationContext(), com.blueprogrammer.utilityjobs.YadOnBootReceiver.class));
			}
		}.start();

	}

	/*@Override
	public void onDestroy() {
		super.onDestroy();
		PelakyabConstants.adview.removeAllViews();
		PelakyabConstants.adview.destroy();

	}*/

	/*private boolean appInstalledOrNot(String uri) {
	    PackageManager pm = getPackageManager();
	    boolean app_installed = false;
	    try {
	        pm.getPackageInfo(uri, PackageManager.GET_ACTIVITIES);
	        app_installed = true;
	    }
	    catch (PackageManager.NameNotFoundException e) {
	        app_installed = false;
	    }
	    return app_installed ;
	}*/



	boolean doubleBackToExitPressedOnce = false;
	public void onBackPressed() {

		if (doubleBackToExitPressedOnce) {
			super.onBackPressed();
			return;
		}
		DrawerLayout drawer = findViewById(R.id.drawer_layout);
		if (drawer.isDrawerOpen(GravityCompat.START)) {
			drawer.closeDrawer(GravityCompat.START);
		}

		try {
			String classname= SharedHelper.getBackFragName(getApplicationContext());
			if(classname!="") {
				Fragment frg = (Fragment) Class.forName(getPackageName() + ".fragment." +classname).newInstance();
				FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
				ft.setCustomAnimations(R.anim.push_down_in, R.anim.push_down_out);
				ft.replace(R.id.frame_container, frg);
				ft.commit();
			}else{
				this.doubleBackToExitPressedOnce = true;
				Toast.makeText(this, getString(R.string.lamsforexit), Toast.LENGTH_SHORT).show();
				new Handler().postDelayed(new Runnable() {
					@Override
					public void run() {
						doubleBackToExitPressedOnce=false;
					}
				}, 2000);
			}
		} catch (IllegalAccessException | ClassNotFoundException | InstantiationException e) {
			e.printStackTrace();
		}

	}


	public void btnbtnClick(View v) {
		super.btnbtnClick(v);
		super.btnbtnClick(v);
		switch (v.getId()) {
			case R.id.btnset:
				InputMethodManager imm = (InputMethodManager) getSystemService(
						Context.INPUT_METHOD_SERVICE);
				View vv = getCurrentFocus();
				if (vv == null) {
				} else {
					imm.hideSoftInputFromWindow(vv.getWindowToken(), InputMethodManager.HIDE_NOT_ALWAYS);
				}
				if (mDrawerLayout.isDrawerOpen(GravityCompat.START)) {
					mDrawerLayout.closeDrawer(GravityCompat.START);
				} else {
					mDrawerList.setItemChecked(positionSelect, true);
					mDrawerList.setSelection(positionSelect);
					mDrawerLayout.openDrawer(mDrawerList);
				}

				break;


			default:
				break;
		}


	}

	public void displayView(int position, boolean closedrawer) {
		// update the main content by replacing fragments
		Fragment fragment = null;
		//Appodeal.hide(this, Appodeal.BANNER_VIEW);
		/*Fragment [] fragmentt = {
				//new PelakFragment(),
				//new PelakMotorFrg(),
				//new NewPelakFrg(),
				//new KhalafiFrg1(),
				//new NomreManfiFrg1(),
				//new PayAvarezTemp(),
				//new CarListFrg(),
				//new EybYabiFrg(),
				//new AllTarikhcheFrg(),
				//new YadAvarFragment(),
				//new ListNerkhNomreManfiFragment(),
				//new NerkheJarayemFragment(),
				//new ErtebatBaMaFrg()
		};*/

		String lang = PelakyabConstants.readLanguagePref(getBaseContext());


		if(lang.equals("fa")) {
			switch (position) {
				case 0:
					fragment = new PelakFragment();
					break;
				case 1:
					fragment = new PelakMotorFrg();
					break;
				case 2:
					fragment = new NewPelakFrg();
					break;
				case 3:
					fragment = new KhalafiFrg();
					break;
				case 4:
					fragment = new NomreManfiFrg();
					break;
				case 5:
					fragment = new PayAvarezTemp();
					break;
				case 6:
					//sabt moshakhasat
					fragment = new CarListFrg();
					break;
				case 7:
					//eib yabi
					fragment = new EybYabiFrg();
					final SharedPreferences preferences = getSharedPreferences(PelakyabConstants.BUNDLE_RECYCLER_LAYOUT, 0);
					Editor editor = preferences.edit();
					editor.putInt("RESTORE", 0);
					editor.apply();
					break;
				case 8:
					//All Tarikhche
					fragment = new AllTarikhcheFrg();
					break;
				case 9:
					//reminder
					fragment = new YadAvarFragment();
					break;
				case 10:
					fragment = new ListNerkhNomreManfiFragment();
					break;
				case 11:
					fragment = new NerkheJarayemFragment();
					break;
				case 12:
					fragment = new ErtebatBaMaFrg();
					break;
				case 13:
					this.finish();
					System.exit(0);
					break;
				default:
					break;
			}
		}else{
			switch (position) {
				case 0:
					fragment = new PelakFragment();
					break;
				case 1:
					fragment = new NewPelakFrg();
					break;
				case 2:
					fragment = new KhalafiFrg();
					break;
				case 3:
					fragment = new NomreManfiFrg();
					break;
				case 4:
					fragment = new PayAvarezTemp();
					break;
				case 5:
					//sabt moshakhasat
					fragment = new CarListFrg();
					break;
				case 6:
					fragment = new AllTarikhcheFrg();
					break;
				case 7:
					fragment = new ErtebatBaMaFrg();
					break;
				case 8:
					this.finish();
					System.exit(0);
					break;
				default:
					break;
			}
		}
		positionSelect = position;
		if (fragment != null) {
			if (first != 0) {
				if (mDrawerLayout.isDrawerOpen(GravityCompat.START)) {
					mDrawerLayout.closeDrawer(GravityCompat.START);
				} else {
					mDrawerLayout.postDelayed(new Runnable() {
						@Override
						public void run() {
							mDrawerList.setItemChecked(position, true);
							mDrawerList.setSelection(position);
							if(!closedrawer)
								mDrawerLayout.openDrawer(mDrawerList);
						}
					}, 50);

				}
			} else {

				mDrawerLayout.postDelayed(new Runnable() {
					@Override
					public void run() {
						mDrawerList.setItemChecked(position, true);
						mDrawerList.setSelection(position);
						first = 1;
					}
				}, 50);

			}
			if(position==0){
				FragmentManager fragmentManager = getSupportFragmentManager();
				fragmentManager.beginTransaction()
						.replace(R.id.frame_container, fragment).commit();
			}else {
				//new Handler().postDelayed(() -> {
				FragmentManager fragmentManager = getSupportFragmentManager();
				fragmentManager.beginTransaction()
						.replace(R.id.frame_container, fragment).commit();
				//}, 100);
			}


		} else {
			// error in creating fragment
			//Log.e("MainActivity", "Error in creating fragment");
		}

	}


	@Override
	public void onRequestPermissionsResult(int requestCode,
										   String permissions[], int[] grantResults) {
		super.onRequestPermissionsResult(requestCode, permissions, grantResults);
		switch (requestCode) {
			case MY_PERMISSIONS_REQUEST_WRITE_EXTERNAL_STORAGE: {
				// If request is cancelled, the result arrays are empty.
				if (grantResults.length > 0
						&& grantResults[0] == PackageManager.PERMISSION_GRANTED) {
					// permission was granted, yay! Do the
					// contacts-related task you need to do.
				} else {
				}
				break;
			}
			case MY_PERMISSIONS_REQUEST_READ_CONTACTS: {
				Map<String, Integer> perms = new HashMap<String, Integer>();
				// Initial
				perms.put(Manifest.permission.READ_PHONE_STATE, PackageManager.PERMISSION_GRANTED);
				perms.put(Manifest.permission.WRITE_EXTERNAL_STORAGE, PackageManager.PERMISSION_GRANTED);
				// Fill with results
				for (int i = 0; i < permissions.length; i++)
					perms.put(permissions[i], grantResults[i]);
				// Check for ACCESS_FINE_LOCATION
				if (perms.get(Manifest.permission.READ_PHONE_STATE) == PackageManager.PERMISSION_GRANTED) {
					// All Permissions Granted
					final SharedPreferences preferences = getSharedPreferences(getPackageName(), 0);
				} else {
					// Permission Denied
					Toast.makeText(MainPelak.this, "برخی از دسترسی ها داده نشده", Toast.LENGTH_SHORT)
							.show();
				}
				break;
			}
			default:
				break;
			// other 'case' lines to check for other
			// permissions this app might request
		}
	}

	@SuppressWarnings("ResourceType")
	private void init() {
		// TODO Auto-generated method stub
		btnset = findViewById(R.id.btnset);
		slide = AnimationUtils.loadAnimation(getApplicationContext(),
				R.anim.left_to_right);
		slideover = AnimationUtils.loadAnimation(getApplicationContext(),
				R.anim.right_to_left);
		//mTitle =  "پلاک ياب";
		navMenuTitles = getResources().getStringArray(R.array.nav_drawer_items);

		// nav drawer icons from resources
		navMenuIcons = getResources().obtainTypedArray(R.array.nav_drawer_icons);

		mDrawerLayout = findViewById(R.id.drawer_layout);
		mDrawerList = findViewById(R.id.list_slidermenu);
		mDrawerList.setChoiceMode(ListView.CHOICE_MODE_SINGLE);
		String lang = PelakyabConstants.readLanguagePref(getBaseContext());


		navDrawerItems = new ArrayList<>();
		// Home


			//Search pelak
			navDrawerItems.add(new NavDrawerItem(navMenuTitles[0], navMenuIcons.getResourceId(0, -1), false, ""));
			//pelak motor
		if(lang.equals("fa")) {
			navDrawerItems.add(new NavDrawerItem(navMenuTitles[14], navMenuIcons.getResourceId(14, -1), false, ""));
		}
		//pelak jadid
		navDrawerItems.add(new NavDrawerItem(navMenuTitles[11], navMenuIcons.getResourceId(11, -1), false, ""));
		//estelam khalafi
		navDrawerItems.add(new NavDrawerItem(navMenuTitles[1], navMenuIcons.getResourceId(1, -1), false, ""));
		// estelam nomre
		navDrawerItems.add(new NavDrawerItem(navMenuTitles[2], navMenuIcons.getResourceId(2, -1), false, ""));
		// Pardakht Avarezi
		navDrawerItems.add(new NavDrawerItem(navMenuTitles[13], navMenuIcons.getResourceId(13, -1), false, ""));
		// sabt moshakhaste khodro
		navDrawerItems.add(new NavDrawerItem(navMenuTitles[3], navMenuIcons.getResourceId(3, -1), false, ""));

		if(lang.equals("fa")) {
			// eibyabi khodro
			navDrawerItems.add(new NavDrawerItem(navMenuTitles[4], navMenuIcons.getResourceId(4, -1), false, ""));
		}
		//Tarikhche
		navDrawerItems.add(new NavDrawerItem(navMenuTitles[12], navMenuIcons.getResourceId(12, -1), false, ""));

		if(lang.equals("fa")) {
			//Yadavari Taviz GHateat
			navDrawerItems.add(new NavDrawerItem(navMenuTitles[6], navMenuIcons.getResourceId(6, -1), false, ""));
			//nomre manfi takhalofat
			navDrawerItems.add(new NavDrawerItem(navMenuTitles[7], navMenuIcons.getResourceId(7, -1), false, ""));
			//nerkhe jarayem
			navDrawerItems.add(new NavDrawerItem(navMenuTitles[8], navMenuIcons.getResourceId(8, -1), false, ""));
		}
		//ertebat ba ma
		navDrawerItems.add(new NavDrawerItem(navMenuTitles[9], navMenuIcons.getResourceId(9, -1), false, ""));
		//exit
		navDrawerItems.add(new NavDrawerItem(navMenuTitles[10], navMenuIcons.getResourceId(10, -1), false, ""));



		// Recycle the typed array
		navMenuIcons.recycle();
		mDrawerList.smoothScrollToPosition(5);
		mDrawerList.setOnItemClickListener(new SlideMenuClickListener());

		adapter = new NavDrawerListAdapter(getApplicationContext(),
				navDrawerItems);
		mDrawerList.setAdapter(adapter);
		mDrawerToggle = new ActionBarDrawerToggle(this, mDrawerLayout,
				R.string.app_menu, // nav drawer open - description for accessibility
				R.string.app_not // nav drawer close - description for accessibility
		) {
			public void onDrawerClosed(View view) {}
			public void onDrawerOpened(View drawerView) {}
			public void onDrawerStateChanged(int newState) {
				if (newState == DrawerLayout.STATE_SETTLING) {
					if (!mDrawerLayout.isDrawerOpen(Gravity.START)) {
						// starts opening
						if (slide.hasEnded() || !slide.hasStarted()) {
							btnset.startAnimation(slide);
							slide.setAnimationListener(new AnimationListener() {
								public void onAnimationStart(Animation animation) {}
								public void onAnimationRepeat(Animation animation) {}
								public void onAnimationEnd(Animation animation) {
									checkanimlefBoolean = false;
								}
							});
						}
				} else {
						// closing drawer
						if (slideover.hasEnded() || !slideover.hasStarted()) {
							btnset.startAnimation(slideover);
							slideover.setAnimationListener(new AnimationListener() {
								public void onAnimationStart(Animation animation) {}
								public void onAnimationRepeat(Animation animation) {}
								public void onAnimationEnd(Animation animation) {
									checkanimlefBoolean = true;
								}
							});
						}
					}
				}
			}
		};
		mDrawerLayout.addDrawerListener(mDrawerToggle);
	}
	@Override
	public void onStart() {
		super.onStart();
		PelakyabConstants.shouldLoadAds = true;
	}

	@Override
	public void onStop() {
		PelakyabConstants.shouldLoadAds = false;
		super.onStop();
	}


	private class SlideMenuClickListener implements
			ListView.OnItemClickListener {
		@Override
		public void onItemClick(AdapterView<?> parent, View view, int position,
								long id) {
			displayView(position, false);
			// display view for selected nav drawer item

		}
	}


	class CheckNewVer extends AsyncTask<String, String, NewVersionBean> {

		NewVersionBean newVer = new NewVersionBean();
		JSONParser jParser = new JSONParser();
		JSONArray products = null;


		@Override
		protected void onPreExecute() {
			super.onPreExecute();
		}
		protected NewVersionBean doInBackground(String... args) {
			//PackageInfo pInfo;
			HashMap<String, String> params = new HashMap<>();
			// getting JSON string from URL
			JSONObject json = jParser.makeHttpRequest(newVer.getUrl_version(), "GET", params);
			if(json!=null){
				try {
					int success = json.getInt(NewVersionBean.getTagSuccess());
					if (success == 1) {
						products = json.getJSONArray(NewVersionBean.getTagProducts());
						JSONObject c = products.getJSONObject(0);
						newVer.setImpVersion(c.getString(NewVersionBean.getVERSION()));
						newVer.setImpInformation(c.getString(NewVersionBean.getINFORMATION()));
						newVer.setUrldownlods(c.getString(NewVersionBean.getURLDOWNLOAD()));
						newVer.setUrildownlods(c.getString(NewVersionBean.getURILDOWNLOAD()));
						newVer.setVerOk(true);

					}

				}catch (JSONException e) {
					e.printStackTrace();
				}
			}else{
			}
			return newVer;
		}

		protected void onPostExecute(NewVersionBean data) {
			// updating UI from Background Thread
			if (data.getVerOk()) {
				runOnUiThread(() -> {
					if (!data.isShowne()) {

						final DialogForAll mosi = new DialogForAll(MainPelak.this);
						mosi.setForNew(data.getImpVersion(), data.getImpInformation());
						try {
							mosi.show();
							mosi.Yes.setOnClickListener(vi -> mosi.dismiss());
							mosi.No.setOnClickListener(vi -> {
								if(PelakyabConstants.cafebazar){
									try {
										Intent intent = new Intent(Intent.ACTION_VIEW);
										intent.setData(Uri.parse("bazaar://details?id=" + getPackageName()));
										intent.setPackage("com.farsitel.bazaar");
										startActivity(intent);
									}catch (ActivityNotFoundException anfe) {
										startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://cafebazaar.ir/app/" + getPackageName())));
									}

								}else {
									try {
										Intent intent = new Intent(Intent.ACTION_VIEW);
										intent.setData(Uri.parse(
												"https://play.google.com/store/apps/details?id="+ getPackageName()));
										intent.setPackage("com.android.vending");
										startActivity(intent);
									} catch (ActivityNotFoundException anfe) {
										startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=" + getPackageName())));
									}
								}

							});
							showne = true;
						}catch (WindowManager.BadTokenException e) {
							e.printStackTrace();
						}
					}

				});
			}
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

	public String getPackage(){
		return getApplicationContext().getPackageName();
		//return "com.blueprogrammer.pelakyab";
	}

	public void checkInAppUpdate(){
		if (android.os.Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {

			appUpdateManager = AppUpdateManagerFactory.create(getBaseContext());
			Task<AppUpdateInfo> appUpdateInfoTask = appUpdateManager.getAppUpdateInfo();
// Checks that the platform will allow the specified type of update.
			appUpdateInfoTask.addOnSuccessListener(appUpdateInfo -> {
				if (appUpdateInfo.updateAvailability() == UpdateAvailability.UPDATE_AVAILABLE
						// For a flexible update, use AppUpdateType.FLEXIBLE
						&& appUpdateInfo.isUpdateTypeAllowed(AppUpdateType.FLEXIBLE)) {
					try {
						appUpdateManager.startUpdateFlowForResult(
								appUpdateInfo,
								AppUpdateType.FLEXIBLE,
								this,
								MY_UPDATE_REQUEST_CODE);
					} catch (IntentSender.SendIntentException e) {
						e.printStackTrace();
					}
				}/*if (appUpdateInfo.updateAvailability() == UpdateAvailability.DEVELOPER_TRIGGERED_UPDATE_IN_PROGRESS){
					try {
						appUpdateManager.startUpdateFlowForResult(
								// Pass the intent that is returned by 'getAppUpdateInfo()'.
								appUpdateInfo,
								// Or 'AppUpdateType.FLEXIBLE' for flexible updates.
								AppUpdateType.IMMEDIATE,
								// The current activity making the update request.
								this,
								// Include a request code to later monitor this update request.
								MY_UPDATE_REQUEST_CODE);
					} catch (IntentSender.SendIntentException e) {
						e.printStackTrace();
					}

				}*/
			});
		}else{
			checkMyUpdate();
		}
	}

	public void checkMyUpdate(){
		if (ChkNet.isNetAva(this)) {
			try {
				new CheckNewVer().execute();
			}catch (Exception e){
				e.printStackTrace();
			}
		}
	}
	@Override
	public void onActivityResult(int requestCode, int resultCode, Intent data) {
		super.onActivityResult(requestCode, resultCode, data);

	}
	@Override
	protected void onResume() {
		super.onResume();
	}







}

