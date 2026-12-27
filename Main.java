package com.example.dmonly;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.*;
import android.content.Intent;
import android.net.Uri;
public class Main extends Activity {
  WebView w;
  ValueCallback<Uri[]> pick;
  protected void onCreate(Bundle b) {
    if ((getResources().getConfiguration().uiMode & 48) == 32) setTheme(android.R.style.Theme_DeviceDefault_NoActionBar);
    super.onCreate(b);
    w = new WebView(this);
    w.setFitsSystemWindows(true);
    w.getSettings().setJavaScriptEnabled(true);
    w.getSettings().setDomStorageEnabled(true);
    w.setWebChromeClient(new WebChromeClient() {
      public boolean onShowFileChooser(WebView v, ValueCallback<Uri[]> cb, FileChooserParams p) {
        if (pick != null) pick.onReceiveValue(null);
        pick = cb;
        try { startActivityForResult(p.createIntent(), 1); } catch (Exception e) { pick = null; return false; }
        return true;
      }
    });
    w.loadUrl("file:///android_asset/index.html");
    setContentView(w);
  }
  protected void onActivityResult(int q, int r, Intent i) {
    if (q == 1 && pick != null) { pick.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(r, i)); pick = null; }
  }
  public void onBackPressed() {
    w.evaluateJavascript("back()", new ValueCallback<String>() {
      public void onReceiveValue(String v) { if (!"true".equals(v)) finish(); }
    });
  }
}
