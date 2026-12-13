package com.fcrasher.beast;

import android.app.Fragment;
import android.content.Context;
import android.graphics.Color;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.Button;

/**
 * Created by Alex on 14.03.2015.
 */
public class training_Fragment extends android.support.v4.app.Fragment {
    View rootview;
    private WebView mWebView;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        MainActivity activity = (MainActivity) getActivity();
        String myColor = activity.getMyData();
        rootview = inflater.inflate(R.layout.training_layout, container, false);
        mWebView = (WebView) rootview.findViewById(R.id.up_to_date);
        mWebView.loadDataWithBaseURL(null, getString(R.string.demo_training),
                "text/html", "UTF-8", null);
        mWebView.setBackgroundColor(Color.parseColor(myColor));
        mWebView.setLayerType(WebView.LAYER_TYPE_SOFTWARE, null);
        mWebView.setWebViewClient(new NoErrorWebViewClient());
        return rootview;



    }


}
