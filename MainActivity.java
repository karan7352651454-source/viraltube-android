package com.viraltube.app;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WebView webView = new WebView(this);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        webView.setWebViewClient(new WebViewClient());
        // IMPORTANT: Yahan apna Streamlit app ka URL daalo
        webView.loadUrl("https://viraltube-final-chgxvhsow9gwumn24jtfjf.streamlit.app");
        setContentView(webView);
    }
}
