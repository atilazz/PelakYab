package com.blueprogrammer.pelakyab.fragment;


import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebSettings;
import android.webkit.WebView;

import androidx.fragment.app.Fragment;

import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.utils.PelakyabConstants;

public class ListNerkhNomreManfiFragment extends Fragment {

	public String fonts="Far_Badr.ttf";
	WebView vbtakhal;
	
	
	public ListNerkhNomreManfiFragment(){}
	
	@Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState) {
 
        View rootView = inflater.inflate(R.layout.takhalof_ranandegi, container, false);
        
        InputMethodManager imm = (InputMethodManager)getActivity().getSystemService(
				Context.INPUT_METHOD_SERVICE);
		View v=getActivity().getCurrentFocus();
	    if(v==null){
	    }
	    else{
	    	imm.hideSoftInputFromWindow(v.getWindowToken(), InputMethodManager.HIDE_NOT_ALWAYS);
	    }
	    
	    vbtakhal = rootView.findViewById(R.id.webtakhalofranna);


		PelakyabConstants.showAdMobAdBanner(getContext(), rootView, 0);

		WebSettings settings = vbtakhal.getSettings();
		settings.setDefaultTextEncodingName("utf-8");
		settings.setJavaScriptEnabled(true);
		if (android.os.Build.VERSION.SDK_INT < android.os.Build.VERSION_CODES.HONEYCOMB) {
			vbtakhal.getSettings().setBuiltInZoomControls (true);
		}else{
			settings.setDisplayZoomControls(true);
		}
		settings.setJavaScriptCanOpenWindowsAutomatically(true);
		settings.setUseWideViewPort(true);
		vbtakhal.setBackgroundColor(Color.WHITE);
		
		vbtakhal.loadUrl("file:///android_asset/takhalof_ranandegi_table.html");
				
        return rootView;
    }
	 
}
