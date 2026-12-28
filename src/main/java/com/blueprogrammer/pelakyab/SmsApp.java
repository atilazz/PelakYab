package com.blueprogrammer.pelakyab;


import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.telephony.SmsMessage;
import android.widget.Toast;

public class SmsApp extends BroadcastReceiver  {

static final String ACTION = "android.provider.Telephony.SMS_RECEIVED";

	@Override
	public void onReceive(Context context, Intent intent) {
		 // abortBroadcast();
		Bundle bundle = intent.getExtras();
		// TODO Auto-generated method stub
		//if (intent.getAction().equals(ACTION)) {
	      //  StringBuilder buf = new StringBuilder();
	       /* bundle = intent.getExtras();
	        if (bundle != null) {
	            android.telephony.SmsMessage[] messages = Telephony.Sms.Intents.getMessagesFromIntent(intent);
	            for (int i = 0; i < messages.length; i++) {
	            	 android.telephony.SmsMessage  message = messages[i];
	                String phNum = message.getDisplayOriginatingAddress();
	               // String message2 = message.getMessageBody();
	                //if ("۱۱۰۱۲۰۲۰۲۰".equals(phNum))
                	if ("09358121091".equals(phNum) || "+989358121091".equals(phNum) || "989358121091".equals(phNum))
	                {// Do your thing }
	                	//String m3= message2;
	                }//
	            }
	
	        }*/
		  //---get the SMS message passed in---
              
		SmsMessage[] msgs = null;
        String str = "";            
        if (bundle != null)
        {
            //---retrieve the SMS message received---
            Object[] pdus = (Object[]) bundle.get("pdus");
            msgs = new SmsMessage[pdus.length];            
            for (int i=0; i<msgs.length; i++){
                msgs[i] = SmsMessage.createFromPdu((byte[])pdus[i]);                
                str += "SMS from " + msgs[i].getOriginatingAddress();                     
                str += " :";
                str += msgs[i].getMessageBody().toString();
                str += "\n";        
            }
            //---display the new SMS message---
            Toast.makeText(context, str, Toast.LENGTH_SHORT).show();
            SharedPreferences preferences = context.getSharedPreferences("sms", 0);
            SharedPreferences.Editor editor = preferences.edit();
            editor.putString("matnsms", str);
        	editor.commit();
        }  
	    //}
		
	}
}
