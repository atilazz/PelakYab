package com.blueprogrammer.pelakyab.fragment;


import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import android.widget.EditText;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.pelakyab.RtlLinearLayoutManager;
import com.blueprogrammer.pelakyab.adapter.EybViewAdapter;
import com.blueprogrammer.pelakyab.model.EybInfo;
import com.blueprogrammer.pelakyab.model.MechanicItem;
import com.blueprogrammer.roomdatabase.AppDatabase;
import com.blueprogrammer.utils.PelakyabConstants;

import java.util.ArrayList;
import java.util.List;



public class EybYabiViewFrg extends Fragment {
	

	String mybenot="*bbns45%%^^@,lklsd";
	WebView khalafiWebView;
	List<EybInfo> resultAdaptor = new ArrayList<EybInfo>();
	EybViewAdapter eyy;
	static String asliString;
	@SuppressWarnings("unused")
	private ArrayList<MechanicItem> array;
	String maybeString="yesmabeornotmybe";
	AppDatabase appDb;
	public EybYabiViewFrg(){}
	
	@Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState) {
 
        final View rootView = inflater.inflate(R.layout.showeyb, container, false);

        
        InputMethodManager imm = (InputMethodManager)getActivity().getSystemService(
				Context.INPUT_METHOD_SERVICE);
		View v=getActivity().getCurrentFocus();
	    if(v==null){
	    }
	    else{
	    	imm.hideSoftInputFromWindow(v.getWindowToken(), InputMethodManager.HIDE_NOT_ALWAYS);
	    }
		appDb = AppDatabase.getInstance(getContext());
	    EditText search = rootView.findViewById(R.id.edtsearch);
	    search.setVisibility(View.GONE);
	    int Idd = getArguments().getInt("id", 0);
	    asliString = mybenot+maybeString;
	    /*Banner banner = new Banner(getActivity());
		FrameLayout layout = rootView.findViewById(R.id.ad);
		layout.addView(banner);*/
	    
	    
	    final RecyclerView recList = rootView.findViewById(R.id.carrecyclerview);
        recList.setHasFixedSize(true);
        RtlLinearLayoutManager llm = new RtlLinearLayoutManager(getActivity());
        llm.setOrientation(LinearLayoutManager.VERTICAL);
        recList.setLayoutManager(llm);

		appDb.showDao().getEybDataWithId(Idd).observe(requireActivity(), new Observer<List<EybInfo>>() {
			@Override
			public void onChanged(@Nullable List<EybInfo> eyb) {
				resultAdaptor = eyb;
				eyy = new EybViewAdapter(resultAdaptor);

				recList.setAdapter(eyy);
				//************Recycle View Click Item **************//
				eyy.SetOnItemClickListener(new EybViewAdapter.OnItemClickListener() {

					@Override
					public void onItemClick(final View view, final int position) {
						// TODO Auto-generated method stub
						final Animation myAnim = AnimationUtils.loadAnimation(view.getContext(), R.anim.milkshake);
						switch (view.getId()) {
							case R.id.carEdit:
								view.startAnimation(myAnim);
								break;
							case R.id.card_view_eybview:
								view.startAnimation(myAnim);
								break;

							default:
								break;
						}

					}
				});
				//xorMessage("salam", asliString);
				//restorePage();

				//************Recycle View Click Item **************//

			}
		});












		PelakyabConstants.showAdMobAdBanner(getContext(), rootView, 0);
        return rootView;

    }
	
	
	/*private List<EybInfo> createList(int id) {

        List<EybInfo> result = new ArrayList<EybInfo>();
    	result = appDb.showDao().getEybDataWithId(id);
        return result;
    }*/
	public static String xorMessage(final String s, final String s2) {
        String s3;
        if (s == null || s2 == null) {
            s3 = null;
        }
        else {
            final char[] charArray = s2.toCharArray();
            final char[] charArray2 = s.toCharArray();
            final int length = charArray2.length;
            final int length2 = charArray.length;
            final char[] array = new char[length];
            for (int i = 0; i < length; ++i) {
                array[i] = (char)(charArray2[i] ^ charArray[i % length2]);
            }
            s3 = new String(array);
            
        }
        return s3;
    }
	
	 
}
