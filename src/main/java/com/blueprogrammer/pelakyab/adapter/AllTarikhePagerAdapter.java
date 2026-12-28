package com.blueprogrammer.pelakyab.adapter;



import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;

import com.blueprogrammer.pelakyab.fragment.KhalafiTarikhcheFrg;
import com.blueprogrammer.pelakyab.fragment.NomreManfiListFrg;

public class AllTarikhePagerAdapter extends FragmentStatePagerAdapter {
    int mNumOfTabs;


    public AllTarikhePagerAdapter(FragmentManager fm, int NumOfTabs) {
        super(fm, BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT);
        this.mNumOfTabs = NumOfTabs;
    }

    @Override
    public Fragment getItem(int position) {

        switch (position) {
            case 0:
                NomreManfiListFrg tab1 = new NomreManfiListFrg(false);
                return tab1;
            case 1:
                KhalafiTarikhcheFrg tab2 = new KhalafiTarikhcheFrg();
                return tab2;
            default:
                return null;
        }
    }

    @Override
    public int getCount() {
        return mNumOfTabs;
    }
}