package com.blueprogrammer.pelakyab.fragment;


import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;

import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.pelakyab.adapter.NewPelakAdaptor;
import com.blueprogrammer.pelakyab.model.NewPelakDataModel;
import com.blueprogrammer.utils.PelakyabConstants;
import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;
import java.util.List;


public class NewPelakFrg extends Fragment {
    public String fonts = "Far_Badr.ttf";
        RecyclerView recList;
        List<NewPelakDataModel> resultAdaptor =  new ArrayList<>();
        Snackbar snackbar;
        Bundle bundle;
        ViewGroup ctrattack;


    public NewPelakFrg() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        final View rootView = inflater.inflate(R.layout.newpelak_recycle, container, false);
        PelakyabConstants.showAdMobAdBanner(getContext(), rootView, 0);
        InputMethodManager imm = (InputMethodManager) requireActivity().getSystemService(
                Context.INPUT_METHOD_SERVICE);
        View v = requireActivity().getCurrentFocus();
        if (v == null) {
        } else {
            imm.hideSoftInputFromWindow(v.getWindowToken(), InputMethodManager.HIDE_NOT_ALWAYS);
        }



        ctrattack = requireActivity().findViewById(R.id.snackcordin);

        recList = rootView.findViewById(R.id.cardList);
        recList.setHasFixedSize(true);

        LinearLayoutManager llm = new LinearLayoutManager(getActivity());
        llm.setOrientation(RecyclerView.VERTICAL);
        recList.setLayoutManager(llm);
        resultAdaptor =createList();
        if(resultAdaptor.size()>1){
            final NewPelakAdaptor ca = new NewPelakAdaptor(resultAdaptor);
            recList.setAdapter(ca);
        }else{
            ShowSnackbar("خطلایی رخ داده است مجددا تلاش کنید" ,  4000);

        }
        PelakyabConstants.overrideFonts(rootView, "fonts/Far_Badr.ttf");


        return rootView;
    }




    @Override
    public void onSaveInstanceState(Bundle outState) {
        //No call for super(). Bug on API Level > 11.
        super.onSaveInstanceState(bundle);
    }

    private List<NewPelakDataModel> createList() {

        ArrayList<Integer> carMiniLogo = new ArrayList<>();
            carMiniLogo.add(R.drawable.political);
            carMiniLogo.add(R.drawable.carservice);
            carMiniLogo.add(R.drawable.sportcar);
            carMiniLogo.add(R.drawable.setadkol);
            carMiniLogo.add(R.drawable.vezaratedefae);
            carMiniLogo.add(R.drawable.artesh);
            carMiniLogo.add(R.drawable.niroentezami);
            carMiniLogo.add(R.drawable.sepah);
            carMiniLogo.add(R.drawable.tashrifat);
            carMiniLogo.add(R.drawable.iranlogo);
            carMiniLogo.add(R.drawable.tractorlogo);
            carMiniLogo.add(R.drawable.taxilogo);
            carMiniLogo.add(R.drawable.malolanlogo);
            carMiniLogo.add(R.drawable.omomicar);

        ArrayList<Integer> carBigImage = new ArrayList<>();
            carBigImage.add(R.drawable.pelakdiplomat);
            carBigImage.add(R.drawable.pelakservice);
            carBigImage.add(R.drawable.pelakgozarmovaghat);
            carBigImage.add(R.drawable.pelaksetadkolniromosalah);
            carBigImage.add(R.drawable.pelakvezaratdefae);
            carBigImage.add(R.drawable.pelakartesh);
            carBigImage.add(R.drawable.pelakpolic);
            carBigImage.add(R.drawable.pelaksepah);
            carBigImage.add(R.drawable.pelaktashrifat);
            carBigImage.add(R.drawable.pelakdolati);
            carBigImage.add(R.drawable.pelakkeshavarzi);
            carBigImage.add(R.drawable.pelakraxi);
            carBigImage.add(R.drawable.pelakmaelol);
            carBigImage.add(R.drawable.pelakomomi);

        ArrayList<String> carDetailes = new ArrayList<>();
            carDetailes.add(getString(R.string.diplocar));
            carDetailes.add(getString(R.string.servicecar));
            carDetailes.add(getString(R.string.gozermobaghat));
            carDetailes.add(getString(R.string.setadkol));
            carDetailes.add(getString(R.string.vezaratdefa));
            carDetailes.add(getString(R.string.arteshcar));
            carDetailes.add(getString(R.string.najacar));
            carDetailes.add(getString(R.string.irgccar));
            carDetailes.add(getString(R.string.tashrifatcar));
            carDetailes.add(getString(R.string.dolaticar));
            carDetailes.add(getString(R.string.keshavarzicar));
            carDetailes.add(getString(R.string.omomicar));
            carDetailes.add(getString(R.string.malolancar));
            carDetailes.add(getString(R.string.omimiacrs));


        List<NewPelakDataModel> result = new ArrayList<>();
        for (int i=0; i < carBigImage.size() ; i++) {
            NewPelakDataModel ci = new NewPelakDataModel();
            ci.setCarBigImage(carBigImage.get(i));
            ci.setcarMiniLogo(carMiniLogo.get(i));
            ci.setPelakDetails(carDetailes.get(i));


            result.add(ci);

        }

        return result;
    }

    private void ShowSnackbar(String matn, int duration) {
        snackbar = Snackbar
                    .make(ctrattack, matn, Snackbar.LENGTH_INDEFINITE).setDuration(duration);
		        snackbar.setActionTextColor(Color.RED);
        View sbView = snackbar.getView();
        //TextView textView = sbView.findViewById(android.support.design.R.id.snackbar_text);
        PelakyabConstants.overrideFonts(sbView, "fonts/vazir.ttf");
       // textView.setTextColor(Color.YELLOW);
        View snackBarView = snackbar.getView();
        snackBarView.setBackgroundColor(Color.parseColor("#3E304C"));
        ViewCompat.setLayoutDirection(snackbar.getView(), ViewCompat.LAYOUT_DIRECTION_RTL);
        snackbar.show();
    }
    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        // refresh your views here
        super.onConfigurationChanged(newConfig);
    }

}






