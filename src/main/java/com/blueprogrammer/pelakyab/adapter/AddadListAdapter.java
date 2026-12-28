package com.blueprogrammer.pelakyab.adapter;


import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.text.Html;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.pelakyab.model.CityHarf;


public class AddadListAdapter extends ArrayAdapter<CityHarf>{

    Context context;
    int layoutResourceId; 
    
    CityHarf[] data = null;
    public String fonts1="BMitraBd.ttf";
   
    public AddadListAdapter(Context context, int layoutResourceId, CityHarf[]  data) {
        super(context, layoutResourceId, data);
        this.layoutResourceId = layoutResourceId;
        this.context = context;
        this.data = data;
    }




    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View row = convertView;
        ItemSelectHolder holder = null;
        

        if(row == null)
        {
            LayoutInflater inflater = ((Activity)context).getLayoutInflater();
            row = inflater.inflate(layoutResourceId, parent, false);

            holder = new ItemSelectHolder();
            holder.txtHAC = row.findViewById(R.id.title);

            //Log.w("itemdaptor", "yes");

            row.setTag(holder);
        }
        else
        {
            holder = (ItemSelectHolder)row.getTag();
        }

        Typeface face = Typeface.createFromAsset(getContext().getAssets(), "fonts/"+fonts1+"");
        CityHarf CitySelect = data[position];
        holder.txtHAC.setTypeface(face);
        holder.txtHAC.setTextSize(TypedValue.COMPLEX_UNIT_SP, 24);
    	holder.txtHAC.setText("تمام استان ها ");

    	String textStr;

        if(CitySelect.getHarf().equals("A")){
        	if(CitySelect.getShahr().equals("R")){
        		textStr = "تمام حروف این پلاک رزو استان<font Color='#000'> </font><font Color=#3366bb>"+CitySelect.getOstan()+"</font><font Color='#000'> است";
        		holder.txtHAC.setText(Html.fromHtml(textStr));

        	}else{
        		textStr = "<font Color='#000'>تمام حروف  پلاک برای  استان  </font><font Color='#3366bb'>"+CitySelect.getOstan()+"</font><font Color='#000'> و  شهر </font><font Color='#ff0000'>"+CitySelect.getShahr()+"</font><font Color='#000'> است";
        		holder.txtHAC.setText(Html.fromHtml(textStr));
        	}
        }else if(CitySelect.getShahr().equals("R")){
        	textStr="<font Color='#000'>حرف  </font><font Color='#ff0000'>"+CitySelect.getHarf()+"</font><font Color='#000'>  این پلاک رزو  استان  </font><font Color=#3366bb>"+CitySelect.getOstan()+"</font><font Color='#000'> است";
			holder.txtHAC.setText(Html.fromHtml(textStr));
        }
    	else{
    		textStr="<font Color='#000'>حرف </font><font Color='#ff0000'>"+CitySelect.getHarf()+"</font><font Color='#000'> این  پلاک برای  استان </font><font Color=#3366bb>"+CitySelect.getOstan()+"</font><font Color='#000'> و  شهر </font><font Color='#ff0000'>"+CitySelect.getShahr()+"</font><font Color='#000'> است";
    		holder.txtHAC.setText(Html.fromHtml(textStr));

        }



        return row;
    }
   
    static class ItemSelectHolder
    {
    	TextView txtHAC;
        
    }
}

