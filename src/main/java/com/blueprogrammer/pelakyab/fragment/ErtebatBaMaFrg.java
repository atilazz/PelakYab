package com.blueprogrammer.pelakyab.fragment;


import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.blueprogrammer.pelakyab.BuildConfig;
import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.utils.PelakyabConstants;
import com.google.android.material.floatingactionbutton.FloatingActionButton;


public class ErtebatBaMaFrg extends Fragment {

	//public String fonts="Far_Badr.ttf";



	Boolean checkprem = false;
	public ErtebatBaMaFrg(){}
	
	@Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState) {
 
        View rootView = inflater.inflate(R.layout.ertebatbama, container, false);
        
        InputMethodManager imm = (InputMethodManager)requireActivity().getSystemService(
				Context.INPUT_METHOD_SERVICE);
		View v=requireActivity().getCurrentFocus();
	    if(v==null){
	    }
	    else{
	    	imm.hideSoftInputFromWindow(v.getWindowToken(), InputMethodManager.HIDE_NOT_ALWAYS);
	    }

	    
	    requireActivity().getWindow().setSoftInputMode(
				WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN);


		final TextView txtHeadSend = rootView.findViewById(R.id.abouthead2);

		final TextView txtVer = rootView.findViewById(R.id.txtVer);
		final TextView txtprogrammer = rootView.findViewById(R.id.txtprogrammer);


		final FloatingActionButton btnemail = rootView.findViewById(R.id.btnemail);
		final FloatingActionButton btntelegram = rootView.findViewById(R.id.btntelegram);
		//final FloatingActionButton btnchannel = rootView.findViewById(R.id.btnchannel);
		//final FloatingActionButton btnbluthooth = rootView.findViewById(R.id.btnbluthooth);

		
		String version	= BuildConfig.VERSION_NAME;

		
		
		Typeface face = Typeface.createFromAsset(requireActivity().getAssets(), PelakyabConstants.getMainFont(requireContext()));
		


		txtVer.setTypeface(face);
		txtprogrammer.setTypeface(face);
		txtHeadSend.setTypeface(face, Typeface.BOLD);
/*
		txtVer.setTextSize(TypedValue.COMPLEX_UNIT_SP, 28);
		txtprogrammer.setTextSize(TypedValue.COMPLEX_UNIT_SP, 22);
		txtHeadSend.setTextSize(TypedValue.COMPLEX_UNIT_SP, 22);*/





		txtHeadSend.setText(R.string.contactuswithemailortel);


		if(checkprem){
			txtVer.setText(Html.fromHtml("<b>نسخه طلایی "+version+"</b>"));
		}else if(PelakyabConstants.cafebazar){
			txtVer.setText(Html.fromHtml("<b>نسخه کافه بازار "+version+"</b>"));
		}else{
			txtVer.setText(Html.fromHtml(getString(R.string.version)+version));
		}

		txtprogrammer.setText(R.string.programming);


		/*btnchannel.setOnClickListener(v1 -> {
			Intent telegramIntent = new Intent(Intent.ACTION_VIEW);
			telegramIntent.setData(Uri.parse("https://t.me/etelatekhodro"));
			startActivity(telegramIntent);
		});*/
		
//		btnbluthooth.setOnClickListener(v12 -> {
//			try {
//				StrictMode.VmPolicy.Builder builder = new StrictMode.VmPolicy.Builder();
//				StrictMode.setVmPolicy(builder.build());
//				ApplicationInfo app = getActivity().getApplicationInfo();
//				String filePath = app.sourceDir;
//				Intent intent = new Intent(Intent.ACTION_SEND);
//				intent.setType("*/*");
//				intent.putExtra(Intent.EXTRA_STREAM, Uri.fromFile(new File(filePath)));
//				startActivity(Intent.createChooser(intent, "ارسال برنامه"));
//			}catch (Exception e){
//				Toast.makeText(getActivity(), "مشکلی پیش آمده", Toast.LENGTH_SHORT).show();
//				e.printStackTrace();
//			}
//
//
//		});

		btnemail.setOnClickListener(v13 -> {
				Intent email = new Intent(Intent.ACTION_SEND);
				email.putExtra(Intent.EXTRA_EMAIL, new String[]{"eng.mostafarostami@gmail.com"});
				email.putExtra(Intent.EXTRA_TEXT, getString(R.string.pelakyabsoft));
				email.setType("message/rfc822");
				try {
					requireActivity().startActivity(Intent.createChooser(email, getString(R.string.pleaseselectonapp)));
				} catch (android.content.ActivityNotFoundException ex) {
					Toast.makeText(getActivity(), R.string.emailnotinstall, Toast.LENGTH_SHORT).show();
				}

			});
		btntelegram.setOnClickListener(v14 -> {

			Intent telegramIntent = new Intent(Intent.ACTION_VIEW);
			telegramIntent.setData(Uri.parse("https://t.me/caradmini"));
			final String appName = "org.telegram.messenger";
			if (isAppAvailable(requireContext(), appName))
				telegramIntent.setPackage(appName);

			try {
				startActivity(telegramIntent);
			}catch (android.content.ActivityNotFoundException ex) {
				Toast.makeText(getActivity(), "تلگرام شما نصب نيست", Toast.LENGTH_SHORT).show();
			}


		});
		
		
		PelakyabConstants.overrideFonts(rootView, "");
        return rootView;
    }
	public static boolean isAppAvailable(Context context, String appName)
	{
		PackageManager pm = context.getPackageManager();
		try
		{
			pm.getPackageInfo(appName, PackageManager.GET_ACTIVITIES);
			return true;
		}
		catch (PackageManager.NameNotFoundException e)
		{
			return false;
		}
	}
	
	
	 
}
