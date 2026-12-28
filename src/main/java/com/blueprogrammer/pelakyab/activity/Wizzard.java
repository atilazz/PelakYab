package com.blueprogrammer.pelakyab.activity;


import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.text.Html;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ExpandableListView;
import android.widget.TextView;
import android.widget.Toast;

import com.blueprogrammer.pelakyab.R;


public class Wizzard extends Activity {

	
	public String fonts="Far_Badr.ttf";
	ExpandableListView expListView;
	Button  Perv;
	TextView txtHead,txtTozih;
	Handler handler;
	Boolean btncl= true;
	
	
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		
		setContentView(R.layout.wizard);
		/*SharedPreferences preferences = this.getSharedPreferences("com.blueprogrammer.pelakyab", 0);
    	SharedPreferences.Editor editor = preferences.edit();
    	editor.putBoolean("net", false);
        editor.commit();*/
		ViewGroup vg = findViewById(R.id.lldata);
        ViewGroup.inflate(Wizzard.this, R.layout.setting, vg);
		
        
		
		Perv = findViewById(R.id.btnOnline);
		txtHead = findViewById(R.id.txtHead);
		txtTozih = vg.findViewById(R.id.txtTozih);
		
		handler = new Handler();
   		handler.postDelayed(runnable, 8000);
		Typeface face = Typeface.createFromAsset(getAssets(), "fonts/"+fonts+"");
		Perv.setTypeface(face);
		
		txtHead.setTypeface(face);
		txtTozih.setTypeface(face);
        txtHead.setText("نحوه نمایش");
		Perv.setText("ادامه");
		Perv.setVisibility(View.GONE);
		
		String str="<b><font size=40 > لطفا با دقت  تا انتها بخوانید </font></b><br>"+
					"<font Color=#ff0000>دوستان</font>"+
					" عزیز آنلاین بودن برنامه در نسخه های قبلی فقط به علت نمایش تبلیغات بوده و  نه برای گرفتن اطلاعات از طریق اینترنت و تنها برای بقای نرم افزار و حمایت دائمی برنامه نویسان  نرم افزار از آن بوده.<br>"+
					"<font Color=#ff0000> حال </font>"+
					"نرم افزار به طور کامل آفلاین کار میکند.<br> "+
					"<font Color=#ff0000>برای </font>"+
					"<b>حمایت از ما در بازار به ما امتیاز دهید.</b><br>"+
					"<b><font size=40 >نظرات خود را برای ما ارسال کنید حمایت شما باعث بروزرسانی های مداوم نرم افزار خواهد بود </font></b><br>";
					
		txtTozih.setText(Html.fromHtml(str));
		
		Perv.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				
				SharedPreferences preferences = getSharedPreferences("com.blueprogrammer.pelakyab", 0);
		    	SharedPreferences.Editor editor = preferences.edit();
		    	editor.putBoolean("net", true);
		        editor.apply();
				btncl=true;
				Wizzard.this.finish();
				
				
			}
		});
		
		/*chknot.setOnCheckedChangeListener(new OnCheckedChangeListener()
		{
		    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked)
		    {
		        if ( isChecked )
		        {
		        	chknot.setText("مایلم");
		        }else{
		        	chknot.setText("مایل نیستم");
		        }

		    }
		});*/
		
	}
	private Runnable runnable = new Runnable() {
		   @Override
		   public void run() {
		      /* do what you need to do */
			   
			   
			   
			   Perv.setVisibility(View.VISIBLE);

		   }
		};
	public void check(View v) {  
	  
		if (v.getId() == R.id.ad) {
			Toast.makeText(Wizzard.this, "you click on button1",
                    Toast.LENGTH_SHORT).show();
		}
		 
	  
	 }
	/*@Override
	public void onPause() {
		super.onPause();
		
		if(btncl){
			Toast.makeText(Wizzard.this, "onPause",
	                Toast.LENGTH_SHORT).show();
			SharedPreferences preferences = this.getSharedPreferences("com.blueprogrammer.pelakyab", 0);
	    	SharedPreferences.Editor editor = preferences.edit();
	    	editor.putBoolean("net", true);
	        editor.commit();
        }
	}*/
	
	@Override
	public void onStop() {
		super.onStop();
		
		if(btncl){
			SharedPreferences preferences = this.getSharedPreferences("com.blueprogrammer.pelakyab", 0);
	    	SharedPreferences.Editor editor = preferences.edit();
	    	editor.putBoolean("net", true);
	        editor.commit();
	        Wizzard.this.finish();
		}
	}
	
	
	@Override
	public void onBackPressed() {
		// TODO Auto-generated method stub
		
		
	}

	

}
