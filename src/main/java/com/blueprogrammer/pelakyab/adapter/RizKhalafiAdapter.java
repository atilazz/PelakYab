package com.blueprogrammer.pelakyab.adapter;


import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.blueprogrammer.pelakyab.BuildConfig;
import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.pelakyab.activity.PayActivity;
import com.blueprogrammer.pelakyab.model.HistoryKhalafiModel;
import com.blueprogrammer.pelakyab.model.KhalafiModel;
import com.blueprogrammer.utils.PelakyabConstants;

import java.util.Collections;
import java.util.List;


public class RizKhalafiAdapter extends RecyclerView.Adapter<RizKhalafiAdapter.ContactViewHolder> {

    private List<KhalafiModel> khalafiLists;
    private HistoryKhalafiModel hisData;
    private int lastPosition = -1;
    static OnItemClickListener mItemClickListener;
    private Activity act;


    private static final int VIEW_TYPE_ITEM = 0;



    /*public RizKhalafiAdapter(List<KhalafiModel> contactList) {
        this.khalafiLists = contactList;
    }*/

    public RizKhalafiAdapter(List<KhalafiModel> listKhalafi, HistoryKhalafiModel listHistory, Activity actio) {
        this.khalafiLists = sortList(listKhalafi);
        this.hisData = listHistory;
        this.act = actio;
    }
    //"1396/11/21 _ 10:40"

    private List<KhalafiModel> sortList(List<KhalafiModel> listKhalafi) {
        List<KhalafiModel> list = listKhalafi;
        for(int i=0; i<list.size(); i++){
            KhalafiModel temp = list.get(i);
            for(int j=i+1; j<list.size(); j++){
                KhalafiModel temp1 = list.get(j);

                if(!temp.getTarikhTakhalof().equals("") && !temp1.getTarikhTakhalof().equals("") && onlyNumber(temp.getTarikhTakhalof().substring(0, 10).replaceAll("/", "")) && onlyNumber(temp1.getTarikhTakhalof().substring(0, 10).replaceAll("/", ""))) {
                    int tarikhtemp = Integer.parseInt(temp.getTarikhTakhalof().substring(0, 10).replaceAll("/", ""));
                    int tarikhtemp1 = Integer.parseInt(temp1.getTarikhTakhalof().substring(0, 10).replaceAll("/", ""));
                    if(tarikhtemp<tarikhtemp1){
                        Collections.swap(list, i, j);
                    }
                }

            }
        }
        return list;
    }

    private boolean onlyNumber(String text) {
        if (text.matches("[0-9]+") && text.length() > 2)
            return  true;
        else
            return false;
    }


    @Override
    public int getItemCount() {
        return khalafiLists.size();
    }

    @Override
    public int getItemViewType(int position) {

        return VIEW_TYPE_ITEM;

    }

    @Override
    public void onBindViewHolder(final ContactViewHolder contactViewHolder, int position) {

        String font="<font Color=#009191>";
        String endfont="</font>";

        final KhalafiModel ci = khalafiLists.get(position);
        final String shomarePardakht = ci.getShPardakhtTakhalof();
        final String shomareGhabz = ci.getShGhabzTakhalof();

        contactViewHolder.txtprice.setText(PelakyabConstants.fromHtml("مبلغ : "+font+PelakyabConstants.formatNumber(ci.getMablaghTakhalof().substring(0, ci.getMablaghTakhalof().length() - 1))+" تومان" +endfont));
        contactViewHolder.txttarikh.setText(ci.getTarikhTakhalof().replace("_", ""));
        if(ci.getNoaTakhalof().isEmpty() || ci.getNoaTakhalof().equals(""))
            contactViewHolder.txtnoa.setVisibility(View.GONE);
        else
            contactViewHolder.txtnoa.setText(checkNulls2(ci.getNoaTakhalof().replaceAll("نحوه ثبت تخلف:", "").trim()));

        if(ci.getKodeTakhalof().equals(""))
            contactViewHolder.txtshtakhalof.setText(PelakyabConstants.fromHtml("شرح تخلف : "+font+checkNulls(ci.getSharhTakhalof())+endfont));
        else
            contactViewHolder.txtshtakhalof.setText(PelakyabConstants.fromHtml("شرح تخلف : "+font+checkNulls(ci.getSharhTakhalof())+"-کد تخلف : "+checkNulls(ci.getKodeTakhalof())+endfont));
        contactViewHolder.txtbarcodetakhalof.setText(PelakyabConstants.fromHtml("بارکد تخلف : "+font+checkNulls(ci.getBarcodeTakhalof())+endfont));
        contactViewHolder.txtserialtakhalof.setText(PelakyabConstants.fromHtml("سریال تخلف : "+font+checkNulls(ci.getSerialTakhalof())+endfont));
        contactViewHolder.txtmahaltakhalof.setText(PelakyabConstants.fromHtml("محل تخلف : "+font+checkNulls2(ci.getShahrTakhalof())+" - "+checkNulls2(ci.getMahalTakhalof())+endfont));
        contactViewHolder.txtshenasepardakht.setText(PelakyabConstants.fromHtml("شناسه پرداخت : "+font+checkNulls(shomarePardakht)+endfont));
        contactViewHolder.txtghabzepardakht.setText(PelakyabConstants.fromHtml("قبض پرداخت : "+font+checkNulls(shomareGhabz)+endfont));

        final String price = PelakyabConstants.formatNumber(ci.getMablaghTakhalof().substring(0, ci.getMablaghTakhalof().length() - 1))+" تومان";
        contactViewHolder.btnpardakht.setOnClickListener(v -> PelakyabConstants.showDialogPadakht(act, price, shomarePardakht, shomareGhabz, v1 -> {
            if(contactViewHolder.txtghabzepardakht.getText().toString().contains("ثبت")){

                PelakyabConstants.showMessageOKCancel(v.getContext(), "امکان پرداخت قبض هایی که شماره قبض ندارند میسر نیست.برای پرداخت این قبض ها و اطمینان از صحت پرداخت به پلیس +10 مراجعه کنید.",
                        (dialog, which) -> dialog.dismiss()
                        , (dialog, which) -> dialog.dismiss());
            }else {
                if (PelakyabConstants.cafebazar) {
                    Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(PelakyabConstants.pardakhtUrl));
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    act.startActivity(intent);
                } else {
                    Intent myIntent = new Intent(act, PayActivity.class);
                    myIntent.putExtra("ghabz", shomareGhabz); //Optional parameters
                    myIntent.putExtra("pardakht", shomarePardakht);
                    act.startActivity(myIntent);
                }
            }
        }));
        contactViewHolder.btnersal.setOnClickListener(v -> {
            String shareBody = "تاریخ دریافت خلافی: "+contactViewHolder.txttarikh.getText().toString()+"<br>"
                    +contactViewHolder.txtprice.getText().toString()+"<br>"
                    +contactViewHolder.txtshtakhalof.getText().toString()+"<br>"
                    +contactViewHolder.txtbarcodetakhalof.getText().toString()+"<br>"
                    +contactViewHolder.txtserialtakhalof.getText().toString()+"<br>"
                    +contactViewHolder.txtmahaltakhalof.getText().toString()+"<br>"
                    +contactViewHolder.txtshenasepardakht.getText().toString()+"<br>"
                    +contactViewHolder.txtghabzepardakht.getText().toString()+"<br><br>"
                    +"بادانلود اپلیکیشن "
                    +"پلاک یاب و خلافی خودرو "
                    +"به آسانی از آخرین خلافی خودرو خود آگاه شوید.(همراه با امکانات کاربردی دیگر)"
                    +"<br><br>";
            if(PelakyabConstants.google)
                shareBody += "https://play.google.com/store/apps/details?id="+PelakyabConstants.PACKAGE;
            else if(PelakyabConstants.cafebazar)
                shareBody += "https://cafebazaar.ir/app/"+PelakyabConstants.PACKAGE;
            else if(PelakyabConstants.myket)
                shareBody += "https://myket.ir/app/"+PelakyabConstants.PACKAGE;
            Intent sharingIntent = new Intent(Intent.ACTION_SEND);
            sharingIntent.setType("text/html");
            sharingIntent.putExtra(Intent.EXTRA_SUBJECT, "گزارش خلافی");
            sharingIntent.putExtra(Intent.EXTRA_TEXT, PelakyabConstants.fromHtml(shareBody));
            act.startActivity(Intent.createChooser(sharingIntent, "اشتراک گذاری توسط"));
        });





        //setAnimation(contactViewHolder.cardViewKhalafi, position);


    }


    public String checkNulls(String s){
        if(s.equals("") || s.equals("null"))
            return "داده ای ثبت نشده";
        else
            return  s;
    }
    public String checkNulls2(String s){
        if(s.equals("null") || s.equals(""))
            return "";
        else
            return  s;
    }

    @Override
    public ContactViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {

        View itemView = LayoutInflater.
                from(viewGroup.getContext()).
                inflate(R.layout.kahalfi_rec_layout, viewGroup, false);
            /*CardView card = itemView.findViewById(R.id.card_view_eyb);
            card.setPreventCornerOverlap(false);*/
        return new ContactViewHolder(itemView, viewGroup.getContext());


    }



    public static class ContactViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        protected RelativeLayout relCardViewEyb;
        protected CardView cardViewKhalafi;
        protected TextView txtprice;
        protected TextView txttarikh;
        protected TextView txtshtakhalof;
        protected TextView txtbarcodetakhalof;
        protected TextView txtserialtakhalof;
        protected TextView txtmahaltakhalof;
        protected TextView txtshenasepardakht;
        protected TextView txtghabzepardakht, txtnoa;
        protected Button btnpardakht;
        protected Button btnersal;
        protected Context mContext;
        //protected ViewGroup ctrattack;


        public ContactViewHolder(View v, Context dcontext) {
            super(v);
            initView(v);
            PelakyabConstants.overrideFonts(v, "fonts/sahel.ttf");
            v.setOnClickListener(this);

            mContext = dcontext;
        }
        private void initView(View v) {
            relCardViewEyb = v.findViewById(R.id.rel_card_view_eyb);
            cardViewKhalafi = v.findViewById(R.id.card_view_khalaf);
            txtprice = v.findViewById(R.id.txtprice);
            txtnoa= v.findViewById(R.id.txtnoa);
            txttarikh = v.findViewById(R.id.txttarikh);
            txtshtakhalof = v.findViewById(R.id.txtshtakhalof);
            txtbarcodetakhalof = v.findViewById(R.id.txtbarcodetakhalof);
            txtserialtakhalof = v.findViewById(R.id.txtserialtakhalof);
            txtmahaltakhalof = v.findViewById(R.id.txtmahaltakhalof);
            txtshenasepardakht = v.findViewById(R.id.txtshenasepardakht);
            btnpardakht = v.findViewById(R.id.btnpardakht);
            txtghabzepardakht = v.findViewById(R.id.txtghabzpardakht);
            btnersal= v.findViewById(R.id.btnersal);
            PelakyabConstants.overrideFonts(v, "fonts/sahel.ttf");
        }


        public void clearAnimation() {
            cardViewKhalafi.clearAnimation();
        }

        public void onViewDetachedFromWindow(final RecyclerView.ViewHolder holder) {
            ((ContactViewHolder) holder).clearAnimation();
        }

        @Override
        public void onClick(View v) {
            // TODO Auto-generated method stub
            if (mItemClickListener != null) {
                mItemClickListener.onItemClick(v, getLayoutPosition());
            }
        }
    }

    private void setAnimation(View viewToAnimate, int position) {
        // If the bound view wasn't previously displayed on screen, it's animated
        if (position > lastPosition) {
            Animation animation = AnimationUtils.loadAnimation(viewToAnimate.getContext(), android.R.anim.slide_in_left);
            viewToAnimate.startAnimation(animation);
            lastPosition = position;
        }

    }


    public interface OnItemClickListener {
        void onItemClick(View view, int position);
    }

    public void SetOnItemClickListener(final OnItemClickListener mItemClickListener) {
        RizKhalafiAdapter.mItemClickListener = mItemClickListener;
    }

}

