package com.blueprogrammer.pelakyab.adapter;

import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ExpandableListView;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;

import com.blueprogrammer.newfichear.DatabaseHelper;
import com.blueprogrammer.pelakyab.BuildConfig;
//import com.blueprogrammer.pelakyab.ExapndableClass;
import com.blueprogrammer.pelakyab.ExapndableClass;
import com.blueprogrammer.pelakyab.JSONParser;
import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.pelakyab.activity.MainPelak;
import com.blueprogrammer.pelakyab.model.CityHarf;
import com.blueprogrammer.roomdatabase.AppDatabase;
import com.blueprogrammer.utils.PelakyabConstants;

import org.json.JSONArray;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;


public class MainPagerAdapter extends PagerAdapter implements LifecycleOwner {
	
	protected transient Activity mContext;
	JSONParser jParser = new JSONParser();
	JSONParser jsonParser = new JSONParser();
	private int mLength = 0;
	boolean showne=false;
		Handler adadHandler;
	boolean installed;
	WebView wv;

	boolean per=false,actor=false,about=false;
	String appVersion ;
	String impVersion="0", impInformation="", urldownlods="";
	JSONArray products = null;
	FrameLayout adLayout;
	  public String fonts="BMitraBd.ttf";
	  public String fonts1="Far_Badr.ttf";
	  CityHarf[] city_data;
    String ostan;
	AppDatabase appDb;
	RecyclerView recList;
	    
	//private int mBackgroundColor = 0xFFFFFFFF;
	//private int mTextColor = 0xFF000000;
	
	//private String[] mData = {
	//    "A", "B", "C", "D", "E", "F", "G", "H", "I", "J"
	//};
	
	public MainPagerAdapter(Activity context, int length, int backgroundColor, int textColor) {
		mContext = context;
		mLength = length;
		//mBackgroundColor = backgroundColor;
		//mTextColor = textColor;
		appDb = AppDatabase.getInstance(mContext);
		
	}
	
	@Override
	public int getCount() {
		return mLength;
	}


	View v=null;
	@Override
	public Object instantiateItem(ViewGroup container, int position) {
		LayoutInflater inflater = mContext.getLayoutInflater();



		if(position==0) {
			PelakyabConstants.overrideFonts(container, "fonts/vazir.ttf");
			v = inflater.inflate(R.layout.pelak_adad, null);
			recList = v.findViewById(R.id.findpelak_recycleview);
			final EditText edit = v.findViewById(R.id.txtiran);
			TextView txtpelakvasat = v.findViewById(R.id.edtplkmotor);
			Typeface face = Typeface.createFromAsset(mContext.getAssets(), "fonts/vazir.ttf");
			txtpelakvasat.setTypeface(face);
			Button btnkhalafi = v.findViewById(R.id.btnkhalafi);
			btnkhalafi.setOnClickListener(v12 -> ((MainPelak) mContext).displayView(3, true));

			adLayout = v.findViewById(R.id.ad);
			edit.requestFocus();
			InputMethodManager imm = (InputMethodManager) mContext.getSystemService(Context.INPUT_METHOD_SERVICE);
			imm.showSoftInput(edit, InputMethodManager.SHOW_IMPLICIT);
			edit.setOnClickListener(v1 -> {
				if (edit.getText().length() == 2) {
					edit.setText("");
				}
			});
			edit.addTextChangedListener(new TextWatcher() {
				@Override
				public void onTextChanged(CharSequence arg0, int arg1, int arg2,
										  int arg3) {
					// TODO Auto-generated method stub
					if (edit.getText().length() == 2) {

						createCollection(arg0.toString());
						recList.setHasFixedSize(true);
						LinearLayoutManager llm = new LinearLayoutManager(mContext);
						llm.setOrientation(RecyclerView.VERTICAL);
						recList.setLayoutManager(llm);
						mContext.runOnUiThread(new Runnable() {
							@Override
							public void run() {
								createList(arg0.toString());
							}
						});
						InputMethodManager imm = (InputMethodManager) mContext.getSystemService(
								Context.INPUT_METHOD_SERVICE);
						imm.hideSoftInputFromWindow(edit.getWindowToken(), 0);

					}
				}
				@Override
				public void beforeTextChanged(CharSequence arg0, int arg1,
											  int arg2, int arg3) {
				}
				@Override
				public void afterTextChanged(Editable arg0) {
					// TODO Auto-generated method stub
				}
			});
		}else if(position==1){


				v = (View) inflater.inflate(R.layout.main_pelak, null);
				adLayout = v.findViewById(R.id.ad);
				ExapndableClass Exapndable = new ExapndableClass(mContext);
				ExpandableListView expListView = (ExpandableListView) v.findViewById(R.id.city_list);
				Exapndable.play(expListView);


		}
		container.addView(v, 0);
		PelakyabConstants.showAdMobAdBanner(mContext, adLayout, 0);
		PelakyabConstants.overrideFonts(container, "fonts/vazir.ttf");
		return v;
	}
	

	
	
	 private void createCollection(String adad) {
		 appDb.showDao().getAllCityDataArray(Integer.parseInt(adad)).observe((LifecycleOwner) mContext, new Observer<List<CityHarf>>() {
			 @Override
			 public void onChanged(@Nullable List<CityHarf> list) {
				 List<CityHarf> cityList= list;
				 CityHarf[] city_dat = cityList.toArray(new CityHarf[cityList.size()]);
				 city_data=city_dat;
			 }
		 });


		 /*Executors.newSingleThreadExecutor().execute(() -> {
			 List<CityHarf> cityList;
			 cityList = appDb.showDao().getAllCityDataArray(Integer.valueOf(adad));
			 CityHarf[] city_dat = cityList.toArray(new CityHarf[cityList.size()]);
			 city_data=city_dat;
		 });*/

    }
	private synchronized void createList(String adad) {
		final List<CityHarf> alllist;
		appDb.showDao().getAllCityDataArray(Integer.parseInt(adad)).observe((LifecycleOwner) mContext, new Observer<List<CityHarf>>() {
			@Override
			public void onChanged(@Nullable List<CityHarf> list) {
				PelakSearchAdpter ca = new PelakSearchAdpter(list, mContext);
				recList.setAdapter(ca);
			}
		});
		//return appDb.showDao().getAllCityDataArray(Integer.parseInt(adad));
	}


	@Override
	public boolean isViewFromObject(View view, Object object) {
		return view == object;
	}

	@Override
	public void restoreState(Parcelable state, ClassLoader loader) {}
	
	@Override
	public Parcelable saveState() {
		return null;
	}


	@NonNull
	@Override
	public Lifecycle getLifecycle() {
		return null;
	}
}
