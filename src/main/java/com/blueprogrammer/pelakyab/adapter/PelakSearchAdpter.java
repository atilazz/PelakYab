package com.blueprogrammer.pelakyab.adapter;


import android.content.Context;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.pelakyab.model.CityHarf;
import com.blueprogrammer.utils.PelakyabConstants;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.google.android.material.textfield.TextInputLayout;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;


public class PelakSearchAdpter extends RecyclerView.Adapter<PelakSearchAdpter.CityViewHolder> {


    private List<CityHarf> data;
    private int lastPosition = -1;
    static OnItemClickListener mItemClickListener;
    public String fonts="BMitraBd.ttf";
    private static final int VIEW_TYPE_ITEM=0;
    private static final int VIEW_TYPE_AD=1;
    private final Map<Integer, View> ads = new HashMap<>();

    Boolean checkprem = false;
    Context conti;

    public static final int NUMBER_OF_ADS = 5;
    // The AdLoader used to load ads.
    private AdLoader adLoader;
    boolean adsExist;
    // List of native ads that have been successfully loaded.
    private List<NativeAd> mNativeAds = new ArrayList<>();

    public PelakSearchAdpter(List<CityHarf> cityData, Context mcont) {
        this.data = cityData;
        conti = mcont;

        //if(!PelakyabConstants.CompareDate())
            loadNativeAds();

    }

    private void loadNativeAds() {
        AdLoader builder = new AdLoader.Builder(conti, PelakyabConstants.addMobNativeBanner)
                .forNativeAd(NativeAd -> {
                    // Show the ad.
                    mNativeAds.add(NativeAd);
                })
                .withAdListener(new AdListener() {
                    @Override
                    public void onAdFailedToLoad(LoadAdError adError) {
                        // Handle the failure by logging, altering the UI, and so on.
                    }
                })
                .withNativeAdOptions(new NativeAdOptions.Builder()
                        // Methods in the NativeAdOptions.Builder class can be
                        // used here to specify individual options settings.
                        .build())
                .build();


        // Load the Native Express ad.
       // adLoader.loadAds(new AdRequest.Builder().build(), NUMBER_OF_ADS);
    }

    @Override
    public int getItemCount() {
        if(PelakyabConstants.readLanguagePref(conti).equals("en") && PelakyabConstants.google) {
            if (data.size() > 0)
                return 1;
            else
                return 0;
        }else
            return data.size();
    }

    @Override
    public int getItemViewType(int position) {
        // Just as an example, return 0 or 2 depending on position
        // Note that unlike in ListView adapters, types don't have to be contiguous
        if(!checkprem) {
            if(((position + 1) % 4) == 0){

                return  VIEW_TYPE_AD;

            }
            else return VIEW_TYPE_ITEM;
        }else{
            return VIEW_TYPE_ITEM;
        }
    }

    @Override
    public void onBindViewHolder(final CityViewHolder contactViewHolder, int position) {

        if(getItemViewType(position)==VIEW_TYPE_AD){
            if(ads.containsKey(position))
            {
                (contactViewHolder).bindView(ads.get(position));
            }
            else {

                if(mNativeAds.size()>0) {

                    new Handler(Looper.getMainLooper()).post(() -> {
                        setDataViewItem(position, contactViewHolder);
                        int posi = position;
                        //Log.d("POSITION ---->>>>", ""+position);
                        posi = posi % mNativeAds.size();
                        //Log.d("POSIII ---->>>>", ""+posi);
                        populateNativeAdView(mNativeAds.get(posi), contactViewHolder.getAdView(), contactViewHolder);
                        if(adsExist){

                            //contactViewHolder.card_viewAd.setVisibility(View.VISIBLE);
                            setAnimation(contactViewHolder.adView, position);
                        }
                    });
                }
                setDataViewItem(position, contactViewHolder);
            }
        }else {
            setDataViewItem(position, contactViewHolder);
        }
    }
    private void setDataViewItem(int position, CityViewHolder dataViewHolder){
        CityHarf CitySelect = data.get(position);
        dataViewHolder.txtHAC.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20);
        dataViewHolder.txtHAC.setText(R.string.allproviance);
        //dataViewHolder.containerAd.setVisibility(View.GONE);
        String textStr;
        String lang = PelakyabConstants.readLanguagePref(conti);


        if(lang.equals("fa")) {

            if (CitySelect.getHarf().equals("A")) {
                if (CitySelect.getShahr().equals("R")) {
                    textStr = conti.getString(R.string.pelakrezerv) + CitySelect.getOstan() + "</font><font Color='#000'> " + conti.getString(R.string.astt);
                    dataViewHolder.txtHAC.setText(Html.fromHtml(textStr));
                } else {
                    textStr = conti.getString(R.string.pelakrezerv) + CitySelect.getOstan() + conti.getString(R.string.andcity) + CitySelect.getShahr() + "</font><font Color='#000'>" + conti.getString(R.string.astt);
                    dataViewHolder.txtHAC.setText(Html.fromHtml(textStr));
                }
            } else if (CitySelect.getShahr().equals("R")) {
                textStr = "<font Color='#000'>" + conti.getString(R.string.letter) + "</font><font Color='#ff0000'>" + CitySelect.getHarf() + "</font><font Color='#000'>" + conti.getString(R.string.rezervostan) + "    </font><font Color=#3366bb>" + CitySelect.getOstan() + "</font><font Color='#000'>" + conti.getString(R.string.astt);
                dataViewHolder.txtHAC.setText(Html.fromHtml(textStr));
            } else {
                textStr = "<font Color='#000'>" + conti.getString(R.string.letter) + "</font><font Color='#ff0000'>" + CitySelect.getHarf() + "</font><font Color='#000'> " + conti.getString(R.string.inpelakbarayeostan) + " </font><font Color=#3366bb>" + CitySelect.getOstan() + "</font><font Color='#000'> " + conti.getString(R.string.andicity) + " </font><font Color='#ff0000'>" + CitySelect.getShahr() + "</font><font Color='#000'>" + conti.getString(R.string.astt);
                dataViewHolder.txtHAC.setText(Html.fromHtml(textStr));
            }
        }else{
            textStr = conti.getString(R.string.pelakrezerv) + showEngish(CitySelect.getOstan()) + "</font><font Color='#000'> " + conti.getString(R.string.astt);
            dataViewHolder.txtHAC.setText(Html.fromHtml(textStr));
        }
        setAnimation(dataViewHolder.container, position);
    }

    private String showEngish(String ostan) {
        String shahr="";
        if(ostan.contains("تهران")){
            shahr= "Tehran";
        }else if(ostan.contains("البرز")){
            shahr= "Alborz";
        }else if(ostan.contains("قم")){
            shahr= "Qom";
        }else if(ostan.contains("گیلان")){
            shahr= "Guilan";
        }else if(ostan.contains("بلوچستان")){
            shahr= "Sistan and Baluchestan";
        }else if(ostan.contains("اراک")){
            shahr= "Arak";
        }else if(ostan.contains("آذربایجان شرقی")){
            shahr= "East Azerbaijan";
        }else if(ostan.contains("آذربایجان غربی")){
            shahr= "West Azerbaijan";
        }else if(ostan.contains("اردبیل")){
            shahr= "Ardabil";
        }else if(ostan.contains("اصفهان")){
            shahr= "Isfahan";
        }else if(ostan.contains("ایلام")){
            shahr= "Ilam";
        }else if(ostan.contains("بوشهر")){
            shahr= "Bushehr";
        }else if(ostan.contains("چهار")){
            shahr= "Chaharmahal and Bakhtiari";
        }else if(ostan.contains("خراسان")){
            shahr= "Khorasan";
        }else if(ostan.contains("خوزستان")){
            shahr= "Khuzestan";
        }else if(ostan.contains("زنجان")){
            shahr= "Zanjan";
        }else if(ostan.contains("سمنان")){
            shahr= "Semnan";
        }else if(ostan.contains("فارس")){
            shahr= "Fars";
        }else if(ostan.contains("قزوین")){
            shahr= "Qazvin";
        }else if(ostan.contains("کردستان")){
            shahr= "Kurdistan";
        }else if(ostan.contains("کرمان")){
            shahr= "Kerman";
        }else if(ostan.contains("احمد")){
            shahr= "Kohgiluyeh and Boyer-Ahmad";
        }else if(ostan.contains("گلستان")){
            shahr= "Golestan";
        }else if(ostan.contains("لرستان")){
            shahr= "Lorestan";
        }else if(ostan.contains("مازندران")){
            shahr= "Mazandaran";
        }else if(ostan.contains("مرکز")){
            shahr= "Markazi";
        }else if(ostan.contains("هرمز")){
            shahr= "Hormozgan";
        }else if(ostan.contains("همدان")){
            shahr= "Hamedan";
        }else if(ostan.contains("یزد")){
            shahr= "yazd";
        }

        return shahr;
    }


    @Override
    public CityViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {

        if(i==VIEW_TYPE_AD)
        {
            return new CityViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.list_ad_item2 , viewGroup, false), viewGroup.getContext());
        }
        else
        {
            return new CityViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.list_ad_item2, viewGroup, false), viewGroup.getContext());
        }
        /*View itemView = LayoutInflater.
                from(viewGroup.getContext()).
                inflate(R.layout.simplerow, viewGroup, false);
        CardView card = itemView.findViewById(R.id.card_view);
        overrideFonts(viewGroup.getContext() ,itemView);
        card.setPreventCornerOverlap(false);

        return new CityViewHolder(itemView);*/
    }

    public static class CityViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {


        protected TextView txtHAC;
        protected CardView container;
        protected CardView containerAd;
        protected FrameLayout adContainer;
        protected  Context mContext;

        private NativeAdView adView;
        public CardView card_viewAd;


        public CityViewHolder(View itemView, Context dcontext) {
            super(itemView);

            txtHAC = itemView.findViewById(R.id.title);
            container = itemView.findViewById(R.id.card_view);
            adContainer = itemView.findViewById(R.id.adContainer);
            //containerAd= itemView.findViewById(R.id.card_viewAd);
            mContext = dcontext;

           /* *//*******ads****/
            adView = itemView.findViewById(R.id.ad_view);
            card_viewAd = itemView.findViewById(R.id.card_viewAd);
            //adView.setMediaView(adView.findViewById(R.id.ad_media));

            // Register the view used for each individual asset.
            adView.setHeadlineView(adView.findViewById(R.id.ad_headline));
            adView.setBodyView(adView.findViewById(R.id.ad_body));
            adView.setCallToActionView(adView.findViewById(R.id.ad_call_to_action));
            adView.setIconView(adView.findViewById(R.id.ad_icon));
            adView.setPriceView(adView.findViewById(R.id.ad_price));
            adView.setStarRatingView(adView.findViewById(R.id.ad_stars));
            adView.setStoreView(adView.findViewById(R.id.ad_store));
            adView.setAdvertiserView(adView.findViewById(R.id.ad_advertiser));
            itemView.setOnClickListener(this);


        }
        public NativeAdView getAdView() {
            return adView;
        }

        void bindView(View adView)
        {
            if(adView.getParent()!=null)
            {
                ((ViewGroup)adView.getParent()).removeView(adView);
            }
            //card_viewAd.removeAllViews();
            //card_viewAd.addView(adView);
        }
        public void clearAnimation()
        {
            container.clearAnimation();
        }

        public void onViewDetachedFromWindow(final RecyclerView.ViewHolder holder)
        {
            ((CityViewHolder)holder).clearAnimation();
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
        PelakSearchAdpter.mItemClickListener = mItemClickListener;
    }




    private void populateNativeAdView(NativeAd nativeAd,
                                      NativeAdView adView, CityViewHolder nativeAdsHolder) {
        // Some assets are guaranteed to be in every UnifiedNativeAd.
        ((TextView) Objects.requireNonNull(adView.getHeadlineView())).setText(nativeAd.getHeadline());
        ((TextView) Objects.requireNonNull(adView.getBodyView())).setText(nativeAd.getBody());
        ((Button) Objects.requireNonNull(adView.getCallToActionView())).setText(nativeAd.getCallToAction());


        // These assets aren't guaranteed to be in every UnifiedNativeAd, so it's important to
        // check before trying to display them.
        NativeAd.Image icon = nativeAd.getIcon();

        if (icon == null) {
            Objects.requireNonNull(adView.getIconView()).setVisibility(View.GONE);
            adsExist= false;
        } else {
            ((ImageView) Objects.requireNonNull(adView.getIconView())).setImageDrawable(icon.getDrawable());
            adView.getIconView().setVisibility(View.VISIBLE);
            adsExist= true;
        }

        if (nativeAd.getPrice() == null) {
            Objects.requireNonNull(adView.getPriceView()).setVisibility(View.GONE);
            adsExist= false;
        } else {
            Objects.requireNonNull(adView.getPriceView()).setVisibility(View.VISIBLE);
            ((TextView) adView.getPriceView()).setText(nativeAd.getPrice());
            adsExist= true;
        }

        if (nativeAd.getStore() == null) {
            Objects.requireNonNull(adView.getStoreView()).setVisibility(View.GONE);
            adsExist= false;
        } else {
            Objects.requireNonNull(adView.getStoreView()).setVisibility(View.VISIBLE);
            ((TextView) adView.getStoreView()).setText(nativeAd.getStore());
            adsExist= true;
        }

        if (nativeAd.getStarRating() == null) {
            Objects.requireNonNull(adView.getStarRatingView()).setVisibility(View.GONE);
            adsExist= false;
        } else {
            ((RatingBar) Objects.requireNonNull(adView.getStarRatingView()))
                    .setRating(nativeAd.getStarRating().floatValue());
            adView.getStarRatingView().setVisibility(View.VISIBLE);
            adsExist= true;
        }

        if (nativeAd.getAdvertiser() == null) {
            Objects.requireNonNull(adView.getAdvertiserView()).setVisibility(View.GONE);
            adsExist= false;
        } else {
            ((TextView) Objects.requireNonNull(adView.getAdvertiserView())).setText(nativeAd.getAdvertiser());
            adView.getAdvertiserView().setVisibility(View.VISIBLE);
            adsExist= true;
        }

        // Assign native ad object to the native view.
        adView.setNativeAd(nativeAd);
        ( nativeAdsHolder).bindView(adView);
    }
}

