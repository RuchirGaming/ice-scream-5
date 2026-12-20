package com.fyber.inneractive.sdk.activities;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.fyber.inneractive.sdk.config.a.a.b;
import com.fyber.inneractive.sdk.config.enums.Orientation;
import com.fyber.inneractive.sdk.config.u;
import com.fyber.inneractive.sdk.e.c;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveAdSpotManager;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.h.n;
import com.fyber.inneractive.sdk.j.e;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.l;
import com.fyber.inneractive.sdk.util.m;
import com.fyber.inneractive.sdk.util.q;
import com.google.ads.mediation.inmobi.InMobiNetworkValues;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class InneractiveFullscreenAdActivity extends Activity implements c.a {
    public static final String EXTRA_KEY_SPOT_ID = "spotId";
    private ViewGroup b;
    private View c;
    private View d;
    private View e;
    private InneractiveAdSpot f;
    private c g;
    private int h = 0;
    private int i = 0;
    private int j = 0;
    boolean a = false;

    public interface FullScreenRendererProvider {
        c getFullscreenRenderer();
    }

    public interface OnInneractiveFullscreenAdDestroyListener {
        void onActivityDestroyed(InneractiveFullscreenAdActivity inneractiveFullscreenAdActivity);
    }

    public Context getContext() {
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        if (Build.VERSION.SDK_INT >= 19) {
            View decorView = getWindow().getDecorView();
            if ((decorView.getSystemUiVisibility() & 2) == 0) {
                decorView.setSystemUiVisibility(2818);
            }
            decorView.setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.fyber.inneractive.sdk.activities.InneractiveFullscreenAdActivity.3
                @Override // android.view.View.OnSystemUiVisibilityChangeListener
                public final void onSystemUiVisibilityChange(int i) {
                    if ((i & 2) == 0) {
                        m.a().postDelayed(new Runnable() { // from class: com.fyber.inneractive.sdk.activities.InneractiveFullscreenAdActivity.3.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                if (InneractiveFullscreenAdActivity.this.isFinishing()) {
                                    return;
                                }
                                InneractiveFullscreenAdActivity.this.a();
                            }
                        }, 3000L);
                    }
                }
            });
        }
    }

    protected void initWindowFeatures(c cVar) {
        requestWindowFeature(1);
        getWindow().addFlags(1024);
        getWindow().addFlags(128);
        if (Build.VERSION.SDK_INT >= 28) {
            getWindow().addFlags(2);
        }
        if (cVar != null && cVar.l_()) {
            setTheme(R.style.Theme.NoTitleBar.Fullscreen);
            if (Build.VERSION.SDK_INT >= 19) {
                requestWindowFeature(67108864);
                requestWindowFeature(134217728);
            }
            if (Build.VERSION.SDK_INT >= 21) {
                requestWindowFeature(Integer.MIN_VALUE);
            }
        }
        a();
        u uVarH = this.f.getAdContent().h();
        if (uVarH.g() != null) {
            Orientation orientationD = uVarH.g().d();
            setActivityOrientation(orientationD.allowOrientationChange, orientationD);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            a();
        }
    }

    @Override // com.fyber.inneractive.sdk.e.c.a
    public void setActivityOrientation(boolean z, Orientation orientation) {
        if (z && orientation.equals(Orientation.USER)) {
            setRequestedOrientation(13);
            return;
        }
        if (z && orientation.equals(Orientation.NONE)) {
            setRequestedOrientation(getRequestedOrientation());
            return;
        }
        if (orientation.equals(Orientation.LANDSCAPE)) {
            setRequestedOrientation(6);
            return;
        }
        if (orientation.equals(Orientation.PORTRAIT)) {
            setRequestedOrientation(7);
            return;
        }
        int i = getResources().getConfiguration().orientation;
        if (i == 1) {
            setRequestedOrientation(7);
        } else if (i == 2) {
            setRequestedOrientation(6);
        }
    }

    @Override // com.fyber.inneractive.sdk.e.c.a
    public boolean isCloseButtonDisplay() {
        return this.c.getVisibility() == 0;
    }

    @Override // com.fyber.inneractive.sdk.e.c.a
    public void destroy() {
        if (isFinishing() || this.b == null) {
            return;
        }
        finish();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            this.b = null;
        }
        InneractiveAdSpot inneractiveAdSpot = this.f;
        InneractiveUnitController selectedUnitController = inneractiveAdSpot != null ? inneractiveAdSpot.getSelectedUnitController() : null;
        if (selectedUnitController != null && (selectedUnitController instanceof OnInneractiveFullscreenAdDestroyListener)) {
            ((OnInneractiveFullscreenAdDestroyListener) selectedUnitController).onActivityDestroyed(this);
        }
        b();
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        if (isFinishing()) {
            b();
            return;
        }
        c cVar = this.g;
        if (cVar != null) {
            cVar.h();
        }
    }

    private void b() {
        c cVar = this.g;
        if (cVar != null) {
            cVar.j();
            this.g.destroy();
            this.g = null;
        }
    }

    @Override // com.fyber.inneractive.sdk.e.c.a
    public boolean wasDismissedByUser() {
        return this.a;
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        c cVar = this.g;
        if (cVar != null) {
            cVar.q();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.g != null) {
            if (configuration.orientation != this.h) {
                this.h = configuration.orientation;
                this.g.c_();
            } else {
                if (this.i == configuration.screenHeightDp && this.j == configuration.screenWidthDp) {
                    return;
                }
                this.i = configuration.screenHeightDp;
                this.j = configuration.screenWidthDp;
                this.g.c_();
            }
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        c cVar = this.g;
        if (cVar == null || !cVar.i()) {
            super.onBackPressed();
        }
    }

    @Override // com.fyber.inneractive.sdk.e.c.a
    public ViewGroup getLayout() {
        return this.b;
    }

    @Override // com.fyber.inneractive.sdk.e.c.a
    public void dismissAd(boolean z) {
        this.a = z;
        finish();
    }

    @Override // com.fyber.inneractive.sdk.e.c.a
    public void showCloseButton(boolean z, boolean z2) {
        if (z) {
            this.c.setAlpha(0.0f);
        }
        this.d.setBackgroundResource(com.fyber.inneractive.sdk.R.drawable.ia_round_overlay_bg_with_close);
        if (z2) {
            double dA = ((b) this.f.getAdContent().i().a(b.class)).a("close_btn_padding", 0.0d);
            int intrinsicWidth = ((GradientDrawable) ((LayerDrawable) getResources().getDrawable(com.fyber.inneractive.sdk.R.drawable.ia_round_overlay_bg_with_close)).findDrawableByLayerId(com.fyber.inneractive.sdk.R.id.ia_close_button_background_item)).getIntrinsicWidth();
            double d = intrinsicWidth;
            Double.isNaN(d);
            int i = ((int) ((d * dA) / 100.0d)) / 2;
            IAlog.b("%s: closeButton original width: %sdp, padding perc: %s, padding: %sdp", IAlog.a((Object) this), Integer.valueOf(l.a(intrinsicWidth)), Double.valueOf(dA), Integer.valueOf(l.a(i)));
            this.c.setPadding(i, 0, 0, i);
        }
        ((TextView) this.d).setText("");
        this.c.setEnabled(true);
        this.c.setVisibility(0);
    }

    @Override // com.fyber.inneractive.sdk.e.c.a
    public void showAdditionalCloseButton() {
        this.e.setAlpha(0.0f);
        this.e.setEnabled(true);
        this.e.setVisibility(0);
    }

    @Override // com.fyber.inneractive.sdk.e.c.a
    public void updateCloseCountdown(int i) {
        if (i > 0) {
            ((TextView) this.d).setText(Integer.toString(i));
        }
    }

    @Override // com.fyber.inneractive.sdk.e.c.a
    public void showCloseCountdown() {
        this.d.setBackgroundResource(com.fyber.inneractive.sdk.R.drawable.ia_round_overlay_bg);
        this.c.setEnabled(false);
        this.c.setVisibility(0);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0073  */
    /* JADX WARN: Code duplicated, block: B:27:0x0076  */
    /* JADX WARN: Code duplicated, block: B:29:0x007d  */
    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        InneractiveAdSpot spot;
        boolean z;
        InneractiveUnitController selectedUnitController;
        String stringExtra = getIntent().getStringExtra(EXTRA_KEY_SPOT_ID);
        if (TextUtils.isEmpty(stringExtra)) {
            IAlog.d("%sSpot id must be provided as an extra before calling createActivity with InneractiveInterstitialAdActivty", IAlog.a((Object) this));
        } else {
            spot = InneractiveAdSpotManager.get().getSpot(stringExtra);
            if (spot == null) {
                IAlog.e("%sSpot id %s cannot be found in spot manager!", IAlog.a((Object) this), stringExtra);
            }
            if (spot != null && spot.getAdContent() == null) {
                IAlog.b("%sSpot does not have a content. Cannot start activity", IAlog.a((Object) this));
            }
            if (spot == null || spot.getAdContent() == null) {
            }
            this.f = spot;
            if (spot != null || spot.getAdContent() == null || this.f.getAdContent().h() == null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                super.onCreate(bundle);
                finish();
                return;
            }
            selectedUnitController = this.f.getSelectedUnitController();
            if (selectedUnitController != null || !(selectedUnitController instanceof FullScreenRendererProvider)) {
                IAlog.d("%sno appropriate unit controller found for full screen ad. Aborting", IAlog.a((Object) this));
                super.onCreate(bundle);
                finish();
            }
            c fullscreenRenderer = ((FullScreenRendererProvider) selectedUnitController).getFullscreenRenderer();
            this.g = fullscreenRenderer;
            initWindowFeatures(fullscreenRenderer);
            super.onCreate(bundle);
            IAlog.b("%sInterstitial for spot id %s created", IAlog.a((Object) this), this.f.getLocalUniqueId());
            this.h = getResources().getConfiguration().orientation;
            this.i = getResources().getConfiguration().screenHeightDp;
            this.j = getResources().getConfiguration().screenWidthDp;
            if (this.g != null) {
                try {
                    setContentView(com.fyber.inneractive.sdk.R.layout.ia_fullscreen_activity);
                    this.b = (ViewGroup) findViewById(com.fyber.inneractive.sdk.R.id.ia_ad_content);
                    this.c = findViewById(com.fyber.inneractive.sdk.R.id.ia_ll_close_button);
                    this.d = findViewById(com.fyber.inneractive.sdk.R.id.ia_tv_close_button);
                    this.c.setVisibility(8);
                    View viewFindViewById = findViewById(com.fyber.inneractive.sdk.R.id.ia_iv_additional_close_button);
                    this.e = viewFindViewById;
                    viewFindViewById.setVisibility(8);
                    this.g.initialize(this.f);
                    try {
                        this.g.a(this);
                        this.f.getAdContent().j();
                        this.c.setOnClickListener(new View.OnClickListener() { // from class: com.fyber.inneractive.sdk.activities.InneractiveFullscreenAdActivity.1
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                InneractiveFullscreenAdActivity.this.dismissAd(true);
                            }
                        });
                        this.e.setOnClickListener(new View.OnClickListener() { // from class: com.fyber.inneractive.sdk.activities.InneractiveFullscreenAdActivity.2
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                InneractiveFullscreenAdActivity.this.dismissAd(true);
                            }
                        });
                        return;
                    } catch (InneractiveUnitController.AdDisplayError e) {
                        IAlog.d("Interstitial Activity: %s", e.getMessage());
                        finish();
                        return;
                    }
                } catch (Throwable th) {
                    InneractiveAdRequest inneractiveAdRequestG = this.f.getAdContent().g();
                    e eVarE = this.f.getAdContent().e();
                    String strB = q.b(th);
                    n.a aVar = new n.a(com.fyber.inneractive.sdk.h.m.CAUGHT_EXCEPTION, inneractiveAdRequestG, eVarE);
                    aVar.a(new n.b().a("exception_name", th.getClass().toString()).a(InMobiNetworkValues.DESCRIPTION, th.getMessage()).a("stack_trace", strB));
                    aVar.b(null);
                    finish();
                    return;
                }
            }
            IAlog.d("Interstitial Activity: Could not find an appropriate full screen ad renderer for content!", new Object[0]);
            finish();
            return;
        }
        spot = null;
        this.f = spot;
        if (spot != null) {
            z = true;
        } else {
            z = true;
        }
        if (z) {
            super.onCreate(bundle);
            finish();
            return;
        }
        selectedUnitController = this.f.getSelectedUnitController();
        if (selectedUnitController != null) {
        }
        IAlog.d("%sno appropriate unit controller found for full screen ad. Aborting", IAlog.a((Object) this));
        super.onCreate(bundle);
        finish();
    }
}
