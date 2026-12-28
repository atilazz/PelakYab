package com.blueprogrammer.pelakyab.fragment;


import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.graphics.Color;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.Editable;
import android.text.Html;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;

import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.pelakyab.RtlLinearLayoutManager;
import com.blueprogrammer.pelakyab.adapter.EybAdapter;
import com.blueprogrammer.pelakyab.model.EybInfo;
import com.blueprogrammer.roomdatabase.AppDatabase;
import com.blueprogrammer.utils.PelakyabConstants;
import com.blueprogrammer.utils.SharedHelper;
import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;
import java.util.List;


public class EybYabiFrg extends Fragment implements LifecycleOwner {

	public String fonts="Far_Badr.ttf";
	String mybenot="*bbns45%%^^@,lklsd";
	List<EybInfo> resultAdaptor = new ArrayList<>();
	EybAdapter eyy;
	String harf;
	EditText searchs;
	Boolean checkprem = false;

	static String asliString;
	Boolean finishasyBoolean=true;
	String maybeString="yesmabeornotmybe";
	RecyclerView recList;
	Bundle bundle;
	ProgressDialog pd;
	ViewGroup ctrattack;



	private static final String BUNDLE_RECYCLER_LAYOUT = "com.blueprogrammer.pelakyabRestore";
	///TapsellAd ad;
	Snackbar snackbar;
	AppDatabase appDb;
	LayoutInflater inflaters;
	public EybYabiFrg(){}

	@SuppressLint("NonConstantResourceId")
	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container,
							 Bundle savedInstanceState) {
		inflaters = inflater;
		final View rootView = inflater.inflate(R.layout.showeyb, container, false);
		pd = new ProgressDialog(getActivity());

		InputMethodManager imm = (InputMethodManager)getActivity().getSystemService(
				Context.INPUT_METHOD_SERVICE);
		View v=getActivity().getCurrentFocus();
		appDb = AppDatabase.getInstance(getContext());
		//loadAd(PelakyabConstants.rewardVideoZoneId);
		/*Tapsell.setRewardListener(new TapsellRewardListener() {
			@Override
			public void onAdShowFinished(TapsellAd ad, boolean completed) {
				// store user reward if ad.isRewardedAd() and completed is true
				if(ad!=null && ad.isRewardedAd() && completed)
					openCard();
			}
		});*/

		if(v==null){
		}
		else{
			imm.hideSoftInputFromWindow(v.getWindowToken(), InputMethodManager.HIDE_NOT_ALWAYS);
		}




		PelakyabConstants.showAdMobAdBanner(getContext(), rootView, 0);

		/*if (Appodeal.isLoaded(Appodeal.INTERSTITIAL))
			Appodeal.show(getActivity(), Appodeal.INTERSTITIAL);
*/

		ctrattack = getActivity().findViewById(R.id.snackcordin);
		asliString = mybenot+maybeString;

		searchs = rootView.findViewById(R.id.edtsearch);

		recList = rootView.findViewById(R.id.carrecyclerview);
		recList.setHasFixedSize(true);
		RtlLinearLayoutManager llm = new RtlLinearLayoutManager(getActivity());
		llm.setOrientation(RecyclerView.VERTICAL);
		recList.setLayoutManager(llm);


		appDb.showDao().getEybDataList().observe(requireActivity(), new Observer<List<EybInfo>>() {
			@Override
			public void onChanged(@Nullable List<EybInfo> allEybs) {
				resultAdaptor =allEybs;
				eyy = new EybAdapter(resultAdaptor, getContext());
				recList.setAdapter(eyy);
				final SharedPreferences preferences = requireActivity().getSharedPreferences(BUNDLE_RECYCLER_LAYOUT, 0);
				recList.scrollToPosition(preferences.getInt("RESTORE", 0));
				eyy.SetOnItemClickListener((view, position) -> {
					// TODO Auto-generated method stub
					final Animation myAnim = AnimationUtils.loadAnimation(view.getContext(), R.anim.milkshake);
					switch (view.getId()) {
						case R.id.rel_card_view_eyb:
						case R.id.card_view_child_item:
							//ft.setCustomAnimations(android.R.anim.slide_in_left, android.R.anim.slide_out_right);
							String mosi = (String) view.getTag();
							bundle = new Bundle();
							bundle.putInt("id", Integer.parseInt(mosi));
							bundle.putInt("position", position);
							openCard();

							break;

						default:
							break;
					}

				});
			}
		});





		//************Recycle View Click Item **************//


		//xorMessage("salam", asliString);
		//restorePage();

		//************Recycle View Click Item **************//
		searchs.addTextChangedListener(new TextWatcher() {
			@Override
			public void onTextChanged(CharSequence arg0, int arg1, int arg2,
									  int arg3) {
				// TODO Auto-generated method stub
				//if(checkprem){
				//if(true){
					if (searchs.getText().length() >= 1 && finishasyBoolean) {

						harf =	arg0.toString();
						appDb.showDao().getEybDataWithLike("%"+harf+"%").observe(requireActivity(), new Observer<List<EybInfo>>() {
							@Override
							public void onChanged(@Nullable List<EybInfo> allEybs) {
								resultAdaptor = allEybs;
								eyy = new EybAdapter(resultAdaptor, getContext());
								recList.setAdapter(eyy);
								finishasyBoolean=true;
							}
						});
						finishasyBoolean=false;
					}
				/*}else{
					showKharidPeygham("برای استفاده از جستجو باید نرم افزار  را خریداری نمایید.<br>"+
							"باخرید نرم افزار هم به ما در تهیه بهتر امکانات کمک میکنید و هم از خدمات پشتیبانی ما برای همیشه استفاده خواهید کرد.<br>");
				}*/
			}
			@Override
			public void beforeTextChanged(CharSequence arg0, int arg1,
										  int arg2, int arg3) {
			}
			@Override
			public void afterTextChanged(Editable s) {
				// TODO Auto-generated method stub

			}
		});




		return rootView;
	}



	public void openCard(){
		final SharedPreferences preferences = requireActivity().getSharedPreferences(BUNDLE_RECYCLER_LAYOUT, 0);
		Editor editor = preferences.edit();
		editor.putInt("RESTORE", bundle.getInt("position"));
		editor.apply();

		final FragmentTransaction ft = requireActivity().getSupportFragmentManager().beginTransaction();
		Fragment fragment = new EybYabiViewFrg();
		fragment.setArguments(bundle);
		ft.setCustomAnimations(R.anim.grow_from_middle,R.anim.shrink_to_middle);
		ft.replace(R.id.frame_container, fragment, "fragmenteybyabiview");
		SharedHelper.setBackFragName(getContext(), "EybYabiFrg");
		ft.commitAllowingStateLoss();
	}


	@Override
	public void onSaveInstanceState(Bundle outState) {
		//No call for super(). Bug on API Level > 11.
		super.onSaveInstanceState(bundle);
	}


}
