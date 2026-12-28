package com.blueprogrammer.utils;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.text.Html;
import android.text.Spanned;
import android.text.method.ScrollingMovementMethod;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout.LayoutParams;
import android.widget.ScrollView;
import android.widget.TextView;

import com.blueprogrammer.pelakyab.R;


public class DialogForAll extends Dialog {


	Context con;
	public Button Yes, No;
	TextView confTitle, textconf;
	// ScrollView scrtextexit;
	public String fonts = "SKAMRNBD.TTF";

	public DialogForAll(Context context) {
		super(context);
		con = context;

		requestWindowFeature(Window.FEATURE_NO_TITLE);
		setContentView(R.layout.dialouque);


		if(Build.VERSION.SDK_INT < Build.VERSION_CODES.JELLY_BEAN) {
			this.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
		} else {
			this.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
		}

	  
	  /*DisplayMetrics metrics = con.getResources().getDisplayMetrics();
	  int width = metrics.widthPixels;
	  int height = metrics.heightPixels;
	  this.getWindow().setLayout((6 * width)/7, (6 * height)/2);*/

		//**************** Important  *********************************//
		//************Copy Font Directory to your project assets folder ***********************///
		Typeface face = Typeface.createFromAsset(this.getContext().getAssets(), "fonts/" + fonts + "");
		Yes = findViewById(R.id.btnokconfexit);
		No = findViewById(R.id.btnnoconfexit);
		confTitle = findViewById(R.id.hedearconfexit);
		textconf = findViewById(R.id.txtconfexit);
		// scrtextexit = (ScrollView) findViewById(R.id.scrtextexit);

		Yes.setTypeface(face);
		Yes.setTextSize((float) 24);
		No.setTypeface(face);
		No.setTextSize((float) 24);
		confTitle.setTypeface(face);
		confTitle.setTextSize((float) 28);
		confTitle.setText("");
		textconf.setTypeface(face);
		textconf.setTextSize((float) 20);
		textconf.setText("");


		Yes.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				dismiss();
			}
		});
		No.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				dismiss();
			}
		});

	}


	public void setForNew(String version, String information) {
		Yes.setText("گرفتم");
		No.setText("دانلود");
		String Str1 = "نسخه جديد " + version;
		confTitle.setText(fromHtml(Str1).toString());
		textconf.setText(fromHtml(information).toString());
		textconf.setTextSize((float) 24);
		textconf.setMovementMethod(new ScrollingMovementMethod());
		//scrtextexit.getLayoutParams().height = 240;
		// scrtextexit.requestLayout();
	}

	public void setForExit() {
		Yes.setText("بله");
		No.setText("خیر");
		textconf.setTextSize((float) 25);
		confTitle.setText("بستن برنامه");
		textconf.setText("آیا می خواهید خارج شوید؟");
		textconf.setLayoutParams(new ScrollView.LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT, Gravity.CENTER_VERTICAL));
		textconf.setGravity(Gravity.CENTER_VERTICAL);
		textconf.requestLayout();
		//scrtextexit.getLayoutParams().height = 100;
		//scrtextexit.requestLayout();
	}

	public void setCustom(String txtmatn, String txtheader) {
		No = findViewById(R.id.btnokconfexit);
		Yes = findViewById(R.id.btnnoconfexit);
		Yes.setText("باشه");
		No.setText("نمیخوام");
		confTitle.setText(fromHtml(txtheader).toString());
		textconf.setText(fromHtml(txtmatn).toString());
		textconf.setTextSize((float) 24);
		textconf.setMovementMethod(new ScrollingMovementMethod());
	}

	public static Spanned fromHtml(String text) {

		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
			return Html.fromHtml(text, Html.FROM_HTML_MODE_LEGACY);
		} else {
			return Html.fromHtml(text);


		}
	}
}