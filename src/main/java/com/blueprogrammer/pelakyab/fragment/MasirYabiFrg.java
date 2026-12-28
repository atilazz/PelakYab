package com.blueprogrammer.pelakyab.fragment;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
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
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.AppCompatButton;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.blueprogrammer.pelakyab.BuildConfig;
import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.utils.PelakyabConstants;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.google.android.material.textfield.TextInputLayout;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.text.StringEscapeUtils;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;


public class MasirYabiFrg extends Fragment {
    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";
    private String outOfServices = "در حال حاضر این صفحه از سرویس دهی خارج شده است";
    private String notFound = "مسیری یافت نشد";
    private int masitStep = 0;
    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    private OnFragmentInteractionListener mListener;
    private WebView webviewMasir;
    private RelativeLayout relFirstMasir;
    private RelativeLayout relheader, relnofound, webvwfather;
    private TextView header;
    private LinearLayout selectlnl;
    private TextInputLayout txterormabdae;
    private EditText edtshahremabdae;
    private TextInputLayout txterormaghsad;
    private EditText edtshahremaghsad;
    private AppCompatButton btnfiresite, btnretry, btnagain;
    private AlertDialog alterDialog;
    private RelativeLayout relshowmasir;
    private TextView txtmasirdarkhasti;
    private TextView txttolmasir;
    private TextView txtzamansafar;
    private TextView txtshahrhayesafar;
    private Button btnersal;
    private ImageView imgroute;
    boolean loadingFinished = true;
    boolean  redirects = false;

    public MasirYabiFrg() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment MasirYabiFrg.
     */
    // TODO: Rename and change types and number of parameters
    public static MasirYabiFrg newInstance(String param1, String param2) {
        MasirYabiFrg fragment = new MasirYabiFrg();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.masir_yabi_frg, container, false);
        initView(v);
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
       /* if (context instanceof OnFragmentInteractionListener) {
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
    private void initView(View v) {
        webviewMasir = v.findViewById(R.id.webviewkhalafi);
        relFirstMasir = v.findViewById(R.id.relshomarekhodro);
        relheader = v.findViewById(R.id.relheader);
        header = v.findViewById(R.id.header);
        webvwfather = v.findViewById(R.id.webvwfather);
        selectlnl = v.findViewById(R.id.selectlnl);
        txterormabdae = v.findViewById(R.id.txterormabdae);
        edtshahremabdae = v.findViewById(R.id.edtshahremabdae);
        txterormaghsad = v.findViewById(R.id.txterormaghsad);
        edtshahremaghsad = v.findViewById(R.id.edtshahremaghsad);
        btnfiresite = v.findViewById(R.id.btnfiresite);
        btnretry = v.findViewById(R.id.btnretry);
        relnofound = v.findViewById(R.id.relnofound);
        relshowmasir = v.findViewById(R.id.relshowmasir);
        txtmasirdarkhasti = v.findViewById(R.id.txtmasirdarkhasti);
        txttolmasir = v.findViewById(R.id.txttolmasir);
        txtzamansafar = v.findViewById(R.id.txtzamansafar);
        txtshahrhayesafar = v.findViewById(R.id.txtshahrhayesafar);
        btnersal = v.findViewById(R.id.btnersal);
        btnagain = v.findViewById(R.id.btnagain);
        imgroute =  v.findViewById(R.id.imgroute);
        webviewMasir.clearHistory();
        webviewMasir.clearCache(true);
        webviewMasir.getSettings().setBuiltInZoomControls(true);
        webviewMasir.getSettings().setCacheMode(WebSettings.LOAD_NO_CACHE);
        webviewMasir.getSettings().setJavaScriptEnabled(true);
        //khalafiWebView.getSettings().setDomStorageEnabled(true);
        webviewMasir.setWebChromeClient(new WebChromeClient());
        webviewMasir.getSettings().setSupportZoom(true);
        webviewMasir.getSettings().setUseWideViewPort(false);
        webviewMasir.getSettings().setLoadWithOverviewMode(false);
        webviewMasir.addJavascriptInterface(new MyJavaScriptInterface(getActivity()), "HtmlViewer");
        webviewMasir.setBackgroundColor(Color.WHITE);
        btnfiresite.setOnClickListener(v14 -> {
            if (edtshahremabdae.getText().toString().equals("")) {
                txterormabdae.setError(PelakyabConstants.setTypeface(getContext(), "لطفا این فیلد را پر کنید", "vazir.ttf"));
            } else if (edtshahremaghsad.getText().toString().equals("")) {
                txterormaghsad.setError(PelakyabConstants.setTypeface(getContext(), "لطفا این فیلد را پر کنید", "vazir.ttf"));
            } else {
                txterormabdae.setError(null); // show error
                txterormaghsad.setError(null);
                setProgressDialog();
                pupulateWebview();
                hideUiFromUser(8);
            }
        });
        btnersal.setOnClickListener(v13 -> {
            String shareBody = txtmasirdarkhasti.getText()+"<br><br>"
                    +txttolmasir.getText().toString()+"<br><br>"
                    +txtzamansafar.getText().toString()+"<br><br>"
                    +txtshahrhayesafar.getText().toString()+"<br><br>"
                    +"بادانلود اپلیکیشن "
                    +"پلاک یاب و خلافی خودرو "
                    +" به آسانی از آخرین خلافی خودرو خود آگاه شوید.(همراه با امکانات کاربردی دیگر)"
                    +"<br><br>";
            if(PelakyabConstants.google)
                shareBody += "https://play.google.com/store/apps/details?id="+PelakyabConstants.PACKAGE;
            else if(PelakyabConstants.cafebazar)
                shareBody += "https://cafebazaar.ir/app/"+PelakyabConstants.PACKAGE;
            else if(PelakyabConstants.myket)
                shareBody += "https://myket.ir/app/"+PelakyabConstants.PACKAGE;
            Intent sharingIntent = new Intent(Intent.ACTION_SEND);
            sharingIntent.setType("text/html");
            sharingIntent.putExtra(Intent.EXTRA_SUBJECT, "مشخصات مسیر درخواستی");
            sharingIntent.putExtra(Intent.EXTRA_TEXT, PelakyabConstants.fromHtml(shareBody));
            getActivity().startActivity(Intent.createChooser(sharingIntent, "اشتراک گذاری توسط"));
        });

        btnretry.setOnClickListener(v12 -> hideUiFromUser(0));
        btnagain.setOnClickListener(v1 ->  reloadFrg());

        PelakyabConstants.overrideFonts(v, "fonts/vazir.ttf");
    }

    private void reloadFrg() {
        Fragment fragment = new MasirYabiFrg();
        FragmentManager fragmentManager = getActivity().getSupportFragmentManager();
        fragmentManager.beginTransaction()
                .replace(R.id.frame_container, fragment).commit();
    }

    class MyJavaScriptInterface {
        private Context ctx;
        MyJavaScriptInterface(Context ctx) {
            this.ctx = ctx;
        }
        @JavascriptInterface
        public void showHTML(String html) {
            stepOne(html);
        }
    }
    public interface OnFragmentInteractionListener {
        // TODO: Update argument type and name
        void onFragmentInteraction(Uri uri);
    }

    void pupulateWebview() {
        fixWebViewDestroy();
        webviewMasir.clearCache(true);
        webviewMasir.setWebViewClient(new WebViewClient() {
            @Override
            public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            }
            @Override
            public void onPageStarted(
                    WebView view, String url, Bitmap favicon) {
                super.onPageStarted(view, url, favicon);
                loadingFinished = false;
                //SHOW LOADING IF IT ISNT ALREADY VISIBLE
            }
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                if (!loadingFinished) {
                    redirects = true;
                }
                loadingFinished = false;
                view.loadUrl(url);
                return true;
            }
            @Override
            public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                return null;
            }
            @Override
            public void onPageFinished(WebView view, String url) {
                if (!redirects) {
                    loadingFinished = true;
                }
                if (loadingFinished && !redirects) {
                    if (url.equals(PelakyabConstants.masirYabi) ) {
                        //if (masitStep==0 ) {
                        masitStep = 1;
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                            webviewMasir.evaluateJavascript("javascript:document.getElementById('alertInstallAppCloseBtn').click();", null);
                            webviewMasir.evaluateJavascript("javascript:var x = document.getElementById('MainContent_routing1_txtStartCity').value = '" + edtshahremabdae.getText() + "';", null);
                            webviewMasir.evaluateJavascript("javascript:var x = document.getElementById('MainContent_routing1_txtEndCity').value = '" + edtshahremaghsad.getText() + "';", null);
                            webviewMasir.evaluateJavascript("javascript:document.getElementById('MainContent_routing1_btnSearch').click();", null);
                        } else {
                            webviewMasir.loadUrl("javascript:document.getElementById('alertInstallAppCloseBtn').click();");
                            webviewMasir.loadUrl("javascript:document.getElementById('MainContent_routing1_txtStartCity').value = '" + edtshahremabdae.getText().toString() + "';");
                            webviewMasir.loadUrl("javascript:document.getElementById('MainContent_routing1_txtEndCity').value = '" + edtshahremaghsad.getText().toString() + "';");
                            webviewMasir.loadUrl("javascript:document.getElementById('MainContent_routing1_btnSearch').click();");
                        }
                    } else if (masitStep == 1) {
                        masitStep = 2;
                        webviewMasir.loadUrl(url);
                    }else {
                        masitStep = 0;
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                            webviewMasir.evaluateJavascript(
                                    "(function() { return ('<html>'+document.getElementsByTagName('html')[0].innerHTML+'</html>'); })();",
                                    html -> stepOne(html));
                        } else {
                            view.loadUrl("javascript:window.HtmlViewer.showHTML('<html>'+document.getElementsByTagName('html')[0].innerHTML+'</html>');");
                        }
                    }
                } else {
                    redirects = false;
                }
            }
        });
        webviewMasir.loadUrl(PelakyabConstants.masirYabi);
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
    @Override
    public void onDestroy() {
        if (PelakyabConstants.adview != null) {
            webvwfather.removeView(PelakyabConstants.adview);
            PelakyabConstants.adview.removeAllViews();
            PelakyabConstants.adview.destroy();
        }
        super.onDestroy();
    }
    private void stepOne(String html) {
        if (!html.equals("null")) {
            String pureHtml = StringEscapeUtils.unescapeJson(html);
            if (!pureHtml.contains(notFound)) {
                String font="<font Color=#009191>";
                String endfont="</font>";
                Document doc = Jsoup.parse(pureHtml);
                String masirText = doc.select("#MainContent_routing1_lblResualt").text();
                if(!masirText.equals("")) {
                    final String imagero = doc.select("#MainContent_routing1_imageRoute").attr("src").replace("..", "http://www.141.ir");
                    String km = StringUtils.substringBetween(masirText, "طول مسیر :", "زمان سفر");
                    String zaman = StringUtils.substringBetween(masirText, "بدون ترافیک :", "که از شهرها");
                    String shahrha = StringUtils.substringAfter(masirText, "که از شهرها");

                    if(getActivity()!=null) {
                        getActivity().runOnUiThread(() -> {
                            //Picasso.get().setLoggingEnabled(true);
                            txtmasirdarkhasti.setText("مسیر درخواستی " + edtshahremabdae.getText().toString() + " به " + edtshahremaghsad.getText().toString());
                            txttolmasir.setText(PelakyabConstants.fromHtml("طول مسیر: " + font + km + endfont));
                            txtzamansafar.setText(PelakyabConstants.fromHtml("زمان سفر درشرایط بدون ترافیک : " + font + zaman + endfont));
                            txtshahrhayesafar.setText(PelakyabConstants.fromHtml("که از شهرهای" + font + shahrha.substring(1, shahrha.length() - 1) + endfont));

                            Glide.with(getActivity()).load(imagero).override(1200, 800).centerCrop().listener(new RequestListener<Drawable>() {
                                @Override
                                public boolean onLoadFailed(@Nullable GlideException e, Object model, Target<Drawable> target, boolean isFirstResource) {
                                    return false;
                                }
                                @Override
                                public boolean onResourceReady(Drawable resource, Object model, Target<Drawable> target, DataSource dataSource, boolean isFirstResource) {
                                    return false;
                                }
                            }).into(imgroute);
                        });
                    }else{
                        txtmasirdarkhasti.setText("مسیر درخواستی " + edtshahremabdae.getText().toString() + " به " + edtshahremaghsad.getText().toString());
                        txttolmasir.setText(PelakyabConstants.fromHtml("طول مسیر: " + font + km + endfont));
                        txtzamansafar.setText(PelakyabConstants.fromHtml("زمان سفر درشرایط بدون ترافیک : " + font + zaman + endfont));
                        txtshahrhayesafar.setText(PelakyabConstants.fromHtml("که از شهرهای" + font + shahrha.substring(1, shahrha.length() - 1) + endfont));
                        /*Picasso.get().load(imagero).resize(1200, 800)
                                .centerCrop().into(imgroute, new Callback() {
                            @Override
                            public void onSuccess() {}
                            @Override
                            public void onError(Exception e) {
                                errorHappened();
                            }
                        });*/
                        Glide.with(getActivity()).load(imagero).override(1200, 800).centerCrop().listener(new RequestListener<Drawable>() {
                            @Override
                            public boolean onLoadFailed(@Nullable GlideException e, Object model, Target<Drawable> target, boolean isFirstResource) {
                                return false;
                            }
                            @Override
                            public boolean onResourceReady(Drawable resource, Object model, Target<Drawable> target, DataSource dataSource, boolean isFirstResource) {
                                return false;
                            }
                        }).into(imgroute);
                    }
                    imgroute.setOnClickListener(v -> {

                        try {
                            Intent intent = new Intent();
                            intent.setAction(Intent.ACTION_VIEW);
                            intent.setDataAndType(Uri.parse(imagero), "image/*");
                            startActivity(intent);
                        }catch (Exception e){
                            Toast.makeText(getContext(), "مشکلی پیش آمده", Toast.LENGTH_SHORT).show();
                        }

                    });
                    closeAlterdialog();
                    hideUiFromUser(1);
                }else {
                    hideUiFromUser(2);
                }
            } else {
                hideUiFromUser(2);
            }

        } else {
            errorHappened();
        }
    }
    public void errorHappened() {
        try {
            closeAlterdialog();
        }catch (Exception eٍ){
            Toast.makeText(getContext(), "مشکلی پیش آمده", Toast.LENGTH_SHORT).show();
        }


        if(getActivity()!=null) {
            getActivity().runOnUiThread(() -> PelakyabConstants.showMessageOKCancel(getContext(), "در حال حاضر به علت شلوغی یا مشکل دیگری این صفحه از سرویس دهی خارج شده است لطفا زمان دیگری برای دریافت نتیجه اقدام کنید.",
                    (dialog, which) -> hideUiFromUser(0), null));
        }else{
            PelakyabConstants.showMessageOKCancel(getContext(), "در حال حاضر به علت شلوغی یا مشکل دیگری این صفحه از سرویس دهی خارج شده است لطفا زمان دیگری برای دریافت نتیجه اقدام کنید.",
                    (dialog, which) -> hideUiFromUser(0), null);
        }
    }
    private void closeAlterdialog() {
        if (alterDialog != null && alterDialog.isShowing()) {
            alterDialog.dismiss();
        }
    }
    void hideUiFromUser(final int step) {
        if(getActivity()!=null) {
            getActivity().runOnUiThread(() -> {
                PelakyabConstants.hideKeyboardFrom(getActivity());
                if (step != 0 && step != 8)
                    closeAlterdialog();
                if (step == 0) {
                    relFirstMasir.setVisibility(View.VISIBLE);
                    relnofound.setVisibility(View.GONE);
                    relshowmasir.setVisibility(View.GONE);
                } else if (step == 1) {
                    relFirstMasir.setVisibility(View.GONE);
                    relnofound.setVisibility(View.GONE);
                    relshowmasir.setVisibility(View.VISIBLE);
                } else if (step == 2) {
                    relFirstMasir.setVisibility(View.GONE);
                    relnofound.setVisibility(View.VISIBLE);
                    relshowmasir.setVisibility(View.GONE);
                }
            });
        }else{
            PelakyabConstants.hideKeyboardFrom(getActivity());
            if (step != 0 && step != 8)
                closeAlterdialog();
            if (step == 0) {
                relFirstMasir.setVisibility(View.VISIBLE);
                relnofound.setVisibility(View.GONE);
                relshowmasir.setVisibility(View.GONE);
            } else if (step == 1) {
                relFirstMasir.setVisibility(View.GONE);
                relnofound.setVisibility(View.GONE);
                relshowmasir.setVisibility(View.VISIBLE);
            } else if (step == 2) {
                relFirstMasir.setVisibility(View.GONE);
                relnofound.setVisibility(View.VISIBLE);
                relshowmasir.setVisibility(View.GONE);
            }
        }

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
        tvText.setText(PelakyabConstants.fromHtml(getString(R.string.pleasewait2)));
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



}
