package com.progresswidget.app;
import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {
  private WebView w;
  @Override protected void onCreate(Bundle b) {
    super.onCreate(b);
    int bg = Color.parseColor("#0A0514");
    getWindow().setStatusBarColor(bg);
    getWindow().setNavigationBarColor(bg);
    w = new WebView(this);
    w.setBackgroundColor(bg);
    setContentView(w);
    WebSettings s = w.getSettings();
    s.setJavaScriptEnabled(true);
    s.setDomStorageEnabled(true);
    s.setAllowFileAccess(true);
    w.setWebViewClient(new WebViewClient());
    w.setWebChromeClient(new WebChromeClient());
    w.loadUrl("file:///android_asset/www/index.html");
  }
  @Override public void onBackPressed() {
    w.evaluateJavascript("window.pwBack?window.pwBack():false", r -> { if (!"true".equals(r)) finish(); });
  }
}
