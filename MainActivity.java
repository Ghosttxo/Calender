package com.calender.app;

import android.Manifest;
import android.content.pm.PackageManager;
import android.content.Intent;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.net.Uri;
import android.provider.Settings;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.JavascriptInterface;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
  private int top = 0, bottom = 0;

  @Override
  public void onCreate(Bundle saved) {
    super.onCreate(saved);
    DateIconReceiver.refreshAndSchedule(this);
    Window win = getWindow();
    boolean night = (getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES;
    int bg = night ? 0xFF141414 : 0xFFFBFAF8;
    win.getDecorView().setBackgroundColor(bg);
    getBridge().getWebView().setBackgroundColor(bg);
    android.webkit.WebSettings ws = getBridge().getWebView().getSettings();
    ws.setSupportZoom(false);
    ws.setBuiltInZoomControls(false);
    ws.setDisplayZoomControls(false);
    WindowCompat.setDecorFitsSystemWindows(win, false);
    win.setStatusBarColor(Color.TRANSPARENT);
    win.setNavigationBarColor(Color.TRANSPARENT);
    if (Build.VERSION.SDK_INT >= 28) {
      WindowManager.LayoutParams a = win.getAttributes();
      a.layoutInDisplayCutoutMode = WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES;
      win.setAttributes(a);
    }
    final float d = getResources().getDisplayMetrics().density;
    getBridge().getWebView().addJavascriptInterface(new Object() {
      @JavascriptInterface
      public String insets() { return (top / d) + "," + (bottom / d); }

      @JavascriptInterface
      public boolean requestNotifications() {
        if (Build.VERSION.SDK_INT < 33) return false;
        runOnUiThread(() -> {
          if (checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS}, 4102);
          }
        });
        return true;
      }

      @JavascriptInterface
      public void openNotificationSettings() {
        runOnUiThread(() -> {
          Intent intent = new Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS);
          intent.putExtra(Settings.EXTRA_APP_PACKAGE, getPackageName());
          startActivity(intent);
        });
      }


      @JavascriptInterface
      public void openSupportUpi() {
        runOnUiThread(() -> {
          Uri uri = Uri.parse("upi://pay?pa=nishanth7nishanth%40okicici&cu=INR&tn=Support%20Calender%20app");
          Intent intent = new Intent(Intent.ACTION_VIEW, uri);
          try {
            startActivity(Intent.createChooser(intent, "Support with UPI"));
          } catch (Exception e) {
            android.widget.Toast.makeText(MainActivity.this, "No UPI app found. Copy the UPI ID instead.", android.widget.Toast.LENGTH_LONG).show();
          }
        });
      }

      @JavascriptInterface
      public void copyText(String value) {
        if (value == null) return;
        runOnUiThread(() -> {
          ClipboardManager clipboard = (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
          if (clipboard != null) {
            clipboard.setPrimaryClip(ClipData.newPlainText("UPI ID", value));
            android.widget.Toast.makeText(MainActivity.this, "UPI ID copied", android.widget.Toast.LENGTH_SHORT).show();
          }
        });
      }

      @JavascriptInterface
      public void dark(final boolean dk) {
        runOnUiThread(new Runnable() {
          public void run() {
            WindowInsetsControllerCompat c = WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
            c.setAppearanceLightStatusBars(!dk);
            c.setAppearanceLightNavigationBars(!dk);
          }
        });
      }
    }, "AppInsets");
    ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (v, wi) -> {
      Insets s = wi.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
      top = s.top;
      bottom = s.bottom;
      getBridge().getWebView().post(() -> getBridge().getWebView().evaluateJavascript("window.__ins&&window.__ins()", null));
      return wi;
    });
  }
}
