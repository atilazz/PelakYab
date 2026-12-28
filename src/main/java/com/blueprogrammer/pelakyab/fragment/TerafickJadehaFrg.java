package com.blueprogrammer.pelakyab.fragment;


import android.app.ProgressDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.utils.PelakyabConstants;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;




public class TerafickJadehaFrg extends Fragment {

    public String fonts="Far_Badr.ttf";
    WebView khalafiWebView;
    TextView txthioshdar;
    ProgressBar progressBar;
    /****** Variable Ads ************/
    Handler adadHandler;
    WebView  wv;
    /*******Enddd*********/
    InputStream stream = null;
    public TerafickJadehaFrg(){}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.khalafi_xml, container, false);

        InputMethodManager imm = (InputMethodManager)getActivity().getSystemService(
                Context.INPUT_METHOD_SERVICE);
        View v=getActivity().getCurrentFocus();
        if(v==null){
        }
        else{
            imm.hideSoftInputFromWindow(v.getWindowToken(), InputMethodManager.SHOW_FORCED);
        }
        Typeface face = Typeface.createFromAsset(getActivity().getAssets(), "fonts/"+fonts+"");
        wv = rootView.findViewById(R.id.blueprogrammerAds);
        txthioshdar = rootView.findViewById(R.id.txthioshdar);
        txthioshdar.setTextSize((float)16);
        txthioshdar.setTypeface(face);
        txthioshdar.setText(Html.fromHtml("کاربر گرامی اگر مشکلی در باز شدن سایت وجود داشت ربطی به برنامه پلاک یاب ندارد و از جانب سایت راهور می باشد."));


        PelakyabConstants.showAdMobAdBanner(getContext(), rootView, 0);
        //AdsActivity Mosi = new AdsActivity(getActivity());
        //Mosi.intialize(wv);
		/*Banner banner = new Banner(getActivity());
		FrameLayout layout = rootView.findViewById(R.id.ad);
		layout.addView(banner);
		adadHandler = new Handler();
		adadHandler.postDelayed(runnableads, 1000);*/

        //String newUA= "Mozilla/5.0 (X11; U; Linux i686; en-US; rv:1.9.0.4) Gecko/20100101 Firefox/4.0";

        khalafiWebView = rootView.findViewById(R.id.wbshowsite);
        progressBar = rootView.findViewById(R.id.progressbar);
        progressBar = rootView.findViewById(R.id.progressbar);
        WebSettings settings = khalafiWebView.getSettings();
        settings.setDefaultTextEncodingName("utf-8");
        settings.setJavaScriptEnabled(true);
        khalafiWebView.setInitialScale(1);
        //khalafiWebView.getSettings().setUseWideViewPort(true);
        if (android.os.Build.VERSION.SDK_INT < android.os.Build.VERSION_CODES.HONEYCOMB) {
            khalafiWebView.getSettings().setBuiltInZoomControls (true);
        }else{
            settings.setBuiltInZoomControls(true);
        }
        khalafiWebView.setWebChromeClient(new WebChromeClient());
        khalafiWebView.setWebViewClient(new WebViewClient());
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setUseWideViewPort(true);
        settings.setCacheMode(WebSettings.LOAD_DEFAULT);
        khalafiWebView.setBackgroundColor(Color.GRAY);
		/*if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP) {
			settings.setUserAgentString("Mozilla/5.0 (Linux; Android 5.1.1; Nexus 5 Build/LMY48B; wv) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/43.0.2357.65 Mobile Safari/537.36");
		}if (android.os.Build.VERSION_CODES.KITKAT < android.os.Build.VERSION.SDK_INT && android.os.Build.VERSION.SDK_INT< android.os.Build.VERSION_CODES.LOLLIPOP) {
			settings.setUserAgentString("Mozilla/5.0 (Linux; Android 4.4; Nexus 5 Build/_BuildID_) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/30.0.0.0 Mobile Safari/537.36");
		}else{
			settings.setUserAgentString("Mozilla/5.0 (Linux; U; Android 4.1.1; en-gb; Build/KLP) AppleWebKit/534.30 (KHTML, like Gecko) Version/4.0 Safari/534.30");
		}*/
        settings.setUserAgentString("Mozilla/5.0 (Android; Tablet; rv:20.0) Gecko/20.0 Firefox/20.0");
        khalafiWebView.getSettings().setUserAgentString("Mozilla/5.0 (Android; Tablet; rv:20.0) Gecko/20.0 Firefox/20.0");

        Button showsitebtn = rootView.findViewById(R.id.showsitebtn);
        showsitebtn.setTypeface(face);

        showsitebtn.setText("نمایش سایت استعلام خلافی");
        //khalafiWebView.addJavascriptInterface(new MyJavaScriptInterface(), "HTMLOUT");
        showsitebtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final ProgressDialog pd = new ProgressDialog(getActivity());
                khalafiWebView.setWebChromeClient(new WebChromeClient() {
                    public void onProgressChanged(WebView view, int progress)
                    {
                        progressBar.setProgress(progress);


                        if(progress == 100)
                            getActivity().setTitle(R.string.app_name);
                    }
                });

                khalafiWebView.setWebViewClient(new WebViewClient() {
                    @Override
                    public void onReceivedError(WebView view, int errorCode, String description, String failingUrl)
                    {
                        // Handle the error
                    }

                    @Override
                    public boolean shouldOverrideUrlLoading(WebView view, String url)
                    {
                        progressBar.setProgress(0);
                        progressBar.setVisibility(View.VISIBLE);
                        view.loadUrl(url);
                        return true;
                    }
                    @Override
                    public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                        if(url.contains("bootstrap-rtl.css") || url.contains("theme.css")){
                            String mimeType = "image/png";
                            String encoding = "";


                            WebResourceResponse response =
                                    new WebResourceResponse(mimeType, encoding, stream);

                            return response;
                        }

                        return null;
                    }
                    @Override
                    public void onPageFinished(WebView view, String url) {
                        pd.dismiss();
                        //view.clearCache(true);
                        progressBar.setProgress(0);
                        //khalafiWebView.loadUrl("javascript:window.HTMLOUT.showHTML('<head>'+document.getElementsByTagName('html')[0].innerHTML+'</head>');");
                    }


                });
                khalafiWebView.loadUrl("http://estelam.rahvar120.ir/?siteid=1&fkeyid=&siteid=1&pageid=2540");
                progressBar.setProgress(0);
                progressBar.setVisibility(View.VISIBLE);
                //khalafiWebView.loadUrl("file:///android_asset/old.html");
                //new RetrieveSiteData().execute("http://estelam.rahvar120.ir/?siteid=1&fkeyid=&siteid=1&pageid=2540");
                pd.setMessage(getString(R.string.pleasewaitt));
                pd.show();
                //khalafiWebView.loadData("http://rahvar120.ir/?siteid=1&pageid=437", "text/html", "utf-8");
            }
        });




        final SharedPreferences preferences = getActivity().getSharedPreferences("PelakYabPref", 0);
        int help = preferences.getInt("HelpEstelamKhalafi1", 0);
		/*if(help==0){
			ShowTipsView showtips = new ShowTipsBuilder(getActivity())
	 	    .setTarget(showsitebtn)
	 	    .setTitle("نکات")
	 	    .setTitleColor(Color.parseColor("#ff5854"))
	 	    .setDescription("برای دیدن خلافی روی این دکمه کلیک کنید و اگر سایت راهور مشکلی نداشته باشد و اینترنت شما فعال باشد سایت برای شما باز شده و می توانید خلافی خود را دریافت کنید. <font Color='#73cb21'>اگرمشکلی در باز شدن صفحه وجود داشت یعنی مشکل از جانب سایت راهور است و ربطی به برنامه پلاک یاب ندارد. </font>")
	 	    .setDelay(400)
	 	    .setButtonTitle("گرفتم")
	 	    .setTypeface(face)
	 	    .setType(1)
	 	    .build();
	 		 showtips.show(getActivity());
	 		 showtips.setCallback(new ShowTipsViewInterface(){
		 		    @Override
		 		    public void gotItClicked() {
		 		    //Lunch new showtip

		 		    	Editor editor	= preferences.edit();
		 		  		 editor.putInt("HelpEstelamKhalafi1", 1);
		 		  		 editor.commit();
		 		    }
		 		});


		}*/



        final Animation anim = AnimationUtils.loadAnimation(getActivity(), android.R.anim.slide_out_right);
        anim.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {}

            @Override
            public void onAnimationEnd(Animation animation) {
                txthioshdar.setVisibility(View.GONE);

            }
            @Override
            public void onAnimationRepeat(Animation animation) {
            }
        });
        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            public void run() {
                anim.setDuration(500);
                txthioshdar.startAnimation(anim );

            }
        }, 10000); //time in millis


        return rootView;
    }

    private Runnable runnableadss = new Runnable() {
        @Override
        public void run() {
            /* do what you need to do */
			   /*if(AdsActivity.adad == 1){
					//Adad.setDisabled(false);

					Adad.enableBannerAds();
				}else{
					//Adad.setDisabled(true);
					Adad.disableBannerAds();
				}
			   adadHandler.postDelayed(runnableads, 1000);*/
        }
    };
    public class RetrieveSiteData extends AsyncTask<String, Void, String> {
        @Override
        protected String doInBackground(String... urls) {
            final StringBuilder builder = new StringBuilder(100000);
            final String mime = "text/html";
            final String encoding = "utf-8";

            for (String url : urls) {

                try {
                    URL urlls = new URL(url);
                    URLConnection conn = urlls.openConnection();
                    conn.setDoOutput(true); // Triggers POST.
                    conn.setDoInput(true);
                    conn.setRequestProperty("Accept-Charset", encoding);
                    // Get the response
                    BufferedReader rd = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                    String line = "";
                    while ((line = rd.readLine()) != null) {
                        line=line.replaceAll("bootstrap-rtl.css", "");
                        line=line.replaceAll("theme.css", "");

                        builder.append(line);
                    }

                    khalafiWebView.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            khalafiWebView.loadDataWithBaseURL("http://estelam.rahvar120.ir/?siteid=1&fkeyid=&siteid=1&pageid=2540", builder.toString(), mime, encoding, null);
                            progressBar.setProgress(0);
                            progressBar.setVisibility(View.VISIBLE);
                        }
                    }, 100);

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            return builder.toString();
        }
    }
}
