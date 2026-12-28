package com.blueprogrammer.pelakyab.fragment;


import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;

import com.blueprogrammer.pelakyab.BuildConfig;
import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.pelakyab.RtlLinearLayoutManager;
import com.blueprogrammer.pelakyab.adapter.YadAvarAdapter;
import com.blueprogrammer.pelakyab.model.YadAvarInfo;
import com.blueprogrammer.roomdatabase.AppDatabase;
import com.blueprogrammer.utils.PelakyabConstants;
import com.blueprogrammer.utils.SharedHelper;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.crashlytics.FirebaseCrashlytics;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


public class YadAvarFragment extends Fragment {
	
	public String fonts="vazir.ttf";
	//public String fontTips="BMitraBd.ttf";
	List<YadAvarInfo> resultAdaptor = new ArrayList<YadAvarInfo>();
	YadAvarAdapter ca;
	private boolean FAB_Status = false;
	private boolean fabExpanded = false;
	TextView  txtKm;
	FloatingActionButton fabKm, fabYad, fabAdd;
	Animation show_fab, hide_fab;
	Boolean checkprem = false;
	AppDatabase appDb;
	LinearLayout layoutFabAdd, layoutFabYad, layoutFabKm;
	public YadAvarFragment(){}
	
	@Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState) {
         final View rootView = inflater.inflate(R.layout.yadavar, container, false);
        InputMethodManager imm = (InputMethodManager)requireActivity().getSystemService(
				Context.INPUT_METHOD_SERVICE);
		View v=requireActivity().getCurrentFocus();
	    if(v==null){
	    }
	    else{
	    	imm.hideSoftInputFromWindow(v.getWindowToken(), InputMethodManager.HIDE_NOT_ALWAYS);
	    }
		appDb = AppDatabase.getInstance(getContext());
	    Typeface face = Typeface.createFromAsset(requireActivity().getAssets(), "fonts/"+fonts+"");
	    txtKm = rootView.findViewById(R.id.txtKm);
	    txtKm.setTypeface(face);
	    final SharedPreferences preferences = requireActivity().getSharedPreferences(PelakyabConstants.PACKAGE+"-sabt", 0);
    	final int add = preferences.getInt("add", 0);
    	if(add==1){
    		txtKm.setText(getString(R.string.kilometrtehshode)+preferences.getString("KM", "0")+getString(R.string.kmm));
    	}
    	if(add==0){
    		//txtTarikh.setText("تاریخ آخرین سرویس: وارد نشده");
    		txtKm.setText(R.string.kmteyshodenotvared);
    	}
		PelakyabConstants.showAdMobAdBanner(getContext(), rootView, 0);

	    final FragmentTransaction ft = requireActivity().getSupportFragmentManager().beginTransaction();
	    fabAdd = rootView.findViewById(R.id.fabAdd);
	    fabAdd.setOnClickListener(new View.OnClickListener() {
	        @Override
	        public void onClick(View v) {
/*	        	if(add==0){
		            Fragment fragment = new SabtKmFragment();
		            ft.setCustomAnimations(R.anim.grow_from_middle,R.anim.shrink_to_middle);
		            ft.replace(R.id.frame_container, fragment, "SabtKmFragment");
		            ft.commit();
	        	}else
	        	if (FAB_Status == false) {
                    //Display FAB menu
                    expandFAB();
                    FAB_Status = true;
                } else {
                    //Close FAB menu
                    hideFAB();
                    FAB_Status = false;
                }*/
				if(add==0){
					Fragment fragment = new SabtKmFragment();
					ft.setCustomAnimations(R.anim.grow_from_middle,R.anim.shrink_to_middle);
					ft.replace(R.id.frame_container, fragment, "SabtKmFragment");
					SharedHelper.setBackFragName(requireContext(), "YadAvarFragment");
					ft.commit();
				}else if (fabExpanded){
					closeSubMenusFab(true);
				} else {
					openSubMenusFab();
				}
	        	 
	            
	            }
	        });

	     fabKm = rootView.findViewById(R.id.fabKm);
	     fabYad = rootView.findViewById(R.id.fabYad);
		layoutFabAdd =  rootView.findViewById(R.id.layoutFabAdd);
		layoutFabYad = rootView.findViewById(R.id.layoutFabYad);
		layoutFabKm = rootView.findViewById(R.id.layoutFabKm);
	   //Animations
        //show_fab_1 = AnimationUtils.loadAnimation(getActivity().getApplication(), R.anim.fab1_show);
        //hide_fab_1 = AnimationUtils.loadAnimation(getActivity().getApplication(), R.anim.fab1_hide);
        show_fab = AnimationUtils.loadAnimation(requireActivity().getApplication(), R.anim.fab_scale_up);
        hide_fab = AnimationUtils.loadAnimation(requireActivity().getApplication(), R.anim.fab_scale_down);
		/*show_fab = AnimationUtils.loadAnimation(getActivity().getApplication(), R.anim.fab_slide_in_from_left);
		hide_fab = AnimationUtils.loadAnimation(getActivity().getApplication(), R.anim.fab_slide_out_to_left);*/
        /*show_fab_3 = AnimationUtils.loadAnimation(getActivity().getApplication(), R.anim.fab3_show);
        hide_fab_3 = AnimationUtils.loadAnimation(getActivity().getApplication(), R.anim.fab3_hide);*/

		closeSubMenusFab(false);

        fabKm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
            	Fragment fragment = new SabtKmFragment();
	            ft.setCustomAnimations(R.anim.grow_from_middle,R.anim.shrink_to_middle);
	            ft.replace(R.id.frame_container, fragment, "SabtKmFragment");
				SharedHelper.setBackFragName(requireActivity(), "YadAvarFragment");
	            ft.commit();
            }
        });

        fabYad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
				PelakyabConstants.showAdMobAdInterstitialAd(requireActivity());
            	//if(checkprem || db.getCount("SELECT COUNT(Title) FROM YadavarServ where active=1")<1){
	            	Fragment fragment = new SabtYadavarFragment();
		            ft.setCustomAnimations(R.anim.grow_from_middle,R.anim.shrink_to_middle);
		            ft.replace(R.id.frame_container, fragment, "SabtYadavarFragment");
				    SharedHelper.setBackFragName(requireContext(), "YadAvarFragment");
		            ft.commit();
            	/*}else{
            		AlertDialog.Builder builder =
 					       new AlertDialog.Builder(getContext(), R.style.AppCompatAlertDialogStyle);
 						  //builder.setTitle("Dialog");
 							String matnString ="بدون خرید نرم افزار شما تنها قادرید یک یادآور ثبت کنید.<br>"+
 												"در نسخه طلایی نرم افزار شما میتوانید به تعداد دلخواه یادآور ثبت کنید.<br>"+
 												"باخرید نرم افزار هم به ما در تهیه بهتر امکانات کمک میکنید و هم از خدمات پشتیبانی ما برای همیشه استفاده خواهید کرد.<br>";
 				            builder.setMessage(Html.fromHtml(matnString));
 				            builder.setPositiveButton("خرید", new DialogInterface.OnClickListener() { 
 				                @Override
 				                public void onClick(DialogInterface dialog, int which) {
 				                	final Intent i4 = new Intent(getContext(), Kharid.class);
 				    				startActivity(i4);
 				    				getActivity().finish();
 				                }
 				            });
 				            builder.setNegativeButton("انصراف", new DialogInterface.OnClickListener() { 
 				                @Override
 				                public void onClick(DialogInterface dialog, int which) {
 				                    dialog.cancel();
 				                }
 				            });
 				            builder.show();
            	}*/
            }
        });


        final RecyclerView recList = rootView.findViewById(R.id.carrecyclerview);
        recList.setHasFixedSize(true);
        RtlLinearLayoutManager llm = new RtlLinearLayoutManager(getActivity());
        llm.setOrientation(LinearLayoutManager.VERTICAL);
        recList.setLayoutManager(llm);


		appDb.showDao().getAllYavadar().observe(requireActivity(), new Observer<List<YadAvarInfo>>() {
			@Override
			public void onChanged(@Nullable List<YadAvarInfo> allYad) {
				resultAdaptor = allYad;
				ca = new YadAvarAdapter(resultAdaptor);
				recList.setAdapter(ca);
				recList.addOnScrollListener(new RecyclerView.OnScrollListener() {
					@Override
					public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
						super.onScrolled(recyclerView, dx, dy);
						if (dy > 0 && fabAdd.getVisibility() == View.VISIBLE) {
							fabAdd.hide();
						} else if (dy < 0 && fabAdd.getVisibility() != View.VISIBLE) {
							fabAdd.show();
						}
					}
				});
				//************Recycle View Click Item **************//
				ca.SetOnItemClickListener(new YadAvarAdapter.OnItemClickListener() {

					@Override
					public void onItemClick(final View view, final int position) {
						// TODO Auto-generated method stub
						final Animation myAnim = AnimationUtils.loadAnimation(view.getContext(), R.anim.milkshake);
						switch (view.getId()) {
							case R.id.carEdit:
								view.startAnimation(myAnim);
								String mosi = (String) view.getTag();
								Bundle bundle = new Bundle();
								bundle.putString("id", mosi);
								Fragment fragment = new SabtYadavarFragment();
								fragment.setArguments(bundle);

								ft.setCustomAnimations(R.anim.grow_from_middle,R.anim.shrink_to_middle);
								SharedHelper.setBackFragName(requireContext(), "YadAvarFragment");
								ft.replace(R.id.frame_container, fragment, "SabtYadavarFragment");

								ft.commit();

								break;
							case R.id.carDelete:

								view.startAnimation(myAnim);
								DialogInterface.OnClickListener onClick = new DialogInterface.OnClickListener() {

									public void onClick(DialogInterface dialog, int which) {
										if (which == DialogInterface.BUTTON_POSITIVE) {
											String mosi = (String) view.getTag();
											resultAdaptor.remove(position);
											ca.notifyItemRemoved(position);
											deleteItem(Integer.parseInt(mosi));
										}
									}
								};
								AlertDialog.Builder builder =
										new AlertDialog.Builder(view.getContext(), R.style.AppCompatAlertDialogStyle);
								//builder.setTitle("Dialog");
								builder.setMessage("آیا میخواهید این اطلاعات پاک شوند؟");
								builder.setPositiveButton("بله", onClick);
								builder.setNegativeButton("خیر", onClick);
								builder.show();

							default:
								break;
						}

					}
				});
			}
		});




        ItemTouchHelper.SimpleCallback simpleItemTouchCallback = new ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT | ItemTouchHelper.RIGHT) {
            
            @Override
            public void onSwiped(final RecyclerView.ViewHolder viewHolder, int swipeDir) {
                //Remove swiped item from list and notify the RecyclerView
            	final TextView editBtn = viewHolder.itemView.findViewById(R.id.cardtitle);
            	final String mosi = (String) editBtn.getTag();
            	
            	

            	DialogInterface.OnClickListener onClick = new DialogInterface.OnClickListener() {

	                public void onClick(DialogInterface dialog, int which) {
	                    if (which == DialogInterface.BUTTON_POSITIVE) {
	                    	resultAdaptor.remove(viewHolder.getLayoutPosition());
	                    	ca.notifyItemRemoved(viewHolder.getLayoutPosition());
	                    	deleteItem(Integer.parseInt(mosi));
	                    }else{
	                    	
	                    	ca.notifyItemChanged(viewHolder.getLayoutPosition());
	                    }
	                }
	            };
				AlertDialog.Builder builder =
			       new AlertDialog.Builder(editBtn.getContext(), R.style.AppCompatAlertDialogStyle);
				  //builder.setTitle("Dialog");
		            builder.setMessage("آیا میخواهید این اطلاعات پاک شوند؟");
		            builder.setPositiveButton("بله", onClick);
		            builder.setNegativeButton("خیر", onClick);
		            builder.show();
            	
            }

			@Override
			public boolean onMove(RecyclerView arg0, ViewHolder arg1,
					ViewHolder arg2) {
				// TODO Auto-generated method stub
				return false;
			}
        };
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(simpleItemTouchCallback);
        itemTouchHelper.attachToRecyclerView(recList);
        



        return rootView;
    }
	private void expandFAB() {

        //Floating Action Button 2
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) fabKm.getLayoutParams();
        layoutParams2.rightMargin += (int) (fabKm.getWidth() * 1.5);
        layoutParams2.bottomMargin += (int) (fabKm.getHeight() * 1.5);
        fabKm.setLayoutParams(layoutParams2);
        fabKm.startAnimation(show_fab);
        fabKm.setClickable(true);

        //Floating Action Button 3
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) fabYad.getLayoutParams();
        layoutParams3.rightMargin += (int) (fabYad.getWidth() * 0.25);
        layoutParams3.bottomMargin += (int) (fabYad.getHeight() * 1.7);
        fabYad.setLayoutParams(layoutParams3);
        fabYad.startAnimation(show_fab);
        fabYad.setClickable(true);
        final SharedPreferences prefeces1 = requireActivity().getSharedPreferences(PelakyabConstants.PACKAGE, 0);
		Boolean check = prefeces1.getBoolean("fabYad", false);
    	if(!check){
    		 //ShowMytips(fabKm, "راهنما <br><font Color='#73cb21'> برای ویرایش ویا ثبت کیلومتر خودرو روی این آیکون  <br></font> کلیک کنید.",  0, true);
  		
    	}
    }
	private void closeSubMenusFab(boolean anim){
		layoutFabKm.setVisibility(View.INVISIBLE);
		layoutFabYad.setVisibility(View.INVISIBLE);
		if(!anim){
		}else{
			layoutFabKm.startAnimation(hide_fab);
			layoutFabYad.startAnimation(hide_fab);
		}
		fabAdd.setImageResource(R.drawable.ic_add);
		fabExpanded = false;
	}

	//Opens FAB submenus
	private void openSubMenusFab(){
		layoutFabKm.setVisibility(View.VISIBLE);
		layoutFabYad.setVisibility(View.VISIBLE);
		layoutFabKm.startAnimation(show_fab);
		layoutFabYad.startAnimation(show_fab);
		//Change settings icon to 'X' icon
		fabAdd.setImageResource(R.drawable.ic_close);
		fabExpanded = true;
	}
	private void hideFAB() {

      

        //Floating Action Button 2
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) fabKm.getLayoutParams();
        layoutParams2.rightMargin -= (int) (fabKm.getWidth() * 1.5);
        layoutParams2.bottomMargin -= (int) (fabKm.getHeight() * 1.5);
        fabKm.setLayoutParams(layoutParams2);
        fabKm.startAnimation(hide_fab);
        fabKm.setClickable(false);

        //Floating Action Button 3
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) fabYad.getLayoutParams();
        layoutParams3.rightMargin -= (int) (fabYad.getWidth() * 0.25);
        layoutParams3.bottomMargin -= (int) (fabYad.getHeight() * 1.7);
        fabYad.setLayoutParams(layoutParams3);
        fabYad.startAnimation(hide_fab);
        fabYad.setClickable(false);
    }
	
	
	/*private List<YadAvarInfo> createList() {

        return appDb.showDao().getAllYavadar();
    }*/
	private void deleteItem(int idd) {
		//String query ="UPDATE  YadavarServ SET active=0 where id="+idd+"";
		new Thread() {
			public void run() {
				appDb.showDao().updateYadavar(idd);
			}
		}.start();

    }
	
	 
}
