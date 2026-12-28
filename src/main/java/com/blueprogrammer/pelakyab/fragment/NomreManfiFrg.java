package com.blueprogrammer.pelakyab.fragment;


import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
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
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.CheckBox;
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
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.multidex.BuildConfig;


import com.blueprogrammer.newfichear.DatabaseHelper;
import com.blueprogrammer.pelakyab.R;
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
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.security.ProviderInstaller;
import com.google.android.material.textfield.TextInputLayout;

import org.apache.commons.text.StringEscapeUtils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;

/**
 * A simple {@link Fragment} subclass.
 * Activities that contain this com.blueprogrammer.khalafikhodro.fragment must implement the
 * {@link OnFragmentInteractionListener} interface
 * to handle interaction events.
 * Use the {@link NomreManfiFrg#newInstance} factory method to
 * create an instance of this com.blueprogrammer.khalafikhodro.fragment.
 */
public class NomreManfiFrg extends Fragment {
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
    private Button btnSelectcar;
    private int errorcode=999;
    private String updateTime = "";
    private String shGovahiname = "";
    // TODO: Rename and change types of parameters
    private String nomoreId;
    private String mParam2;
    private AlertDialog alterDialog;
    private OnFragmentInteractionListener mListener;
    private RelativeLayout mRelgroupcaptcha, webvwfather, relsakha;
    private WebView khalafiWebView;
    private ImageView mImgcaptcha;
    private ImageView help;
    private EditText mCaptchainput;
    private Button mBtnsubmit;
    private RelativeLayout mRelshomarekhodro;
    private EditText mKartmashininp, codemeli, ramzsakha;
    private Button mBtnfiresite;
    private RelativeLayout relcaptchawrong;
    private TextView forgotpasswordstext, txtcpatchawrong;
    private Button btngetcaptcha, mBtnfiresiteSakha, btnsabtnamsakha;
    private TextInputLayout txtinputkartmashin, txtinputcodmeli, txtinputramz;
    private TextView headernotfound, headercaptcha;
    private TextView txtnotfound;
    private AppCompatButton btnretry, btnnomremanfisite;
    private AppCompatButton btnnocaptcha1, btnnocaptcha2;
    private RelativeLayout relnofound;
    private TextView header;
    //private String mainUrl = PelakyabConstants.getKhalafiUrl(false);
    int stepFirst = 0;
    private CheckBox chkremain;
    private ScrollView scrve;
    Bitmap newBitmap;
    boolean errorKHaalafiKhod=true;
    public NomreManfiFrg() {
        // Required empty public constructor
    }


    public static NomreManfiFrg newInstance(String param1, String param2) {
        NomreManfiFrg fragment = new NomreManfiFrg();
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
        PelakyabConstants.showAdMobAdBanner(getContext(), v,0);
        PelakyabConstants.showAdMobAdInterstitialAd(getActivity());
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                requireActivity().runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        initView(v);
                    }
                });
            }
        },100);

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

        forgotpasswordstext= v.findViewById(R.id.forgotpasswordstext);
        relsakha = v.findViewById(R.id.relsakha);
        codemeli = v.findViewById(R.id.codemeli);
        ramzsakha= v.findViewById(R.id.ramzsakha);
        mBtnfiresiteSakha = v.findViewById(R.id.btnfiresiteSakha);
        btnsabtnamsakha = v.findViewById(R.id.btnsabtnamsakha);
        txtinputcodmeli= v.findViewById(R.id.txtinputcodmeli);
        txtinputramz= v.findViewById(R.id.txtinputramz);
        chkremain= v.findViewById(R.id.chkremain);


        mRelgroupcaptcha = v.findViewById(R.id.relgroupcaptcha);
        khalafiWebView = v.findViewById(R.id.webviewkhalafi);
        mImgcaptcha = v.findViewById(R.id.imgcaptcha);
        webvwfather = v.findViewById(R.id.webvwfather);
        mCaptchainput = v.findViewById(R.id.captchainput);
        mBtnsubmit = v.findViewById(R.id.btnsubmit);
        mRelshomarekhodro = v.findViewById(R.id.relshomarekhodro);
        mKartmashininp = v.findViewById(R.id.kartmashininp);
        mBtnfiresite = v.findViewById(R.id.btnfiresite);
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
        btnnocaptcha1 = v.findViewById(R.id.btnnocaptcha1);
        btnnocaptcha2 = v.findViewById(R.id.btnnocaptcha2);
        header= v.findViewById(R.id.header);
        nomreBtnManage();
        header= v.findViewById(R.id.header);
        //header.append(" روش اول");
        help = v.findViewById(R.id.help);
        PelakyabConstants.overrideFonts(v, "fonts/sahel.ttf");

        scrve = v.findViewById(R.id.scrve);
        scrve.scrollTo(0,0);
        if(isNomre)
            mKartmashininp.setText(nomoreId);
        khalafiWebView.setAlpha(0f);
        khalafiWebView.setBackgroundColor(Color.TRANSPARENT);
        khalafiWebView.getSettings().setCacheMode(WebSettings.LOAD_NO_CACHE);
        khalafiWebView.getSettings().setJavaScriptEnabled(true);
        khalafiWebView.getSettings().setDomStorageEnabled(true);
        khalafiWebView.getSettings().setSupportZoom(true);
        khalafiWebView.getSettings().setUseWideViewPort(true);
        khalafiWebView.getSettings().setLoadWithOverviewMode(true);
        khalafiWebView.getSettings().setBuiltInZoomControls(true);
        khalafiWebView.clearHistory();
        khalafiWebView.clearCache(true);
//        khalafiWebView.setBackgroundColor(Color.WHITE);
        //khalafiWebView.getSettings().setUserAgentString("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/59.0.3071.115 Safari/537.36");
        //khalafiWebView.getSettings().setUserAgentString(getNewUserAgent());
        khalafiWebView.setWebViewClient(new WebViewClient());
        //khalafiWebView.setWebChromeClient(new WebChromeClient());
        //khalafiWebView.getSettings().setUserAgentString("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/74.0.3729.169 Safari/537.36");
        //khalafiWebView.addJavascriptInterface(new MyJavaScriptInterface(getActivity()), "HtmlViewer");
        //khalafiWebView.setBackgroundColor(Color.WHITE);

        btnretry.setOnClickListener(v16 -> {
            STEP=0;
            hideUiFromUser(0);

        });
        help.setOnClickListener(v14 -> PelakyabConstants.showKhalafiDialog(getActivity(), 2));

        /*****get barcode to preference*********/
        SharedPreferences pres = requireActivity().getSharedPreferences(
                PelakyabConstants.PACKAGE, Context.MODE_PRIVATE);
        String barcks = pres.getString("govahinmae", "");
        if(!barcks.isEmpty())
            mKartmashininp.setText(barcks);
        String codemelii = pres.getString("codmeli", "");
        String ramzsakhaa = pres.getString("ramzsakha", "");
        assert codemelii != null;
        if(!codemelii.equals("")) {
            codemeli.setText(codemelii);
            chkremain.setChecked(true);
        }
        assert ramzsakhaa != null;
        if(!ramzsakhaa.equals(""))
            ramzsakha.setText(ramzsakhaa);
        /****get barcode to preference*********/


        mBtnfiresite.setOnClickListener(v15 -> {
            if (mKartmashininp.getText().length() < 9) {
                txtinputkartmashin.setError(PelakyabConstants.setTypeface(getContext(), getString(R.string.govaginame9ragham), "fonts/vazir.ttf"));
            }else {
                //show sakha
                txtinputkartmashin.setError(null); // show error
                PelakyabConstants.hideKeyboardFromActivity(requireActivity());
                /*****save barcode to preference*********/
                pres.edit().putString("govahinmae", mKartmashininp.getText().toString()).apply();
                /*****save to preference*********/
                hideUiFromUser(5);
            }

        });

        mBtnfiresiteSakha.setOnClickListener(v12 -> {
            if (codemeli.getText().length() < 10) {
                txtinputcodmeli.setError(PelakyabConstants.setTypeface(requireContext(), getString(R.string.codemeli10ragham), "vazir.ttf"));
            }else if (ramzsakha.getText().length() < 1) {
                txtinputramz.setError(PelakyabConstants.setTypeface(requireContext(), getString(R.string.inputpassword), "vazir.ttf"));
            } else {

                txtinputcodmeli.setError(null); // show error
                txtinputramz.setError(null);
                if(chkremain.isChecked()) {
                    /*****save code meli and ramz sakha to preference*********/
                    pres.edit().putString("codmeli", codemeli.getText().toString()).apply();
                    pres.edit().putString("ramzsakha", ramzsakha.getText().toString()).apply();
                    /*****save to preference*********/
                }else{
                    /*****reset code meli and ramz sakha in preference*********/
                    pres.edit().putString("codmeli", "").apply();
                    pres.edit().putString("ramzsakha", "").apply();
                    /*****save to preference*********/
                }
                setProgressDialog(0);
                pupulateWebview();
                hideUiFromUser(8);
            }

        });
        btnsabtnamsakha.setOnClickListener(v12 -> {
            CustomTabsIntent.Builder customIntent = new CustomTabsIntent.Builder();
            String packageName = "com.android.chrome";
            customIntent.build().intent.setPackage(packageName);
            customIntent.build().launchUrl(requireActivity(), Uri.parse("https://sakha.epolice.ir/portal/login"));

            /*Intent intent=new Intent(Intent.ACTION_VIEW,Uri.parse("https://sakha.epolice.ir/portal/login"));
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);*/
        });
        forgotpasswordstext.setOnClickListener(v12 -> {
            CustomTabsIntent.Builder customIntent = new CustomTabsIntent.Builder();
            String packageName = "com.android.chrome";
            customIntent.build().intent.setPackage(packageName);
            customIntent.build().launchUrl(requireActivity(), Uri.parse("https://sakha.epolice.ir/portal/login"));

            /*Intent intent=new Intent(Intent.ACTION_VIEW,Uri.parse("https://sakha.epolice.ir/portal/login"));
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);*/
        });

        btngetcaptcha.setOnClickListener(v13 -> {

            setProgressDialog(0);
            STEP = 0;
            pupulateWebview();
            hideUiFromUser(8);

        });
        hideUiFromUser(0);
        mBtnsubmit.setOnClickListener(v14 -> {

            setProgressDialog(1);
            try {
                runNomremanfi();
            }catch (Exception e){
                e.printStackTrace();
                hideUiFromUser(0);
            }
        });


        /*btnSelectcar.setOnClickListener(v1 -> {
            FragmentManager fragmentManager = requireActivity().getSupportFragmentManager();
            Fragment fragment = new CarListFrg();
            FragmentTransaction transaction = fragmentManager.beginTransaction();
            transaction.setCustomAnimations(R.anim.push_up_in, R.anim.push_up_out);
            transaction.replace(R.id.frame_container, fragment, "NomreToCarList");
            SharedHelper.setBackFragName(requireContext(), "NomreManfiFrg1");
            getActivity().setTitle(R.string.cardetails);
            transaction.commit();
        });*/

        btnnomremanfisite.setOnClickListener(v20 -> {
            CustomTabsIntent.Builder customIntent = new CustomTabsIntent.Builder();
            String packageName = "com.android.chrome";
            customIntent.build().intent.setPackage(packageName);
            customIntent.build().launchUrl(requireActivity(), Uri.parse("https://service.rahvar120.ir/page/negativePoint-police"));
/*
            Intent intent=new Intent(Intent.ACTION_VIEW,Uri.parse("https://service.rahvar120.ir/page/negativePoint-police"));
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);*/
        });



    }
    private void runNomremanfi(){
        String Script="javascript:document.querySelector(\"input#username.required\").value = '" + PelakyabConstants.faToEn(codemeli.getText().toString()) + "';"+
                "javascript:document.querySelector(\"input#password.required\").value = '" + PelakyabConstants.faToEn(ramzsakha.getText().toString()) + "';"+
                "javascript:document.querySelector(\"input#answer.required\").value = '" + PelakyabConstants.faToEn(mCaptchainput.getText().toString()) + "';"+
                "javascript:document.querySelector(\"button#login-button\").click();";


        khalafiWebView.setWebViewClient(new WebViewClient() {
            @Override
            public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                // Handle the error
                errorcode = errorCode;
                Log.d("Error", "onReceivedError: "+errorcode+ description);
            }
            @Override
            public void onPageStarted(
                    WebView view, String url, Bitmap favicon) {
                super.onPageStarted(view, url, favicon);
            }

            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                view.loadUrl(url);
                return false;
            }

            @Override
            public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                return null;
            }
            @Override
            public void onPageFinished(WebView view, String url) {
                if(errorcode==-6){
                    closeAlterdialog();
                    PelakyabConstants.showMessageOKCancel(getContext(), getString(R.string.ErrorVPn),
                            (dialog, which) -> hideUiFromUser(0), null);
                    hideUiFromUser(0);
                }else if(url.contains("https://service.rahvar120.ir/page/negativePoint-police")){
                    Log.d("Finished", "its ok: ");
                    new Handler().postDelayed(() -> getAndExtractNomreData(), 7000);
                }else {
                    khalafiWebView.evaluateJavascript(
                            "(function() { return ('<html>'+document.getElementsByTagName('html')[0].innerHTML+'</html>'); })();",
                            html -> stepCheckError(html));
                }

            }
        });


        khalafiWebView.evaluateJavascript(Script, null);
        hideUiFromUser(8);

    }
    private void stepCheckError(String html) {
        String pureHtml = StringEscapeUtils.unescapeJson(html);
        if(pureHtml.contains("<div id=\"custom-error\"")){
            if(pureHtml.contains("نام کاربری (کدملی)/کلمه عبور صحیح نمی\u200Cباشد.")){
                hideUiFromUser(5);
                txtinputramz.setError(PelakyabConstants.setTypeface(requireContext(), "رمز عبور یا کد ملی اشتباه است.", "vazir.ttf"));
                txtinputcodmeli.setError(PelakyabConstants.setTypeface(requireContext(), "رمز عبور یا کد ملی اشتباه است.", "vazir.ttf"));
            }else if(pureHtml.contains("کد امنیتی صحیح نمی\u200Cباشد.")){
                hideUiFromUser(3);
            }/*else {
                Log.d("wrong captcha", "dadsa");
                closeAlterdialog();
                errorHappened();
            }*/
        }else if(pureHtml.contains("اختلال در ارتباط با سرور")){
            closeAlterdialog();
            errorHappened();
        }else if(pureHtml.contains("کاربر گرامی شما تنها قادر به استعلام تخلفات وسایل نقلیه خود")){

            errorKHaalafiKhod=false;
            if (getActivity()!=null) {
                getActivity().runOnUiThread(() -> PelakyabConstants.showMessageOKCancel(getContext(), getString(R.string.Faghatkhod),
                        (dialog, which) -> hideUiFromUser(0), null));
            }else{
                PelakyabConstants.showMessageOKCancel(getContext(), getString(R.string.Faghatkhod),
                        (dialog, which) -> hideUiFromUser(0), null);
            }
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
    public void getAndExtractNomreData(){
        String Script="javascript:document.querySelectorAll('div[data-component-id=\"10002\"]')[0].shadowRoot.querySelector('#carNo').value = '"+PelakyabConstants.faToEn(mKartmashininp.getText().toString())+"';"+
                "javascript:document.querySelectorAll('div[data-component-id=\"10002\"]')[0].shadowRoot.querySelector('#btn-search').click();";
        khalafiWebView.evaluateJavascript(Script, null);
        PelakyabConstants.showAdMobAdInterstitialAd(getActivity());
        hideUiFromUser(8);
        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            public void run() {
                khalafiWebView.evaluateJavascript("(function() { return ('<html>'+document.getElementsByTagName('html')[0].innerHTML+'</html>'); })();",
                        new ValueCallback<String>() {
                            @Override
                            public void onReceiveValue(String value) {

                                stepCheckError(value);
                                //khalafiWebView.evaluateJavascript("(function() { return ('<html>'+document.querySelectorAll('div[data-component-id=\"10003\"]')[0].shadowRoot.querySelector('div[class=\"table-container container\"]').querySelector('.row').innerHTML+'</html>'); })();",
                                khalafiWebView.evaluateJavascript("(function() { return (document.querySelectorAll('div[data-component-id=\"10002\"]')[0].shadowRoot.querySelector('div[id=\"tbl-container\"]').querySelector('table').innerHTML); })();",
                                        new ValueCallback<String>() {
                                            @Override
                                            public void onReceiveValue(String value) {
                                                if(errorKHaalafiKhod){
                                                    if (!value.equals("null")) {
                                                        stepTwo(value);
                                                    }
                                                }
                                            }
                                        });

                            }
                        });
            }
        }, 5500);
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
            CustomTabsIntent.Builder customIntent = new CustomTabsIntent.Builder();
            String packageName = "com.android.chrome";
            customIntent.build().intent.setPackage(packageName);
            customIntent.build().launchUrl(requireActivity(), Uri.parse("https://service.rahvar120.ir/page/negativePoint-police"));

        });

    }




    public interface OnFragmentInteractionListener {
        // TODO: Update argument type and name
        void onFragmentInteraction(Uri uri);
    }

    public void setProgressDialog(int getData) {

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
        if(getData==0)
            tvText.setText(PelakyabConstants.fromHtml("لطفا صبر کنید<br/> در حال برقراری ارتباط..."));
        else
            tvText.setText(PelakyabConstants.fromHtml("لطفا صبور باشید<br/>نرم افزار در حال دریافت<br/> اطلاعات است..."));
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
    void pupulateWebview() {
        fixWebViewDestroy();
        khalafiWebView.setWebViewClient(new WebViewClient() {
            @Override
            public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                // Handle the error
                errorcode = errorCode;
                Log.d("Error", "onReceivedError: "+errorcode+ description);
            }
            @Override
            public void onPageStarted(
                    WebView view, String url, Bitmap favicon) {
                super.onPageStarted(view, url, favicon);
                //loadingFinished = false;
                //SHOW LOADING IF IT ISNT ALREADY VISIBLE
            }
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                view.loadUrl(url);
                return false;
            }

            @Override
            public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                return null;
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                if(errorcode==-6){
                    closeAlterdialog();
                    PelakyabConstants.showMessageOKCancel(getContext(), getString(R.string.ErrorVPn),
                            (dialog, which) -> hideUiFromUser(0), null);
                    hideUiFromUser(0);
                }else if(url.contains("https://service.rahvar120.ir/page/negativePoint-police")){
                    Log.d("Finished", "its ok: ");
                    new Handler().postDelayed(() -> getAndExtractNomreData(), 8000);

                }else {
                    new Handler().postDelayed(new Runnable() {
                        public void run() {
                            try {
                                khalafiWebView.measure(View.MeasureSpec.makeMeasureSpec(
                                                View.MeasureSpec.UNSPECIFIED, View.MeasureSpec.UNSPECIFIED),
                                        View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED));
                                khalafiWebView.layout(0, 0, khalafiWebView.getMeasuredWidth(),
                                        khalafiWebView.getMeasuredHeight());
                                khalafiWebView.setDrawingCacheEnabled(true);
                                khalafiWebView.buildDrawingCache();
                                    /*newBitmap = Bitmap.createBitmap(khalafiWebView.getMeasuredWidth(),
                                        khalafiWebView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);*/
                                newBitmap = Bitmap.createBitmap(khalafiWebView.getMeasuredWidth(),
                                        khalafiWebView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);

                                Canvas canvas = new Canvas(newBitmap);
                                Paint paint = new Paint();
                                int height = newBitmap.getHeight();
                                canvas.drawBitmap(newBitmap, 0, height, paint);


                                khalafiWebView.draw(canvas);
                                Bitmap resizedBmp = createTrimmedBitmap(getCroppedBitmap(newBitmap));
                                if(resizedBmp!=null) {
                                    khalafiWebView.setDrawingCacheEnabled(false);
                                    stepOne(resizedBmp);
                                }else{
                                    errorDevice();
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                                errorDevice();
                            }
                        }
                    }, 1000);
                }

            }
        });
        String userAgent= getNewUserAgent();
        khalafiWebView.getSettings().setUserAgentString(userAgent);
        khalafiWebView.loadUrl("https://sakha.epolice.ir/portal/login?service=https://service.rahvar120.ir/service/single-sign-on/redirect2/negativePoint-police");
    }
    public void errorDevice(){

        closeAlterdialog();
        if (getActivity()!=null) {
            getActivity().runOnUiThread(() -> PelakyabConstants.showMessageOKCancel(getContext(), getString(R.string.ErrorDevice),
                    (dialog, which) -> hideUiFromUser(0), null));
        }else{
            PelakyabConstants.showMessageOKCancel(getContext(), getString(R.string.ErrorDevice),
                    (dialog, which) -> hideUiFromUser(0), null);
        }
    }
    public Bitmap getCroppedBitmap(Bitmap bitmap) {
        //Bitmap resizedBmp = Bitmap.createBitmap(newBitmap, 430, 554, 430-346, 620-554);

        int widthbitmap = bitmap.getWidth();
        int heightbitmap = bitmap.getHeight();
        Bitmap output = Bitmap.createBitmap(widthbitmap,
                heightbitmap, Bitmap.Config.ARGB_8888);

        Canvas canvas = new Canvas(output);

        final int color = 0xff424242;
        final Paint paint = new Paint();
        final Rect rect = new Rect(0, 0, widthbitmap, heightbitmap);

        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(color);
        // canvas.drawRoundRect(rectF, roundPx, roundPx, paint);
        /*canvas.drawCircle(bitmap.getWidth() / 2, bitmap.getHeight() / 2,
                bitmap.getWidth() / 2, paint);*/
        //canvas.drawRect(258,  1030, 668, 1170, paint);
        canvas.drawRect((widthbitmap/4)-40,  (heightbitmap/2)+90, (widthbitmap/2)+150, (heightbitmap/2)+270, paint);
        //canvas.drawRect(258,  1030, 668, 1170, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        //Bitmap _bmp = Bitmap.createScaledBitmap(output, 60, 60, false);
        //return _bmp;
        return output;
    }
    public static Bitmap createTrimmedBitmap(Bitmap bmp) {
        //if (Build.VERSION.SDK_INT > Build.VERSION_CODES.M) {
        int imgHeight = bmp.getHeight();
        int imgWidth  = bmp.getWidth();
        int smallX=0,largeX=imgWidth,smallY=0,largeY=imgHeight;
        int left=imgWidth,right=imgWidth,top=imgHeight,bottom=imgHeight;
        for(int i=0;i<imgWidth;i++)
        {
            for(int j=0;j<imgHeight;j++)
            {
                if(bmp.getPixel(i, j) == Color.BLACK ){
                    //if(bmp.getPixel(i, j) != Color.TRANSPARENT ){
                    if((i-smallX)<left){
                        left=(i-smallX);
                    }
                    if((largeX-i)<right)
                    {
                        right=(largeX-i);
                    }
                    if((j-smallY)<top)
                    {
                        top=(j-smallY);
                    }
                    if((largeY-j)<bottom)
                    {
                        bottom=(largeY-j);
                    }
                }
            }
        }
        bmp=Bitmap.createBitmap(bmp,left,top,imgWidth-left-right, imgHeight-top-bottom);

        return bmp;

    }
    public void fixWebViewDestroy(){
        if (PelakyabConstants.adview != null)
        {
            final ViewGroup viewGroup = (ViewGroup) PelakyabConstants.adview.getParent();
            if (viewGroup != null)
            {
                viewGroup.removeView(PelakyabConstants.adview);
            }
            PelakyabConstants.adview.destroy();

        }
    }
    public String getNewUserAgent(){
        Random r = new Random();
        int chrome = r.nextInt(99-90) + 90;
        int applewekit = r.nextInt(537-535) + 535;
        return "Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/"+applewekit+".36 (KHTML, like Gecko) Chrome/"+chrome+".0.4844.51 Safari/"+applewekit+".3`6";
    }
    @Override
    public void onDestroy() {
       /* if (PelakyabConstants.adview != null) {
            webvwfather.removeView(PelakyabConstants.adview);
            PelakyabConstants.adview.removeAllViews();
            PelakyabConstants.adview.destroy();
        }*/
        /*if (khalafiWebView != null)
            khalafiWebView.destroy();*/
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
        if (step != 0 && step != 8)
            closeAlterdialog();
        if (step == 0) {
            mRelshomarekhodro.setVisibility(View.VISIBLE);
            mRelgroupcaptcha.setVisibility(View.GONE);
            relcaptchawrong.setVisibility(View.GONE);
            relnofound.setVisibility(View.GONE);
            relsakha.setVisibility(View.GONE);
            khalafiWebView.loadUrl("");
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
            mRelshomarekhodro.setVisibility(View.GONE);
            relcaptchawrong.setVisibility(View.GONE);
            mRelgroupcaptcha.setVisibility(View.GONE);
            relnofound.setVisibility(View.VISIBLE);
            relsakha.setVisibility(View.GONE);
        } else if (step == 5) {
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
        //hideUserForm();
        if (getActivity()!=null) {
            getActivity().runOnUiThread(() -> PelakyabConstants.showMessageOKCancel(getContext(), getString(R.string.ErrorShologhi),
                    (dialog, which) -> hideUiFromUser(0), null));
        }else{
            PelakyabConstants.showMessageOKCancel(getContext(), getString(R.string.ErrorShologhi),
                    (dialog, which) -> hideUiFromUser(0), null);
        }
    }

    public void forbidHappend(){
        closeAlterdialog();
        STEP=0;
        //hideUserForm();
        PelakyabConstants.showMessageOKCancel(getContext() , "برای استفاده از امکانات سایت راهور فقط با آی پی ایران باید وارد شوید.در صورت استفاده از وی پی ان لطفا آنرا قطع کنید و در صورتی که استفاده نمی کنید چند ساعت بعد دوباره برای دریافت خلافی اقدام کنید.",
                (dialog, which) -> hideUiFromUser(0), null);
    }



    private void closeAlterdialog(){
        if (alterDialog!=null && alterDialog.isShowing()) {
            alterDialog.dismiss();
        }
    }
    private void stepOne(String html) {
        if(!html.equals("null") && !html.equals("") ) {
            String pureHtml = StringEscapeUtils.unescapeJson(html);
            String img = pureHtml;
            STEP++;
            try {
                String base64Image = img.split(",")[1];
                byte[] decodedString = Base64.decode(base64Image, Base64.DEFAULT);
                Bitmap decodedByte = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.length);
                getActivity().runOnUiThread(() -> {
                    Glide.with(getActivity()).load(decodedByte).listener(new RequestListener<Drawable>() {
                        @Override
                        public boolean onLoadFailed(@Nullable GlideException e, Object model, Target<Drawable> target, boolean isFirstResource) {

                            //mImgcaptcha.setImageDrawable(LoadImageFromWebOperations(finalImg));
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
                if(stepFirst==0) {
                    stepFirst++;
                    pupulateWebview();
                }
                else {
                    stepFirst = 0;
                    errorHappened();
                }
            }
            hideUiFromUser(1);
            return;
        }else{
            if(stepFirst==0) {
                stepFirst++;
                pupulateWebview();
            }
            else {
                stepFirst = 0;
                errorHappened();
            }
        }
    }

    private void stepOne(Bitmap bitmap) {
        mCaptchainput.setText("");
        try {
            requireActivity().runOnUiThread(() -> {
                Glide.with(requireActivity()).load(bitmap).listener(new RequestListener<Drawable>() {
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
            errorHappened();
        }
        hideUiFromUser(1);

    }
    @Override
    public void onSaveInstanceState( Bundle outState ) {

    }
    private void stepTwo(String html) {
        String pureHtml = StringEscapeUtils.unescapeJson(html);
        if(!pureHtml.contains(outOfServices) && !pureHtml.contains(errorconnecttion) && !pureHtml.contains(errorquery)) {
            if( !pureHtml.contains(wrongCap)) {
                if(!pureHtml.contains(pleaseWait)) {
                    //Document doc = Jsoup.parse(pureHtml);
                    NomreModel newNomre = new NomreModel();
                    // pureHtml.split("<td>");
                    if(pureHtml.contains("ثبت")){
                        newNomre.setTedadTakhalof("0");
                        newNomre.setTedadNomreManfi("0");
                    }else{
                        newNomre.setTedadTakhalof(pureHtml.split("<td>")[2].replaceAll("[^\\d.]", ""));
                        newNomre.setTedadNomreManfi(pureHtml.split("<td>")[3].replaceAll("[^\\d.]", ""));
                    }
                    //newNomre.setShomareGovahiname(doc.select("#itemDrop10659").text().replace("-", "0"));
                    newNomre.setShomareGovahiname(shGovahiname);
                    newNomre.setTarikhUpdateRahvar(updateTime);
                    newNomre.setTarikhZakhire(PelakyabConstants.getTimeAndDate(true));
                    Bundle bundle = new Bundle();
                    insertInNomre(newNomre);
                    ListNomreModel myList = new ListNomreModel();
                    myList.setNomre(newNomre);

                    bundle.putSerializable("arraylist", myList);

                    Fragment fragment = new NomreManfiListFrg();
                    fragment.setArguments(bundle);
                    FragmentManager fragmentManager = ((FragmentActivity) requireContext()).getSupportFragmentManager();
                    FragmentTransaction transaction = fragmentManager.beginTransaction();
                    transaction.setCustomAnimations(R.anim.push_up_in, R.anim.push_up_out);
                    transaction.replace(R.id.frame_container, fragment, "nomreFrg");
                    SharedHelper.setBackFragName(requireContext(), "NomreManfiFrg");
                    transaction.commit();
                    /*fragmentManager.beginTransaction()
                            .replace(R.id.frame_container, fragment, "nomreFrg").commit();*/
                    hideUiFromUser(1);

                }else{//please wait
                }
            }else{//wrong captcha
                STEP=0;
                hideUiFromUser(3);
            }
        }else{//error happend
            errorHappened();
        }
    }
}