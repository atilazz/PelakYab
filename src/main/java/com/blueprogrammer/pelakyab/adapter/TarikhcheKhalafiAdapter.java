package com.blueprogrammer.pelakyab.adapter;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;

import com.blueprogrammer.newfichear.DatabaseHelper;
import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.pelakyab.fragment.KhalafiRizFrg;
import com.blueprogrammer.pelakyab.fragment.KhalafiTarikhcheFrg;
import com.blueprogrammer.pelakyab.model.HistoryKhalafiModel;
import com.blueprogrammer.utils.PelakyabConstants;
import com.blueprogrammer.utils.SharedHelper;

import java.util.List;


/**
 * {@link RecyclerView.Adapter} that can display a {@link KhalafiTarikhcheFrg} and makes a call to the
 * specified {@link //OnListFragmentInteractionListener}.
 * TODO: Replace the implementation with code for your data type.
 */
public class TarikhcheKhalafiAdapter extends RecyclerView.Adapter<TarikhcheKhalafiAdapter.ViewHolder> {

    private final List<HistoryKhalafiModel> mValues;
    private final KhalafiTarikhcheFrg.OnListFragmentInteractionListener mListener;
    private final FragmentManager frgManager;



    public TarikhcheKhalafiAdapter(List<HistoryKhalafiModel> items, KhalafiTarikhcheFrg.OnListFragmentInteractionListener listener, FragmentManager frgM) {
        mValues = items;
        mListener = listener;
        frgManager = frgM;


    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.fragment_item, parent, false);
        return new ViewHolder(view);
    }


    @Override
    public void onBindViewHolder(final ViewHolder holder, @SuppressLint("RecyclerView") final int position) {
        holder.mItem = mValues.get(position);


       /* relCardViewEyb = view.findViewById(R.id.rel_card_view_eyb);
        cardViewHistory = view.findViewById(R.id.card_view_history);
        txtprice = view.findViewById(R.id.txtprice);
        txtallkhalafinum = view.findViewById(R.id.txtallkhalafinum);
        txtzamandarkhast = view.findViewById(R.id.txtzamandarkhast);
        txtrahvarupdate = view.findViewById(R.id.txtrahvarupdate);
        txtpelak = view.findViewById(R.id.txtpelak);
        btnpardakht = view.findViewById(R.id.btnpardakht);*/

        String allPrice = mValues.get(position).getMajmoeGheimat();
        if(allPrice!=null && !allPrice.contains("تومان")) {
            holder.txtprice.setText(PelakyabConstants.fromHtml("کل مبلغ خلافی : " + "<font Color=#009191>" + PelakyabConstants.formatNumber(allPrice.substring(0, allPrice.length() - 1)) + " تومان" + "</font>"));
        }else{
            holder.txtprice.setText(PelakyabConstants.fromHtml("کل مبلغ خلافی : " + "<font Color=#009191>" + allPrice+"</font>"));
        }
        holder.txtprice.setTag(mValues.get(position).getId());
        holder.txtallkhalafinum.setText(PelakyabConstants.fromHtml("کل تعداد خلافی : " + "<font Color=#009191>" + mValues.get(position).getTedadeKol() + "</font>"));
        holder.txtzamandarkhast.setText(PelakyabConstants.fromHtml("تاریخ درخواست : " + "<font Color=#009191>" + mValues.get(position).getTarikhZakhire() + "</font>"));
        //holder.txtrahvarupdate.setText(PelakyabConstants.fromHtml("تاریخ آپدیت سایت راهور : " + "<font Color=#009191>" + mValues.get(position).getTarikhUpdateRahvar() + "</font>"));
        holder.txtpelak.setText(PelakyabConstants.fromHtml("پلاک خودرو : " + "<font Color=#009191>" + mValues.get(position).getPelak() + "</font>"));

        holder.btnrizkhalafi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Bundle bundle = new Bundle();
                bundle.putInt("id", Integer.parseInt(holder.txtprice.getTag().toString()));
                Fragment fragment = new KhalafiRizFrg();
                fragment.setArguments(bundle);
                FragmentTransaction transaction = frgManager.beginTransaction();
                //transaction.setCustomAnimations(R.anim.enter_from_left, R.anim.exit_to_right);
                //transaction.setCustomAnimations(R.anim.push_down_in, R.anim.push_down_out);
                transaction.setCustomAnimations(R.anim.push_up_in, R.anim.push_up_out);
                transaction.replace(R.id.frame_container, fragment, "KhalafiRizFrg");
                SharedHelper.setBackFragName(v.getContext(), "AllTarikhcheFrg");
                transaction.commit();
            }
        });
        holder.btndelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(final View v) {

                PelakyabConstants.showMessageOKCancel(v.getContext(), "برای پاک کردن تاریخچه این خلافی مطمئن هستید؟",
                        new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                DatabaseHelper db = new DatabaseHelper(v.getContext());
                                db.deleteHistory(Integer.parseInt(holder.txtprice.getTag().toString()));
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


        holder.mView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (null != mListener) {
                    // Notify the active callbacks interface (the activity, if the
                    // fragment is attached to one) that an item has been selected.
                    mListener.onListFragmentInteraction(holder.mItem);
                }
            }
        });
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public int getItemCount() {
        return mValues.size();

    }





    public class ViewHolder extends RecyclerView.ViewHolder {
        public final View mView;
        public HistoryKhalafiModel mItem;
        private RelativeLayout relCardViewEyb;
        private CardView cardViewHistory;
        private TextView txtprice;
        private TextView txtallkhalafinum;
        private TextView txtzamandarkhast;
        private TextView txtpelak;
        private Button btnrizkhalafi, btndelete;
        //private LinearLayout relEmpty;

        public ViewHolder(View view) {
            super(view);
            mView = view;
            initView(view);
            PelakyabConstants.overrideFonts(view, "fonts/vazir.ttf");
        }

        private void initView(View view) {
            relCardViewEyb = view.findViewById(R.id.rel_card_view_eyb);
            cardViewHistory = view.findViewById(R.id.card_view_history);
            txtprice = view.findViewById(R.id.txtprice);
            txtallkhalafinum = view.findViewById(R.id.txtallkhalafinum);
            txtzamandarkhast = view.findViewById(R.id.txtzamandarkhast);
            txtpelak = view.findViewById(R.id.txtpelak);
            btnrizkhalafi = view.findViewById(R.id.btnrizkhalafi);
            btndelete = view.findViewById(R.id.btndelete);
            //relEmpty = view.findViewById(R.id.rel_empty);

        }
    }
}
