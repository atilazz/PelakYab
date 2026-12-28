package com.blueprogrammer.pelakyab.fragment;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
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
import android.webkit.WebView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;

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
import com.blueprogrammer.pelakyab.model.KhalafiModel;
import com.blueprogrammer.pelakyab.model.ListNomreModel;
import com.blueprogrammer.pelakyab.model.NomreModel;
import com.blueprogrammer.utils.PelakyabConstants;
import com.blueprogrammer.utils.SharedHelper;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.security.ProviderInstaller;
import com.google.android.material.textfield.TextInputLayout;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.HttpCookie;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/**
 * A simple {@link Fragment} subclass.
 * Activities that contain this com.blueprogrammer.khalafikhodro.fragment must implement the
 * {@link OnFragmentInteractionListener} interface
 * to handle interaction events.
 * Use the {@link NomreManfiFrg1#newInstance} factory method to
 * create an instance of this com.blueprogrammer.khalafikhodro.fragment.
 */
public class NomreManfiFrg1 extends Fragment {
    // TODO: Rename parameter arguments, choose names that match
    // the com.blueprogrammer.khalafikhodro.fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "nomre";
    boolean isNomre=false;
    private static final String ARG_PARAM2 = "param2";
    private String outOfServices = "در حال حاضر این صفحه از سرویس دهی خارج شده است";
    private String errorconnecttion ="could not establish";
    private String errorquery ="Error on query in";
    private String wrongCap ="اشتباه";
    private String pleaseWait =" لطفا منتظر";
    private String notIranIp ="خارج از کشور";
    private String namoetabar ="نامعتبر";
    private DatabaseHelper db;
    int STEP = 0;
    int LOWSTEP = 0;
    //private Button btnSelectcar;
    private String updateTime = "";
    private String shGovahiname = "";
    // TODO: Rename and change types of parameters
    private String nomoreId;
    private String mParam2;
    private AlertDialog alterDialog;
    private OnFragmentInteractionListener mListener;
    private RelativeLayout mRelgroupcaptcha, relsakha;
    private WebView khalafiWebView;
    private ImageView mImgcaptcha;
    private ImageView help;
    private EditText mCaptchainput;
    private Button mBtnsubmit;
    private RelativeLayout mRelshomarekhodro;
    private EditText mKartmashininp;
    private Button mBtnfiresite, btnsabtnamsakha, mBtnfiresiteSakha;
    private RelativeLayout relcaptchawrong;
    private TextView txtcpatchawrong;
    private Button btngetcaptcha;
    private TextInputLayout txtinputkartmashin;
    private TextView headernotfound, headercaptcha;
    private TextView txtnotfound;
    private AppCompatButton btnretry, btnnomremanfisite;
    private RelativeLayout relnofound;
    private ScrollView scrve;
    //private AppCompatButton btnnocaptcha1, btnnocaptcha2;
    private TextView header;
    int statusCode=100;
    private boolean terminateApp = false;
    boolean firsttimetogetnomre=true;
    public NomreManfiFrg1() {
        // Required empty public constructor
    }


    public static NomreManfiFrg1 newInstance(String param1, String param2) {
        NomreManfiFrg1 fragment = new NomreManfiFrg1();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null && getArguments().containsKey(ARG_PARAM1)) {
            nomoreId = getArguments().getString(ARG_PARAM1);
            isNomre = true;
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this com.blueprogrammer.khalafikhodro.fragment
        View v = inflater.inflate(R.layout.nomre_frg, container, false);
        db = new DatabaseHelper(getContext());

        initView(v);
        if(isNomre)
            mKartmashininp.setText(nomoreId);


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
    public void onAttach(Context context) {
        super.onAttach(context);

    }

    @Override
    public void onDetach() {
        super.onDetach();
        mListener = null;
    }

    private void initView(View v) {

        SharedPreferences prefs = requireActivity().getSharedPreferences(
                PelakyabConstants.PACKAGE , Context.MODE_PRIVATE);
        boolean first = prefs.getBoolean("firsttimeNomree", true);
        if(first) {
            firstShow();
            prefs.edit().putBoolean("firsttimeNomree", false).apply();
        }


        mRelgroupcaptcha = v.findViewById(R.id.relgroupcaptcha);
        relsakha = v.findViewById(R.id.relsakha);
        khalafiWebView = v.findViewById(R.id.webviewkhalafi);
        mImgcaptcha = v.findViewById(R.id.imgcaptcha);

        mCaptchainput = v.findViewById(R.id.captchainput);
        mBtnsubmit = v.findViewById(R.id.btnsubmit);
        mRelshomarekhodro = v.findViewById(R.id.relshomarekhodro);
        mKartmashininp = v.findViewById(R.id.kartmashininp);
        mBtnfiresite = v.findViewById(R.id.btnfiresite);
        mBtnfiresiteSakha = v.findViewById(R.id.btnfiresiteSakha);
        btnsabtnamsakha = v.findViewById(R.id.btnsabtnamsakha);
        btnnomremanfisite = v.findViewById(R.id.btnnomremanfisite);
        headernotfound = v.findViewById(R.id.headernotfound);
        headercaptcha= v.findViewById(R.id.headercaptcha);
        txtnotfound = v.findViewById(R.id.txtnotfound);
        btnretry = v.findViewById(R.id.btnretry);
        relnofound = v.findViewById(R.id.relnofound);
        //btnSelectcar = v.findViewById(R.id.btnselectCar);
        relcaptchawrong = v.findViewById(R.id.relcaptchawrong);
        txtcpatchawrong = v.findViewById(R.id.txtcpatchawrong);
        btngetcaptcha = v.findViewById(R.id.btngetcaptcha);
        txtinputkartmashin = v.findViewById(R.id.txtinputkartmashin);
        scrve = v.findViewById(R.id.scrve);
        scrve.scrollTo(0,0);
        //btnnocaptcha1 = v.findViewById(R.id.btnnocaptcha1);
        //btnnocaptcha2 = v.findViewById(R.id.btnnocaptcha2);
        header= v.findViewById(R.id.header);
        nomreBtnManage();
        header= v.findViewById(R.id.header);
        //header.append(" روش دوم");
        help = v.findViewById(R.id.help);
        PelakyabConstants.overrideFonts(v, "fonts/sahel.ttf");

        btnretry.setOnClickListener(v16 -> {
            STEP=0;
            hideUiFromUser(0);

        });
        help.setOnClickListener(v14 -> PelakyabConstants.showKhalafiDialog(getActivity(), 2));
        /*****get govahiname to preference*********/
        SharedPreferences pres = requireActivity().getSharedPreferences(
                PelakyabConstants.PACKAGE, Context.MODE_PRIVATE);
        String barcks = pres.getString("govahinmae", "");
        if(!barcks.isEmpty())
            mKartmashininp.setText(barcks);
        /****get barcode to preference*********/

        mBtnfiresite.setOnClickListener(v15 -> {
            if (mKartmashininp.getText().length() < 9) {
                txtinputkartmashin.setError(PelakyabConstants.setTypeface(getContext(), "شماره گواهی نامه بیشتر از 9 رقم است", "fonts/vazir.ttf"));
            }else {
                hideUiFromUser(5);
            }
        });
        /*mBtnfiresiteSakha.setOnClickListener(v12 -> {
            if (mKartmashininp.getText().length() < 9) {
                txtinputkartmashin.setError(KhalafiCons.setTypeface(getContext(), "شماره گواهی نامه بیشتر از 9 رقم است", "fonts/vazir.ttf"));
            }else {
                KhalafiCons.hideKeyboardFromActivity(requireActivity());
                *//*****save barcode to preference*********//*
                pres.edit().putString("govahinmae", mKartmashininp.getText().toString()).apply();
                *//*****save to preference*********//*
                try{
                    if(GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(requireActivity())== ConnectionResult.SUCCESS){
                        //Enable Sll certificate
                        ProviderInstaller.installIfNeeded(requireContext());
                        txtinputkartmashin.setError(null); // show error
                        setProgressDialog();
                        Handler handler = new Handler();
                        handler.postDelayed(new Runnable() {
                            public void run() {
                                licenceNumber = KhalafiCons.faToEn(mKartmashininp.getText().toString());
                                try {
                                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());
                                    SharedPreferences prefs = requireActivity().getSharedPreferences(
                                            PelakyabConstants.PACKAGE, Context.MODE_PRIVATE);
                                    String time = prefs.getString("time", "0");
                                    if(time.equals("0")) {
                                        prefs.edit().putString("time", sdf.format(new Date())).apply();
                                        getNomreMnafi();
                                    }
                                    else {
                                        Date prevtime = sdf.parse(time);
                                        Date nowDate = sdf.parse(sdf.format(new Date()));
                                        if (nowDate.after(prevtime)) {
                                            prefs.edit().putString("time", sdf.format(new Date())).apply();
                                            getNomreMnafi();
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
        mBtnsubmit.setOnClickListener(v14 -> {
            setProgressDialog();
            captcha= PelakyabConstants.faToEn(mCaptchainput.getText().toString());
            sendCode();
        });

        hideUiFromUser(0);


        /*btnSelectcar.setOnClickListener(v1 -> {
            FragmentManager fragmentManager = getActivity().getSupportFragmentManager();
            Fragment fragment = new CarListFrg();
            FragmentTransaction transaction = fragmentManager.beginTransaction();
            transaction.setCustomAnimations(R.anim.push_up_in, R.anim.push_up_out);
            transaction.replace(R.id.frame_container, fragment, "NomreToCarList");
            SharedHelper.setBackFragName(requireContext(), "NomreManfiFrg2");
            getActivity().setTitle(R.string.cardetails);
            transaction.commit();
        });*/
    }
    public void firstShow() {
        if (getActivity()!=null) {
            getActivity().runOnUiThread(() -> PelakyabConstants.showMessageOKCancel(getContext(), getString(R.string.FirstShowMessageManfi),
                    (dialog, which) -> hideUiFromUser(0), null));
        }else{
            PelakyabConstants.showMessageOKCancel(getContext(), getString(R.string.FirstShowMessageManfi),
                    (dialog, which) -> hideUiFromUser(0), null);
        }
    }
    public void nomreBtnManage(){
        /*FragmentManager fragmentManager1 = requireActivity().getSupportFragmentManager();
        FragmentTransaction transaction = fragmentManager1.beginTransaction();
        transaction.setCustomAnimations(R.anim.push_up_in, R.anim.push_up_out);
        btnnocaptcha1.setOnClickListener(v17 -> {
            Fragment openFrag = new NomreManfiFrg2();
            getActivity().setTitle(PelakyabConstants.NomreName);
            transaction.replace(R.id.frame_container, openFrag);
            transaction.commit();
        });
        btnnocaptcha2.setOnClickListener(v17 -> {
                Fragment openFrag = new NomreManfiFrg1();
                getActivity().setTitle(PelakyabConstants.NomreName );
                transaction.replace(R.id.frame_container, openFrag);
                transaction.commit();
        });*/
        btnnomremanfisite.setOnClickListener(v20 -> {
            Intent intent=new Intent(Intent.ACTION_VIEW,Uri.parse(mainUrl));
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
        });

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

        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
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


    @Override
    public void onDestroy() {
       /* if (PelakyabConstants.adview != null) {
            webvwfather.removeView(PelakyabConstants.adview);
            PelakyabConstants.adview.removeAllViews();
            PelakyabConstants.adview.destroy();
        }*/

        super.onDestroy();

    }

    void hideUiFromUser(final int step) {
        if(getActivity()!=null) {
            getActivity().runOnUiThread(() -> {
                allStep(step);
            });
        }else{
            allStep(step);
        }
    }

    void allStep(final int step){
        PelakyabConstants.hideKeyboardFrom(getActivity());
        if(step!=0 && step!=8)
            closeAlterdialog();
        if (step == 0) {
            mRelshomarekhodro.setVisibility(View.VISIBLE);
            relsakha.setVisibility(View.GONE);
            mRelgroupcaptcha.setVisibility(View.GONE);
            relcaptchawrong.setVisibility(View.GONE);
            relnofound.setVisibility(View.GONE);
        } else if (step == 1) {
            mRelshomarekhodro.setVisibility(View.GONE);
            relcaptchawrong.setVisibility(View.GONE);
            mRelgroupcaptcha.setVisibility(View.VISIBLE);
            relsakha.setVisibility(View.GONE);
            relnofound.setVisibility(View.GONE);
            mCaptchainput.setText("");

        } else if (step == 2) {
            //not used
            mRelshomarekhodro.setVisibility(View.GONE);
            relsakha.setVisibility(View.GONE);
            relcaptchawrong.setVisibility(View.GONE);
            mRelgroupcaptcha.setVisibility(View.GONE);
            relnofound.setVisibility(View.GONE);
        } else if (step == 3) {
            mRelshomarekhodro.setVisibility(View.GONE);
            relcaptchawrong.setVisibility(View.VISIBLE);
            relsakha.setVisibility(View.GONE);
            mRelgroupcaptcha.setVisibility(View.GONE);
            relnofound.setVisibility(View.GONE);
        } else if (step == 4) {
            mRelshomarekhodro.setVisibility(View.GONE);
            relcaptchawrong.setVisibility(View.GONE);
            relsakha.setVisibility(View.GONE);
            mRelgroupcaptcha.setVisibility(View.GONE);
            relnofound.setVisibility(View.VISIBLE);
        }else if (step == 5) {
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
            relnofound.setVisibility(View.GONE);
            relsakha.setVisibility(View.GONE);
        }
    }
    public void insertDataInDb(final List<KhalafiModel> allKhalafi){
        final Handler handler = new Handler();
        final Runnable r = () -> {
            db.insertKhalafi(allKhalafi, 0);
            //db.getAllKhalafi();
        };
        handler.postDelayed(r, 1000);

    }
    public void insertInNomre(final NomreModel nModel){
        final Handler handler = new Handler();
        final Runnable r = () -> {
            db.insertNomreManfi(nModel);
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



    private void closeAlterdialog(){
        if (alterDialog!=null && alterDialog.isShowing()) {
            alterDialog.dismiss();
        }
    }

    @Override
    public void onSaveInstanceState( Bundle outState ) {

    }
    /////new feature begins
    public  List<CoockieModel> cookiesMap = new ArrayList<>();
    private  long keyys;
    private List<String> siteCoockie = new ArrayList<>();
    private String mainUrl = PelakyabConstants.getKhalafiUrl(false);
    //private  String  user_agent = "Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/83.0.4103.61 Safari/537.36";
    private  String body="";
    private  String service_id;
    private  String captcha;
    private String not_found="record not found";
    private String khata_dar_parameter="errorDesc";
    private String vazhe_namoetabar="نامعتبر";
    private String licenceNumber;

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
    public  void getNomreMnafi()
    {
        constrInit();
        try {
            GetServiceId();
            TimeUnit.SECONDS.sleep(1);
            getCaptcha();
            //TimeUnit.SECONDS.sleep(1);
            //sendCode();

        }catch (Exception e){
            e.printStackTrace();
            errorHappened();
        }
    }
    private void GetServiceId()
    {

        try {
            CookieManager cookieManager = new CookieManager();
            CookieHandler.setDefault(cookieManager);
            URL obj = new URL(mainUrl);


            trustAllHosts();
            HttpsURLConnection httpConn = (HttpsURLConnection) obj.openConnection();
            httpConn.setHostnameVerifier(DO_NOT_VERIFY);
            httpConn.addRequestProperty("User-Agent", getNewUserAgent());
            httpConn.addRequestProperty("REFERER", mainUrl);
            //httpConn.setConnectTimeout(3000);
            httpConn.setConnectTimeout(10000);
            httpConn.setDoOutput(false);
            httpConn.getContent();
            //httpConn.setRequestProperty("Content-Type", "application/json");
            List<HttpCookie> cookies = cookieManager.getCookieStore().getCookies();
            for (HttpCookie cooki : cookies) {
                cookiesMap.add(new CoockieModel().setCoockie(cooki.getName(), cooki.getValue()));
            }
            BufferedReader br = null;
            statusCode = httpConn.getResponseCode();
            if (statusCode == 200) {
                br = new BufferedReader(new InputStreamReader(httpConn.getInputStream()));
                String strCurrentLine;
                while ((strCurrentLine = br.readLine()) != null) {
                    body +=strCurrentLine;
                }
            } else {
                br = new BufferedReader(new InputStreamReader(httpConn.getErrorStream()));
                String strCurrentLine;
                while ((strCurrentLine = br.readLine()) != null) {
                    body +=strCurrentLine;
                }
            }
            ExtractServiceid(body);
        } catch (Exception e) {
            e.printStackTrace();
            errorHappened();
        }
    }
    private void ExtractServiceid(String response)
    {
        Pattern p = Pattern.compile("serviceID: [0-9]+");
        Matcher m = p.matcher(response);
        if(m.find()) {
            service_id = m.group(0).replace("serviceID: ", "");
            if(service_id.equals(""))
                service_id="100010";
        }else{
            service_id="100010";
        }
    }
    public void getCaptcha(){
        try {
            CookieManager cookieManager = new CookieManager();
            CookieHandler.setDefault(cookieManager);
            URL obj = new URL("https://service.rahvar120.ir/service/captcha/refresh?k="+ keyys);
            HttpsURLConnection httpsConn = (HttpsURLConnection) obj.openConnection();
            httpsConn.addRequestProperty("User-Agent", getNewUserAgent());
            //httpsConn.setConnectTimeout(3000);
            httpsConn.setRequestProperty("Cookie", formatCoockie());
            httpsConn.addRequestProperty("REFERER", mainUrl);
            //httpsConn.setDoOutput(true);

            httpsConn.getContent();
            List<HttpCookie> cookies = cookieManager.getCookieStore().getCookies();
            for (HttpCookie cooki : cookies) {
                cookiesMap.add(new CoockieModel().setCoockie(cooki.getName(), cooki.getValue()));
            }
            BufferedReader br = null;
            statusCode = httpsConn.getResponseCode();
            if (statusCode == 200) {
                br = new BufferedReader(new InputStreamReader(httpsConn.getInputStream()));
                String strCurrentLine;
                while ((strCurrentLine = br.readLine()) != null) {
                    body +=strCurrentLine;
                }
            } else {
                br = new BufferedReader(new InputStreamReader(httpsConn.getErrorStream()));
                String strCurrentLine;
                while ((strCurrentLine = br.readLine()) != null) {
                    body +=strCurrentLine;
                }
            }
            ExtractCaptch(body);
        }catch (Exception e) {
            e.printStackTrace();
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
        coockie+=";SRVNAME=SC";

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
            String tempBody = response.substring(response.lastIndexOf("</html>") + 7);
            JSONObject jObj = null;
            jObj = new JSONObject(tempBody);
            String img= jObj.getJSONObject("result").get("captcha").toString();
            String base64Image = img.split(",")[1];
            String s = String.valueOf(keyys);
            byte[] encodedBytes = Base64.encode(s.getBytes(), Base64.DEFAULT);
            String encode =  new String(encodedBytes).replace("=", "A").trim();

            base64Image = base64Image.replaceAll(encode, "");
            byte[] decodedString = Base64.decode(base64Image, Base64.DEFAULT);
            Bitmap decodedByte = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.length);
            requireActivity().runOnUiThread(() -> {
                Glide.with(requireActivity()).load(decodedByte).listener(new RequestListener<Drawable>() {
                    @Override
                    public boolean onLoadFailed(@Nullable GlideException e, Object model, Target<Drawable> target, boolean isFirstResource) {
                        return false;
                    }
                    @Override
                    public boolean onResourceReady(Drawable resource, Object model, Target<Drawable> target, DataSource dataSource, boolean isFirstResource) {
                        return false;
                    }
                }).into(mImgcaptcha);
            });
        }catch (Exception e){
            e.printStackTrace();
            if(firsttimetogetnomre) {
                firsttimetogetnomre=false;
                getNomreMnafi();
            }
            else {
                errorHappened();
            }
        }
        hideUiFromUser(1);
    }

    private  void sendCode() {
        //String boundary = "-----------------------------18221346407175722681783390852";
        //String boundary = "---------------------------component-d45c5f79-42bd-458d-a31b-fe52c2d28d38";
        String boundary = "----WebKitFormBoundaryaCM59Ne2RbQpiWmc";
        List<CoockieModel> dataM = new ArrayList<>();
        String post = "--" + boundary;
        dataM.add(new CoockieModel().setCoockie("ksunServiceParam", "{\"body\":{\"licenceNo\":\""+ licenceNumber +"\"},\"header\":{},\"form\":{},\"queryParam\":{}}"));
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
            httpConn.addRequestProperty("User-Agent", getNewUserAgent());
            //httpConn.setDoOutput(true);
            //httpConn.setDoInput(true);
            httpConn.addRequestProperty("REFERER", mainUrl);
            //header
            httpConn.setRequestProperty("Content-length", String.valueOf(post.length()));
            httpConn.setRequestProperty("X-Requested-With", "XMLHttpRequest");
            httpConn.setRequestProperty("Content-Type", "multipart/form-data; boundary="+boundary);
            //httpConn.setRequestProperty("Content-Type", "application/json");

            httpConn.setRequestProperty("Accept" , "application/json");
            //httpConn.setRequestProperty("Accept-Language" , "en-US,en;q=0.5");
            //httpConn.setRequestProperty("Accept-Encoding" , "gzip, deflate, br");
            httpConn.setRequestProperty("X-Authentication-Ticket", null);

            //coockie
            httpConn.setRequestProperty("Cookie", formatCoockie());
            DataOutputStream output = new DataOutputStream(httpConn.getOutputStream());
            output.writeBytes(post);
            output.close();
            BufferedReader br = null;
            statusCode=httpConn.getResponseCode();
            if (statusCode == 200) {
                br = new BufferedReader(new InputStreamReader(httpConn.getInputStream()));
                String strCurrentLine;
                while ((strCurrentLine = br.readLine()) != null) {
                    body +=strCurrentLine;
                }
            } else {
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
        JSONObject nomreResult;
        String kharejen ="You are not authorized";
        double sumPrice=0;
        DecimalFormat formatter = new DecimalFormat("##");
        ListNomreModel myList = new ListNomreModel();
        tempBody = body.substring( body.lastIndexOf("</html>")+7);
        if(!body.contains(kharejen)) {
            if (!tempBody.equals("") && !tempBody.contains(khata_dar_parameter) && !tempBody.contains(vazhe_namoetabar) && !tempBody.equals(" ")) {
                //"licenceNo":"123456789","tedadTakhalof":"161","nomreNanfi":"847"
                try {
                    NomreModel newNomre = new NomreModel();
                    jObj = new JSONObject(tempBody.substring(tempBody.lastIndexOf("result\":{\"result\":") + 8, tempBody.length() - 1));
                    if (!tempBody.contains(not_found)) {
                        nomreResult = jObj.getJSONArray("result").getJSONObject(0);
                        newNomre.setTedadTakhalof(nomreResult.getString("tedadTakhalof"));
                        newNomre.setTedadNomreManfi(nomreResult.getString("nomreNanfi"));
                    }else{
                        newNomre.setTedadTakhalof("0");
                        newNomre.setTedadNomreManfi("0");
                    }
                    //newNomre.setShomareGovahiname(doc.select("#itemDrop10659").text().replace("-", "0"));

                    newNomre.setShomareGovahiname(licenceNumber);
                    newNomre.setTarikhUpdateRahvar(updateTime);
                    newNomre.setTarikhZakhire(PelakyabConstants.getTimeAndDate(true));
                    Bundle bundle = new Bundle();
                    insertInNomre(newNomre);
                    myList.setNomre(newNomre);

                    bundle.putSerializable("arraylist", myList);
                    Fragment fragment = new NomreManfiListFrg();
                    fragment.setArguments(bundle);
                    FragmentManager fragmentManager = ((FragmentActivity) requireContext()).getSupportFragmentManager();
                    FragmentTransaction transaction = fragmentManager.beginTransaction();
                    transaction.setCustomAnimations(R.anim.push_up_in, R.anim.push_up_out);
                    closeAlterdialog();
                    transaction.replace(R.id.frame_container, fragment, "nomreFrg2");
                    SharedHelper.setBackFragName(requireActivity(), "NomreManfiFrg2");
                    transaction.commit();

                } catch (JSONException e) {
                    Log.e("JSON Parser", "Error parsing data " + e.toString());
                    errorHappened();
                }
            } else {
                //error happened
                errorHappened();
            }
        }else{
            wrongIp();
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
            SSLContext sc = SSLContext.getInstance("TLS");
            sc.init(null, trustAllCerts, new java.security.SecureRandom());
            HttpsURLConnection
                    .setDefaultSSLSocketFactory(sc.getSocketFactory());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}