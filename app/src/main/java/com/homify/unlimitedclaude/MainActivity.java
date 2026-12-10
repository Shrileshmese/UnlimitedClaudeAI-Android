package com.homify.unlimitedclaude;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.net.Uri;
import android.content.Intent;
import android.widget.FrameLayout;

public class MainActivity extends Activity {
    private WebView webView;
    private WebView popupWebView;
    private AlertDialog authDialog;

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(0xFF1A1A1A);
        getWindow().setNavigationBarColor(0xFF1A1A1A);
        webView = new WebView(this);
        setContentView(webView);
        configure(webView);
        webView.loadUrl("file:///android_asset/index.html");
    }

    private void configure(WebView view) {
        WebSettings s = view.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setDatabaseEnabled(true);
        s.setSupportMultipleWindows(true);
        s.setJavaScriptCanOpenWindowsAutomatically(true);
        s.setLoadWithOverviewMode(true);
        s.setUseWideViewPort(true);
        s.setAllowFileAccess(true);
        s.setAllowContentAccess(true);
        CookieManager.getInstance().setAcceptCookie(true);
        CookieManager.getInstance().setAcceptThirdPartyCookies(view, true);

        view.setWebViewClient(new WebViewClient() {
            @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest request) {
                Uri uri = request.getUrl();
                String scheme = uri.getScheme() == null ? "" : uri.getScheme();
                if (scheme.equals("http") || scheme.equals("https") || scheme.equals("about") || scheme.equals("file")) return false;
                try { startActivity(new Intent(Intent.ACTION_VIEW, uri)); } catch (Exception ignored) {}
                return true;
            }
        });
        view.setWebChromeClient(new WebChromeClient() {
            @Override public boolean onCreateWindow(WebView view, boolean isDialog, boolean isUserGesture, android.os.Message resultMsg) {
                showAuthPopup(resultMsg);
                return true;
            }
        });
    }

    private void showAuthPopup(android.os.Message resultMsg) {
        if (popupWebView != null) popupWebView.destroy();
        popupWebView = new WebView(this);
        configurePopup(popupWebView);
        WebView.WebViewTransport transport = (WebView.WebViewTransport) resultMsg.obj;
        transport.setWebView(popupWebView);
        resultMsg.sendToTarget();

        FrameLayout container = new FrameLayout(this);
        container.addView(popupWebView, new FrameLayout.LayoutParams(-1, -1));
        authDialog = new AlertDialog.Builder(this)
            .setTitle("Sign in / Authentication")
            .setView(container)
            .setNegativeButton("Close", (d, w) -> {
                if (popupWebView != null) { popupWebView.destroy(); popupWebView = null; }
            }).create();
        authDialog.setOnDismissListener(d -> {
            if (popupWebView != null) { popupWebView.destroy(); popupWebView = null; }
        });
        authDialog.show();
        authDialog.getWindow().setLayout(
            (int)(getResources().getDisplayMetrics().widthPixels * .96),
            (int)(getResources().getDisplayMetrics().heightPixels * .82)
        );
    }

    private void configurePopup(WebView view) {
        WebSettings s = view.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setJavaScriptCanOpenWindowsAutomatically(true);
        s.setSupportMultipleWindows(true);
        CookieManager.getInstance().setAcceptThirdPartyCookies(view, true);
        view.setWebViewClient(new WebViewClient());
        view.setWebChromeClient(new WebChromeClient());
    }

    @Override public void onBackPressed() {
        if (popupWebView != null && popupWebView.canGoBack()) { popupWebView.goBack(); return; }
        if (webView != null && webView.canGoBack()) { webView.goBack(); return; }
        super.onBackPressed();
    }

    @Override protected void onDestroy() {
        if (popupWebView != null) popupWebView.destroy();
        if (webView != null) webView.destroy();
        super.onDestroy();
    }
}
