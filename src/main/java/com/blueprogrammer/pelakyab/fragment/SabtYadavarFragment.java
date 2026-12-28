package com.blueprogrammer.pelakyab.fragment;


import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;

import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.pelakyab.model.YadAvarInfo;
import com.blueprogrammer.roomdatabase.AppDatabase;
import com.blueprogrammer.utils.JavaSource_Calendar;
import com.blueprogrammer.utils.PelakyabConstants;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.crashlytics.FirebaseCrashlytics;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Random;







public class SabtYadavarFragment extends Fragment implements LifecycleOwner {
	
	//public String fonts="Far_Badr.ttf";
	Button sabt ;
	ImageButton addNewService;
	EditText  inputkm, inputmah, input_km_asl;
	TextInputLayout  layoutkm, layoutmah,input_layout_km_asl;
	RadioButton rdkm, rdmah;
	TextView txtMah, txtTarikh, txttitr;
	private ImageView help;
	Spinner spinner;
	double kmKhodro=0;
	final static int RQS_1 = 200;
	boolean textwatchKm =true, textWatchMah=false;
	String yadavarDateString="", randomString="";
	AppDatabase appDb;
	public SabtYadavarFragment(){}
	
	@Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState) {
 
        final View rootView = inflater.inflate(R.layout.sabtyad, container, false);
        
        InputMethodManager imm = (InputMethodManager)getActivity().getSystemService(
				Context.INPUT_METHOD_SERVICE);
		View v=getActivity().getCurrentFocus();
	    if(v==null){
	    }
	    else{
	    	imm.hideSoftInputFromWindow(v.getWindowToken(), InputMethodManager.HIDE_NOT_ALWAYS);
	    }
		PelakyabConstants.showAdMobAdBanner(getContext(), rootView, 0);
		appDb = AppDatabase.getInstance(getContext());
	    sabt = rootView.findViewById(R.id.btn_sabtservice);
	    addNewService = rootView.findViewById(R.id.addService);
	    inputkm = rootView.findViewById(R.id.input_km);
	    inputmah = rootView.findViewById(R.id.input_mah);
	    layoutkm = rootView.findViewById(R.id.input_layout_km);
		txttitr = rootView.findViewById(R.id.txttitr);
		help = rootView.findViewById(R.id.help);
	    layoutmah = rootView.findViewById(R.id.input_layout_mah);
	    input_layout_km_asl = rootView.findViewById(R.id.input_layout_km_asl);
	    txtMah = rootView.findViewById(R.id.txtMah);
	    txtTarikh = rootView.findViewById(R.id.txtTarikh);
	    input_km_asl = rootView.findViewById(R.id.input_km_asl);
	    inputmah.setEnabled(false);
	    sabt.setOnClickListener(view -> submitForm());






	    txtTarikh.setGravity(Gravity.CENTER);
	    txtTarikh.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20);
	    spinner = rootView.findViewById(R.id.spinnerservice);
	    rdkm = rootView.findViewById(R.id.radioButtonKM);
	    rdmah = rootView.findViewById(R.id.radioButtonMah);
	    OnClickListener radio_listener = v1 -> {
			if(v1.getId()==R.id.radioButtonMah){
				rdkm.setChecked(false);
				inputkm.setEnabled(false);
				inputkm.setText("");
				txtTarikh.setText("تاریخ یادآور");
				inputmah.setEnabled(true);
				textwatchKm=false;
				textWatchMah=true;
			}
			if(v1.getId()==R.id.radioButtonKM){
				rdmah.setChecked(false);
				inputmah.setEnabled(false);
				inputmah.setText("");
				txtTarikh.setText("تاریخ یادآور");
				inputkm.setEnabled(true);
				textwatchKm=true;
				textWatchMah=false;
			}
		};
        final SharedPreferences preferences = getActivity().getSharedPreferences("com.blueprogrammer.pelakyab-sabt", 0);
		    	final int add = preferences.getInt("add", 0);
		    	if(add==1){
		    		kmKhodro=Double.valueOf(preferences.getString("KM", "0"));
					txttitr.setText(txttitr.getText()+"\n"+"کیلومتر کنونی خودرو : "+preferences.getString("KM", "0"));
		    	}
	    	if(getArguments()!=null){
	    		
		    	String strtext;
				strtext = getArguments().getString("id", "");

				if(!strtext.trim().isEmpty()){
					appDb.showDao().getYavadarWithID(Integer.parseInt(strtext)).observe(getViewLifecycleOwner(), new Observer<YadAvarInfo>() {
						@Override
						public void onChanged(@Nullable YadAvarInfo yadAvar) {
							YadAvarInfo mosi = yadAvar;
							input_km_asl.setText(mosi.lastServiceKm);
							inputkm.setText(mosi.nextServiceKm);
							addNewService.setEnabled(false);
							distToMonth(mosi.nextServiceKm);
							inputmah.setText(mosi.nextServiceMonth);
							spinner.setEnabled(false);
							List<String> categories = new ArrayList<String>();
							categories.add(mosi.Title);
							ArrayAdapter<String> dataAdapter = new ArrayAdapter<String>(getActivity(), R.layout.simple_spinner, categories) {
								public View getView(int position, View convertView,ViewGroup parent) {
									View v = super.getView(position, convertView, parent);
									return v;
								}
								public View getDropDownView(int position, View convertView,ViewGroup parent) {
									View v = super.getDropDownView(position, convertView,parent);
									((TextView) v).setGravity(Gravity.CENTER);
									return v;
								}
							};
							dataAdapter.setDropDownViewResource(R.layout.simple_spinner);
							spinner.setAdapter(dataAdapter);
						}
					});


			    	
		    	}
		    }else{
		    	// Creating adapter for spinner
		    		spinnerPup();
		    }


        //////////////
	    	
	    	
	    	
		PelakyabConstants.overrideFonts(rootView, "fonts/vazir.ttf");


		help.setOnClickListener(v14 -> PelakyabConstants.showKhalafiDialog(getActivity(), 0));
	    	
	    	
	    rdmah.setOnClickListener(radio_listener);
	    rdkm.setOnClickListener(radio_listener);
	    
	    inputkm.addTextChangedListener(new TextWatcher() {
	        @Override
	        public void onTextChanged(CharSequence arg0, int arg1, int arg2,
	                int arg3) {
	            // TODO Auto-generated method stub
	        	if (inputkm.getText().length() >= 1 && textwatchKm) {
	        			inputmah.setText(distToMonth(arg0.toString()));
	        			layoutkm.setErrorEnabled(false);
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
	    inputmah.addTextChangedListener(new TextWatcher() {
	        @Override
	        public void onTextChanged(CharSequence arg0, int arg1, int arg2,
	                int arg3) {
	            // TODO Auto-generated method stub
	        	if (inputmah.getText().length() >= 1 && textWatchMah ) {
	        			inputkm.setText(MonthTodist(arg0.toString()));
	        			if(layoutmah!=null)
	        				layoutmah.setErrorEnabled(false);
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
	    input_km_asl.addTextChangedListener(new TextWatcher() {
	        @Override
	        public void onTextChanged(CharSequence arg0, int arg1, int arg2,
	                int arg3) {
	            // TODO Auto-generated method stub
	        	if(input_km_asl.getText().length() >= 1 && Integer.valueOf(input_km_asl.getText().toString())>kmKhodro) {
			    	input_layout_km_asl.setError(getString(R.string.err_msg_sal_big));
			        requestFocus(input_layout_km_asl);
	        	}else if (input_km_asl.getText().length() >= 1) {
	        		inputmah.setText("");
	        		inputkm.setText("");
	        		input_layout_km_asl.setErrorEnabled(false);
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


        ///////
	    addNewService.setOnClickListener(view -> {

		 final EditText input = new EditText(getActivity());
		 input.setInputType(InputType.TYPE_CLASS_TEXT);

			AlertDialog.Builder builder =
			   new AlertDialog.Builder(getContext(), R.style.AppCompatAlertDialogStyle);
			  //builder.setTitle("Dialog");
				builder.setMessage("ثبت سرویس جدید");
				builder.setView(input);
				builder.setPositiveButton("بله", (dialog, which) -> {
					if(!input.getText().toString().isEmpty()){
						addService(input.getText().toString());
						spinnerPup();
					}
				});
				builder.setNegativeButton("خير", (dialog, which) -> dialog.cancel());
				builder.show();
		});
	    	
	      
	      
	    
	    
        return rootView;
    }
	private void submitForm() {
		 if (!validateKmTaviz()) {
	            return;
	        }
        
        if (!validateKm()) {
            return;
        }
        sabtYadAvar();
       
        final FragmentTransaction ft = requireActivity().getSupportFragmentManager().beginTransaction();
        Fragment fragment = new YadAvarFragment();
        //ft.setCustomAnimations(android.R.anim.slide_in_left, android.R.anim.slide_out_right);
        ft.setCustomAnimations(R.anim.grow_from_middle,R.anim.shrink_to_middle);
        ft.replace(R.id.frame_container, fragment);
        ft.commit();
        
	}
	public void spinnerPup() {
		appDb.showDao().getServices().observe(getViewLifecycleOwner(), new Observer<List<String>>() {
			@Override
			public void onChanged(@Nullable List<String> list) {
				ArrayAdapter<String> dataAdapter = new ArrayAdapter<String>(getActivity(), R.layout.simple_spinner, list) {
					public View getView(int position, View convertView,ViewGroup parent) {
						View v = super.getView(position, convertView, parent);
						return v;
					}
					public View getDropDownView(int position, View convertView,ViewGroup parent) {
						View v = super.getDropDownView(position, convertView,parent);
						((TextView) v).setGravity(Gravity.CENTER);
						return v;
					}
				};
				dataAdapter.setDropDownViewResource(R.layout.simple_spinner);
				spinner.setAdapter(dataAdapter);
			}
		});

		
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
	private boolean validateKmTaviz() {
        if (input_km_asl.getText().toString().trim().isEmpty() ) {
        	input_layout_km_asl.setError(getString(R.string.err_msg_sal));
            requestFocus(input_layout_km_asl);
            return false;
        }
        else if (Integer.parseInt(input_km_asl.getText().toString())>kmKhodro) {
        	input_layout_km_asl.setError(getString(R.string.err_msg_sal_big));
            requestFocus(input_layout_km_asl);
            return false;
        }else {
        	input_layout_km_asl.setErrorEnabled(false);
        }
        return true;
    }
	private void requestFocus(View view) {
        if (view.requestFocus()) {
        	requireActivity().getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_VISIBLE);
        }
    }
	
	/*private List<String>  createList() {
        return appDb.showDao().getServices();
    }*/
	private void  addService(String data) {
    	appDb.showDao().insertYadAvarTitle(data);
	}
	public String distToMonth(String Km) {
		double tempDouble = Double.parseDouble(Km);
		double kmtavizghabli=0;
		if(!input_km_asl.getText().toString().trim().isEmpty() && (input_km_asl.getText().toString().length()>2)){
			kmtavizghabli=Double.parseDouble(input_km_asl.getText().toString());
			tempDouble=tempDouble+kmtavizghabli;
			tempDouble=tempDouble-kmKhodro;
		}
		DecimalFormat decimalFormat=new DecimalFormat("#.#");
		double mohasebe = tempDouble /1000;
		double day = mohasebe*40;
		showTime((int)day);
		if(day<31){
			double week=day/8;
			week = Math.round(week);
			if(week<1){
				week=1;
			}
			tempDouble = week;
			txtMah.setText("هفته");
		}
		else{
			double month = day/30;
			month = Math.round(month);
			tempDouble =month;
			txtMah.setText("ماه");
		}
		
		return decimalFormat.format(tempDouble);
	}
	public String MonthTodist(String mah) {
		double tempDouble = Double.parseDouble(mah);
		if(tempDouble>4){
			txtMah.setText("ماه");
		}
		DecimalFormat decimalFormat=new DecimalFormat("#.#");
		double mohasebe = (tempDouble *31);
		//showTime((int)mohasebe);
		mohasebe = mohasebe/4;
		double km = Math.round(mohasebe*100);

        double kmtavizghabli=0;
		if(!input_km_asl.getText().toString().trim().isEmpty() && (input_km_asl.getText().toString().length()>2)){
			kmtavizghabli=Double.parseDouble(input_km_asl.getText().toString());
			km=km+kmtavizghabli;
			km=km-kmKhodro;
		}
		showTime((int)((km/1000)*40));
		
		return decimalFormat.format(km);
	}
	private void showTime(int day){
    	JavaSource_Calendar jb = new JavaSource_Calendar();
    	Calendar calNow = Calendar.getInstance();
	   calNow.add(Calendar.DATE, day);
	   
	  
	   int year1 = calNow.get(Calendar.YEAR);
	   int month1 = calNow.get(Calendar.MONTH)+1;
	   int day1 = calNow.get(Calendar.DAY_OF_MONTH);
	   yadavarDateString=year1+"/"+month1+"/"+day1;
	   jb.setGregorianDate(year1, month1, day1);
	   //int peryear = jb.getIranianYear();
	    int YearTemp= jb.getIranianYear();
	    int MonthTemp= jb.getIranianMonth();
	    int DayTemp= jb.getIranianDay();
	    int hour = 12;
	    int minute = 30;
	    txtTarikh.setText("تاریخ یادآور "+YearTemp+"/"+MonthTemp+"/"+DayTemp+" معادل "+day+" روز بعد درساعت "+hour+":"+minute);

	}
	
	
	private void sabtYadAvar(){
		
		randomString = randomString();
		String query ="UPDATE  YadavarServ SET "
				+"lastServiceKm='"+input_km_asl.getText().toString()+"'" 
				+", nextServiceKm='"+inputkm.getText().toString()+"'"
				+", nextServiceMonth='"+inputmah.getText().toString()+"'"
				+", yadavarDate='"+yadavarDateString+"'"
				+", active=1 , random ='"+randomString+"' where Title='"+spinner.getSelectedItem().toString()+"'";


		new Thread() {
			public void run() {
				appDb.showDao().updateYadavar(input_km_asl.getText().toString()
						,inputkm.getText().toString(), inputmah.getText().toString(), yadavarDateString
						, randomString, spinner.getSelectedItem().toString());
			}
		}.start();

    	/*Calendar calNow = Calendar.getInstance();
 	   String [] data=yadavarDateString.split("/");
	    int Year=Integer.valueOf(data[0]);
	    int Month=Integer.valueOf(data[1]);
	    int Day=Integer.valueOf(data[2]);
	    Random rnd = new Random();
	    */
	    //calNow.set(Year, Month, Day, 12 , rnd.nextInt(30), rnd.nextInt(59));
	    //setupAlarm(calNow);

	}
	
	
	/*private void setupAlarm(Calendar targetCal){
  	  Intent intent = new Intent(getActivity(), YadOnAlarmReceiver.class);
  	  intent.putExtra("IDname", spinner.getSelectedItem().toString());
      intent.putExtra("RANDOM", randomString);
        //sendBroadcast(intent);

  	  //intent.setData(Uri.parse("timer:"+inputName.getText().toString()));
  	  intent.setData(Uri.parse("timer:"+targetCal.getTimeInMillis()));
  	  PendingIntent pendingIntent = PendingIntent.getBroadcast(getActivity(), RQS_1, intent, 0);
  	  AlarmManager alarmManager = (AlarmManager)getActivity().getSystemService(Context.ALARM_SERVICE);
  	  alarmManager.set(AlarmManager.RTC_WAKEUP, targetCal.getTimeInMillis(), pendingIntent);

  	 }*/
	/*private YadAvarInfo getList(int id) {


        return appDb.showDao().getYavadarWithID(id);
    }*/
	String randomString() 
	{
		int len =30;
		final String AB = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890+&*-=+";
		Random rnd = new Random();
	   StringBuilder sb = new StringBuilder( len );
	   for( int i = 0; i < len; i++ ) 
	      sb.append( AB.charAt( rnd.nextInt(AB.length()) ) );
	   return sb.toString();
	}
	
	 
}

