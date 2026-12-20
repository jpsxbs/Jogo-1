package com.superspeed.adventure;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.view.View;
public class MainActivity extends Activity {
 @Override public void onCreate(Bundle b){super.onCreate(b);getWindow().getDecorView().setSystemUiVisibility(5894|1024|512|4096);
 WebView v=new WebView(this);v.setBackgroundColor(0xff101b35);WebSettings s=v.getSettings();s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);s.setAllowFileAccess(true);v.loadUrl("file:///android_asset/index.html");setContentView(v);}
 @Override public void onBackPressed(){super.onBackPressed();}
}