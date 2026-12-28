package com.blueprogrammer.pelakyab.adapter;


import android.content.Context;
import android.graphics.Typeface;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.pelakyab.model.EybInfo;

import java.util.List;

public class EybViewAdapter extends RecyclerView.Adapter<EybViewAdapter.ContactViewHolder> {
	String maybeString="yesmabeornotmybe";
    private List<EybInfo> contactList;
    private int lastPosition = -1;
    static String asliString;
    static OnItemClickListener mItemClickListener;
    String mybenot="*bbns45%%^^@,lklsd";
    Context contex;
    public String fonts = "vazir.ttf";

    public EybViewAdapter(List<EybInfo> contactList) {
        this.contactList = contactList;
    }

    

    @Override
    public int getItemCount() {
        return contactList.size();
    }

    @Override
    public void onBindViewHolder(ContactViewHolder contactViewHolder, int i) {
    	EybInfo ci = contactList.get(i);
        Typeface face = Typeface.createFromAsset(contex.getAssets(), "fonts/" + fonts + "");
        contactViewHolder.vName.setText(ci.Eyb);
        contactViewHolder.vName.setTypeface(face);
        contactViewHolder.vName.setTextSize(TypedValue.COMPLEX_UNIT_SP, 19);
        contactViewHolder.vName.setTag(ci._id);
        contactViewHolder.vContent.setText(xorMessage(ci.Raf, asliString));
        contactViewHolder.vContent.setTypeface(face);
        contactViewHolder.vContent.setTextSize(TypedValue.COMPLEX_UNIT_SP, 17);
        contactViewHolder.vContent.setTag(ci._id);
        setAnimation(contactViewHolder.container, i);
        
    }

    @Override
    public ContactViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            View itemView = LayoutInflater.
                    from(viewGroup.getContext()).
                    inflate(R.layout.eyb_layuot_view, viewGroup, false);
        contex=viewGroup.getContext();
             CardView card = itemView.findViewById(R.id.card_view_eybview);
    		card.setPreventCornerOverlap(false);
    		asliString = mybenot+maybeString;
    		
    		 
    		
    		
            return new ContactViewHolder(itemView);
    }

    public static class ContactViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        protected TextView vName;
        protected TextView vContent;
        protected CardView container;
        
       

        public ContactViewHolder(View v) {
            super(v);
            vName = v.findViewById(R.id.cardtitle);
            vContent= v.findViewById(R.id.cardcontent);
            container = v.findViewById(R.id.card_view_eybview);
            v.setOnClickListener(this);
           
          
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
        EybViewAdapter.mItemClickListener = mItemClickListener;
    }
    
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

