package com.blueprogrammer.pelakyab.adapter;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.blueprogrammer.newfichear.DatabaseHelper;
import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.pelakyab.fragment.NomreManfiListFrg;
import com.blueprogrammer.pelakyab.model.NomreModel;
import com.blueprogrammer.utils.PelakyabConstants;

import java.util.List;


public class NomreManfiListAdapter extends RecyclerView.Adapter<NomreManfiListAdapter.ViewHolder> {

    private final List<NomreModel> mValues;
    private final NomreManfiListFrg.OnListFragmentInteractionListener mListener;
    private boolean showBtn = true;



    public NomreManfiListAdapter(List<NomreModel> items, NomreManfiListFrg.OnListFragmentInteractionListener listener, boolean show) {
        mValues = items;
        mListener = listener;
        showBtn = show;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.nomre_manfi_result_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(final ViewHolder holder, @SuppressLint("RecyclerView") final int position) {
        holder.mItem = mValues.get(position);

        holder.txtvaltedad.setText(holder.mItem.getTedadTakhalof());
        holder.txtvaltedad.setTag(holder.mItem.getId());
        holder.txtvalnomre.setText(holder.mItem.getTedadNomreManfi());
        holder.txtvalgovah.setText(holder.mItem.getShomareGovahiname());
        holder.txtvaltarikh.setText(holder.mItem.getTarikhZakhire());
        holder.btndelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(final View v) {
                PelakyabConstants.showMessageOKCancel(v.getContext(), v.getContext().getString(R.string.areyousuredeletehistory),
                        new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                DatabaseHelper db = new DatabaseHelper(v.getContext());
                                db.deleteHistoryNomre(Integer.parseInt(holder.txtvaltedad.getTag().toString()));
                                mValues.remove(position);
                                notifyItemRemoved(position);
                                notifyItemRangeChanged(position, getItemCount() - position);


                            }
                        }, new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.dismiss();
                            }
                        });

            }
        });

    }

    @Override
    public int getItemCount() {
        return mValues.size();
    }

    public long getItemId(int position) {
        return position;
    }




    public class ViewHolder extends RecyclerView.ViewHolder {
        private RelativeLayout relNomreList;
        private CardView cardViewNomre;
        private TextView txtheadtedadtakhal;
        private TextView txtheadtedadnomre;
        private TextView txtheadgova;
        private TextView txtvaltedad;
        private TextView txtvalnomre;
        private TextView txtvalgovah;
        private TextView txtvaltarikh;
        private Button btndelete;
        public NomreModel mItem;

        public ViewHolder(View view) {
            super(view);
            initView(view);
            PelakyabConstants.overrideFonts(view, "fonts/vazir.ttf");
        }

        private void initView(View view) {
            relNomreList = view.findViewById(R.id.rel_nomre_list);
            cardViewNomre = view.findViewById(R.id.card_view_nomre);
            txtheadtedadtakhal = view.findViewById(R.id.txtheadtedadtakhal);
            txtheadtedadnomre = view.findViewById(R.id.txtheadtedadnomre);
            txtheadgova = view.findViewById(R.id.txtheadgova);
            txtvaltedad = view.findViewById(R.id.txtvaltedad);
            txtvalnomre = view.findViewById(R.id.txtvalnomre);
            txtvalgovah = view.findViewById(R.id.txtvalgovah);
            txtvaltarikh = view.findViewById(R.id.txtvaltarikh);
            btndelete = view.findViewById(R.id.btndelete);
            if(showBtn)
                btndelete.setVisibility(View.VISIBLE);
            else
                btndelete.setVisibility(View.GONE);

        }


    }
}
