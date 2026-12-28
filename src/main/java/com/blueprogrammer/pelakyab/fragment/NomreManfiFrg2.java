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
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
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
import java.util.Random;

/**
 * A simple {@link Fragment} subclass.
 * Activities that contain this com.blueprogrammer.khalafikhodro.fragment must implement the
 * {@link OnFragmentInteractionListener} interface
 * to handle interaction events.
 * Use the {@link NomreManfiFrg2#newInstance} factory method to
 * create an instance of this com.blueprogrammer.khalafikhodro.fragment.
 */
public class NomreManfiFrg2 extends Fragment {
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
    private String updateTime = "";
    private String shGovahiname = "";
    // TODO: Rename and change types of parameters
    private String nomoreId;
    private String mParam2;
    private AlertDialog alterDialog;
    private OnFragmentInteractionListener mListener;
    private RelativeLayout mRelgroupcaptcha, webvwfather;
    private WebView khalafiWebView;
    private ImageView mImgcaptcha;
    private ImageView help;
    private EditText mCaptchainput;
    private Button mBtnsubmit;
    private RelativeLayout mRelshomarekhodro;
    private EditText mKartmashininp;
    private Button mBtnfiresite;
    private RelativeLayout relcaptchawrong;
    private TextView txtcpatchawrong;
    private Button btngetcaptcha;
    private TextInputLayout txtinputkartmashin;
    private TextView headernotfound, headercaptcha;
    private TextView txtnotfound;
    private AppCompatButton btnretry, btnnomremanfisite;
    private AppCompatButton btnnocaptcha1, btnnocaptcha2;
    private RelativeLayout relnofound;
    private TextView header;
    private String mainUrl = PelakyabConstants.getKhalafiUrl(false);
    int stepFirst = 0;
    private ScrollView scrve;
    public NomreManfiFrg2() {
        // Required empty public constructor
    }


    public static NomreManfiFrg2 newInstance(String param1, String param2) {
        NomreManfiFrg2 fragment = new NomreManfiFrg2();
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
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.KITKAT) {
            try {
                ProviderInstaller.installIfNeeded(requireActivity());
            } catch (GooglePlayServicesRepairableException e) {
                // Fix it
            } catch (GooglePlayServicesNotAvailableException e) {
                // Skip it
            }
        }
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
        khalafiWebView.addJavascriptInterface(new MyJavaScriptInterface(getActivity()), "HtmlViewer");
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
        /****get barcode to preference*********/


        mBtnfiresite.setOnClickListener(v15 -> {
            if (mKartmashininp.getText().length() < 9) {
                txtinputkartmashin.setError(PelakyabConstants.setTypeface(getContext(), "شماره گواهی نامه بیشتر از 9 رقم است", "fonts/vazir.ttf"));
            }else {
                txtinputkartmashin.setError(null); // show error
                /*****save barcode to preference*********/
                pres.edit().putString("govahinmae", mKartmashininp.getText().toString()).apply();
                /*****save to preference*********/
                setProgressDialog();
                pupulateWebview();
                hideUiFromUser(8);
            }

        });
        btngetcaptcha.setOnClickListener(v13 -> {

            setProgressDialog();
            STEP = 0;
            pupulateWebview();
            hideUiFromUser(8);

        });
        hideUiFromUser(0);
        mBtnsubmit.setOnClickListener(v14 -> {
            setProgressDialog();
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
                SharedPreferences prefs = requireActivity().getSharedPreferences(
                        PelakyabConstants.PACKAGE, Context.MODE_PRIVATE);
                String time = prefs.getString("time", "0");
                if(time.equals("0")) {
                    prefs.edit().putString("time", sdf.format(new Date())).apply();
                    runNomremanfi();
                }
                else {
                    Date prevtime = sdf.parse(time);
                    Date nowDate = sdf.parse(sdf.format(new Date()));
                    if (nowDate.after(prevtime)) {
                        prefs.edit().putString("time", sdf.format(new Date())).apply();
                        runNomremanfi();
                    } else {
                        errorTime();
                    }
                }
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
            SharedHelper.setBackFragName(requireContext(), "NomreManfiFrg2");
            getActivity().setTitle(R.string.cardetails);
            transaction.commit();
        });*/

        btnnomremanfisite.setOnClickListener(v20 -> {
            Intent intent=new Intent(Intent.ACTION_VIEW,Uri.parse(mainUrl));
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
        });



    }
    private void runNomremanfi(){
        String script="javascript:document.querySelectorAll('div[data-component-id=\"10002\"]')[0].shadowRoot.querySelector('f-captcha[ service-name=\"nomreManfi\"]').shadowRoot.querySelector('.captcha-input').value = '" + PelakyabConstants.faToEn(mCaptchainput.getText().toString()) + "';"+
                "javascript:document.querySelectorAll('div[data-component-id=\"10002\"]')[0].shadowRoot.querySelector('f-captcha[ service-name=\"nomreManfi\"]').setAttribute('value', '" + PelakyabConstants.faToEn(mCaptchainput.getText().toString()) + "');"+
                "javascript:document.querySelectorAll('div[data-component-id=\"10002\"]')[0].shadowRoot.querySelector('#carNo').value = '" + PelakyabConstants.faToEn(mKartmashininp.getText().toString()) + "';"+
                "javascript:document.querySelectorAll('div[data-component-id=\"10002\"]')[0].shadowRoot.querySelector('#btn-search').click();";
        Handler handler = new Handler();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
            khalafiWebView.evaluateJavascript(script, null);
            hideUiFromUser(8);

            handler.postDelayed(new Runnable() {
                public void run() {
                    khalafiWebView.evaluateJavascript("(function() { return ('<html>'+document.getElementsByTagName('html')[0].innerHTML+'</html>'); })();",
                            new ValueCallback<String>() {
                                @Override
                                public void onReceiveValue(String value) {
                                    if (!value.equals("null") && !value.contains("واژه امنیتی")) {
                                        //stepTwo(value);
                                        //khalafiWebView.evaluateJavascript("(function() { return ('<html>'+document.querySelectorAll('div[data-component-id=\"10003\"]')[0].shadowRoot.querySelector('div[class=\"table-container container\"]').querySelector('.row').innerHTML+'</html>'); })();",
                                        khalafiWebView.evaluateJavascript("(function() { return (document.querySelectorAll('div[data-component-id=\"10002\"]')[0].shadowRoot.querySelector('.container').querySelector('#tbl-container tbody').innerHTML); })();",
                                                new ValueCallback<String>() {
                                                    @Override
                                                    public void onReceiveValue(String value) {
                                                        if (!value.equals("null")) {
                                                            stepTwo(value);
                                                        }else{
                                                            khalafiWebView.evaluateJavascript(
                                                                    "(function() { return ('<html>'+document.querySelector('#component-278d22f3-4cea-4838-9d31-6df5e8785c0e').shadowRoot.querySelector('.txt-404').innerHTML+'</html>'); })();",

                                                                    new ValueCallback<String>() {
                                                                        @Override
                                                                        public void onReceiveValue(String value) {
                                                                            if (!value.equals("null")) {
                                                                                hideUiFromUser(4);
                                                                            }else {
                                                                                errorHappened();
                                                                            }
                                                                        }
                                                                    });
                                                        }
                                                    }
                                                });
                                    }else{
                                        hideUiFromUser(3);
                                    }
                                }
                            });
                }
            }, 3000);
        } else {
            handler.postDelayed(new Runnable() {
                public void run() {
                    khalafiWebView.loadUrl(script);
                }
            }, 3000);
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
            Fragment openFrag = new NomreManfiFrg2();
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


    class MyJavaScriptInterface {
        private Context ctx;
        MyJavaScriptInterface(Context ctx) {
            this.ctx = ctx;
        }
        @JavascriptInterface
        public void showHTML(String html) {
            /*new AlertDialog.Builder(ctx).setTitle("HTML").setMessage(html)
                    .setPositiveButton(android.R.string.ok, null).setCancelable(false).create().show();*/
            if (STEP == 0) {
                stepOne(html);
            }else{
                stepTwo(html);
            }
        }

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
    void pupulateWebview() {
        fixWebViewDestroy();
        khalafiWebView.setWebViewClient(new WebViewClient() {
            @Override
            public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                // Handle the error
                int i = errorCode;
                Log.d("Error", "onReceivedError: "+i);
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
                /*if (!loadingFinished) {
                    redirects = true;
                }
                Log.d("Error", "onReceivedError: "+url);
                loadingFinished = false;*/
                view.loadUrl(url);
                return true;
            }

            @Override
            public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                return null;
            }

            @Override
            public void onPageFinished(WebView view, String url) {
               /* if (!redirects) {
                    loadingFinished = true;
                }
                if (loadingFinished && !redirects) {*/

                if(url.equals("about:blank")){}
                else {
                    if (!url.contains("deny.nrdc.ir/405.htm")) {
                        if (STEP == 0) {


                            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                                Handler handler = new Handler();
                                handler.postDelayed(new Runnable() {
                                    public void run() {
                                        khalafiWebView.evaluateJavascript(
                                                "(function() { return (document.querySelectorAll('div[data-component-id=\"10002\"]')[0].shadowRoot.querySelector('f-captcha[ service-name=\"nomreManfi\"]').img.src) })();",
                                                html -> stepOne(html));
                                    }
                                }, 4000);
                            } else{
                                //view.loadUrl("javascript:window.HtmlViewer.showHTML('<html>'+document.getElementsByTagName('html')[0].innerHTML+'</html>');");
                                view.loadUrl("javascript:window.HtmlViewer.showHTML('<html>'+document.querySelectorAll('div[data-component-id=\"10002\"]')[0].shadowRoot.querySelector('f-captcha[ service-name=\"nomreManfi\"]').img.src+'</html>');");
                            }

                        } else {
                            //STEP--;
                            //if (url.contains("pageid=2542") == true) {
                            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                                khalafiWebView.evaluateJavascript(
                                        "(function() { return ('<html>'+document.getElementsByTagName('html')[0].innerHTML+'</html>'); })();",
                                        html -> stepTwo(html));
                            } else {
                                view.loadUrl("javascript:window.HtmlViewer.showHTML('<html>'+document.getElementsByTagName('html')[0].innerHTML+'</html>');");
                                //hideUiFromUser(2);
                            }
                            //}
                        /*else {
                            hideUiFromUser(3);
                        }*/
                        }
                    } else {
                        forbidHappend();
                    }
                }
                /*}else {
                    redirects = false;
                }*/
            }
        });

        /*khalafiWebView.clearCache(true);
        khalafiWebView.clearFormData();
        khalafiWebView.clearHistory();
        khalafiWebView.clearSslPreferences();
        WebStorage.getInstance().deleteAllData();
        clearCookies(getContext());*/
        PelakyabConstants.deleteCache(getContext());
        //String userAgent= getNewUserAgent();
        khalafiWebView.getSettings().setUserAgentString("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/59.0.3071.115 Safari/537.36");
        khalafiWebView.loadUrl(mainUrl);
        //khalafiWebView.loadUrl(mainUrl+"?"+PelakyabConstants.randomString());
        //khalafiWebView.loadDataWithBaseURL(mainUrl, wholeDoc.html(), "text/html", "UTF-8", null);
        //khalafiWebView.loadDataWithBaseURL(mainUrl, els.html(), "text/html", "UTF-8", null);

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
        int chrome = r.nextInt(85-60) + 60;
        int applewekit = r.nextInt(537-520) + 520;
        return "Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/"+applewekit+".36 (KHTML, like Gecko) Chrome/"+chrome+".0.4103.61 Safari/"+applewekit+".36";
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
        if(step!=0 && step!=8)
            closeAlterdialog();
        if (step == 0) {
            mRelshomarekhodro.setVisibility(View.VISIBLE);
            mRelgroupcaptcha.setVisibility(View.GONE);
            relcaptchawrong.setVisibility(View.GONE);
            relnofound.setVisibility(View.GONE);
        } else if (step == 1) {
            mRelshomarekhodro.setVisibility(View.GONE);
            relcaptchawrong.setVisibility(View.GONE);
            mRelgroupcaptcha.setVisibility(View.VISIBLE);
            relnofound.setVisibility(View.GONE);
            mCaptchainput.setText("");

        } else if (step == 2) {
            //not used
            mRelshomarekhodro.setVisibility(View.GONE);
            relcaptchawrong.setVisibility(View.GONE);
            mRelgroupcaptcha.setVisibility(View.GONE);
            relnofound.setVisibility(View.GONE);
        } else if (step == 3) {
            mRelshomarekhodro.setVisibility(View.GONE);
            relcaptchawrong.setVisibility(View.VISIBLE);
            mRelgroupcaptcha.setVisibility(View.GONE);
            relnofound.setVisibility(View.GONE);
        } else if (step == 4) {
            mRelshomarekhodro.setVisibility(View.GONE);
            relcaptchawrong.setVisibility(View.GONE);
            mRelgroupcaptcha.setVisibility(View.GONE);
            relnofound.setVisibility(View.VISIBLE);
        } else {
            mRelshomarekhodro.setVisibility(View.GONE);
            relcaptchawrong.setVisibility(View.GONE);
            mRelgroupcaptcha.setVisibility(View.GONE);
            relnofound.setVisibility(View.GONE);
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
                    transaction.replace(R.id.frame_container, fragment, "nomreFrg1");
                    SharedHelper.setBackFragName(getContext(), "NomreManfiFrg2");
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