package com.blueprogrammer.pelakyab.fragment;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;

import androidx.cardview.widget.CardView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.blueprogrammer.newfichear.DatabaseHelper;
import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.pelakyab.model.CarModel;
import com.blueprogrammer.utils.PelakyabConstants;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.textfield.TextInputLayout;

import java.util.Objects;


/**
 * A simple {@link Fragment} subclass.
 * Activities that contain this fragment must implement the
 * {@link OnFragmentInteractionListener} interface
 * to handle interaction events.
 * Use the {@link AddCarFrg#newInstance} factory method to
 * create an instance of this fragment.
 */
public class AddCarFrg extends Fragment {
    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "type";
    private static final String ARG_PARAM2 = "data";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;
    View rootView;

    private OnFragmentInteractionListener mListener;
    private CoordinatorLayout mainContent;
    private AppBarLayout appbar;
    private CollapsingToolbarLayout collapsingToolbar;
    private ImageView backdrop;
    private FrameLayout ad;
    private CardView cardView;
    private TextInputLayout inputLayoutGovahiname;
    private EditText inputGovahiname;
    private TextInputLayout inputLayoutName;
    private EditText inputName;
    private TextInputLayout inputLayoutMeli;
    private EditText inputMeli;
    private TextInputLayout inputLayoutBarcode;
    private EditText inputBarcode;
    private TextInputLayout inputLayoutSeragham;
    private EditText inputSeragham;
    private TextInputLayout inputLayoutHarf;
    private EditText inputHarf;
    private TextInputLayout inputLayoutDoragham;
    private EditText inputDoragham;
    private TextInputLayout inputLayoutIran;
    private EditText inputIran;
    private TextInputLayout inputLayoutMotor;
    private EditText inputMotor;
    private TextInputLayout inputLayoutShasi;
    private EditText inputShasi;
    private TextInputLayout inputLayoutVin;
    private EditText inputVin;
    private Button btnSignup;
    private boolean userInput = false;
    private CarModel carModelData;
    private boolean editOrNot = false;

    public AddCarFrg() {
        // Required empty public constructor
    }


    // TODO: Rename and change types and number of parameters
    public static AddCarFrg newInstance(String param1, String param2) {
        AddCarFrg fragment = new AddCarFrg();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null && getArguments().containsKey(ARG_PARAM2)) {
            carModelData = (CarModel) getArguments().getSerializable(ARG_PARAM2);
            editOrNot = true;
        }else{
            carModelData = new CarModel();
        }

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        rootView = inflater.inflate(R.layout.add_car_frg, container, false);
        initView(rootView);
        if(editOrNot)
            initilizeView();




        return rootView;

    }

    private void initilizeView(){
        inputName.setText(carModelData.getName());
        inputGovahiname.setText(carModelData.getShGovahi());
        inputMeli.setText(carModelData.getShMeli());
        inputBarcode.setText(carModelData.getShBarcode());
        if(carModelData.getPelak()!=null && carModelData.getPelak().length()>9) {
            String[] car = carModelData.getPelak().split("/");
            inputIran.setText(car[1]);
            inputDoragham.setText(car[2]);
            inputHarf.setText(car[3]);
            inputSeragham.setText(car[4]);
        }
        inputMotor.setText(carModelData.getShMotor());
        inputShasi.setText(carModelData.getShShasi());
        inputVin.setText(carModelData.getShVin());
    }


    // TODO: Rename method, update argument and hook method into UI event
    public void onButtonPressed(Uri uri) {
        if (mListener != null) {
            mListener.onFragmentInteraction(uri);
        }
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        /*if (context instanceof OnFragmentInteractionListener) {
            mListener = (OnFragmentInteractionListener) context;
        } else {
            throw new RuntimeException(context.toString()
                    + " must implement OnFragmentInteractionListener");
        }*/
    }

    @Override
    public void onDetach() {
        super.onDetach();
        mListener = null;
    }

    private void initView(View rootView) {
        mainContent = rootView.findViewById(R.id.main_content);
        appbar = rootView.findViewById(R.id.appbar);
        collapsingToolbar = rootView.findViewById(R.id.collapsing_toolbar);
        backdrop = rootView.findViewById(R.id.backdrop);
        ad = rootView.findViewById(R.id.ad);
        cardView = rootView.findViewById(R.id.card_view);
        inputLayoutGovahiname = rootView.findViewById(R.id.input_layout_govahiname);
        inputGovahiname = rootView.findViewById(R.id.input_govahiname);
        inputLayoutName = rootView.findViewById(R.id.input_layout_name);
        inputName = rootView.findViewById(R.id.input_name);
        inputLayoutMeli = rootView.findViewById(R.id.input_layout_meli);
        inputMeli = rootView.findViewById(R.id.input_meli);
        inputLayoutBarcode = rootView.findViewById(R.id.input_layout_barcode);
        inputBarcode = rootView.findViewById(R.id.input_barcode);
        inputLayoutSeragham = rootView.findViewById(R.id.input_layout_seragham);
        inputSeragham = rootView.findViewById(R.id.input_seragham);
        inputLayoutHarf = rootView.findViewById(R.id.input_layout_harf);
        inputHarf = rootView.findViewById(R.id.input_harf);
        inputLayoutDoragham = rootView.findViewById(R.id.input_layout_doragham);
        inputDoragham = rootView.findViewById(R.id.input_doragham);
        inputLayoutIran = rootView.findViewById(R.id.input_layout_iran);
        inputIran = rootView.findViewById(R.id.input_iran);
        inputLayoutMotor = rootView.findViewById(R.id.input_layout_motor);
        inputMotor = rootView.findViewById(R.id.input_motor);
        inputLayoutShasi = rootView.findViewById(R.id.input_layout_shasi);
        inputShasi = rootView.findViewById(R.id.input_shasi);
        inputLayoutVin = rootView.findViewById(R.id.input_layout_vin);
        inputVin = rootView.findViewById(R.id.input_vin);
        btnSignup = rootView.findViewById(R.id.btn_signup);
        PelakyabConstants.overrideFonts(rootView, "fonts/vazir.ttf");
        //PelakyabConstants.hideSystemUI(getActivity());

        btnSignup.setOnClickListener(v -> {
            if (inputBarcode.getText().length() < 8) {
                inputLayoutBarcode.setError(PelakyabConstants.setTypeface(requireContext(), getString(R.string.plsinsert), "vazir.ttf"));
            }else if(inputGovahiname.getText().length() < 8 ) {
                inputLayoutGovahiname.setError(PelakyabConstants.setTypeface(requireContext(), getString(R.string.insergovahi), "vazir.ttf"));
                inputLayoutBarcode.setError(null); // show error

            }else{
                inputLayoutGovahiname.setError(null);
                insertIntoDb();
            }
        });
    }

    public void insertIntoDb(){

        carModelData.setName(checkUserInput(inputName.getText().toString()));
        carModelData.setShGovahi(checkUserInput(inputGovahiname.getText().toString()));
        carModelData.setShMeli(checkUserInput(inputMeli.getText().toString()));
        carModelData.setShBarcode(checkUserInput(inputBarcode.getText().toString()));
        if(checkPelak())
            carModelData.setPelak("ایران/"+inputIran.getText().toString()+"/"+inputDoragham.getText().toString()+"/"+inputHarf.getText().toString()+"/"+inputSeragham.getText().toString());
        else
            carModelData.setPelak("");
        carModelData.setShMotor(checkUserInput(inputMotor.getText().toString()));
        carModelData.setShShasi(checkUserInput(inputShasi.getText().toString()));
        carModelData.setShVin(checkUserInput(inputVin.getText().toString()));

        if(userInput){
            if(carModelData.getName().equals(""))
                carModelData.setName(getActivity().getString(R.string.pishfarz));
            DatabaseHelper db = new DatabaseHelper(getContext());
            if(editOrNot)
                db.updateCar(carModelData);
            else
                db.insertCar(carModelData);
        }

        Fragment openFrag = new CarListFrg();
        FragmentTransaction ft = requireActivity().getSupportFragmentManager().beginTransaction();
        ft.setCustomAnimations(R.anim.push_down_in, R.anim.push_down_out);
        ft.replace(R.id.frame_container, openFrag);
        ft.commit();


    }

    private String checkUserInput(String s){
        if(!s.equals("") && !s.equals(" "))
            userInput =true;
        return s;
    }
    private boolean checkPelak(){
        if(!inputHarf.getText().toString().equals("") && !inputDoragham.getText().toString().equals("") &&
                !inputIran.getText().toString().equals("") && !inputSeragham.getText().toString().equals("")){
            return true;
        }
        return false;
    }


    public interface OnFragmentInteractionListener {
        // TODO: Update argument type and name
        void onFragmentInteraction(Uri uri);
    }
}
