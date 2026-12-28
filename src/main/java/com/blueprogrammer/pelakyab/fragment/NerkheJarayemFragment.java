package com.blueprogrammer.pelakyab.fragment;


import android.content.Context;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.ListView;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;

import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.pelakyab.adapter.JarayemListAdapter;
import com.blueprogrammer.pelakyab.model.JarayemData;
import com.blueprogrammer.pelakyab.model.YadAvarInfo;
import com.blueprogrammer.roomdatabase.AppDatabase;
import com.blueprogrammer.utils.PelakyabConstants;

import java.util.ArrayList;
import java.util.List;

public class NerkheJarayemFragment extends Fragment implements LifecycleOwner {
	
	public String fonts="Far_Badr.ttf";
	WebView vbtakhal;
	JarayemData[] jarayem_data;
	EditText searchs;
	Boolean finishasyBoolean=true;
	String harf;
	JarayemListAdapter adapter;
	ListView jarayemList;
	AppDatabase appDb;
	List<JarayemData> resultAdaptor = new ArrayList<JarayemData>();
	public NerkheJarayemFragment(){}
	
	@Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState) {
 
        View rootView = inflater.inflate(R.layout.table, container, false);
        
        InputMethodManager imm = (InputMethodManager)getActivity().getSystemService(
				Context.INPUT_METHOD_SERVICE);
		View v=getActivity().getCurrentFocus();
	    if(v==null){
	    }
	    else{
	    	imm.hideSoftInputFromWindow(v.getWindowToken(), InputMethodManager.HIDE_NOT_ALWAYS);
	    }
	     jarayemList = rootView.findViewById(R.id.jarayem_listview);
		appDb = AppDatabase.getInstance(getContext());
		appDb.showDao().getJarayem().observe(getViewLifecycleOwner(), new Observer<List<JarayemData>>() {
			@Override
			public void onChanged(@Nullable List<JarayemData> jarayemlst) {
				adapter = new JarayemListAdapter(getActivity(),
						R.layout.table_adp, jarayemlst);
				jarayemList.setAdapter(adapter);
				searchs = rootView.findViewById(R.id.edtsearch);
				searchs.addTextChangedListener(new TextWatcher() {
					@Override
					public void onTextChanged(CharSequence arg0, int arg1, int arg2,
											  int arg3) {
						// TODO Auto-generated method stub
						if (searchs.getText().length() >= 1 && finishasyBoolean) {
							requireActivity().onSearchRequested();
							harf =	arg0.toString();
							createCollection(harf);
							finishasyBoolean=false;
						}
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

			}
		});

		PelakyabConstants.showAdMobAdBanner(getContext(), rootView, 0);


        return rootView;
    }
	
	/*private List<JarayemData> createCollection() {




			List<JarayemData> result ;
	    	result = appDb.showDao().getJarayem();
	        return result;
   }*/
	private void createCollection(String name) {
		if(!name.contains("\'") && !name.contains("\"")) {
			appDb.showDao().getJarayemWithlike("%"+name+"%").observe(this, new Observer<List<JarayemData>>() {
				@Override
				public void onChanged(@Nullable List<JarayemData> jarayemLst) {
					if(resultAdaptor!=null) {
						adapter = new JarayemListAdapter(getActivity(),
								R.layout.table_adp, jarayemLst);
						jarayemList.setAdapter(adapter);
						finishasyBoolean=true;
					}
				}
			});

		}
	}
	/*class textSearh extends AsyncTask<String, String, String> {
		@Override
		protected void onPreExecute() {
			super.onPreExecute();
		}
		protected String doInBackground(String... args) {
			resultAdaptor = createCollection(harf);
			if(resultAdaptor!=null) {
				adapter = new JarayemListAdapter(getActivity(),
						R.layout.table_adp, resultAdaptor);
				requireActivity().runOnUiThread(() -> jarayemList.setAdapter(adapter));
			}
			return null;
		}
		protected void onPostExecute(String file_url) {
			finishasyBoolean=true;
		}

	}*/
	 
}
