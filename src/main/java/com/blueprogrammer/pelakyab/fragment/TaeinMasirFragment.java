package com.blueprogrammer.pelakyab.fragment;


import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.text.Html;
import android.util.Base64;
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

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;




public class TaeinMasirFragment extends Fragment {
	
	public String fonts="Far_Badr.ttf";
	WebView khalafiWebView;
	TextView txthioshdar;
	/****** Variable Ads ************/
	Handler adadHandler;
	WebView  wv;
	ProgressBar progressBar;
	ProgressDialog pd;
	/*******Enddd*********/
	
	InputStream stream = null;
	public TaeinMasirFragment(){}
	
	@Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState) {
 
        View rootView = inflater.inflate(R.layout.taeen_xml, container, false);
        
        InputMethodManager imm = (InputMethodManager)getActivity().getSystemService(
				Context.INPUT_METHOD_SERVICE);
		View v=getActivity().getCurrentFocus();
	    if(v==null){
	    }
	    else{
	    	imm.hideSoftInputFromWindow(v.getWindowToken(), InputMethodManager.HIDE_NOT_ALWAYS);
	    }
	    Typeface face = Typeface.createFromAsset(getActivity().getAssets(), "fonts/"+fonts+"");
        wv = rootView.findViewById(R.id.blueprogrammerAds);


		PelakyabConstants.showAdMobAdBanner(getContext(), rootView, 0);

	    txthioshdar = rootView.findViewById(R.id.txthioshdar);
	    progressBar = rootView.findViewById(R.id.progressbar);
	    txthioshdar.setTextSize((float)18);
	    txthioshdar.setTypeface(face);
	    txthioshdar.setText(Html.fromHtml("کاربرگرامي اگرمشکلي درباز شدن صفحه وجود داشت يا سايت بدرستي نمايش داده نمي شد،يا مشکلي در نمايش اطلاعات وجوداشت ،مشکل از جانب سايت  است و ارتباطي به برنامه پلاک ياب  پيدا نمي کند. مي توانيد ساعاتي بعد مراجعه کنيد."));
	
		//AdsActivity Mosi = new AdsActivity(getActivity());
		//Mosi.intialize(wv);
		/*Banner banner = new Banner(getActivity());
		FrameLayout layout = rootView.findViewById(R.id.ad);
		layout.addView(banner);
		adadHandler = new Handler();
		adadHandler.postDelayed(runnableads, 20000);
*/

        khalafiWebView = rootView.findViewById(R.id.wbshowsite);
		WebSettings settings = khalafiWebView.getSettings();
		settings.setDefaultTextEncodingName("utf-8");
		settings.setJavaScriptEnabled(true);
		khalafiWebView.setInitialScale(1);
		settings.setBuiltInZoomControls(true);
		//settings.setJavaScriptCanOpenWindowsAutomatically(true);
		
		khalafiWebView.clearCache(true);
		khalafiWebView.clearHistory();
		khalafiWebView.setWebViewClient(new WebViewClient());
		settings.setUseWideViewPort(true);
		settings.setCacheMode(WebSettings.LOAD_NO_CACHE);
		//settings.setAppCacheEnabled(false);
		khalafiWebView.setBackgroundColor(Color.GRAY);
		khalafiWebView.getSettings().setUserAgentString("Mozilla/5.0 (X11; U; Linux i686; en-US; rv:1.9.0.4) Gecko/20100101 Firefox/4.0");
		Button showsitebtn = rootView.findViewById(R.id.showsitebtn);
		showsitebtn.setTypeface(face);
		showsitebtn.setText("نمايش سايت مسيريابي بين دو شهر");
		
		try {
			stream =new ByteArrayInputStream("the string".getBytes("UTF-8"));
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		showsitebtn.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
				pd = new ProgressDialog(getActivity());
				khalafiWebView.setWebChromeClient(new WebChromeClient() {
		            public void onProgressChanged(WebView view, int progress)
		            {
		            	progressBar.setProgress(progress);
		                
		 
		               
		                	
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
		                if(url.contains("Blue-style.css")){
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
                        
                        
                        view.clearCache(true);
                        progressBar.setProgress(0);
                        super.onPageFinished(view, url);
                        //khalafiWebView.loadUrl("javascript:window.HTMLOUT.showHTML('<head>'+document.getElementsByTagName('html')[0].innerHTML+'</head>');"); 
                    }
		        });
				khalafiWebView.loadUrl("http://141.ir/Pages/AppPage_Route_Custom.aspx");
				//new RetrieveSiteData().execute("http://141.ir/Pages/AppPage_Route_Custom.aspx");
				progressBar.setProgress(0);
				progressBar.setVisibility(View.VISIBLE);
				pd.setMessage("لطفا صبر کنيد تا صفحه بارگزاري شود...");
				pd.show();
				
				//khalafiWebView.loadData("http://rahvar120.ir/?siteid=1&pageid=437", "text/html", "utf-8");
			}
		});
		
		final SharedPreferences preferences = getActivity().getSharedPreferences("PelakYabPref", 0);
		 int help = preferences.getInt("TaeinMasir", 0);
		/*if(help==0){
			ShowTipsView showtips = new ShowTipsBuilder(getActivity())
	 	    .setTarget(showsitebtn)
	 	    .setTitle("نکات")
	 	    .setTitleColor(Color.parseColor("#ff5854"))
	 	    .setDescription("براي ديدن مسير بين دوشهر کافيست در کادرهاي سايت نام دوشهر خود را وارد کنيد تا کوتاه ترين مسير براي شما نمايش داده شود. <font Color='#73cb21'>اگرمشکلي در باز شدن صفحه وجود داشت يعني مشکل از جانب سايت مسيريابي  است و ربطي به برنامه پلاک ياب ندارد. </font>")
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
		 		  		 editor.putInt("TaeinMasir", 1);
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
	@SuppressLint("InlinedApi")
	private void injectCSS() {
	    try {
	        InputStream inputStream = getActivity().getAssets().open("style.css");
	        byte[] buffer = new byte[inputStream.available()];
	        inputStream.read(buffer);
	        inputStream.close();
	        String encoded = Base64.encodeToString(buffer, Base64.NO_WRAP);
	        khalafiWebView.loadUrl("javascript:(function() {" +
	                "var parent = document.getElementsByTagName('head').item(0);" +
	                "var style = document.createElement('style');" +
	                "style.type = 'text/css';" +
	                // Tell the browser to BASE64-decode the string into your script !!!
	                "style.innerHTML = window.atob('" + encoded + "');" +
	                "parent.appendChild(style)" +
	                "})()");
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	private Runnable runnableads = new Runnable() {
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
			   adadHandler.postDelayed(runnableads, 20000);*/
		   }
		};
		
		public String getPackage(){
		    return getActivity().getApplicationContext().getPackageName();
			//return "com.blueprogrammer.pelakyab";
		}
	 
	/*public class RetrieveSiteData extends AsyncTask<String, Void, String> {
			@Override
			protected String doInBackground(String... urls) {
			    StringBuilder builder = new StringBuilder(100000);
			    String mime = "text/html";
			    String encoding = "utf-8";
			     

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
							line=line.replaceAll("Blue-style.css", "");
			            	//line=line.replaceAll("theme.css", "");
			            	//line=line.replaceAll("/includes/", "http://estelam.rahvar120.ir/includes/");
			            	//line=line.replaceAll(tp_native_simple_layout, "");

		                	builder.append(line);
		                }
//		                khalafiWebView.loadUrl(builder.toString());
		                
		                //khalafiWebView.loadDataWithBaseURL("http://estelam.rahvar120.ir", builder.toString(), mime, encoding, null);
						khalafiWebView.loadDataWithBaseURL("http://141.ir/Pages/AppPage_Route_Custom.aspx", builder.toString(), mime, encoding, null);
						progressBar.setProgress(0);
						progressBar.setVisibility(View.VISIBLE);
						


			        } catch (Exception e) {
			            e.printStackTrace();
			        }
			    }

			    return builder.toString();
			}
	}*/
		
		
}
