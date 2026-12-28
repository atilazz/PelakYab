package com.blueprogrammer.pelakyab.adapter;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.pelakyab.model.NewPelakDataModel;
import com.blueprogrammer.utils.PelakyabConstants;

import java.util.List;

public class MotorSearchAdpter extends RecyclerView.Adapter<MotorSearchAdpter.NewPelakAdaptorViewHolder> {

    private List<NewPelakDataModel> newPelakList;

    public MotorSearchAdpter(List<NewPelakDataModel> contactList) {
        this.newPelakList = contactList;
    }

    @Override
    public int getItemCount() {
        return newPelakList.size();
    }

    @Override
    public void onBindViewHolder(NewPelakAdaptorViewHolder pelakViewHolder, int position) {
        NewPelakDataModel ci = newPelakList.get(position);
        pelakViewHolder.txtpealdet.setText(ci.getPelakDetails());
        pelakViewHolder.pelaklogo.setImageResource(ci.getCarBigImage());
        //Picasso.get().load(ci.getCarBigImage()).into(pelakViewHolder.pelaklogo);
        pelakViewHolder.pealaklogoimg.setImageResource(ci.getcarMiniLogo());
       // Picasso.get().load(ci.getcarMiniLogo()).into(pelakViewHolder.pealaklogoimg);
        setAnimation(pelakViewHolder.newpelakCardView, position);

    }

    @Override
    public NewPelakAdaptorViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View itemView = LayoutInflater.
                from(viewGroup.getContext()).
                inflate(R.layout.motor_pelak_list, viewGroup, false);


        return new NewPelakAdaptorViewHolder(itemView);
    }

    public static class NewPelakAdaptorViewHolder extends RecyclerView.ViewHolder {
        protected TextView txtpealdet;
        protected ImageView pelaklogo;
        protected ImageView pealaklogoimg;
        protected CardView newpelakCardView;


        public NewPelakAdaptorViewHolder(View v) {
            super(v);

            this.txtpealdet =  itemView.findViewById(R.id.txtpealdet);
            this.pelaklogo =  itemView.findViewById(R.id.pelakasli);
            this.pealaklogoimg =  itemView.findViewById(R.id.pealaklogoimg);
            this.newpelakCardView =  itemView.findViewById(R.id.card_view_newpelak);
            PelakyabConstants.overrideFonts(itemView, "fonts/vazir.ttf");

        }
    }

    private int lastPosition = -1;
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
}