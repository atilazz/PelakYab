package com.blueprogrammer.pelakyab.adapter;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;

import com.astuetz.viewpager.extensions.TabsAdapter;
import com.astuetz.viewpager.extensions.ViewPagerTabButton;
import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.utils.PelakyabConstants;


@SuppressLint("InflateParams")
public class FixedTabsAdapter implements TabsAdapter {
	
	private Activity mContext;
	
	private String[] mTitles;


	public FixedTabsAdapter(Activity ctx) {
		this.mContext = ctx;
		if(PelakyabConstants.readLanguagePref(mContext).equals("en")){
			mTitles = new String[]{
					 mContext.getString(R.string.pelakkhodro)
			};
		}else {
			mTitles = new String[]{
					 mContext.getString(R.string.pelakkhodro), mContext.getString(R.string.ostanha)
			};
		}
	}
	public int getItemCount(){
		return mTitles.length;
	}
	
	@Override
	public View getView(int position) {
		ViewPagerTabButton tab;

		LayoutInflater inflater = mContext.getLayoutInflater();
		tab = (ViewPagerTabButton) inflater.inflate(R.layout.tab_fixed, null);
		
		if (position < mTitles.length) tab.setText(mTitles[position]);
		return tab;
	}
	
}
