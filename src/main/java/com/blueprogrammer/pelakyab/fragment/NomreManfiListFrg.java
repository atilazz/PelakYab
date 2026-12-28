package com.blueprogrammer.pelakyab.fragment;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.blueprogrammer.newfichear.DatabaseHelper;
import com.blueprogrammer.pelakyab.BuildConfig;
import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.pelakyab.adapter.NomreManfiListAdapter;
import com.blueprogrammer.pelakyab.model.ListNomreModel;
import com.blueprogrammer.pelakyab.model.NomreModel;
import com.blueprogrammer.utils.PelakyabConstants;
import com.blueprogrammer.utils.RatingUtility;


/**
 * A fragment representing a list of Items.
 * <p/>
 * Activities containing this fragment MUST implement the {@link OnListFragmentInteractionListener}
 * interface.
 */
public class NomreManfiListFrg extends Fragment {

    // TODO: Customize parameter argument names
    private static final String ARG_COLUMN_COUNT = "column-count";
    private static final String ARG_COLUMN_ID = "id";
    private static final String ARG_LIST = "arraylist";
    // TODO: Customize parameters
    private int mColumnCount = 1;
    private OnListFragmentInteractionListener mListener;
    private RecyclerView recyclerView;
    private ScrollView relEmpty;
    private ListNomreModel myList = new ListNomreModel();
    private int listOrid=0;
     NomreManfiListAdapter adapter;
     boolean showRAte =true;

    /**
     * Mandatory empty constructor for the fragment manager to instantiate the
     * fragment (e.g. upon screen orientation changes).
     */

    public NomreManfiListFrg() {
    }
    public NomreManfiListFrg(boolean show) {
        this.showRAte =show;
    }



    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
         if(getArguments() != null && getArguments().containsKey(ARG_LIST)){
            myList = (ListNomreModel)getArguments().getSerializable(ARG_LIST);
            listOrid=1;
        }else{
             DatabaseHelper db = new DatabaseHelper(getContext());
             myList.setListNomre(db.getAllNomreManfi());
         }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_nomremanfilist_list, container, false);
        initView(view);
        PelakyabConstants.showAdMobAdBanner(getContext(), view, 0);
        if (myList.getListNomre().isEmpty()) {
            recyclerView.setVisibility(View.GONE);
            relEmpty.setVisibility(View.VISIBLE);
        } else {

            recyclerView.setVisibility(View.VISIBLE);
            relEmpty.setVisibility(View.GONE);
        }
        if(listOrid==1)
            adapter = new NomreManfiListAdapter(myList.getListNomre(), mListener, false);
        else
            adapter = new NomreManfiListAdapter(myList.getListNomre(), mListener, true);
        Context context = view.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.setHasFixedSize(true);
        recyclerView.setAdapter(adapter);
        adapter.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() {
            @Override
            public void onChanged() {
                super.onChanged();
                checkEmpty();
            }

            @Override
            public void onItemRangeInserted(int positionStart, int itemCount) {
                super.onItemRangeInserted(positionStart, itemCount);
                checkEmpty();
            }

            @Override
            public void onItemRangeRemoved(int positionStart, int itemCount) {
                super.onItemRangeRemoved(positionStart, itemCount);
                checkEmpty();
            }

            void checkEmpty() {
                relEmpty.setVisibility(adapter.getItemCount() == 0 ? View.VISIBLE : View.GONE);
            }
        });
        PelakyabConstants.overrideFonts(view, "fonts/vazir.ttf");

        SharedPreferences prefs = requireActivity().getSharedPreferences(
                PelakyabConstants.PACKAGE , Context.MODE_PRIVATE);
        boolean voted = prefs.getBoolean("voted", false);
        if(voted){
            Handler handler = new Handler();
            handler.postDelayed(() -> PelakyabConstants.showAdMobAdInterstitialAd(requireActivity()), 3000);

        }else{
            //if(KhalafiCons.CompareDateRate()) {
            try{
                Handler handler = new Handler();
                handler.postDelayed(new Runnable() {
                    public void run() {
                        try {
                            if(showRAte) {
                                PelakyabConstants.showMRatingDailog(requireActivity(), "✅ "
                                                + "کاربر گرامی لطفا برای حمایت از برنامه و ادامه استفاده رایگان از آن"
                                                + "<font Color=#F6041F><b>" + " به ما امتیاز دهید." + "</b></font>"
                                                + "<br>" + " شما همواره می توانید خلافی های خود را به صورت رایگان مشاهده و ذخیره کنید."
                                                + "<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;⭐️⭐️⭐️⭐️⭐️",
                                        (dialog, which) -> {
                                            try {
                                                RatingUtility.rateApp(requireActivity(), true);
                                                SharedPreferences.Editor editor = prefs.edit();
                                                editor.putBoolean("voted", true);
                                                editor.apply();
                                            } catch (Exception e) {
                                                e.printStackTrace();
                                            }

                                        }, (dialog, which) -> {
                                            try {
                                                PelakyabConstants.showAdMobAdInterstitialAd(requireActivity());
                                            } catch (Exception e) {
                                                e.printStackTrace();
                                            }

                                        });
                            }
                        }catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }, 2500);

            }catch (Exception e){
                e.printStackTrace();
            }
            // }
        }
        return view;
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
        recyclerView = view.findViewById(R.id.list_manfi);
        relEmpty = view.findViewById(R.id.rel_empty);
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
        void onListFragmentInteraction(NomreModel item);
    }
}
