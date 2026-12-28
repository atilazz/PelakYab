package com.blueprogrammer.pelakyab.fragment;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Base64;
import android.util.Log;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.AppCompatButton;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.blueprogrammer.newfichear.DatabaseHelper;
import com.blueprogrammer.pelakyab.BuildConfig;
import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.pelakyab.model.CoockieModel;
import com.blueprogrammer.pelakyab.model.HistoryKhalafiModel;
import com.blueprogrammer.pelakyab.model.KhalafiModel;
import com.blueprogrammer.pelakyab.model.ListKhalafiModel;
import com.blueprogrammer.utils.PelakyabConstants;
import com.blueprogrammer.utils.SharedHelper;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.signature.ObjectKey;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.security.ProviderInstaller;
import com.google.android.material.textfield.TextInputLayout;
import com.google.zxing.integration.android.IntentIntegrator;
import com.google.zxing.integration.android.IntentResult;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.HttpCookie;
import java.net.URL;
import java.security.PrivateKey;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/**
 * A simple {@link Fragment} subclass.
 * Activities that contain this com.blueprogrammer.khalafikhodro.fragment must implement the
 * {@link OnFragmentInteractionListener} interface
 * to handle interaction events.
 *
 * create an instance of this com.blueprogrammer.khalafikhodro.fragment.
 */
public class KhalafiFrg1 extends Fragment {
    // TODO: Rename parameter arguments, choose names that match
    // the com.blueprogrammer.khalafikhodro.fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "khalafi";
    boolean khalafi = false;
    private ScrollView scrve;
    private DatabaseHelper db;
    int STEP = 0;
    private String updateTime = "";
    // TODO: Rename and change types of parameters
    private String khalafiId;
    public FrameLayout adView;
    private AlertDialog alterDialog;
    private OnFragmentInteractionListener mListener;
    private RelativeLayout mRelgroupcaptcha, relsakha;
    private ImageView help;
    private EditText mCaptchainput;
    private Button mBtnsubmit;
    private ImageView mImgcaptcha, imgbarcodescanner;
    private RelativeLayout mRelshomarekhodro;
    private EditText mKartmashininp;
    private Button mBtnfiresite, btnsabtnamsakha, mBtnfiresiteSakha;
    private RelativeLayout relcaptchawrong;
    private TextInputLayout txtinputkartmashin;
    private TextView header, noktedaryaftkhalafi;
    private AppCompatButton btnretry,   btnnocaptcha5, btngetcaptcha;
    private RelativeLayout relnofound;
    private Button btnSelectcar;
    int statusCode=100;
    View rootViev;
    boolean firsttimetogethalafi=true;
    private boolean terminateApp = false;

    public KhalafiFrg1() {
        // Required empty public constructor
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null && getArguments().containsKey(ARG_PARAM1)) {
            khalafiId = getArguments().getString(ARG_PARAM1);
            khalafi = true;
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this com.blueprogrammer.khalafikhodro.fragment
        View v = inflater.inflate(R.layout.khalafi_frg_sec, container, false);
        rootViev=v;

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                requireActivity().runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        db = new DatabaseHelper(getContext());
                        initView(v);
                    }
                });
            }
        },100);


        PelakyabConstants.showAdMobAdBanner(getContext(), v, 0);


        return v;
    }

    // TODO: Rename method, update argument and hook method into UI event
    public void onButtonPressed(Uri uri) {
        if (mListener != null) {
            mListener.onFragmentInteraction(uri);
        }
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);

    }

    @Override
    public void onDetach() {
        super.onDetach();
        mListener = null;
    }

    private void initView(View v) {

        //constrInit();

        SharedPreferences prefs = requireActivity().getSharedPreferences(
                PelakyabConstants.PACKAGE, Context.MODE_PRIVATE);
        //
        boolean first = prefs.getBoolean("firsttimekhalafii", true);
        if(first) {
            firstShow();
            prefs.edit().putBoolean("firsttimekhalafii", false).apply();
        }
        mRelgroupcaptcha = v.findViewById(R.id.relgroupcaptcha);
        relsakha = v.findViewById(R.id.relsakha);
        mImgcaptcha = v.findViewById(R.id.imgcaptcha);
        mCaptchainput = v.findViewById(R.id.captchainput);
        mBtnsubmit = v.findViewById(R.id.btnsubmit);
        mRelshomarekhodro = v.findViewById(R.id.relshomarekhodro);
        mKartmashininp = v.findViewById(R.id.kartmashininp);
        mBtnfiresite = v.findViewById(R.id.btnfiresite);
        mBtnfiresiteSakha = v.findViewById(R.id.btnfiresiteSakha);
        btnsabtnamsakha = v.findViewById(R.id.btnsabtnamsakha);
        help = v.findViewById(R.id.help);
        adView = v.findViewById(R.id.ad);
        btnretry = v.findViewById(R.id.btnretry);
        relnofound = v.findViewById(R.id.relnofound);
        btnSelectcar = v.findViewById(R.id.btnselectCar);
        relcaptchawrong = v.findViewById(R.id.relcaptchawrong);
        txtinputkartmashin = v.findViewById(R.id.txtinputkartmashin);
        //btnnocaptcha1 = v.findViewById(R.id.btnnocaptcha1);
        //btnnocaptcha2 = v.findViewById(R.id.btnnocaptcha2);
        //btnnocaptcha3 = v.findViewById(R.id.btnnocaptcha3);
        //btnnocaptcha4 = v.findViewById(R.id.btnnocaptcha4);
        btnnocaptcha5 = v.findViewById(R.id.btnnocaptcha5);
        btngetcaptcha = v.findViewById(R.id.btngetcaptcha);
        noktedaryaftkhalafi= v.findViewById(R.id.noktedaryaftkhalafi);
        noktedaryaftkhalafi.setText(PelakyabConstants.fromHtml("<font Color=#2B2C36>"+"✔️"+
                " کاربر گرامی دریافت خلافی تنها با استفاده از بارکد پستی وسیله نقلیه که در پشت کارت وسیله  موجوده امکان پذیر است "
                +"<br> ✔️"+" دریافت خلافی با استفاده از پلاک یا  VIN وسیله به صورت آنلاین امکان پذیر نیست"
                +"</font>"));
        scrve = v.findViewById(R.id.scrve);
        scrve.scrollTo(0,0);
        imgbarcodescanner= v.findViewById(R.id.imgbarcodescanner);
        khalafiBtnManage();
        header= v.findViewById(R.id.header);
        //header.append(" روش دوم");
        btnretry.setOnClickListener(v17 -> {
            STEP = 0;
            hideUiFromUser(0);
        });
        btngetcaptcha.setOnClickListener(v13 -> {
            /*setProgressDialog();
            STEP = 0;
            Handler handler = new Handler();
            handler.postDelayed(() -> getKhalafi(), 500);*/
            STEP = 0;
            hideUiFromUser(0);
        });

        SharedPreferences pres = requireActivity().getSharedPreferences(
                PelakyabConstants.PACKAGE, Context.MODE_PRIVATE);
        if (khalafi) {
            mKartmashininp.setText(khalafiId);
        }else {
            /*****get barcode to preference*********/
            String barcks = pres.getString("barcodes", "");
            assert barcks != null;
            if (!barcks.isEmpty())
                mKartmashininp.setText(barcks);
            /****get barcode to preference*********/
        }

        help.setOnClickListener(v1 -> PelakyabConstants.showKhalafiDialog(getActivity(), 1));
        mBtnfiresite.setOnClickListener(v12 -> {
            if (mKartmashininp.getText().length() < 8) {
                txtinputkartmashin.setError(PelakyabConstants.setTypeface(getContext(), "شماره کارت باید 8 الی 10 رقم باشد", "vazir.ttf"));
            } else {
                //show sakha

                hideUiFromUser(5);
            }
        });

        /*mBtnfiresiteSakha.setOnClickListener(v12 -> {
            if (mKartmashininp.getText().length() < 8) {
                txtinputkartmashin.setError(KhalafiCons.setTypeface(getContext(), "شماره کارت باید 8 الی 10 رقم باشد", "vazir.ttf"));
            } else {
                KhalafiCons.hideKeyboardFromActivity(requireActivity());
                *//*****save barcode to preference*********//*
                pres.edit().putString("barcodes", mKartmashininp.getText().toString()).apply();
                *//*****save to preference*********//*
                try{
                    if(GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(requireActivity())== ConnectionResult.SUCCESS){
                        ProviderInstaller.installIfNeeded(requireContext());
                        txtinputkartmashin.setError(null); // show error
                        setProgressDialog();
                        Handler handler = new Handler();
                        handler.postDelayed(new Runnable() {
                            public void run() {
                                brcode = KhalafiCons.faToEn(mKartmashininp.getText().toString());
                                try {
                                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());
                                    SharedPreferences prefs = requireActivity().getSharedPreferences(
                                            PelakyabConstants.PACKAGE, Context.MODE_PRIVATE);
                                    String time = prefs.getString("time", "0");
                                    if(time.equals("0")) {
                                        prefs.edit().putString("time", sdf.format(new Date())).apply();
                                        getKhalafi();
                                    }
                                    else {
                                        Date prevtime = sdf.parse(time);
                                        Date nowDate = sdf.parse(sdf.format(new Date()));
                                        if (nowDate.after(prevtime)) {
                                            prefs.edit().putString("time", sdf.format(new Date())).apply();
                                            getKhalafi();
                                        } else {
                                            errorTime();
                                        }
                                    }
                                }catch (Exception e){
                                    e.printStackTrace();
                                    hideUiFromUser(0);

                                }

                            }
                        }, 300);
                        hideUiFromUser(8);
                    }else{
                        terminateApp=true;
                        errorHappened();
                    }
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });*/
        mBtnfiresiteSakha.setOnClickListener(v12 -> {

            if (getActivity()!=null) {
                getActivity().runOnUiThread(() -> PelakyabConstants.showMessageOKCancel(getContext(), getString(R.string.KhalafiProblem),
                        (dialog, which) -> hideUiFromUser(0), null));
            }else{
                PelakyabConstants.showMessageOKCancel(getContext(), getString(R.string.KhalafiProblem),
                        (dialog, which) -> hideUiFromUser(0), null);
            }

        });
        btnsabtnamsakha.setOnClickListener(v12 -> {

            Intent intent=new Intent(Intent.ACTION_VIEW,Uri.parse(mainUrl));
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);


        });



        hideUiFromUser(0);
        Handler handler = new Handler();
        mBtnsubmit.setOnClickListener(v14 -> {
            setProgressDialog();
            captcha= PelakyabConstants.faToEn(mCaptchainput.getText().toString());
            sendCode();
        });
        btnSelectcar.setOnClickListener(v15 -> {
            FragmentManager fragmentManager = requireActivity().getSupportFragmentManager();
            Fragment fragment = new CarListFrg();
            FragmentTransaction transaction = fragmentManager.beginTransaction();
            transaction.setCustomAnimations(R.anim.push_up_in, R.anim.push_up_out);
            transaction.replace(R.id.frame_container, fragment, "KhalafiToCarList");
            SharedHelper.setBackFragName(requireContext(), "KhalafiFrg1");
            transaction.commit();
            requireActivity().setTitle(R.string.cardetails);
        });
        imgbarcodescanner.setOnClickListener(v15 -> {
            try {

                IntentIntegrator integrator = new IntentIntegrator(getActivity());
                integrator.setOrientationLocked(false);
                IntentIntegrator.forSupportFragment(KhalafiFrg1.this).initiateScan();
            }catch (Exception e){
                e.printStackTrace();
            }

        });

        PelakyabConstants.overrideFonts(v, "fonts/sahel.ttf");
    }



    public void khalafiBtnManage(){
        btnnocaptcha5.setOnClickListener(v17 -> {
            Intent intent=new Intent(Intent.ACTION_VIEW,Uri.parse(mainUrl));
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
        });

    }
    public void noForLowerSdkMessage() {
        closeAlterdialog();
        STEP = 0;
        //hideUserForm();
        if (getActivity()!=null) {
            getActivity().runOnUiThread(() -> PelakyabConstants.showMessageOKCancel(getContext(), getString(R.string.noOlderSdk),
                    (dialog, which) -> hideUiFromUser(0), null));
        }else{
            PelakyabConstants.showMessageOKCancel(getContext(), getString(R.string.noOlderSdk),
                    (dialog, which) -> hideUiFromUser(0), null);
        }
    }



    @Override
    public void onSaveInstanceState( Bundle outState ) {
    }

    @Override
    public void onDestroy() {
        closeAlterdialog();
        super.onDestroy();
    }


    public interface OnFragmentInteractionListener {
        // TODO: Update argument type and name
        void onFragmentInteraction(Uri uri);
    }

    public void setProgressDialog() {

        int llPadding = 30;
        LinearLayout ll = new LinearLayout(getContext());
        ll.setOrientation(LinearLayout.HORIZONTAL);
        ll.setPadding(llPadding, llPadding, llPadding, llPadding);
        ll.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams llParam = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        llParam.gravity = Gravity.CENTER;
        ll.setLayoutParams(llParam);

        ProgressBar progressBar = new ProgressBar(getContext());
        progressBar.setIndeterminate(true);
        progressBar.setPadding(llPadding, llPadding, llPadding, llPadding);
        progressBar.setLayoutParams(llParam);

        llParam = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT);
        llParam.gravity = Gravity.CENTER;
        TextView tvText = new TextView(getContext());
        tvText.setText(PelakyabConstants.fromHtml("لطفا صبر کنید<br/> در حال برقراری ارتباط..."));
        tvText.setTextColor(Color.parseColor("#000000"));
        tvText.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20);
        tvText.setLayoutParams(llParam);

        PelakyabConstants.overrideFonts(tvText, "fonts/vazir.ttf");
        ll.addView(tvText);
        ll.addView(progressBar);
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setCancelable(true);
        builder.setView(ll);

        alterDialog = builder.create();
        alterDialog.setCanceledOnTouchOutside(false);
        alterDialog.show();
        Window window = alterDialog.getWindow();
        if (window != null) {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.copyFrom(alterDialog.getWindow().getAttributes());
            layoutParams.width = LinearLayout.LayoutParams.WRAP_CONTENT;
            layoutParams.height = LinearLayout.LayoutParams.WRAP_CONTENT;
            alterDialog.getWindow().setAttributes(layoutParams);
        }
    }
    void hideUiFromUser(final int step) {
        if(getActivity()!=null) {
            getActivity().runOnUiThread(() -> allStep(step));
        }else{
            allStep(step);
        }
    }

    void allStep(final int step){
        PelakyabConstants.hideKeyboardFrom(getActivity());
        if (step != 0 && step != 8)
            closeAlterdialog();
        if (step == 0) {
            mRelshomarekhodro.setVisibility(View.VISIBLE);
            mRelgroupcaptcha.setVisibility(View.GONE);
            relcaptchawrong.setVisibility(View.GONE);
            relnofound.setVisibility(View.GONE);
            relsakha.setVisibility(View.GONE);
        } else if (step == 1) {
            mRelshomarekhodro.setVisibility(View.GONE);
            relcaptchawrong.setVisibility(View.GONE);
            mRelgroupcaptcha.setVisibility(View.VISIBLE);
            relnofound.setVisibility(View.GONE);
            relsakha.setVisibility(View.GONE);
            mCaptchainput.setText("");

        } else if (step == 2) {
            //not used
            mRelshomarekhodro.setVisibility(View.GONE);
            relcaptchawrong.setVisibility(View.GONE);
            mRelgroupcaptcha.setVisibility(View.GONE);
            relsakha.setVisibility(View.GONE);
            relnofound.setVisibility(View.GONE);
        } else if (step == 3) {
            mRelshomarekhodro.setVisibility(View.GONE);
            relcaptchawrong.setVisibility(View.VISIBLE);
            mRelgroupcaptcha.setVisibility(View.GONE);
            relsakha.setVisibility(View.GONE);
            relnofound.setVisibility(View.GONE);
        } else if (step == 4) {
            //no khalafi
            mRelshomarekhodro.setVisibility(View.GONE);
            relcaptchawrong.setVisibility(View.GONE);
            mRelgroupcaptcha.setVisibility(View.GONE);
            relnofound.setVisibility(View.VISIBLE);
            relsakha.setVisibility(View.GONE);
        } else if (step == 5) {
            //no khalafi
            mRelshomarekhodro.setVisibility(View.GONE);
            relcaptchawrong.setVisibility(View.GONE);
            mRelgroupcaptcha.setVisibility(View.GONE);
            relnofound.setVisibility(View.GONE);
            relsakha.setVisibility(View.VISIBLE);
        } else {
            mRelshomarekhodro.setVisibility(View.GONE);
            relcaptchawrong.setVisibility(View.GONE);
            mRelgroupcaptcha.setVisibility(View.GONE);
            relsakha.setVisibility(View.GONE);
            relnofound.setVisibility(View.GONE);
        }
    }
    public void insertDataInHistory(final HistoryKhalafiModel hKhalafi, final List<KhalafiModel> allKhalafi) {
        final Handler handler = new Handler();
        final Runnable r = () -> {
            db.insertHistoryKhalafi(hKhalafi, allKhalafi);
            //db.getAllKhalafi();
        };
        handler.postDelayed(r, 1000);

    }

    public void errorHappened() {
        closeAlterdialog();
        STEP = 0;
        int error=statusCode;
        //hideUserForm();
        String khata = getString(R.string.ErrorShologhi);
        if(terminateApp){
            khata= getString(R.string.ErrorGP);
        }else if(error==429){
            khata= getString(R.string.Error429);
        }else if(error==0){
            khata= getString(R.string.Error0);
        }
        if (getActivity()!=null) {
            String finalKhata = khata;
            getActivity().runOnUiThread(() -> PelakyabConstants.showMessageOKCancel(getContext(), finalKhata,
                    (dialog, which) -> hideUiFromUser(0), null));
        }else{
            PelakyabConstants.showMessageOKCancel(getContext(), khata,
                    (dialog, which) -> hideUiFromUser(0), null);
        }
    }
    public void errorTime() {
        closeAlterdialog();
        STEP = 0;
        //hideUserForm();
        if (getActivity()!=null) {
            getActivity().runOnUiThread(() -> PelakyabConstants.showMessageOKCancel(getContext(), getString(R.string.TimeError),
                    (dialog, which) -> hideUiFromUser(0), null));
        }else{
            PelakyabConstants.showMessageOKCancel(getContext(), getString(R.string.TimeError),
                    (dialog, which) -> hideUiFromUser(0), null);
        }
    }
    public void firstShow() {
        if (getActivity()!=null) {
            getActivity().runOnUiThread(() -> PelakyabConstants.showMessageOKCancel(getContext(), getString(R.string.FirstShowMessage),
                    (dialog, which) -> hideUiFromUser(0), null));
        }else{
            PelakyabConstants.showMessageOKCancel(getContext(), getString(R.string.FirstShowMessage),
                    (dialog, which) -> hideUiFromUser(0), null);
        }
    }

    public void wrongIp() {
        closeAlterdialog();
        STEP = 0;
        //hideUserForm();
        if (getActivity()!=null) {
            getActivity().runOnUiThread(() -> PelakyabConstants.showMessageOKCancel(getContext(), getString(R.string.wrong_ip),
                    (dialog, which) -> hideUiFromUser(0), null));
        }else{
            PelakyabConstants.showMessageOKCancel(getContext(), getString(R.string.wrong_ip),
                    (dialog, which) -> hideUiFromUser(0), null);
        }
    }


    private void closeAlterdialog() {
        if (alterDialog != null && alterDialog.isShowing()) {
            alterDialog.dismiss();
        }
    }
    public String checkNulls(String s){
        if(s.equals("") || s.equals("null"))
            return "";
        else
            return  s;

    }
    /////new feature begins
    public  List<CoockieModel> cookiesMap = new ArrayList<>();
    private  long keyys;
    private List<String> siteCoockie = new ArrayList<>();
    private String mainUrl = PelakyabConstants.getKhalafiUrl(true);
    private  String  user_agent = "";
    private  String body="";
    private  String service_id="10008";
    private  String captcha;
    private String not_found="record not found";
    private String khata_dar_parameter="errorDesc";
    private String vazhe_namoetabar="نامعتبر";
    private String brcode;

    public void constrInit(){
        CookieManager cookieManager = new CookieManager();
        CookieHandler.setDefault(cookieManager);
        //.replace("-", "");
        //keyys =System.nanoTime();
        keyys =System.currentTimeMillis();

        String uuid= Gen_uuid();
        cookiesMap.add(new CoockieModel().setCoockie("captcha"+ keyys,uuid));


    }
    public String getNewUserAgent(){
        Random r = new Random();
        int chrome = r.nextInt(85-60) + 60;
        int applewekit = r.nextInt(537-520) + 520;
        return "Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/"+applewekit+".36 (KHTML, like Gecko) Chrome/"+chrome+".0.4103.61 Safari/"+applewekit+".36";
    }
    private  String Gen_uuid()
    {
        return UUID.randomUUID().toString();
    }
    public  void getKhalafi()
    {
        constrInit();
        try {

            user_agent = getNewUserAgent();
            if(GetServiceId()) {
                TimeUnit.SECONDS.sleep(1);
                getCaptcha();
            }
            //TimeUnit.SECONDS.sleep(1);
            // sendCode();

        }catch (Exception e){
            e.printStackTrace();
            errorHappened();
        }

    }
    private boolean GetServiceId()
    {

        try {
            CookieManager cookieManager = new CookieManager();
            CookieHandler.setDefault(cookieManager);
            URL objUrl = new URL(mainUrl);



            if (objUrl.getProtocol().toUpperCase().equals("HTTPS")) {
                trustAllHosts();
                HttpsURLConnection https = (HttpsURLConnection) objUrl
                        .openConnection();
                https.setHostnameVerifier(DO_NOT_VERIFY);





                https.addRequestProperty("User-Agent", user_agent);
                //https.addRequestProperty("REFERER", mainUrl);
                //https.setConnectTimeout(3000);
                //timeout to yek daghighe
                https.setConnectTimeout(10000);
                https.setDoOutput(false);
                //if(true){
                /*SocketFactory sf = SSLSocketFactory.getDefault();
                SSLSocket socket = (SSLSocket) sf.createSocket(new URL(mainUrl).getHost(), 443);
                socket.setEnabledProtocols(new String[] { "TLSv1.2"});
                socket.startHandshake();*/
                //}
                https.getContent();

                // critical code



                //httpConn.setRequestProperty("Content-Type", "application/json");
                List<HttpCookie> cookies = cookieManager.getCookieStore().getCookies();
                for (HttpCookie cooki : cookies) {
                    cookiesMap.add(new CoockieModel().setCoockie(cooki.getName(), cooki.getValue()));
                }
                boolean redirect = false;

                BufferedReader br = null;
                statusCode = https.getResponseCode();
            /*if (status != HttpURLConnection.HTTP_OK) {
                if (status == HttpURLConnection.HTTP_MOVED_TEMP
                        || status == HttpURLConnection.HTTP_MOVED_PERM
                        || status == HttpURLConnection.HTTP_SEE_OTHER)
                    redirect = true;
            }
            if (redirect) {

                // get redirect url from "location" header field
                String newUrl = httpConn.getHeaderField("Location");

                // get the cookie if need, for login
                String cookiesa = httpConn.getHeaderField("Set-Cookie");

                // open the new connnection again
                httpConn = (HttpsURLConnection) new URL(newUrl).openConnection();
                httpConn.setRequestProperty("Cookie", cookiesa);
                httpConn.addRequestProperty("Accept-Language", "en-US,en;q=0.8");
                httpConn.addRequestProperty("User-Agent", "Mozilla");
                httpConn.addRequestProperty("Referer", "google.com");

                System.out.println("Redirect to URL : " + newUrl);

            }*/

                if (statusCode == 200) {
                    br = new BufferedReader(new InputStreamReader(https.getInputStream()));
                    String strCurrentLine;
                    while ((strCurrentLine = br.readLine()) != null) {
                        body +=strCurrentLine;
                    }
                } else {
                    br = new BufferedReader(new InputStreamReader(https.getErrorStream()));
                    String strCurrentLine;
                    while ((strCurrentLine = br.readLine()) != null) {
                        body +=strCurrentLine;
                    }
                }
                ExtractServiceid(body);


            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            errorHappened();
            return false;
        }

    }
    private void ExtractServiceid(String response)
    {
        Pattern p = Pattern.compile("serviceID: [0-9]+");
        Matcher m = p.matcher(response);
        if(m.find()) {
            service_id = m.group(0).replace("serviceID: ", "");
            if(service_id.equals(""))
                service_id="10008";
        }else{
            service_id="10008";
        }
    }


    public void getCaptcha(){
        try {

            CookieManager cookieManager = new CookieManager();
            CookieHandler.setDefault(cookieManager);
            URL obj = new URL("https://service.rahvar120.ir/service/captcha/refresh?k="+ keyys);
            HttpsURLConnection httpConn = (HttpsURLConnection) obj.openConnection();
            httpConn.addRequestProperty("User-Agent", user_agent);

            //httpConn.setConnectTimeout(3000);
            httpConn.setRequestProperty("Cookie", formatCoockie());
            httpConn.addRequestProperty("REFERER", mainUrl);
            httpConn.setDoOutput(false);
            //timeout to yek daghighe
            httpConn.setConnectTimeout(10000);
            statusCode = httpConn.getResponseCode();
            httpConn.getContent();
            List<HttpCookie> cookies = cookieManager.getCookieStore().getCookies();
            for (HttpCookie cooki : cookies) {
                cookiesMap.add(new CoockieModel().setCoockie(cooki.getName(), cooki.getValue()));
            }
            BufferedReader br = null;
            if (statusCode == 200) {
                br = new BufferedReader(new InputStreamReader(httpConn.getInputStream()));
                String strCurrentLine;
                while ((strCurrentLine = br.readLine()) != null) {
                    body +=strCurrentLine;
                }
            }else if(statusCode==429){
                String error= "A 429 code means :Too Many Requests ";

            } else {
                br = new BufferedReader(new InputStreamReader(httpConn.getErrorStream()));
                String strCurrentLine;
                while ((strCurrentLine = br.readLine()) != null) {
                    body +=strCurrentLine;
                }
            }
            ExtractCaptch(body);

        }catch (Exception e) {
            e.printStackTrace();
            errorHappened();

        }
    }
    public  String formatCoockie(){
        String coockie="";
        for (int i = 0; i < cookiesMap.size(); i++) {
            if(i==(cookiesMap.size()-1))
                coockie +=cookiesMap.get(i).getName()+"="+cookiesMap.get(i).getValue();
            else
                coockie +=cookiesMap.get(i).getName()+"="+cookiesMap.get(i).getValue()+";";
        }
        coockie+=";SRVNAME=SA";

        return coockie;
    }
    private void ExtractCaptch(String response)
    {
        /*Pattern p = Pattern.compile("\"captchaCode\":\"(.+?)\"", Pattern.DOTALL);
        Matcher m = p.matcher(response);
        if(m.find()) {
            //System.out.println(m.group(1));
            captcha = m.group(1);
        }*/
        try {
            String tempBody="";
            if(response.contains("</html>")) {
                tempBody = response.substring(response.lastIndexOf("</html>") + 7);
            }else{
                tempBody=response;
            }
            JSONObject jObj = null;
            jObj = new JSONObject(tempBody);
            String img = jObj.getJSONObject("result").get("captcha").toString();
            String base64Image = img.split(",")[1];

            byte[] encodedBytes = Base64.encode(String.valueOf(keyys).getBytes(), Base64.DEFAULT);
            String encode =  new String(encodedBytes).replace("=", "A").trim();
            base64Image = base64Image.replaceAll(encode, "");
            String namefile = base64Image;
            byte[] decodedString = Base64.decode(base64Image, Base64.DEFAULT);
            Bitmap decodedByte = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.length);
            requireActivity().runOnUiThread(() -> {
                Glide.with(requireActivity()).load(decodedByte).listener(new RequestListener<Drawable>() {
                    @Override
                    public boolean onLoadFailed(@Nullable GlideException e, Object model, Target<Drawable> target, boolean isFirstResource) {
                        //mImgcaptcha.setImageDrawable(LoadImageFromWebOperations(finalImg));
                        return false;
                    }
                    @Override
                    public boolean onResourceReady(Drawable resource, Object model, Target<Drawable> target, DataSource dataSource, boolean isFirstResource) {
                        return false;
                    }
                }).signature(new ObjectKey(namefile)).into(mImgcaptcha);
            });
        }catch (Exception e){
            e.printStackTrace();
            if(firsttimetogethalafi) {
                firsttimetogethalafi=false;
                getKhalafi();
            }
            else {
                errorHappened();
            }

        }
        hideUiFromUser(1);
    }

    private  void sendCode() {
        //String boundary =   "-----------------------------23261497549265535521366545145";
        //String boundary = "---------------------------32334699976204172293514767560";
        //String boundary = "----component-d45c5f79-42bd-458d-a31b-fe52c2d28d38";
        //String boundary = "----35037180871843273985994089527";
        String boundary = "----WebKitFormBoundaryTgd7gnATN6wme3gC";



        List<CoockieModel> dataM = new ArrayList<>();
        String post = "--" + boundary;
        dataM.add(new CoockieModel().setCoockie("ksunServiceParam", "{\"body\":{\"barKd\":\""+brcode+"\"},\"header\":{},\"form\":{},\"queryParam\":{}}"));
        dataM.add(new CoockieModel().setCoockie("captcha", captcha));
        //dataM.add(new CoockieModel().setCoockie("ticket", null));
        for (int i = 0; i < dataM.size(); i++) {
            post += "\r\n"+"Content-Disposition: form-data; name=\""+dataM.get(i).getName()+"\"\r\n\r\n"+""+dataM.get(i).getValue()+"\r\n--"+boundary;
        }
        post +="--\r\n";
        //System.out.println(post);
        try {
            URL obj = new URL("https://service.rahvar120.ir/service/restclientadmin/rest-service?serviceId="+service_id+"&k="+ keyys);
            HttpsURLConnection httpConn = (HttpsURLConnection) obj.openConnection();
            httpConn.setRequestMethod("POST");
            httpConn.addRequestProperty("User-Agent", user_agent);
            //httpConn.setDoInput(true);
            httpConn.addRequestProperty("REFERER", mainUrl);
            //header
            httpConn.setRequestProperty("Content-length", String.valueOf(post.length()));
            httpConn.setRequestProperty("X-Requested-With", "XMLHttpRequest");
            httpConn.setRequestProperty("Content-Type", "multipart/form-data; boundary="+boundary);


            httpConn.setRequestProperty("Accept" , "application/json");
            //httpConn.setRequestProperty("Accept-Language" , "en-US,en;q=0.5");
            //httpConn.setRequestProperty("Accept-Encoding" , "gzip, deflate, br");
            httpConn.setRequestProperty("X-Authentication-Ticket", null);




            //coockie
            httpConn.setRequestProperty("Cookie", formatCoockie());
            //output
            httpConn.setDoOutput(true);
            DataOutputStream output = new DataOutputStream(httpConn.getOutputStream());
            output.writeBytes(post);
            output.close();
            BufferedReader br = null;
            if (httpConn.getResponseCode() == 200) {
                br = new BufferedReader(new InputStreamReader(httpConn.getInputStream()));
                String strCurrentLine;
                while ((strCurrentLine = br.readLine()) != null) {
                    body +=strCurrentLine;
                }
            } else if(httpConn.getResponseCode() == 200) {
                body="###############Forbid Error##############";
                Log.d("Response Code", body);
            }else{
                br = new BufferedReader(new InputStreamReader(httpConn.getErrorStream()));
                String strCurrentLine;
                while ((strCurrentLine = br.readLine()) != null) {
                    body +=strCurrentLine;
                }
            }
            //String pureHtml = StringEscapeUtils.unescapeJson();
            extractResualt(body);
//            JSONObject jObj = new JSONObject(json);
//            System.out.println(jObj.toString());
        }catch (Exception e) {
            e.printStackTrace();
            errorHappened();
        }
    }
    private void extractResualt(String body) throws JSONException {
        String tempBody="";
        JSONObject jObj = null;
        JSONArray khalafiResult;
        String kharejen ="You are not authorized";
        double sumPrice=0;
        DecimalFormat formatter = new DecimalFormat("##");
        ListKhalafiModel myList = new ListKhalafiModel();
        if(body.contains("</html>")) {
            tempBody = body.substring( body.lastIndexOf("</html>")+7);
        }else{
            tempBody=body;
        }
        if(!body.contains(kharejen)) {
            if(!tempBody.contains(vazhe_namoetabar)) {
                if (!tempBody.equals("") && !tempBody.contains(khata_dar_parameter) && !tempBody.equals(" ")) {
                    if (!tempBody.contains(not_found) && tempBody.contains("rowId")) {

                        try {
                            jObj = new JSONObject(tempBody.substring(tempBody.lastIndexOf("result\":{\"result\":") + 8, tempBody.length() - 1));

                            HistoryKhalafiModel history = new HistoryKhalafiModel();
                            history.setTedadeKol(formatter.format(jObj.get("resultCountAll")));
                            khalafiResult = jObj.getJSONArray("result");

                            List<KhalafiModel> allKhalafi = new ArrayList<>();
                            for (int i = 0; i < khalafiResult.length(); i++) {
                                JSONObject c = khalafiResult.getJSONObject(i);
                                KhalafiModel temp = new KhalafiModel();
                                sumPrice += Double.parseDouble(((c.isNull("warningPrice")) ? "0" : c.getString("warningPrice")));
                                temp.setSharhTakhalof(((c.isNull("violationType")) ? "" : c.getString("violationType")));
                                temp.setNoaTakhalof(((c.isNull("violationDelevery")) ? "" : c.getString("violationDelevery")));
                                temp.setMablaghTakhalof(((c.isNull("warningPrice")) ? "" : c.getString("warningPrice")));
                                temp.setMahalTakhalof(((c.isNull("violationAddress")) ? "" : c.getString("violationAddress")));
                                temp.setShahrTakhalof(((c.isNull("cityName")) ? "" : c.getString("cityName")));
                                temp.setTarikhTakhalof(((c.isNull("violationTime")) ? "" : c.getString("violationTime")));
                                temp.setPelakTakhalof(((c.isNull("plate_dec")) ? "" : c.getString("plate_dec")).replace("ــ", ""));
                                temp.setKodeTakhalof(((c.isNull("pkViolationTypeId")) ? "" : c.getString("pkViolationTypeId")));
                                temp.setSerialTakhalof(((c.isNull("serialNo")) ? "" : c.getString("serialNo")));
                                temp.setShGhabzTakhalof(((c.isNull("paper_id")) ? "" : c.getString("paper_id")));
                                temp.setShPardakhtTakhalof(((c.isNull("paymantId")) ? "" : c.getString("paymantId")));
                                temp.setBarcodeTakhalof(checkNulls(c.getString("barKd")));
                                history.setPelak(temp.getPelakTakhalof());
                                allKhalafi.add(temp);
                            }
                            history.setMajmoeGheimat(formatter.format(sumPrice));

                            if (allKhalafi.size() == 0) {
                                hideUiFromUser(4);
                            } else {
                                insertDataInHistory(history, allKhalafi);
                                //insertDataInDb(allKhalafi);

                                closeAlterdialog();
                                Bundle bundle = new Bundle();
                                //ArrayList<KhalafiModel> al_kh = new ArrayList<>(allKhalafi.size());

                                myList.setListKhalafi(allKhalafi);
                                myList.setListhHistory(history);

                                bundle.putSerializable("arraylist", myList);

                                Fragment fragment = new KhalafiRizFrg();
                                fragment.setArguments(bundle);
                                FragmentManager fragmentManager = ((FragmentActivity) requireContext()).getSupportFragmentManager();
                                FragmentTransaction transaction = fragmentManager.beginTransaction();
                                transaction.setCustomAnimations(R.anim.push_up_in, R.anim.push_up_out);
                                transaction.replace(R.id.frame_container, fragment, "KhalafiFrg1");
                                SharedHelper.setBackFragName(requireContext(), "KhalafiFrg1");
                                transaction.commit();
                            }
                        } catch (JSONException e) {
                            Log.e("JSON Parser", "Error parsing data " + e.toString());
                            errorHappened();
                        }

                    } else {
                        //not found
                        hideUiFromUser(4);
                    }
                } else {
                    //error happened
                    errorHappened();
                }
            }else{//captcha wrong
                hideUiFromUser(3);
            }
        }else{
            wrongIp();
        }

    }

    public final static HostnameVerifier DO_NOT_VERIFY = new HostnameVerifier() {
        public boolean verify(String hostname, SSLSession session) {
            return true;
        }
    };
    public static void trustAllHosts() {
        TrustManager[] trustAllCerts = new TrustManager[]{new X509TrustManager() {
            public java.security.cert.X509Certificate[] getAcceptedIssuers() {
                return new java.security.cert.X509Certificate[]{};
            }

            public void checkClientTrusted(X509Certificate[] chain,
                                           String authType) throws CertificateException {
            }

            public void checkServerTrusted(X509Certificate[] chain,
                                           String authType) throws CertificateException {
            }
        }};
        // Install the all-trusting trust manager
        try {
            String tls[]= {"TLS", "TLSv1", "TLSv1.1", "TLSv1.2"};
            SSLContext sc = SSLContext.getInstance(tls[0]);
            sc.init(null, trustAllCerts, new java.security.SecureRandom());
            HttpsURLConnection
                    .setDefaultSSLSocketFactory(sc.getSocketFactory());


        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}