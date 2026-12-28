
package com.blueprogrammer.pelakyab;

import android.app.Activity;
import android.app.Dialog;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ExpandableListView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.blueprogrammer.pelakyab.adapter.CityListAdapter;
import com.blueprogrammer.pelakyab.adapter.ExpandableListAdapter;
import com.blueprogrammer.pelakyab.adapter.EybAdapter;
import com.blueprogrammer.pelakyab.model.CityHarf;
import com.blueprogrammer.pelakyab.model.EybInfo;
import com.blueprogrammer.roomdatabase.AppDatabase;
import com.blueprogrammer.roomdatabase.model.Pelak;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;


public class ExapndableClass {
    List<String> groupList;
    List<String> childList;
    public String fonts = "BMitraBd.ttf";
    Activity mdcontext;
    Boolean freez = false;
    Map<String, List<String>> Collection;
    AppDatabase appDb;

    public ExapndableClass(Activity context) {
        super();
        this.mdcontext = context;
        appDb = AppDatabase.getInstance(mdcontext);

        //createCollection();


    }
    List<Integer> addadList;
    public void play(ExpandableListView gv) {
        appDb.showDao().getAllOstanData().observe((LifecycleOwner)mdcontext, new Observer<List<String>>() {
            @Override
            public void onChanged(@Nullable List<String> allEybs) {
                Log.d(allEybs.get(0), "createGroupList: ");
                groupList = allEybs;
                Collection = new LinkedHashMap<>();

                for (String Ostan : groupList) {

                    AsyncTask.execute(() -> {
                        addadList = appDb.showDao().getAdadOstans(Ostan);
                        List<String> cityList = new ArrayList<>(addadList.size());

                        for (Integer myInt : addadList) {
                            cityList.add(String.valueOf(myInt));
                        }
                        Collections.sort(cityList, String::compareTo);
                        loadChild(cityList);
                        Collection.put(Ostan, childList);
                    });



                }
                final ExpandableListAdapter expListAdapter = new ExpandableListAdapter(
                        mdcontext, groupList, Collection);
                gv.setAdapter(expListAdapter);
                gv.setOnChildClickListener((parent, v, groupPosition, childPosition, id) -> {
                    final String selected = (String) expListAdapter.getChild(
                            groupPosition, childPosition);
                    final String selected1 = (String) expListAdapter.getGroup(groupPosition);
                    showCityList(selected, selected1);
                    return true;
                });

            }
        });


    }

        private void loadChild (List < String > laptopModels) {
            childList = new ArrayList<>();
            childList.addAll(laptopModels);
        }

            List<CityHarf> cityList;
        void showCityList (String numb, String Ost){
            final Dialog dialog = new Dialog(mdcontext);
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
            //Calendar cal = Calendar.getInstance();

            dialog.setContentView(R.layout.selectlist);
            dialog.setCancelable(true);
            dialog.show();
            appDb.showDao().getAllCityDataArraySearch(Integer.parseInt(numb), Ost).observe((LifecycleOwner)mdcontext, new Observer<List<CityHarf>>() {
                @Override
                public void onChanged(@Nullable List<CityHarf> allEybs) {

                    cityList = allEybs;

                    assert cityList != null;
                    CityListAdapter adapter = new CityListAdapter(mdcontext, cityList.toArray(new CityHarf[0]));
                    RecyclerView recyclerview = dialog.findViewById(R.id.listView1select);
                    LinearLayoutManager llm = new LinearLayoutManager(mdcontext);
                    llm.setOrientation(RecyclerView.VERTICAL);
                    recyclerview.setLayoutManager(llm);
                    View header = mdcontext.getLayoutInflater().inflate(R.layout.listview_header_row, null);
                    Typeface face = Typeface.createFromAsset(mdcontext.getAssets(), "fonts/" + fonts + "");
                    TextView txtHerader = header.findViewById(R.id.txtHeader);
                    txtHerader.setTypeface(face);
                    txtHerader.setTextSize(TypedValue.COMPLEX_UNIT_SP, 26);
                    txtHerader.setText("شهرها");
                    recyclerview.setAdapter(adapter);

                }
            });

        }

    }


