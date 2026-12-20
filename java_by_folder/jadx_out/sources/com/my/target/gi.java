package com.my.target;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import java.net.URI;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class gi extends LinearLayout {
    public static final int kA = io.fi();
    public static final int kB = io.fi();
    private final ImageButton kC;
    private final LinearLayout kD;
    private final TextView kE;
    private final TextView kF;
    private final FrameLayout kG;
    private final View kH;
    private final FrameLayout kI;
    private final ImageButton kJ;
    private final RelativeLayout kK;
    private final fs kL;
    private b kM;
    private final ProgressBar progressBar;
    private final io uiUtils;

    class a implements View.OnClickListener {
        private a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view == gi.this.kC) {
                if (gi.this.kM != null) {
                    gi.this.kM.p();
                }
            } else if (view == gi.this.kJ) {
                gi.this.ei();
            }
        }
    }

    public interface b {
        void p();
    }

    public gi(Context context) {
        super(context);
        this.kK = new RelativeLayout(context);
        this.kL = new fs(context);
        this.kC = new ImageButton(context);
        this.kD = new LinearLayout(context);
        this.kE = new TextView(context);
        this.kF = new TextView(context);
        this.kG = new FrameLayout(context);
        this.kI = new FrameLayout(context);
        this.kJ = new ImageButton(context);
        this.progressBar = new ProgressBar(context, null, android.R.attr.progressBarStyleHorizontal);
        this.kH = new View(context);
        this.uiUtils = io.ae(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String ab(String str) {
        try {
            URI uri = new URI(str);
            return uri.getScheme() + "://" + uri.getHost();
        } catch (Throwable th) {
            th.printStackTrace();
            return str;
        }
    }

    private void eh() {
        setOrientation(1);
        setGravity(16);
        a aVar = new a();
        this.kL.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        TypedValue typedValue = new TypedValue();
        int iL = this.uiUtils.L(50);
        if (getContext().getTheme().resolveAttribute(android.R.attr.actionBarSize, typedValue, true)) {
            iL = TypedValue.complexToDimensionPixelSize(typedValue.data, getResources().getDisplayMetrics());
        }
        this.kK.setLayoutParams(new LinearLayout.LayoutParams(-1, iL));
        this.kG.setLayoutParams(new LinearLayout.LayoutParams(iL, iL));
        this.kG.setId(kA);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        this.kC.setLayoutParams(layoutParams);
        this.kC.setImageBitmap(fh.c(iL / 4, this.uiUtils.L(2)));
        this.kC.setContentDescription("Close");
        this.kC.setOnClickListener(aVar);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iL, iL);
        layoutParams2.addRule(Build.VERSION.SDK_INT >= 18 ? 21 : 11);
        this.kI.setLayoutParams(layoutParams2);
        this.kI.setId(kB);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams3.gravity = 17;
        this.kJ.setLayoutParams(layoutParams3);
        this.kJ.setImageBitmap(fh.O(getContext()));
        this.kJ.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.kJ.setContentDescription("Open outside");
        this.kJ.setOnClickListener(aVar);
        io.a(this.kC, 0, -3355444);
        io.a(this.kJ, 0, -3355444);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(15, -1);
        layoutParams4.addRule(1, kA);
        layoutParams4.addRule(0, kB);
        this.kD.setLayoutParams(layoutParams4);
        this.kD.setOrientation(1);
        this.kD.setPadding(this.uiUtils.L(4), this.uiUtils.L(4), this.uiUtils.L(4), this.uiUtils.L(4));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        this.kF.setVisibility(8);
        this.kF.setLayoutParams(layoutParams5);
        this.kF.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        this.kF.setTextSize(2, 18.0f);
        this.kF.setSingleLine();
        this.kF.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        this.kE.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.kE.setSingleLine();
        this.kE.setTextSize(2, 12.0f);
        this.kE.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        ClipDrawable clipDrawable = new ClipDrawable(new ColorDrawable(-16537100), GravityCompat.START, 1);
        ColorDrawable colorDrawable = new ColorDrawable(-1968642);
        LayerDrawable layerDrawable = (LayerDrawable) this.progressBar.getProgressDrawable();
        layerDrawable.setDrawableByLayerId(android.R.id.background, colorDrawable);
        layerDrawable.setDrawableByLayerId(android.R.id.progress, clipDrawable);
        this.progressBar.setProgressDrawable(layerDrawable);
        this.progressBar.setLayoutParams(new LinearLayout.LayoutParams(-1, this.uiUtils.L(2)));
        this.progressBar.setProgress(0);
        this.kD.addView(this.kF);
        this.kD.addView(this.kE);
        this.kG.addView(this.kC);
        this.kI.addView(this.kJ);
        this.kK.addView(this.kG);
        this.kK.addView(this.kD);
        this.kK.addView(this.kI);
        addView(this.kK);
        this.kH.setBackgroundColor(-5592406);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, 1);
        this.kH.setVisibility(8);
        this.kH.setLayoutParams(layoutParams6);
        addView(this.progressBar);
        addView(this.kH);
        addView(this.kL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ei() {
        String url = this.kL.getUrl();
        if (TextUtils.isEmpty(url)) {
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
            if (!(getContext() instanceof Activity)) {
                intent.addFlags(268435456);
            }
            getContext().startActivity(intent);
        } catch (Throwable unused) {
            ae.a("unable to open url " + url);
        }
    }

    public boolean canGoBack() {
        return this.kL.canGoBack();
    }

    public void destroy() {
        this.kL.setWebChromeClient(null);
        this.kL.destroy();
    }

    public void dj() {
        WebSettings settings = this.kL.getSettings();
        if (settings != null) {
            settings.setJavaScriptEnabled(true);
            settings.setLoadWithOverviewMode(true);
            settings.setUseWideViewPort(true);
            settings.setBuiltInZoomControls(true);
            settings.setDisplayZoomControls(false);
            if (Build.VERSION.SDK_INT >= 16) {
                settings.setAllowFileAccessFromFileURLs(false);
                settings.setAllowUniversalAccessFromFileURLs(false);
            }
            settings.setDomStorageEnabled(true);
            settings.setAppCacheEnabled(true);
            settings.setAppCachePath(getContext().getCacheDir().getAbsolutePath());
        }
        this.kL.setWebViewClient(new WebViewClient() { // from class: com.my.target.gi.1
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                webView.loadUrl(str);
                gi.this.kE.setText(gi.this.ab(str));
                return true;
            }
        });
        this.kL.setWebChromeClient(new WebChromeClient() { // from class: com.my.target.gi.2
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                if (i < 100 && gi.this.progressBar.getVisibility() == 8) {
                    gi.this.progressBar.setVisibility(0);
                    gi.this.kH.setVisibility(8);
                }
                gi.this.progressBar.setProgress(i);
                if (i >= 100) {
                    gi.this.progressBar.setVisibility(8);
                    gi.this.kH.setVisibility(0);
                }
            }

            @Override // android.webkit.WebChromeClient
            public void onReceivedTitle(WebView webView, String str) {
                super.onReceivedTitle(webView, str);
                gi.this.kF.setText(webView.getTitle());
                gi.this.kF.setVisibility(0);
            }
        });
        eh();
    }

    public void goBack() {
        this.kL.goBack();
    }

    public void setListener(b bVar) {
        this.kM = bVar;
    }

    public void setUrl(String str) {
        this.kL.loadUrl(str);
        this.kE.setText(ab(str));
    }
}
