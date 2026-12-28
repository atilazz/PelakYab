package com.blueprogrammer.pelakyab.adapter;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.pelakyab.model.YadAvarInfo;
import com.blueprogrammer.utils.JavaSource_Calendar;
import com.blueprogrammer.utils.PelakyabConstants;

import java.util.List;

public class YadAvarAdapter extends RecyclerView.Adapter<YadAvarAdapter.ContactViewHolder> {

    private List<YadAvarInfo> contactList;
    private int lastPosition = -1;
    static OnItemClickListener mItemClickListener;
    //public String fonts="Far_Badr.ttf";

    public YadAvarAdapter(List<YadAvarInfo> contactList) {
        this.contactList = contactList;
    }

    

    @Override
    public int getItemCount() {
        return contactList.size();
    }

    @Override
    public void onBindViewHolder(ContactViewHolder contactViewHolder, int i) {
    	YadAvarInfo ci = contactList.get(i);
        contactViewHolder.vTitle.setText(Subs(ci.Title));
        contactViewHolder.vTitle.setTag(ci.Id);
        contactViewHolder.vTarikhTaviz.setText("تاریخ تعویض: "+showTime(ci.yadavarDate));
        contactViewHolder.vTarikhTaviz.setTag(ci.Id);
        int srvice =Integer.valueOf(ci.nextServiceKm)+Integer.valueOf(ci.lastServiceKm);
        contactViewHolder.vKilometr.setText("کیلومتر تعویض: "+srvice);
        contactViewHolder.vKilometr.setTag(ci.Id);
        contactViewHolder.buttonDelete.setTag(ci.Id);
        contactViewHolder.buttonEdit.setTag(ci.Id);

        setAnimation(contactViewHolder.container, i);
        
    }
    public String Subs(String ersali) {
		String temp = ersali;
		if(temp.length()>20){
			temp = temp.substring(0, 20)+"...";
		}
		return temp;
		
	}

    @Override
    public ContactViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            View itemView = LayoutInflater.
                    from(viewGroup.getContext()).
                    inflate(R.layout.yadavar_layuot, viewGroup, false);
             CardView card = itemView.findViewById(R.id.card_view);
            PelakyabConstants.overrideFonts(itemView, "fonts/vazir.ttf");
    		card.setPreventCornerOverlap(false);
    		
            return new ContactViewHolder(itemView);
    }

    public static class ContactViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        
        protected TextView vKilometr;
        protected TextView vTarikhTaviz;
        protected TextView vTitle;
        protected CardView container;
        protected ImageButton buttonEdit, buttonDelete;
       

        public ContactViewHolder(View v) {
            super(v);
            vTitle = v.findViewById(R.id.cardtitle);
            vKilometr = v.findViewById(R.id.cardtxtName);
            vTarikhTaviz = v.findViewById(R.id.textTarikhTaviz);
            container = v.findViewById(R.id.card_view);
            buttonEdit = itemView.findViewById(R.id.carEdit);
            buttonDelete = itemView.findViewById(R.id.carDelete);
            
            v.setOnClickListener(this);
            buttonEdit.setOnClickListener(this);
            buttonDelete.setOnClickListener(this);
          
        }
        public void clearAnimation()
        {
        	container.clearAnimation();
        }
        public void onViewDetachedFromWindow(final RecyclerView.ViewHolder holder)
        {
            ((ContactViewHolder)holder).clearAnimation();
        }
		@Override
		public void onClick(View v) {
			// TODO Auto-generated method stub
			if (mItemClickListener != null) {
                mItemClickListener.onItemClick(v, getLayoutPosition());
            }
		}
    }
    private void setAnimation(View viewToAnimate, int position)
    {
        // If the bound view wasn't previously displayed on screen, it's animated
        if (position > lastPosition)
        {
            Animation animation = AnimationUtils.loadAnimation(viewToAnimate.getContext(), android.R.anim.slide_in_left);
            viewToAnimate.startAnimation(animation);
            lastPosition = position;
        }
    }
    
  
    
    public interface OnItemClickListener {
        void onItemClick(View view, int position);
    }

    public void SetOnItemClickListener(final OnItemClickListener mItemClickListener) {
        YadAvarAdapter.mItemClickListener = mItemClickListener;
    }
    
    private String showTime(String date){
    	JavaSource_Calendar jb = new JavaSource_Calendar();
    	 String [] data=date.split("/");
 	    int Year=Integer.valueOf(data[0]);
 	    int Month=Integer.valueOf(data[1]);
 	    int Day=Integer.valueOf(data[2]);
	   
	   jb.setGregorianDate(Year, Month, Day);
	    return jb.getIranianYear()+"/"+jb.getIranianMonth()+"/"+jb.getIranianDay();

	}

}

