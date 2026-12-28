package com.blueprogrammer.pelakyab.fragment;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.blueprogrammer.pelakyab.R;
import com.blueprogrammer.utils.PelakyabConstants;

/**
 * A simple {@link Fragment} subclass.
 * Activities that contain this fragment must implement the
 * {@link OnFragmentInteractionListener} interface
 * to handle interaction events.
 * Use the {@link PayAvarezTemp#newInstance} factory method to
 * create an instance of this fragment.
 */
public class PayAvarezTemp extends Fragment {
    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";
    View rootViev;

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;


    private OnFragmentInteractionListener mListener;
    private FrameLayout ad;
    private WebView wbshowsite;
    private ProgressBar progressbar;
    private Button showsitebtn;
    private TextView txthioshdar;

    public PayAvarezTemp() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment PayAvarezTemp.
     */
    // TODO: Rename and change types and number of parameters
    public static PayAvarezTemp newInstance(String param1, String param2) {
        PayAvarezTemp fragment = new PayAvarezTemp();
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
        View v = inflater.inflate(R.layout.avarezii_xml, container, false);
        rootViev = v;
        PelakyabConstants.showAdMobAdBanner(getContext(), v, 0);
        //db = new DatabaseHelper(getContext());
        initView(v);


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
        ad = v.findViewById(R.id.ad);
        wbshowsite = v.findViewById(R.id.wbshowsite);
        progressbar = v.findViewById(R.id.progressbar);
        showsitebtn = v.findViewById(R.id.showsitebtn);
        txthioshdar = v.findViewById(R.id.txthioshdar);
        wbshowsite.clearHistory();
        wbshowsite.clearCache(true);
        wbshowsite.getSettings().setBuiltInZoomControls(true);
        wbshowsite.getSettings().setCacheMode(WebSettings.LOAD_NO_CACHE);
        wbshowsite.getSettings().setJavaScriptEnabled(true);
        //khalafiWebView.getSettings().setDomStorageEnabled(true);
        wbshowsite.getSettings().setSupportZoom(true);
        wbshowsite.getSettings().setUseWideViewPort(false);
        wbshowsite.getSettings().setDomStorageEnabled(true);
        wbshowsite.getSettings().setLoadWithOverviewMode(false);
        wbshowsite.setBackgroundColor(Color.WHITE);
        showsitebtn.setText(R.string.showavazrezsite);
        //wbshowsite.setUserAgentString("Mozilla/5.0 (Linux; U; Android 4.1.1; en-gb; Build/KLP) AppleWebKit/534.30 (KHTML, like Gecko) Version/4.0 Safari/534.30");
        wbshowsite.getSettings().setUserAgentString("Mozilla/5.0 (Linux; U; Android 4.1.1; en-gb; Build/KLP) AppleWebKit/534.30 (KHTML, like Gecko) Version/4.0 Safari/534.30");
        wbshowsite.setLayerType(View.LAYER_TYPE_SOFTWARE, null);
        wbshowsite.setWebViewClient(new WebViewClient());
        txthioshdar.setVisibility(View.GONE);
       /* txthioshdar
                .setText(PelakyabConstants.fromHtml("بزودی دریافت عوارضی با نسخه هوشمند جایگزین خواهد شد."));*/
       /* txthioshdar
                .setText(PelakyabConstants.fromHtml(""));*/
//        showsitebtn.setOnClickListener(v16 -> wbshowsite.loadUrl(PelakyabConstants.avareziUrl));
        showsitebtn.setOnClickListener(v1 -> {
            final ProgressDialog pd = new ProgressDialog(getActivity());
            wbshowsite.setWebChromeClient(new WebChromeClient() {
                public void onProgressChanged(WebView view, int progress) {
                    progressbar.setProgress(progress);

                    if (progress == 100)
                        requireActivity().setTitle(R.string.app_name);
                }
            });
            wbshowsite.setWebViewClient(new WebViewClient() {
                @Override
                public void onReceivedError(WebView view, int errorCode,
                                            String description, String failingUrl) { }
                @Override
                public boolean shouldOverrideUrlLoading(WebView view,
                        String url) {
                    progressbar.setProgress(0);
                    progressbar.setVisibility(View.VISIBLE);
                    view.loadUrl(url);
                    return true;
                }
                @Override
                public void onPageFinished(WebView view, String url) {
                    pd.dismiss();
                    //view.clearCache(true);
                    progressbar.setProgress(0);
                    // wbshowsite.loadUrl("javascript:window.HTMLOUT.showHTML('<head>'+document.getElementsByTagName('html')[0].innerHTML+'</head>');");
                }
            });
            if(!PelakyabConstants.cafebazar){
                wbshowsite.loadUrl(PelakyabConstants.avareziUrl);
                progressbar.setProgress(0);
                progressbar.setVisibility(View.VISIBLE);
                pd.setMessage(getString(R.string.pleasewaitt));
                pd.show();
            }else {
                Intent intent=new Intent(Intent.ACTION_VIEW, Uri.parse(PelakyabConstants.avareziUrl));
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                requireActivity().startActivity(intent);
            }
        });
        PelakyabConstants.overrideFonts(v, "fonts/sahel.ttf");
        final Animation anim = AnimationUtils.loadAnimation(getActivity(),
                android.R.anim.slide_out_right);
        anim.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {
            }

            @Override
            public void onAnimationEnd(Animation animation) {
                txthioshdar.setVisibility(View.GONE);

            }

            @Override
            public void onAnimationRepeat(Animation animation) {
            }
        });
        Handler handler = new Handler();
        handler.postDelayed(() -> {
            anim.setDuration(500);
            txthioshdar.startAnimation(anim);
        }, 10000);
    }


    public interface OnFragmentInteractionListener {
        // TODO: Update argument type and name
        void onFragmentInteraction(Uri uri);
    }
}
