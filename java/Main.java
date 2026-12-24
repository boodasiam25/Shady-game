package com.shady.game;
import android.app.Activity;import android.os.Bundle;import android.webkit.WebView;
public class Main extends Activity{protected void onCreate(Bundle b){super.onCreate(b);WebView w=new WebView(this);w.getSettings().setJavaScriptEnabled(true);w.getSettings().setDomStorageEnabled(true);getWindow().getDecorView().setSystemUiVisibility(5894);w.loadUrl("file:///android_asset/index.html");setContentView(w);}}
