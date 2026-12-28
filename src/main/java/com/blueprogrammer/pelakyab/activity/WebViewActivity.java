package com.blueprogrammer.pelakyab.activity;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;

import com.blueprogrammer.pelakyab.R;

public class WebViewActivity extends Activity {

	private WebView webView;

	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.webview);

		webView = findViewById(R.id.webView1);
		webView.getSettings().setJavaScriptEnabled(true);
		webView.getSettings().setDefaultTextEncodingName("utf-8");
		//webView.loadUrl("http://rahvar120.ir/?siteid=1&pageid=437");

		//String customHtml = "<html><body><h1>Hello, WebView</h1></body></html>";
		//webView.loadData(customHtml, "text/html", "UTF-8");

	}

}