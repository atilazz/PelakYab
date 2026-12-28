package com.blueprogrammer.pelakyab.fragment;


import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;

import com.blueprogrammer.pelakyab.AddYadavarRecord;
import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.utils.JavaSource_Calendar;
import com.blueprogrammer.utils.PelakyabConstants;
import com.google.android.material.textfield.TextInputLayout;


public class SabtKmFragment extends Fragment implements LifecycleOwner {
	
	//public String fonts="Far_Badr.ttf";
	Button sabt;
	EditText inputsal, inputmah, inputroz, inputkm;
	TextInputLayout layoutsal, layoutmah, layoutroz, layoutkm;
	public SabtKmFragment(){}
	
	@Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState) {
 
        final View rootView = inflater.inflate(R.layout.sabtkm, container, false);

        InputMethodManager imm = (InputMethodManager)getActivity().getSystemService(
				Context.INPUT_METHOD_SERVICE);
		View v=getActivity().getCurrentFocus();
	    if(v==null){
	    }
	    else{
	    	imm.hideSoftInputFromWindow(v.getWindowToken(), InputMethodManager.HIDE_NOT_ALWAYS);
	    }
		PelakyabConstants.showAdMobAdBanner(getContext(), rootView, 0);

	    sabt = rootView.findViewById(R.id.btn_sabtservice);
	    inputsal = rootView.findViewById(R.id.input_sal);
	    inputmah = rootView.findViewById(R.id.input_mah);
	    inputroz = rootView.findViewById(R.id.input_roz);
	    inputkm = rootView.findViewById(R.id.input_km);
	    
	    layoutsal = rootView.findViewById(R.id.input_layout_sal);
	    layoutmah = rootView.findViewById(R.id.input_layout_mah);
	    layoutroz = rootView.findViewById(R.id.input_layout_roz);
	    layoutkm = rootView.findViewById(R.id.input_layout_km);
	    sabt.setOnClickListener(view -> submitForm());
		PelakyabConstants.overrideFonts(rootView, "fonts/vazir.ttf");

	    final SharedPreferences preferences = getActivity().getSharedPreferences("com.blueprogrammer.pelakyab-sabt", 0);
	    int add = preferences.getInt("add", 0);
    	if(add==1){
    		inputsal.setText(preferences.getString("sal", "0"));
    	    inputmah.setText(preferences.getString("mah", "0"));
    	    inputroz.setText(preferences.getString("roz", "0"));
    	    inputkm.setText(preferences.getString("KM", "0"));
    	}else{
			JavaSource_Calendar jb = new JavaSource_Calendar();
			inputsal.setText((jb.getIranianYear()+""));
			inputmah.setText(jb.getIranianMonth()+"");
			inputroz.setText(jb.getIranianDay()+"");
		}
	    
        return rootView;
    }
	private void submitForm() {
        if (!validateSal()) {
            return;
        }
        if (!validateMah()) {
            return;
        }
        if (!validateRoz()) {
            return;
        }
        if (!validateKm()) {
            return;
        }
        
        String mah,roz;
        final SharedPreferences preferences = getActivity().getSharedPreferences("com.blueprogrammer.pelakyab-sabt", 0);
		Editor editor	= preferences.edit();
		editor.putString("sal", inputsal.getText().toString());
		if(inputmah.getText().toString().length()<2){
			mah="0"+inputmah.getText().toString();
		}else{mah=inputmah.getText().toString();}
		editor.putString("mah", mah);
		
		if(inputroz.getText().toString().length()<2){
			roz="0"+inputroz.getText().toString();
		}else{roz=inputroz.getText().toString();}
		editor.putString("roz", roz);
		editor.putString("KM", inputkm.getText().toString());
		editor.putInt("add", 1);
		editor.apply();
		
		AddYadavarRecord mosi = new AddYadavarRecord(requireActivity());
		mosi.addKm(inputkm.getText().toString());
  		//mosi.StartAct();
        final FragmentTransaction ft = getActivity().getSupportFragmentManager().beginTransaction();
        Fragment fragment = new YadAvarFragment();
        //ft.setCustomAnimations(android.R.anim.slide_in_left, android.R.anim.slide_out_right);
        ft.setCustomAnimations(R.anim.grow_from_middle,R.anim.shrink_to_middle);
        ft.replace(R.id.frame_container, fragment);
        ft.commit();
        
	}
	
	
	
	private boolean validateSal() {
        if (inputsal.getText().toString().trim().isEmpty() || Integer.valueOf(inputsal.getText().toString())<1380 || Integer.valueOf(inputsal.getText().toString())>1480) {
        	layoutsal.setError(getString(R.string.err_msg_sal));
            requestFocus(inputsal);
            return false;
        } else {
        	layoutsal.setErrorEnabled(false);
        }
        return true;
    }
	private boolean validateMah() {
        if (inputmah.getText().toString().trim().isEmpty() || Integer.valueOf(inputmah.getText().toString())>12 ) {
        	layoutmah.setError(getString(R.string.err_msg_sal));
            requestFocus(inputmah);
            return false;
        } else {
        	layoutmah.setErrorEnabled(false);
        }
        return true;
    }
	private boolean validateRoz() {
        if (inputroz.getText().toString().trim().isEmpty() || Integer.valueOf(inputroz.getText().toString())>31 ) {
        	layoutroz.setError(getString(R.string.err_msg_sal));
            requestFocus(inputroz);
            return false;
        } else {
        	layoutroz.setErrorEnabled(false);
        }
        return true;
    }
	private boolean validateKm() {
        if (inputkm.getText().toString().trim().isEmpty() ) {
        	layoutkm.setError(getString(R.string.err_msg_sal));
            requestFocus(inputkm);
            return false;
        } else {
        	layoutkm.setErrorEnabled(false);
        }
        return true;
    }
	private void requestFocus(View view) {
        if (view.requestFocus()) {
        	getActivity().getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_VISIBLE);
        }
    }
	
	
	 
}

