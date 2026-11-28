package com.rocketmotorteststand.Help;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.Button;

import com.rocketmotorteststand.ConsoleApplication;
import com.rocketmotorteststand.R;

import androidx.core.os.ConfigurationCompat;

import java.io.IOException;
import java.util.Arrays;
import java.util.Locale;

/**
 * @description: This read and display the html help file
 * @author: boris.dureau@neuf.fr
 **/

public class HelpActivity extends AppCompatActivity {
    Button btnDismiss;
    WebView webView;
    ConsoleApplication myBT;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //get the bluetooth Application pointer
        myBT = (ConsoleApplication) getApplication();

        // Choose the help page before creating the WebView: on some Android versions the
        // WebView initialisation resets the language of the activity resources
        Intent newint = getIntent();
        String FileName = newint.getStringExtra("help_file");
        if (FileName == null)
            FileName = "help";
        String helpFile = getHelpFileName(FileName);

        setContentView(R.layout.activity_help);
        webView = (WebView) findViewById(R.id.webView);

        WebSettings webSetting = webView.getSettings();

        webSetting.setBuiltInZoomControls(true);
        webSetting.setJavaScriptEnabled(true);

        webView.setWebViewClient(new WebViewClient());
       /* if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP)
            webView.getSettings().setMixedContentMode(WebSettings.MIXED_CONTENT_ALWAYS_ALLOW);
        webView.getSettings().setAllowFileAccess(true);*/

        webView.loadUrl("file:///android_asset/help/" + helpFile);

        btnDismiss = (Button) findViewById(R.id.butClose);
        btnDismiss.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();      //exit the help activity
            }
        });
    }

    /**
     * Returns the help file in the language used by the screens: the language forced in the
     * application settings, otherwise the phone language. The resources of the activity
     * already use that language (AppCompat per-app language). If the page has not been
     * translated in that language, the English page is used.
     */
    private String getHelpFileName(String baseName) {
        String lang = "";
        try {
            Locale locale = ConfigurationCompat.getLocales(getResources().getConfiguration()).get(0);
            if (locale != null)
                lang = locale.getLanguage();
        } catch (Exception e) {
            lang = "";
        }
        if (lang.isEmpty() || lang.equals("en"))
            return baseName + ".html";

        String localized = baseName + "_" + lang + ".html";
        try {
            String[] files = getAssets().list("help");
            if (files != null && Arrays.asList(files).contains(localized))
                return localized;
        } catch (IOException e) {
            // cannot list the assets: use the English page
        }
        return baseName + ".html";
    }

    private class WebViewClient extends android.webkit.WebViewClient {
        @Override
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            return super.shouldOverrideUrlLoading(view, url);
        }
    }
}
