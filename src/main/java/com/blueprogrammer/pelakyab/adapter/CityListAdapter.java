package com.blueprogrammer.pelakyab.adapter;


import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.pelakyab.model.CityHarf;


public class CityListAdapter extends RecyclerView.Adapter<CityListAdapter.ViewHolder> {

    Context context;

    CityHarf[] data = null;
    public String fonts1="BMitraBd.ttf";
   
    public CityListAdapter(Context context ,CityHarf[]  data) {
        this.context = context;
        this.data = data;
    }
    

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.listview_item_msg, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        CityHarf CitySelect = data[position];
        holder.txtcity.setTextSize(TypedValue.COMPLEX_UNIT_SP, 24);
        holder.txtHarf.setTextSize(TypedValue.COMPLEX_UNIT_SP, 24);
        holder.txtcity.setText("تمام استان ها ");
        holder.txtHarf.setText("تمام پلاک ها");
        holder.txtcity.setText("تمام استان ها ");
        holder.txtHarf.setText("تمام پلاک ها");


        if(CitySelect.getHarf().equals("A")){
            if(CitySelect.getShahr().equals("R")){
                holder.txtHarf.setText("تمام پلاک ها  ← ");
                holder.txtcity.setText("رزرو این استان");
            }else{
                holder.txtHarf.setText("تمام پلاک ها  ← ");
                holder.txtHarf.setTextSize(TypedValue.COMPLEX_UNIT_SP, 24);
                holder.txtcity.setText(CitySelect.getShahr());
            }
        }else if(CitySelect.getShahr().equals("R")){
            holder.txtHarf.setText(CitySelect.getHarf()+"  ← ");
            holder.txtcity.setText("رزرو این استان");
        }
        else{
            holder.txtHarf.setText(CitySelect.getHarf()+"  ← ");
            holder.txtcity.setText(CitySelect.getShahr());
        }



    }

    @Override
    public int getItemCount() {
        return data.length;
    }


    public class ViewHolder extends RecyclerView.ViewHolder {
        public final View mView;
        TextView txtHarf;
        TextView txtcity;

        public ViewHolder(View view) {
            super(view);
            mView = view;
            initView(view);

        }

        private void initView(View view) {
            txtHarf = view.findViewById(R.id.txtharf);
            txtcity = view.findViewById(R.id.txtTitle);
        }
    }
}
