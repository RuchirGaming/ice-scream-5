package com.applovin.impl.adview.activity.a;

import android.graphics.Color;
import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.impl.adview.n;
import com.applovin.impl.adview.u;
import com.applovin.impl.adview.v;
import com.applovin.impl.sdk.a.g;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.Utils;
import com.applovin.impl.sdk.utils.f;
import com.applovin.impl.sdk.utils.o;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class c extends a {
    public c(g gVar, AppLovinFullscreenActivity appLovinFullscreenActivity, k kVar) {
        super(gVar, appLovinFullscreenActivity, kVar);
    }

    public void a(ImageView imageView, n nVar, final v vVar, com.applovin.impl.adview.a aVar, ProgressBar progressBar, View view, AppLovinAdView appLovinAdView) {
        if (this.c.aK()) {
            appLovinAdView.setLayoutParams(this.e);
            this.d.addView(appLovinAdView);
            View view2 = new View(this.b);
            view2.setLayoutParams(this.e);
            view2.setBackgroundColor(Color.argb(254, 0, 0, 0));
            view2.setOnTouchListener(new View.OnTouchListener() { // from class: com.applovin.impl.adview.activity.a.c.1
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view3, MotionEvent motionEvent) {
                    return true;
                }
            });
            this.d.addView(view2);
            view.setLayoutParams(this.e);
            this.d.addView(view);
        } else {
            view.setLayoutParams(this.e);
            this.d.addView(view);
            appLovinAdView.setLayoutParams(this.e);
            this.d.addView(appLovinAdView);
            appLovinAdView.setVisibility(4);
        }
        if (vVar != null) {
            u uVarC = this.c.C();
            double dA = uVarC.a();
            Double.isNaN(dA);
            double dB = uVarC.b();
            Double.isNaN(dB);
            Point pointA = f.a(this.b);
            double d = pointA.x;
            Double.isNaN(d);
            double d2 = pointA.y;
            Double.isNaN(d2);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (d * (dA / 100.0d)), (int) (d2 * (dB / 100.0d)), uVarC.d());
            int iDpToPx = AppLovinSdkUtils.dpToPx(this.b, uVarC.c());
            layoutParams.setMargins(iDpToPx, iDpToPx, iDpToPx, iDpToPx);
            this.d.addView(vVar, layoutParams);
            if (uVarC.i() > 0.0f) {
                vVar.setVisibility(4);
                long jSecondsToMillisLong = Utils.secondsToMillisLong(uVarC.i());
                final long jG = uVarC.g();
                AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.adview.activity.a.c.2
                    @Override // java.lang.Runnable
                    public void run() {
                        o.a(vVar, jG, (Runnable) null);
                    }
                }, jSecondsToMillisLong);
            }
            if (uVarC.j() > 0.0f) {
                long jSecondsToMillisLong2 = Utils.secondsToMillisLong(uVarC.j());
                final long jH = uVarC.h();
                AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.adview.activity.a.c.3
                    @Override // java.lang.Runnable
                    public void run() {
                        o.b(vVar, jH, null);
                    }
                }, jSecondsToMillisLong2);
            }
        }
        if (nVar != null) {
            a(this.c.W(), (this.c.ab() ? 3 : 5) | 48, nVar);
        }
        if (imageView != null) {
            int iDpToPx2 = AppLovinSdkUtils.dpToPx(this.b, ((Integer) this.a.a(com.applovin.impl.sdk.c.b.cv)).intValue());
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iDpToPx2, iDpToPx2, ((Integer) this.a.a(com.applovin.impl.sdk.c.b.cx)).intValue());
            int iDpToPx3 = AppLovinSdkUtils.dpToPx(this.b, ((Integer) this.a.a(com.applovin.impl.sdk.c.b.cw)).intValue());
            layoutParams2.setMargins(iDpToPx3, iDpToPx3, iDpToPx3, iDpToPx3);
            this.d.addView(imageView, layoutParams2);
        }
        if (aVar != null) {
            this.d.addView(aVar, this.e);
        }
        if (progressBar != null) {
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, 20, 80);
            layoutParams3.setMargins(0, 0, 0, ((Integer) this.a.a(com.applovin.impl.sdk.c.b.cB)).intValue());
            this.d.addView(progressBar, layoutParams3);
        }
        this.b.setContentView(this.d);
    }

    public void a(n nVar, View view) {
        view.setVisibility(0);
        com.applovin.impl.sdk.utils.b.a(this.d, view);
        if (nVar != null) {
            a(this.c.W(), (this.c.aa() ? 3 : 5) | 48, nVar);
        }
    }
}
