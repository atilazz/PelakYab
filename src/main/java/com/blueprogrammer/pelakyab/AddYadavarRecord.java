package com.blueprogrammer.pelakyab;

import android.app.Activity;
import android.content.Context;

import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;

import com.blueprogrammer.pelakyab.model.YadAvarInfo;
import com.blueprogrammer.roomdatabase.AppDatabase;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.Executors;

public class AddYadavarRecord {
	Activity mdContext2;
	AppDatabase appDb;
	
	public AddYadavarRecord(Activity context) {
		mdContext2 = context;
		 appDb = AppDatabase.getInstance(mdContext2);
	}

	/*public void StartAct() {
		// TODO Auto-generated method stub
		    List<YadAvarInfo> result = new ArrayList<YadAvarInfo>();
		   	DatabaseHandlerInput db = new DatabaseHandlerInput(mdContext2);
		   	result = db.getAllYavadar("SELECT * FROM YadavarServ where active=1");
		   	db.close();
		   for(YadAvarInfo yadavar : result){
			   	Intent intent = new Intent(mdContext2, YadOnAlarmReceiver.class);
			  	  intent.putExtra("IDname", yadavar.title);
			      intent.putExtra("ID", yadavar.id);
			      intent.putExtra("RANDOM", yadavar.yadavarRandom);
			      String [] data=yadavar.yadavarDate.split("/");
				    int Year=Integer.valueOf(data[0]);
				    int Month=Integer.valueOf(data[1]);
				    int Day=Integer.valueOf(data[2]);
				    Random rnd = new Random();
				    Calendar calNow = Calendar.getInstance();
				    calNow.set(Year, Month, Day, 01 , 50, rnd.nextInt(59));
			  	  intent.setData(Uri.parse("timer:"+calNow.getTimeInMillis()));
			  	  PendingIntent pendingIntent = PendingIntent.getBroadcast(mdContext2, Integer.valueOf(yadavar.id), intent, 0);
			  	  AlarmManager alarmManager = (AlarmManager)mdContext2.getSystemService(Context.ALARM_SERVICE);
			  	  alarmManager.set(AlarmManager.RTC_WAKEUP, calNow.getTimeInMillis(), pendingIntent);
		   }
		
	   }*/
	public void addKm(String km) {
		// TODO Auto-generated method stub

		appDb.showDao().getAllYavadar().observe((LifecycleOwner) mdContext2, new Observer<List<YadAvarInfo>>() {
			@Override
			public void onChanged(@Nullable List<YadAvarInfo> allEybs) {
				List<YadAvarInfo> result= allEybs;
				for(YadAvarInfo yadavar : result){

					double tempDouble = Double.parseDouble(yadavar.nextServiceKm);
					double kmtavizghabli=Double.parseDouble(yadavar.lastServiceKm);
					tempDouble=tempDouble+kmtavizghabli;
					tempDouble=tempDouble-Double.parseDouble(km);
					double mohasebe = tempDouble /1000;
					double day = mohasebe*40;
					String dateString =showTime((int)day);
					new Thread() {
						public void run() {
							appDb.showDao().updateYadavarWithRandome(dateString, yadavar.random);
						}
					}.start();

				}
			}
		});
	   }
	
	private String showTime(int day){
	       Calendar calNow = Calendar.getInstance();
		   calNow.add(Calendar.DATE, day);
		   int year1 = calNow.get(Calendar.YEAR);
		   int month1 = calNow.get(Calendar.MONTH);
		   int day1 = calNow.get(Calendar.DAY_OF_MONTH);
		   return year1+"/"+month1+"/"+day1;
	}
	
	
}
