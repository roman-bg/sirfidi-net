package bg.syrphid.atlas;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import java.util.Locale;

import en.syrphid.atlas.R;

public class MainActivity extends Activity {

    private WebView webView;
    private ImageView splashImage;

    private boolean pageLoaded = false;
    private boolean minimumTimePassed = false;

    private final Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setFlags(
            WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON,
            WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON
        );

        FrameLayout layout = new FrameLayout(this);

        // WebView — оригиналните настройки са запазени
        webView = new WebView(this);
        webView.setOverScrollMode(View.OVER_SCROLL_NEVER);

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(true);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setSupportZoom(true);

        // Splash Screen изображение
        splashImage = new ImageView(this);
        splashImage.setImageResource(R.drawable.splash_screen);
        splashImage.setScaleType(ImageView.ScaleType.CENTER_CROP);
        splashImage.setBackgroundColor(0xFFEBF6C6);

        // Скриване след зареждане и минимум 3 секунди
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);

                pageLoaded = true;
                hideSplashIfReady();
            }
        });

        webView.setWebChromeClient(new WebChromeClient());

        // WebView на заден план
        layout.addView(
            webView,
            new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
            )
        );

        // Splash Screen върху WebView
        layout.addView(
            splashImage,
            new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
            )
        );

        setContentView(layout);

        // Минимално време за показване на Splash Screen
        handler.postDelayed(() -> {
            minimumTimePassed = true;
            hideSplashIfReady();
        }, 3000);

        // Автоматичен избор на език според телефона
        String language = Locale.getDefault().getLanguage();

        String indexFile;
        if ("bg".equals(language)) {
            indexFile = "index_bg.html";
        } else {
            indexFile = "index_en.html";
        }

        webView.loadUrl("file:///android_asset/" + indexFile);
    }

    private void hideSplashIfReady() {
        if (pageLoaded && minimumTimePassed && splashImage != null) {
            splashImage.setVisibility(View.GONE);
        }
    }

    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacksAndMessages(null);

        if (webView != null) {
            webView.destroy();
            webView = null;
        }

        super.onDestroy();
    }
}
