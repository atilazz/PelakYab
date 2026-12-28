package com.blueprogrammer.pelakyab.activity;

import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.utils.PelakyabConstants;

import java.io.Serializable;

public class PayActivity extends AppCompatActivity implements Serializable {

    private LinearLayout activityPurchase;
    private Toolbar toolbar;
    private ImageView ivFavIcon;
    private TextView txtaddress;
    private WebView webpardakht;
    private String shGhabz = "195236";
    private String shPardakht = "56393";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //this.requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.act_web);
        initView();
        PelakyabConstants.changeStatusBarColor(PayActivity.this, "#2F2F2F", true);
        shGhabz = getIntent().getStringExtra("ghabz");
        shPardakht = getIntent().getStringExtra("pardakht");





    }

    private void initView() {
        activityPurchase = findViewById(R.id.activity_purchase);
        toolbar = findViewById(R.id.toolbar);
        ivFavIcon = findViewById(R.id.iv_fav_icon);
        txtaddress = findViewById(R.id.txtaddress);
        webpardakht = findViewById(R.id.webpardakht);

        webpardakht.clearHistory();
        webpardakht.clearCache(true);
        webpardakht.getSettings().setBuiltInZoomControls(false);
        webpardakht.getSettings().setCacheMode(WebSettings.LOAD_NO_CACHE);
        webpardakht.getSettings().setJavaScriptEnabled(true);
        webpardakht.getSettings().setSupportZoom(true);
        webpardakht.getSettings().setUseWideViewPort(false);
        webpardakht.getSettings().setLoadWithOverviewMode(false);
        webpardakht.setBackgroundColor(Color.WHITE);
        webpardakht.setWebViewClient(new WebViewClient() {
            @Override
            public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                // Handle the error
            }

            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                view.loadUrl(url);
                return true;
            }

            @Override
            public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                return null;
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                ivFavIcon.setVisibility(View.VISIBLE);
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                    webpardakht.evaluateJavascript("javascript:document.getElementById('BillId').value = '" + shGhabz + "';", null);
                    webpardakht.evaluateJavascript("javascript:document.getElementById('PayId').value = '" + shPardakht + "';", null);
                    //khalafiWebView.evaluateJavascript("send();", null);
                } else {
                    webpardakht.loadUrl("javascript:document.getElementById('BillId').value = '" + shGhabz + "';");
                    webpardakht.loadUrl("javascript:document.getElementById('PayId').value = '" + shPardakht + "';");

                }

            }
        });
        webpardakht.loadUrl(PelakyabConstants.pardakhtUrl);
        txtaddress.setText(PelakyabConstants.pardakhtUrl);
    }
}
