package com.blueprogrammer.pelakyab.fragment;


import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;

import com.astuetz.viewpager.extensions.FixedTabsView;
import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.pelakyab.adapter.FixedTabsAdapter;
import com.blueprogrammer.pelakyab.adapter.MainPagerAdapter;
import com.blueprogrammer.utils.PelakyabConstants;

import java.util.Objects;


public class PelakFragment extends Fragment{
	
	public String fonts="Far_Badr.ttf";
	FixedTabsView mFixedTabs;
	ViewPager mPager;
	FixedTabsAdapter mFixedTabsAdapter;
	MainPagerAdapter mPagerAdapter;
	View rootView;
	public PelakFragment(){}
	
	public View onCreateView(LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.pelaklayout, container, false);

        InputMethodManager imm = (InputMethodManager)requireActivity().getSystemService(
				Context.INPUT_METHOD_SERVICE);
		View v= requireActivity().getCurrentFocus();
	    if(v==null){
	    }
	    else{
	    	imm.hideSoftInputFromWindow(v.getWindowToken(), InputMethodManager.HIDE_NOT_ALWAYS);
	    }


		mFixedTabs = rootView.findViewById(R.id.fixed_tabs);
		mFixedTabsAdapter = new FixedTabsAdapter(getActivity());
		initViewPager(mFixedTabsAdapter.getItemCount(), 0xFFFFFFFF, 0xFF000000);
		mFixedTabs.setAdapter(mFixedTabsAdapter);
		mFixedTabs.setViewPager(mPager);

		
        return rootView;
    }
	
	private void initViewPager(int pageCount, int backgroundColor, int textColor) {
		mPager = rootView.findViewById(R.id.pager);
		mPagerAdapter = new MainPagerAdapter(requireActivity(), pageCount, backgroundColor, textColor);
		mPager.setAdapter(mPagerAdapter);
		mPager.setCurrentItem(0);
		mPager.setPageMargin(1);
	}
	 
}
