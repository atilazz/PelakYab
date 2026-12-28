package com.blueprogrammer.pelakyab.fragment;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.blueprogrammer.newfichear.DatabaseHelper;
import com.blueprogrammer.pelakyab.BuildConfig;
import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.pelakyab.adapter.RizKhalafiAdapter;
import com.blueprogrammer.pelakyab.model.HistoryKhalafiModel;
import com.blueprogrammer.pelakyab.model.KhalafiModel;
import com.blueprogrammer.pelakyab.model.ListKhalafiModel;
import com.blueprogrammer.utils.PelakyabConstants;
import com.blueprogrammer.utils.RatingUtility;


/**
 * A fragment representing a recyclerView of Items.
 * <p/>
 * Activities containing this fragment MUST implement the {@link OnListFragmentInteractionListener}
 * interface.
 */
public class KhalafiRizFrg extends Fragment {

    // TODO: Customize parameter argument names
    private static final String ARG_COLUMN_ID = "id";
    private static final String ARG_LIST = "arraylist";
    // TODO: Customize parameters

    private int mColumnCount = 9999;
    //0 for id and 1 one list
    private int listOrid = 0;
    private OnListFragmentInteractionListener mListener;
    private RecyclerView recyclerView;
    private TextView txtpelakvasat;
    private TextView txtiran;
    private TextView txttedadkol;
    private TextView txtjamekol;
    private ListKhalafiModel myList;
    private HistoryKhalafiModel myHisData;



    /**
     * Mandatory empty constructor for the fragment manager to instantiate the
     * fragment (e.g. upon screen orientation changes).
     */
    public KhalafiRizFrg() {
    }

   /*// TODO: Customize parameter initialization
    @SuppressWarnings("unused")
    public static KhalafiRizFrg newInstance(int columnCount) {
        KhalafiRizFrg fragment = new KhalafiRizFrg();
        Bundle args = new Bundle();
        args.putInt(ARG_COLUMN_ID, columnCount);
        fragment.setArguments(args);
        return fragment;
    }*/

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (getArguments() != null && getArguments().containsKey(ARG_COLUMN_ID)) {
            mColumnCount = getArguments().getInt(ARG_COLUMN_ID,0 );
        } else if (getArguments() != null && getArguments().containsKey(ARG_LIST)) {
            myList = (ListKhalafiModel) getArguments().getSerializable(ARG_LIST);
            listOrid = 1;
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_rizkhalafi_list, container, false);
        initView(view);
        PelakyabConstants.hideKeyboardFromActivity(requireActivity());
        SharedPreferences prefs = requireActivity().getSharedPreferences(
                PelakyabConstants.PACKAGE , Context.MODE_PRIVATE);
        boolean voted = prefs.getBoolean("voted", false);
        if(voted){

        }else{
            if(PelakyabConstants.CompareDateRate()) {
                Handler handler = new Handler();
                handler.postDelayed(new Runnable() {
                    public void run() {
                        try {
                            PelakyabConstants.showMRatingDailog(requireActivity(),"✅ "
                                            +"کاربر گرامی لطفا برای حمایت از برنامه و ادامه استفاده رایگان از آن"
                                            +"<font Color=#F6041F><b>"+" به ما امتیاز دهید."+"</b></font>"
                                            +"<br>"+" شما همواره می توانید خلافی های خود را به صورت رایگان مشاهده و ذخیره کنید."
                                            +"<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;⭐️⭐️⭐️⭐️⭐️",
                                    (dialog, which) -> {
                                        try {
                                            RatingUtility.rateApp(requireActivity(), true);
                                            SharedPreferences.Editor editor = prefs.edit();
                                            editor.putBoolean("voted", true);
                                            editor.apply();
                                        }catch (Exception e){
                                            e.printStackTrace();
                                        }

                                    }, (dialog, which) -> {
                                    /*boolean test = KhalafiCons.showAdMobRewardedAd(requireActivity());
                                    if (!test)*/
                                        try {
                                            PelakyabConstants.showAdMobAdInterstitialAd(requireActivity());
                                        }catch (Exception e){
                                            e.printStackTrace();
                                        }

                                    });
                        }catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }, 2000);
            }

        }

        Context context = view.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.setHasFixedSize(true);

        DatabaseHelper db = new DatabaseHelper(getContext());
        //if select from father true if not father set false
        if (listOrid == 0) {
            myHisData = db.getHistory(mColumnCount);
            recyclerView.setAdapter(new RizKhalafiAdapter(db.getAllKhalafi(mColumnCount), myHisData, getActivity()));
        }else {
            myHisData = myList.getListHistory();
            recyclerView.setAdapter(new RizKhalafiAdapter(myList.getListKhalafi(), myHisData, getActivity()));
        }
        PelakyabConstants.showAdMobAdBanner(getContext(), view, 0);
        initView();

        return view;
    }
    void initView(){
        String allPrice= myHisData.getMajmoeGheimat();
        if(!allPrice.contains("تومان")) {
            txtjamekol.setText(PelakyabConstants.fromHtml("مبلغ کل: " + PelakyabConstants.formatNumber(allPrice.substring(0, allPrice.length() - 1)) + " تومان"));
        }else{
            txtjamekol.setText(PelakyabConstants.fromHtml("مبلغ کل: " + allPrice));
        }
        //txtjamekol.setText(KhalafiCons.fromHtml("مبلغ کل: "+KhalafiCons.formatNumber(allPrice.substring(0, allPrice.length() - 1))+" تومان"));
        if(PelakyabConstants.APPCODEVERSION>86){
            if(PelakyabConstants.APPCODEVERSION>112)
                txtiran.setText(myHisData.getPelak().trim().split(" ")[2]);
            else
                txtiran.setText(myHisData.getPelak().trim().split(" ")[1]);

            if(myHisData.getPelak().trim().split(" ")[3].equals(""))
                txtpelakvasat.setText(myHisData.getPelak().trim().split(" ")[4]);
            else
                txtpelakvasat.setText(myHisData.getPelak().trim().split(" ")[3]);
        }else {
            txtiran.setText(myHisData.getPelak().substring(6, 8));
            txtpelakvasat.setText(myHisData.getPelak().substring(10, myHisData.getPelak().length()));
        }
        txttedadkol.setText("جمع تخلف: "+myHisData.getTedadeKol());
    }


    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        /*if (context instanceof OnListFragmentInteractionListener) {
            mListener = (OnListFragmentInteractionListener) context;
        } else {
            throw new RuntimeException(context.toString()
                    + " must implement OnListFragmentInteractionListener");
        }*/
    }

    @Override
    public void onDetach() {
        super.onDetach();
        mListener = null;
    }

    private void initView(View view) {
        recyclerView = view.findViewById(R.id.list);
        txtpelakvasat = view.findViewById(R.id.edtplkmotor);
        txtiran = view.findViewById(R.id.txtiran);
        txttedadkol = view.findViewById(R.id.txttedadkol);
        txtjamekol = view.findViewById(R.id.txtjamekol);
        PelakyabConstants.overrideFonts(view, "fonts/vazir.ttf");
    }

    /**
     * This interface must be implemented by activities that contain this
     * fragment to allow an interaction in this fragment to be communicated
     * to the activity and potentially other fragments contained in that
     * activity.
     * <p/>
     * See the Android Training lesson <a href=
     * "http://developer.android.com/training/basics/fragments/communicating.html"
     * >Communicating with Other Fragments</a> for more information.
     */
    public interface OnListFragmentInteractionListener {
        // TODO: Update argument type and name
        void onListFragmentInteraction(KhalafiModel item);
    }
}
