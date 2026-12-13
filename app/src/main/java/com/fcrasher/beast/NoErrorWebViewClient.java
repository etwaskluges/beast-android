package com.fcrasher.beast;

import android.util.Log;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/**
 * Created by Alex on 25.05.2015.
 */
public class NoErrorWebViewClient extends WebViewClient {
    @Override

    public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {

        Log.e(String.valueOf(errorCode), description);


// API level 5: WebViewClient.ERROR_HOST_LOOKUP

        if (errorCode == -2) {

            String summary = "<html><body style='background: black;'><p style='color: red;font-size:26px;'>Keine Internetverbindung oder der Server ist zurzeit nicht erreichbar.</p></body></html>";       view.loadData(summary, "text/html", null);

            return;

        }



// Default behaviour

        super.onReceivedError(view, errorCode, description, failingUrl);

    }
}
