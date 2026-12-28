package com.blueprogrammer.pelakyab.adapter;


import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.pelakyab.model.JarayemData;

import java.util.List;


public class JarayemListAdapter extends ArrayAdapter<JarayemData>{

    Context context;
    int layoutResourceId; 
    
    private List<JarayemData> data;
    public String fonts1="vazir.ttf";
   
    public JarayemListAdapter(Context context, int layoutResourceId, List<JarayemData>  data) {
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
            holder.code = row.findViewById(R.id.radif);
            holder.title = row.findViewById(R.id.title);
            holder.bigcity = row.findViewById(R.id.bigcity);
            holder.othercity  = row.findViewById(R.id.othercity);
            holder.rosta = row.findViewById(R.id.rosta);
            
            //Log.w("itemdaptor", "yes");
           
            row.setTag(holder);
        }
        else
        {
            holder = (ItemSelectHolder)row.getTag();
        }
       
        Typeface face = Typeface.createFromAsset(getContext().getAssets(), "fonts/"+fonts1+"");
        JarayemData CitySelect = data.get(position);
        holder.code.setTypeface(face);
        holder.title.setTypeface(face);
        holder.bigcity.setTypeface(face);
        holder.othercity.setTypeface(face);
        holder.rosta.setTypeface(face);
        holder.code.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
        holder.title.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
        holder.bigcity.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
        holder.rosta.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
        holder.othercity.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);

        holder.code.setText(String.valueOf(CitySelect.ShCode));
        holder.title.setText(CitySelect.Title);
        holder.bigcity.setText(CitySelect.BigShahr);
        holder.othercity.setText(CitySelect.Dgshahr);
        holder.rosta.setText(CitySelect.Rosta);
    	

        
       
        return row;
    }
   
    static class ItemSelectHolder
    {
    	TextView code;
    	TextView title;
    	TextView bigcity;
    	TextView othercity;
    	TextView rosta;
        
    }
}

