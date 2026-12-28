package com.blueprogrammer.pelakyab.adapter;


import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.pelakyab.model.EybInfo;
import com.blueprogrammer.utils.PelakyabConstants;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.google.android.gms.ads.nativead.NativeAdView;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


public class EybAdapter extends  RecyclerView.Adapter<RecyclerView.ViewHolder>{

    private List<EybInfo> contactList;
    private List<Object> mRecyclerViewItems;
    private int lastPosition = -1;
    static OnItemClickListener mItemClickListener;
    public String fonts="fonts/vazir.ttf";

    Context contex;
    // The number of native ads to load and display.
    public static final int NUMBER_OF_ADS = 5;
    // The AdLoader used to load ads.
    private AdLoader adLoader;
    boolean adsExist;
    // List of native ads that have been successfully loaded.
    private List<NativeAd> mNativeAds = new ArrayList<>();


    int draw []=
    	{
    	  R.drawable.achar_round,
    	  R.drawable.achar_new_round
    	};
    Boolean checkprem = false;

    private static final int VIEW_TYPE_ITEM=0;
    private static final int VIEW_TYPE_AD=1;


    public EybAdapter(List<EybInfo> contactList, Context coon) {
        this.contactList = contactList;
        contex = coon;
        //if(PelakyabConstants.CompareDate())
            loadNativeAds();
    }
    @Override
    public int getItemCount() {
        return contactList.size();
    }

    @Override
    public int getItemViewType(int position) {
        if(!checkprem) {
            return ((position + 1) % 8) == 0 ? VIEW_TYPE_AD : VIEW_TYPE_ITEM;
        }else{
            return VIEW_TYPE_ITEM;
        }

    }
    @Override
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        int viewType = getItemViewType(position);
        switch (viewType) {
            case VIEW_TYPE_AD:
                if(mNativeAds.size()>0) {
                    DataViewHolder nativeAdsHolder = (DataViewHolder) holder;
                    new Handler(Looper.getMainLooper()).post(() -> {
                        setDataViewItem(position, nativeAdsHolder);
                        int posi = position;
                        //Log.d("POSITION ---->>>>", ""+position);
                        posi = posi % mNativeAds.size();
                        //Log.d("POSIII ---->>>>", ""+posi);
                        NativeAdView nativeAdViiew = nativeAdsHolder.adView;
                        populateNativeAdView(mNativeAds.get(posi), nativeAdViiew, nativeAdsHolder);
                        if(adsExist){

                            nativeAdsHolder.card_viewAd.setVisibility(View.VISIBLE);
                            setAnimation(nativeAdsHolder.itemView, position);
                        }
                   });
                }
                break;
            case VIEW_TYPE_ITEM:
            default:
                DataViewHolder contactViewHolder = (DataViewHolder) holder;
                setDataViewItem(position, contactViewHolder);

        }
    }

    private void setDataViewItem(int position, DataViewHolder dataViewHolder){
        EybInfo ci = contactList.get(position);
        dataViewHolder.vName.setText(subStr(ci.Eyb));
        dataViewHolder.vName.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        dataViewHolder.vName.setTag(ci._id);
        dataViewHolder.relCard.setTag(ci._id);
        dataViewHolder.container.setTag(ci._id);
        if (position % 2 == 0) {
            dataViewHolder.icon.setBackgroundResource(draw[0]);
        } else {
            dataViewHolder.icon.setBackgroundResource(draw[1]);
        }
        dataViewHolder.lock.setVisibility(View.GONE);
        dataViewHolder.container.setVisibility(View.VISIBLE);
        setAnimation(dataViewHolder.container, position);
        PelakyabConstants.overrideFonts(dataViewHolder.container, fonts);
    }
    private void loadNativeAds() {
        adLoader = new AdLoader.Builder(contex, PelakyabConstants.addMobNativeBanner)
        .forNativeAd(new NativeAd.OnNativeAdLoadedListener() {
            @Override
            public void onNativeAdLoaded(@NonNull NativeAd NativeAd) {
                // Show the ad.
                    mNativeAds.add(NativeAd);
                }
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
        adLoader.loadAds(new AdRequest.Builder().build(), NUMBER_OF_ADS);
    }
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {


        if(i==VIEW_TYPE_AD)
        {
            View unifiedNativeLayoutView = LayoutInflater.from(
                    viewGroup.getContext()).inflate(R.layout.eyb_layuot2,
                    viewGroup, false);
            //return new UnifiedNativeAdViewHolder(unifiedNativeLayoutView, viewGroup.getContext());
            return new DataViewHolder(unifiedNativeLayoutView, viewGroup.getContext());
        }else
        {
            View itemView = LayoutInflater.
                    from(viewGroup.getContext()).
                    inflate(R.layout.eyb_layuot2, viewGroup, false);
            /*CardView card = itemView.findViewById(R.id.card_view_eyb);
            card.setPreventCornerOverlap(false);*/
            return new DataViewHolder(itemView, viewGroup.getContext());
        }
    }
    public static class DataViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        protected TextView vName;
        protected CardView container;
        protected ImageView icon;
        protected ImageView lock;
        protected RelativeLayout relCard;
        protected  Context mContext;
        private NativeAdView adView;
        public CardView card_viewAd;

        /*public UnifiedNativeAdView getAdView() {
            return adView;
        }*/

        //protected ViewGroup ctrattack;
        public DataViewHolder(View view, Context dcontext) {
            super(view);
            vName = view.findViewById(R.id.cardtitle);
            container = view.findViewById(R.id.card_view_child_item);
            icon = view.findViewById(R.id.carlogo);
            lock = view.findViewById(R.id.imglock);
           // ctrattack = view.findViewById(R.id.alternate_view_group);
            relCard= view.findViewById(R.id.rel_card_view_eyb);
            view.setOnClickListener(this);
            mContext = dcontext;

            /*******ads****/
            adView = view.findViewById(R.id.ad_view);
            card_viewAd = view.findViewById(R.id.card_viewAd);
            adView.setMediaView(adView.findViewById(R.id.ad_media));

            // Register the view used for each individual asset.
            adView.setHeadlineView(adView.findViewById(R.id.ad_headline));
            adView.setBodyView(adView.findViewById(R.id.ad_body));
            adView.setCallToActionView(adView.findViewById(R.id.ad_call_to_action));
            adView.setIconView(adView.findViewById(R.id.ad_icon));
            adView.setPriceView(adView.findViewById(R.id.ad_price));
            adView.setStarRatingView(adView.findViewById(R.id.ad_stars));
            adView.setStoreView(adView.findViewById(R.id.ad_store));
            adView.setAdvertiserView(adView.findViewById(R.id.ad_advertiser));
        }
        void bindView(View adView)
        {
            if(adView.getParent()!=null)
            {
                ((ViewGroup)adView.getParent()).removeView(adView);
            }
            card_viewAd.removeAllViews();
            card_viewAd.addView(adView);
        }
        public void clearAnimation()
        {
        	container.clearAnimation();
        }
        public void onViewDetachedFromWindow(final RecyclerView.ViewHolder holder)
        {
            ((DataViewHolder)holder).clearAnimation();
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
        EybAdapter.mItemClickListener = mItemClickListener;
    }
    public String subStr(String g){
    	String tabdil="";
    	tabdil = g.replace("\n", "");
    	int length = tabdil.length();
    	if(length>115){
    		tabdil=tabdil.substring(0, 115)+"...";
    	}
    	return tabdil;
    }

    private void populateNativeAdView(NativeAd nativeAd,
                                      NativeAdView adView, DataViewHolder nativeAdsHolder) {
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

