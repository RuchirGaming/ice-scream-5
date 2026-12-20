package com.applovin.impl.sdk;

import android.app.Activity;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.animation.Animation;
import com.applovin.impl.sdk.utils.Utils;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class w {
    private final k a;
    private final r b;
    private final MaxAdView c;

    public w(MaxAdView maxAdView, k kVar) {
        this.a = kVar;
        this.b = kVar.z();
        this.c = maxAdView;
    }

    public long a(com.applovin.impl.mediation.a.b bVar) {
        long j;
        this.b.b("ViewabilityTracker", "Checking visibility...");
        if (this.c.isShown()) {
            j = 0;
        } else {
            this.b.e("ViewabilityTracker", "View is hidden");
            j = 2;
        }
        if (this.c.getAlpha() < bVar.w()) {
            this.b.e("ViewabilityTracker", "View is transparent");
            j |= 4;
        }
        Animation animation = this.c.getAnimation();
        if (animation != null && animation.hasStarted() && !animation.hasEnded()) {
            this.b.e("ViewabilityTracker", "View is animating");
            j |= 8;
        }
        if (this.c.getParent() == null) {
            this.b.e("ViewabilityTracker", "No parent view found");
            j |= 16;
        }
        int iPxToDp = AppLovinSdkUtils.pxToDp(this.c.getContext(), this.c.getWidth());
        if (iPxToDp < bVar.u()) {
            this.b.e("ViewabilityTracker", "View has width (" + iPxToDp + ") below threshold");
            j |= 32;
        }
        int iPxToDp2 = AppLovinSdkUtils.pxToDp(this.c.getContext(), this.c.getHeight());
        if (iPxToDp2 < bVar.v()) {
            this.b.e("ViewabilityTracker", "View has height (" + iPxToDp2 + ") below threshold");
            j |= 64;
        }
        Point pointA = com.applovin.impl.sdk.utils.f.a(this.c.getContext());
        Rect rect = new Rect(0, 0, pointA.x, pointA.y);
        int[] iArr = {-1, -1};
        this.c.getLocationOnScreen(iArr);
        Rect rect2 = new Rect(iArr[0], iArr[1], iArr[0] + this.c.getWidth(), iArr[1] + this.c.getHeight());
        if (!Rect.intersects(rect, rect2)) {
            this.b.e("ViewabilityTracker", "Rect (" + rect2 + ") outside of screen's bounds (" + rect + ")");
            j |= 128;
        }
        Activity activityA = this.a.ad().a();
        if (activityA != null && !Utils.isViewInTopActivity(this.c, activityA)) {
            this.b.e("ViewabilityTracker", "View is not in top activity's view hierarchy");
            j |= 256;
        }
        this.b.b("ViewabilityTracker", "Returning flags: " + Long.toBinaryString(j));
        return j;
    }
}
