package com.blueprogrammer.pelakyab.activity;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;

import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.akexorcist.localizationactivity.ui.LocalizationActivity;
import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.pelakyab.fragment.SabtKmFragment;
import com.blueprogrammer.pelakyab.fragment.SettingFragment;
import com.blueprogrammer.utils.PelakyabConstants;
import com.blueprogrammer.utils.SharedHelper;


public class HeaderFooter extends LocalizationActivity {

	boolean installed;
	Animation slide, slideover;
	Boolean checkanimlefBoolean =true;

	ImageView btnset, btnsendEmail;
    public void onCreate(Bundle savedInstanceState) {
         super.onCreate(savedInstanceState);
		//Fabric.with(this, new Crashlytics());
		setLanguage(PelakyabConstants.readLanguagePref(getBaseContext()));
	 	setContentView(R.layout.headerfooter);

		PelakyabConstants.changeStatusBarColor(HeaderFooter.this, "#3db1a5");
         btnset = findViewById(R.id.btnset);
         btnsendEmail = findViewById(R.id.btnsendemail);



		if(PelakyabConstants.readLanguagePref(this).equals("fa")){
			btnset.setImageResource(R.drawable.pleak_drawer);

		}else{
			btnset.setImageResource(R.drawable.ic_humburger);
		}

		if(!PelakyabConstants.google){
			btnsendEmail.setVisibility(View.GONE);
		}


         
         installed  =   appInstalledOrNot("com.farsitel.bazaar"); 
         
         //
         String menuFragment = getIntent().getStringExtra("ClassName");
         if (menuFragment != null)
 	    {
 	        if (menuFragment.equals("SabtYadavarFragment"))
 	        {
			    	final FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
			  		Fragment fragment = new SabtKmFragment();
			        ft.setCustomAnimations(R.anim.grow_from_middle,R.anim.shrink_to_middle);
			        ft.replace(R.id.frame_container, fragment, "SabtKmFragment");
				    SharedHelper.setBackFragName(getApplicationContext(), "YadAvarFragment");
			        ft.commit();
 	        }
 	    }

    }

    

	 public void btnbtnClick(View v)
	 {

		if(v.getId()==R.id.btnsetting) {
			Fragment preferenceFragment = new SettingFragment();
			FragmentManager fragmentManager = getSupportFragmentManager();
			fragmentManager.beginTransaction()
					.replace(R.id.frame_container, preferenceFragment, "settingfragment").commit();
		}else if(v.getId() ==R.id.btnsendemail) {
			PelakyabConstants.showDialogLang(HeaderFooter.this);
		}else if (v.getId()==R.id.btnrate){
			if(PelakyabConstants.cafebazar) {
				if (installed) {
					Intent localIntent = new Intent("android.intent.action.EDIT", Uri.parse("bazaar://details?id=" + getPackageName()));
					startActivity(localIntent);
				} else {
					Uri uri = Uri.parse("http://cafebazaar.ir/app/com.blueprogrammer.pelakyab/?l=fa");
					Intent intent = new Intent(Intent.ACTION_VIEW, uri);
					startActivity(intent);
				}
			}else if(PelakyabConstants.google){
				PelakyabConstants.openAppRating(this);
			}
			else if(PelakyabConstants.myket && appInstalledOrNot("ir.mservices.market")){
                lunchMyket();
            }else if(PelakyabConstants.iranapps ){
				try {
					Intent localIntent = new Intent("android.intent.action.EDIT", Uri.parse("iranapps://app/" + getPackageName()+"?a=comment&r=5"));
					startActivity(localIntent);
				}catch (Exception e){
					launchMarket();
				}

			}else{
				launchMarket();
			}
		 }
	 }
	private void launchMarket() {
		Uri uri = Uri.parse("market://details?id=" + getPackageName());
		Intent myAppLinkToMarket = new Intent(Intent.ACTION_VIEW, uri);
		try {
			startActivity(myAppLinkToMarket);
		} catch (ActivityNotFoundException e) {
			Toast.makeText(this, " مارکتی پیدا نشد", Toast.LENGTH_LONG).show();
		}
	}
    private void lunchMyket(){
		String url= "myket://comment?id="+getPackageName();
		Intent intent = new Intent();
		intent.setAction(Intent.ACTION_VIEW);
		intent.setData(Uri.parse(url));
        try {
			startActivity(intent);
        } catch (ActivityNotFoundException e) {
        	e.printStackTrace();
            Toast.makeText(this, " مایکت رانصب کنید", Toast.LENGTH_LONG).show();
			//openAppRating(this);
        }

    }

	  public boolean appInstalledOrNot(String uri) {
		    PackageManager pm = getPackageManager();
		    boolean app_installed;
		    try {
		        pm.getPackageInfo(uri, PackageManager.GET_ACTIVITIES);
		        app_installed = true;
		    }
		    catch (PackageManager.NameNotFoundException e) {
		        app_installed = false;
		    }
		    return app_installed ;
		}



}
