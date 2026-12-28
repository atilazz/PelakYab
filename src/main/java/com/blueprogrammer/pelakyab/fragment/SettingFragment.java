package com.blueprogrammer.pelakyab.fragment;

import android.Manifest;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.RelativeLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.core.app.ActivityCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;

import com.blueprogrammer.newfichear.DatabaseHelper;
import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.pelakyab.model.ResponseModel;
import com.blueprogrammer.utils.DialogForAll;
import com.blueprogrammer.utils.PelakyabConstants;
import com.google.android.material.snackbar.Snackbar;


public class SettingFragment  extends Fragment {

    Snackbar snackbar;
    ViewGroup ctrattack;
    RelativeLayout relbackup, relrestore;
    final int MY_PERMISSIONS_REQUEST_WRITE_EXTERNAL_STORAGE = 242;
    int typePressed =0;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        final View rootView = inflater.inflate(R.layout.settingfargment, container, false);

        InputMethodManager imm = (InputMethodManager) requireActivity().getSystemService(
                Context.INPUT_METHOD_SERVICE);
        View v = requireActivity().getCurrentFocus();
        if (v == null) {
        } else {
            imm.hideSoftInputFromWindow(v.getWindowToken(), InputMethodManager.HIDE_NOT_ALWAYS);
        }


        ctrattack = requireActivity().findViewById(R.id.snackcordin);
        relbackup = rootView.findViewById(R.id.relbackup);
        relrestore = rootView.findViewById(R.id.relrestor);
        final DialogForAll mosi = new DialogForAll(getContext());
        relbackup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                typePressed=0;
                checkPrem(typePressed);
            }
        });
        relrestore.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                typePressed=1;
                checkPrem(typePressed);
            }
        });
        return rootView;
    }


    private void ShowSnackbar(String matn, int duration) {

        snackbar = Snackbar
                .make(ctrattack, matn, Snackbar.LENGTH_INDEFINITE).setDuration(duration);

        snackbar.setActionTextColor(Color.RED);
        View sbView = snackbar.getView();
        PelakyabConstants.overrideFonts(sbView, "");
        View snackBarView = snackbar.getView();
        snackBarView.setBackgroundColor(Color.parseColor("#3E304C"));
        ViewCompat.setLayoutDirection(snackbar.getView(), ViewCompat.LAYOUT_DIRECTION_INHERIT);
        snackbar.show();
    }
    public void checkPrem(int type){

        if (ActivityCompat.checkSelfPermission(requireActivity(), "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            requestPermission("android.permission.WRITE_EXTERNAL_STORAGE", requireActivity().getString(R.string.permission_write_storage_rationale), 85);
        }
        else{
            if(type==0) getBackup(); else restoreBack();
        }

    }


    public void requestPermission(final String str, String str2, final int i) {

        if (ActivityCompat.shouldShowRequestPermissionRationale(requireActivity(), str)) {
            showAlertDialog(getString(R.string.permission_title_rationale), str2,
                    (dialog, which) -> ActivityCompat.requestPermissions(requireActivity(), new String[]{str}, Math.abs(which)),

                    getString(R.string.okk),
                    null,
                    getString(R.string.cancel));
            return;
        }
        else if (!ActivityCompat.shouldShowRequestPermissionRationale(requireActivity(), Manifest.permission.WRITE_EXTERNAL_STORAGE)) {
            PelakyabConstants.showSnackBar(getActivity(), ctrattack, getString(R.string.allowinsetting), "#BE505D");
        }else
            ActivityCompat.requestPermissions(requireActivity(), new String[]{str}, i);
    }
    private AlertDialog mAlertDialog;
    @Override
    public void onStop() {
        super.onStop();
        AlertDialog alertDialog = this.mAlertDialog;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.mAlertDialog.dismiss();
        }
    }
    public void showAlertDialog(@Nullable String str, @Nullable String str2, @Nullable DialogInterface.OnClickListener onClickListener, @NonNull String str3, @Nullable DialogInterface.OnClickListener onClickListener2, @NonNull String str4) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireActivity());
        builder.setTitle(str);
        builder.setMessage(str2);
        builder.setPositiveButton(str3, onClickListener);
        builder.setNegativeButton(str4, onClickListener2);
        this.mAlertDialog = builder.show();
    }


    private void getBackup() {
        AlertDialog.Builder builder =
                new AlertDialog.Builder(requireContext(), R.style.AppCompatAlertDialogStyle);
        //builder.setTitle("Dialog");
        DatabaseHelper db = new DatabaseHelper(getContext());
        String matnString =getString(R.string.bybackuping);
        builder.setMessage(Html.fromHtml(matnString));
        builder.setPositiveButton(getString(R.string.yes), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                ResponseModel resp = db.exportDB(getContext());
                if(resp.isStutus()){
                    ShowSnackbar(resp.getResponse(), 4000);
                }else{
                    ShowSnackbar(resp.getResponse(), 4000);
                }
            }
        });
        builder.setNegativeButton(getString(R.string.noo), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });
        builder.show();
    }
    private void restoreBack(){
        DatabaseHelper db = new DatabaseHelper(getContext());
        AlertDialog.Builder builder =
                new AlertDialog.Builder(requireContext(), R.style.AppCompatAlertDialogStyle);
        //builder.setTitle("Dialog");
        String matnString =getString(R.string.restorebackup2);
        builder.setMessage(Html.fromHtml(matnString));
        builder.setPositiveButton(getString(R.string.yes), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                ResponseModel resp = db.importDB(getContext());
                if(resp.isStutus()){
                    ShowSnackbar(resp.getResponse(), 4000);
                }else{
                    ShowSnackbar(resp.getResponse(), 4000);
                }
            }
        });
        builder.setNegativeButton(getString(R.string.noo), (dialog, which) -> dialog.cancel());
        builder.show();
    }
    public boolean checkPremGrant(String perm)
    {
        int res = requireContext().checkCallingOrSelfPermission(perm);
        return (res == PackageManager.PERMISSION_GRANTED);
    }


}
