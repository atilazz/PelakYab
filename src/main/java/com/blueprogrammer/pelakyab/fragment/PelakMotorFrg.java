package com.blueprogrammer.pelakyab.fragment;


import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;

import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.roomdatabase.AppDatabase;
import com.blueprogrammer.utils.PelakyabConstants;

import java.util.Objects;


public class PelakMotorFrg extends Fragment implements LifecycleOwner {
    public String fonts = "vazir.ttf";
    Bundle bundle;
    ViewGroup ctrattack;
    private RelativeLayout relativeLayout2;
    private EditText edtplkmotor;
    private TextView txtiran;
    private FrameLayout ad;
    private CardView cardView;
    private RelativeLayout relsimp;
    private ImageView imageView1;
    private TextView title;
    AppDatabase appDb;
    String OStanans="";

    public PelakMotorFrg() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        final View rootView = inflater.inflate(R.layout.pelak_motor, container, false);
        initView(rootView);
        InputMethodManager imm = (InputMethodManager) requireActivity().getSystemService(
                Context.INPUT_METHOD_SERVICE);
        View v = requireActivity().getCurrentFocus();
        if (v == null) {
        } else {
            imm.hideSoftInputFromWindow(v.getWindowToken(), InputMethodManager.HIDE_NOT_ALWAYS);
        }


        ctrattack = requireActivity().findViewById(R.id.snackcordin);
        appDb = AppDatabase.getInstance(getContext());


        PelakyabConstants.showAdMobAdBanner(getContext(), rootView, 0);
        edtplkmotor.requestFocus();
        imm.showSoftInput(edtplkmotor, InputMethodManager.SHOW_IMPLICIT);
        edtplkmotor.setOnClickListener(v1 -> {
            if (edtplkmotor.getText().length() == 3) {
                edtplkmotor.setText("");
            }
        });
        edtplkmotor.addTextChangedListener(new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence arg0, int arg1, int arg2,
                                      int arg3) {
                // TODO Auto-generated method stub
                if (edtplkmotor.getText().length() == 3) {

                    appDb.showDao().getMotorPelakOstan("%"+arg0.toString()+"%").observe(requireActivity(), new Observer<String>() {
                        @Override
                        public void onChanged(@Nullable String OStanan) {
                            OStanans = OStanan;
                            cardView.setVisibility(View.VISIBLE);
                            if(OStanans!=null && !OStanans.equals(""))
                                title.setText(PelakyabConstants.fromHtml("پلاک موتور برای استان "+"<font Color='#BE505D'>"+OStanans+"</font> می باشد."));
                            else
                                title.setText("پلاک مورد نظر یافت نشد");


                            InputMethodManager imm = (InputMethodManager) requireContext().getSystemService(
                                    Context.INPUT_METHOD_SERVICE);
                            imm.hideSoftInputFromWindow(edtplkmotor.getWindowToken(), 0);
                        }
                    });


                }
            }

            @Override
            public void beforeTextChanged(CharSequence arg0, int arg1,
                                          int arg2, int arg3) {
            }

            @Override
            public void afterTextChanged(Editable arg0) {
                // TODO Auto-generated method stub
            }

        });





        return rootView;
    }

    private void createCollection(String adad) {


    }


    @Override
    public void onSaveInstanceState(Bundle outState) {
        //No call for super(). Bug on API Level > 11.
        super.onSaveInstanceState(bundle);
    }


    private void initView(View rootView) {


        relativeLayout2 = rootView.findViewById(R.id.relativeLayout2);
        edtplkmotor = rootView.findViewById(R.id.edtplkmotor);
        txtiran = rootView.findViewById(R.id.txtiran);
        ad = rootView.findViewById(R.id.ad);
        cardView = rootView.findViewById(R.id.card_view);
        relsimp = rootView.findViewById(R.id.relsimp);
        imageView1 = rootView.findViewById(R.id.imageView1);
        title = rootView.findViewById(R.id.title);
        cardView.setVisibility(View.GONE);
        PelakyabConstants.overrideFonts(rootView, "fonts/vazir.ttf");
    }
}






