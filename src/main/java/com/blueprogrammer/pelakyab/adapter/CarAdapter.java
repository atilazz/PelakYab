package com.blueprogrammer.pelakyab.adapter;


import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.pelakyab.model.CarInfo;
import com.google.android.material.textfield.TextInputLayout;

import java.util.List;

public class CarAdapter extends RecyclerView.Adapter<CarAdapter.ContactViewHolder> {

    private List<CarInfo> contactList;
    private int lastPosition = -1;
    static OnItemClickListener mItemClickListener;
    public String fonts="Far_Badr.ttf";
    

    public CarAdapter(List<CarInfo> contactList) {
        this.contactList = contactList;
    }

    

    @Override
    public int getItemCount() {
        return contactList.size();
    }

    @Override
    public void onBindViewHolder(ContactViewHolder contactViewHolder, int i) {
        CarInfo ci = contactList.get(i);
        contactViewHolder.vName.setText(ci.Name);
        contactViewHolder.vName.setTag(ci._id);
        contactViewHolder.buttonDelete.setTag(ci._id);
        contactViewHolder.buttonEdit.setTag(ci._id);
        contactViewHolder.vPelak.setText("پلاک : "+ci.Pelak.replace("/", " "));
        contactViewHolder.vMotor.setText("شماره موتور : "+ci.shMotor);
        setAnimation(contactViewHolder.container, i);
        
    }

    @Override
    public ContactViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            View itemView = LayoutInflater.
                    from(viewGroup.getContext()).
                    inflate(R.layout.car_layuot, viewGroup, false);
            overrideFonts(viewGroup.getContext() ,itemView);
             CardView card = itemView.findViewById(R.id.card_view);
    		card.setPreventCornerOverlap(false);
    		
    		
    		 
    		
    		
            return new ContactViewHolder(itemView);
    }

    public static class ContactViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        protected TextView vName;
        protected TextView vPelak;
        protected TextView vMotor;
        protected TextView vTitle;
        protected CardView container;
        protected ImageButton buttonEdit, buttonDelete;
       

        public ContactViewHolder(View v) {
            super(v);
            vName = v.findViewById(R.id.cardtitle);
            vPelak = v.findViewById(R.id.txtpelak);

            container = v.findViewById(R.id.card_view);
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
        CarAdapter.mItemClickListener = mItemClickListener;
    }
    
    private void overrideFonts(final Context context, final View v) {
        try {
            if (v instanceof ViewGroup) {
                ViewGroup vg = (ViewGroup) v;
                if (vg instanceof TextInputLayout ) 
                    ((TextInputLayout) v).setTypeface(Typeface.createFromAsset(context.getAssets(), "fonts/"+fonts+""));
                for (int i = 0; i < vg.getChildCount(); i++) {
                    View child = vg.getChildAt(i);
                    overrideFonts(context, child);
             }
            } else if (v instanceof EditText ) {
                ((EditText) v).setTypeface(Typeface.createFromAsset(context.getAssets(), "fonts/"+fonts+""));
            }else if (v instanceof Button ) {
                ((Button) v).setTypeface(Typeface.createFromAsset(context.getAssets(), "fonts/"+fonts+""));
            }
            else if (v instanceof TextView ) {
                ((TextView) v).setTypeface(Typeface.createFromAsset(context.getAssets(), "fonts/"+fonts+""));
            }
        } catch (Exception e) {
     }
    }
    
    
}

