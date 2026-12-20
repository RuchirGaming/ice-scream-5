package com.inmobi.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import com.google.common.base.Ascii;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.ads.exceptions.InvalidPlacementIdException;
import com.inmobi.ads.exceptions.SdkNotInitializedException;
import com.inmobi.ads.listeners.BannerAdEventListener;
import com.inmobi.media.b;
import com.inmobi.media.ba;
import com.inmobi.media.c;
import com.inmobi.media.gu;
import com.inmobi.media.gv;
import com.inmobi.media.ha;
import com.inmobi.media.hj;
import com.inmobi.media.v;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class InMobiBanner extends RelativeLayout {
    public static final String a = InMobiBanner.class.getSimpleName();
    public BannerAdEventListener b;
    public v c;
    public AnimationType d;
    public a e;
    private int f;
    private boolean g;
    private c h;
    private int i;
    private int j;
    private long k;
    private WeakReference<Activity> l;
    private ba m;
    private PreloadManager n;

    public enum AnimationType {
        ANIMATION_OFF,
        ROTATE_HORIZONTAL_AXIS,
        ANIMATION_ALPHA,
        ROTATE_VERTICAL_AXIS
    }

    public InMobiBanner(Context context, AttributeSet attributeSet) throws SdkNotInitializedException {
        super(context, attributeSet);
        this.g = true;
        this.i = 0;
        this.j = 0;
        this.d = AnimationType.ROTATE_HORIZONTAL_AXIS;
        this.k = 0L;
        this.m = new ba();
        this.e = new a(this);
        this.n = new PreloadManager() { // from class: com.inmobi.ads.InMobiBanner.1
            private b b;

            {
                this.b = new b(InMobiBanner.this);
            }

            @Override // com.inmobi.ads.PreloadManager
            public final void preload() {
                InMobiBanner.this.setEnableAutoRefresh(false);
                InMobiBanner.this.m.e = "NonAB";
                InMobiBanner.this.a((PublisherCallbacks) this.b, false);
            }

            @Override // com.inmobi.ads.PreloadManager
            public final void load() {
                try {
                    InMobiBanner.this.c.n();
                } catch (IllegalStateException e) {
                    ha.a((byte) 1, InMobiBanner.a, e.getMessage());
                    if (InMobiBanner.this.b != null) {
                        InMobiBanner.this.b.onAdLoadFailed(InMobiBanner.this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                    }
                }
            }
        };
        if (!gu.b()) {
            throw new SdkNotInitializedException(a);
        }
        if (context instanceof Activity) {
            this.l = new WeakReference<>((Activity) context);
        }
        this.c = new v();
        String attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/lib/com.inmobi.ads", "placementId");
        String attributeValue2 = attributeSet.getAttributeValue("http://schemas.android.com/apk/lib/com.inmobi.ads", "refreshInterval");
        if (attributeValue != null) {
            long jA = a(attributeValue);
            if (jA != Long.MIN_VALUE) {
                this.m.a = jA;
            } else {
                throw new InvalidPlacementIdException();
            }
        }
        a(getContext());
        this.f = this.c.s();
        this.h = new c(this);
        if (attributeValue2 != null) {
            try {
                setRefreshInterval(Integer.parseInt(attributeValue2.trim()));
            } catch (NumberFormatException unused) {
                ha.a((byte) 1, a, "Refresh interval value supplied in XML layout is not valid. Falling back to default value.");
            }
        }
    }

    private static long a(String str) {
        try {
            StringBuilder sb = new StringBuilder(str.trim());
            if ("plid-".equalsIgnoreCase(sb.substring(0, 5))) {
                return Long.parseLong(sb.substring(5, sb.length()).trim());
            }
            ha.a((byte) 1, a, "Placement id value supplied in XML layout is not valid. Please make sure placement id is in plid-0123456789 format.");
            ha.a((byte) 1, a, "Invalid Placement id: ".concat(String.valueOf(str)));
            return Long.MIN_VALUE;
        } catch (NumberFormatException unused) {
            ha.a((byte) 1, a, "Placement id value supplied in XML layout is not valid. Banner creation failed.");
            ha.a((byte) 1, a, "Invalid Placement id: ".concat(String.valueOf(str)));
        } catch (StringIndexOutOfBoundsException unused2) {
            ha.a((byte) 1, a, "Placement id value supplied in XML layout is not valid. Please make sure placement id is in plid-0123456789 format.");
            ha.a((byte) 1, a, "Invalid Placement id: ".concat(String.valueOf(str)));
        }
    }

    public InMobiBanner(Context context, long j) throws SdkNotInitializedException {
        super(context);
        this.g = true;
        this.i = 0;
        this.j = 0;
        this.d = AnimationType.ROTATE_HORIZONTAL_AXIS;
        this.k = 0L;
        this.m = new ba();
        this.e = new a(this);
        this.n = new PreloadManager() { // from class: com.inmobi.ads.InMobiBanner.1
            private b b;

            {
                this.b = new b(InMobiBanner.this);
            }

            @Override // com.inmobi.ads.PreloadManager
            public final void preload() {
                InMobiBanner.this.setEnableAutoRefresh(false);
                InMobiBanner.this.m.e = "NonAB";
                InMobiBanner.this.a((PublisherCallbacks) this.b, false);
            }

            @Override // com.inmobi.ads.PreloadManager
            public final void load() {
                try {
                    InMobiBanner.this.c.n();
                } catch (IllegalStateException e) {
                    ha.a((byte) 1, InMobiBanner.a, e.getMessage());
                    if (InMobiBanner.this.b != null) {
                        InMobiBanner.this.b.onAdLoadFailed(InMobiBanner.this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                    }
                }
            }
        };
        if (gu.b()) {
            if (context instanceof Activity) {
                this.l = new WeakReference<>((Activity) context);
            }
            this.c = new v();
            this.m.a = j;
            a(context);
            this.f = this.c.s();
            this.h = new c(this);
            return;
        }
        throw new SdkNotInitializedException(a);
    }

    private boolean a(boolean z) {
        if (!z || this.b != null) {
            return true;
        }
        ha.a((byte) 1, a, "Listener supplied is null, Ignoring your call.");
        return false;
    }

    public final void getSignals() {
        if (a(true)) {
            if (b("getSignals()")) {
                a(getContext());
                setEnableAutoRefresh(false);
                this.c.b(this.e);
                return;
            }
            this.e.onRequestPayloadCreationFailed(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.CONFIGURATION_ERROR));
        }
    }

    public final PreloadManager getPreloadManager() {
        return this.n;
    }

    public final void load(byte[] bArr) {
        if (a(false)) {
            if (b("load(byte[])")) {
                this.m.e = "AB";
                a(getContext());
                this.c.a(bArr, this.e);
            } else {
                this.c.a((byte) 86);
                this.e.onAdLoadFailed(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.CONFIGURATION_ERROR));
            }
        }
    }

    public final void load() {
        if (a(false)) {
            this.m.e = "NonAB";
            a((PublisherCallbacks) this.e, false);
        }
    }

    public final void a(final PublisherCallbacks publisherCallbacks, final boolean z) {
        try {
            this.c.x();
            if (z) {
                this.m.e = "NonAB";
            }
            a(getContext());
            if (this.c.t()) {
                this.c.b(Ascii.SI);
                if (this.b != null) {
                    this.b.onAdLoadFailed(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE));
                }
                ha.a((byte) 1, a, "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad.");
                return;
            }
            if (!b("load")) {
                this.c.a((byte) 86);
                this.c.a(this.c.m(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_INVALID));
            } else {
                if (!a()) {
                    new Handler().postDelayed(new Runnable() { // from class: com.inmobi.ads.InMobiBanner.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                if (InMobiBanner.this.a()) {
                                    InMobiBanner.this.f();
                                    if (InMobiBanner.this.d()) {
                                        InMobiBanner.this.c.a(publisherCallbacks, InMobiBanner.this.getFrameSizeString(), z);
                                        return;
                                    }
                                    return;
                                }
                                ha.a((byte) 1, InMobiBanner.a, "The height or width of the banner can not be determined");
                                InMobiBanner.this.c.a((byte) 86);
                                InMobiBanner.this.c.a(InMobiBanner.this.c.m(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                            } catch (Exception unused) {
                                InMobiBanner.this.c.a((byte) 87);
                                ha.a((byte) 1, InMobiBanner.a, "SDK encountered unexpected error while loading an ad");
                                String unused2 = InMobiBanner.a;
                            }
                        }
                    }, 200L);
                    return;
                }
                f();
                if (d()) {
                    this.c.a(publisherCallbacks, getFrameSizeString(), z);
                }
            }
        } catch (Exception unused) {
            this.c.a((byte) 87);
            ha.a((byte) 1, a, "Unable to load ad; SDK encountered an unexpected error");
        }
    }

    private boolean b(String str) {
        if (!a()) {
            if (getLayoutParams() == null) {
                ha.a((byte) 1, a, "The layout params of the banner must be set before calling " + str + " or call setBannerSize(int widthInDp, int heightInDp) before " + str);
                return false;
            }
            if (getLayoutParams().width == -2 || getLayoutParams().height == -2) {
                ha.a((byte) 1, a, "The height or width of a Banner ad can't be WRAP_CONTENT or call setBannerSize(int widthInDp, int heightInDp) before ".concat(String.valueOf(str)));
                return false;
            }
            e();
        }
        return true;
    }

    public final void load(Context context) {
        if (a(false)) {
            if (context instanceof Activity) {
                this.l = new WeakReference<>((Activity) context);
            } else {
                this.l = null;
            }
            this.m.e = "NonAB";
            a((PublisherCallbacks) this.e, false);
        }
    }

    @Deprecated
    public final JSONObject getAdMetaInfo() {
        return this.c.D();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean d() {
        long j = this.k;
        if (j != 0 && !this.c.a(j)) {
            return false;
        }
        this.k = SystemClock.elapsedRealtime();
        return true;
    }

    public final void setExtras(Map<String, String> map) {
        if (map != null) {
            gv.a(map.get("tp"));
            gv.b(map.get("tp-ver"));
        }
        this.m.c = map;
    }

    public final void setKeywords(String str) {
        this.m.b = str;
    }

    public final void setListener(BannerAdEventListener bannerAdEventListener) {
        this.b = bannerAdEventListener;
    }

    public final void setEnableAutoRefresh(boolean z) {
        try {
            if (this.g == z) {
                return;
            }
            this.g = z;
            if (z) {
                b();
            } else {
                f();
            }
        } catch (Exception unused) {
            ha.a((byte) 1, a, "Unable to setup auto-refresh on the ad; SDK encountered an unexpected error");
        }
    }

    public final void setRefreshInterval(int i) {
        try {
            this.m.e = "NonAB";
            a(getContext());
            this.f = this.c.a(i, this.f);
        } catch (Exception unused) {
            ha.a((byte) 1, a, "Unable to set refresh interval for the ad; SDK encountered an unexpected error");
        }
    }

    public final void setAnimationType(AnimationType animationType) {
        this.d = animationType;
    }

    public final void disableHardwareAcceleration() {
        this.m.d = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onAttachedToWindow() {
        try {
            super.onAttachedToWindow();
            this.c.v();
            e();
            if (!a()) {
                getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.inmobi.ads.InMobiBanner.3
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        try {
                            InMobiBanner.this.i = hj.b(InMobiBanner.this.getMeasuredWidth());
                            InMobiBanner.this.j = hj.b(InMobiBanner.this.getMeasuredHeight());
                            if (InMobiBanner.this.a()) {
                                if (Build.VERSION.SDK_INT >= 16) {
                                    InMobiBanner.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                                } else {
                                    InMobiBanner.this.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                                }
                            }
                        } catch (Exception unused) {
                            ha.a((byte) 1, InMobiBanner.a, "InMobiBanner$1.onGlobalLayout() handler threw unexpected error");
                            String unused2 = InMobiBanner.a;
                        }
                    }
                });
            }
            b();
            if (Build.VERSION.SDK_INT >= 29) {
                hj.a(getContext(), getRootWindowInsets());
            }
        } catch (Exception unused) {
            ha.a((byte) 1, a, "InMobiBanner#onAttachedToWindow() handler threw unexpected error");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        try {
            super.onDetachedFromWindow();
            f();
            this.c.u();
        } catch (Exception unused) {
            ha.a((byte) 1, a, "InMobiBanner.onDetachedFromWindow() handler threw unexpected error");
        }
    }

    private void e() {
        if (getLayoutParams() != null) {
            this.i = hj.b(getLayoutParams().width);
            this.j = hj.b(getLayoutParams().height);
        }
    }

    public final void setBannerSize(int i, int i2) {
        this.i = i;
        this.j = i2;
    }

    final boolean a() {
        return this.i > 0 && this.j > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getFrameSizeString() {
        return this.i + "x" + this.j;
    }

    @Override // android.view.View
    protected final void onVisibilityChanged(View view, int i) {
        try {
            super.onVisibilityChanged(view, i);
            if (i == 0) {
                b();
            } else {
                f();
            }
        } catch (Exception unused) {
            ha.a((byte) 1, a, "InMobiBanner$1.onVisibilityChanged() handler threw unexpected error");
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        try {
            super.onWindowFocusChanged(z);
            if (z) {
                b();
            } else {
                f();
            }
        } catch (Exception unused) {
            ha.a((byte) 1, a, "InMobiBanner$1.onWindowFocusChanged() handler threw unexpected error");
        }
    }

    private void a(Context context) {
        this.c.a(context, this.m, getFrameSizeString());
        v vVar = this.c;
        int i = this.f;
        this.f = vVar.a(i, i);
    }

    public final void b() {
        c cVar;
        if (isShown() && hasWindowFocus()) {
            c cVar2 = this.h;
            if (cVar2 != null) {
                cVar2.removeMessages(1);
            }
            if (this.c.l() && this.g && (cVar = this.h) != null) {
                cVar.sendEmptyMessageDelayed(1, this.f * 1000);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        c cVar = this.h;
        if (cVar != null) {
            cVar.removeMessages(1);
        }
    }

    public final void resume() {
        try {
            if (this.l == null) {
                this.c.q();
            }
        } catch (Exception unused) {
            ha.a((byte) 1, "InMobi", "Could not resume ad; SDK encountered an unexpected error");
        }
    }

    public final void pause() {
        try {
            if (this.l == null) {
                this.c.r();
            }
        } catch (Exception unused) {
            ha.a((byte) 1, "InMobi", "Could not pause ad; SDK encountered an unexpected error");
        }
    }

    @Deprecated
    public final String getCreativeId() {
        return this.c.C();
    }

    public final void destroy() {
        f();
        removeAllViews();
        this.c.w();
        this.b = null;
    }

    public static final class a extends b {
        @Override // com.inmobi.media.b, com.inmobi.ads.controllers.PublisherCallbacks
        public final byte getType() {
            return (byte) 0;
        }

        a(InMobiBanner inMobiBanner) {
            super(inMobiBanner);
        }

        @Override // com.inmobi.media.b, com.inmobi.ads.controllers.PublisherCallbacks
        public final void onAdFetchSuccessful(AdMetaInfo adMetaInfo) {
            super.onAdFetchSuccessful(adMetaInfo);
            InMobiBanner inMobiBanner = this.a.get();
            if (inMobiBanner != null) {
                try {
                    inMobiBanner.c.n();
                } catch (IllegalStateException e) {
                    ha.a((byte) 1, InMobiBanner.a, e.getMessage());
                    if (inMobiBanner.b != null) {
                        inMobiBanner.b.onAdLoadFailed(inMobiBanner, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                    }
                }
            }
        }

        @Override // com.inmobi.media.b, com.inmobi.ads.controllers.PublisherCallbacks
        public final void onAdFetchFailed(InMobiAdRequestStatus inMobiAdRequestStatus) {
            InMobiBanner inMobiBanner = this.a.get();
            if (inMobiBanner == null) {
                return;
            }
            if (inMobiBanner.b != null) {
                inMobiBanner.b.onAdLoadFailed(inMobiBanner, inMobiAdRequestStatus);
            }
            inMobiBanner.b();
        }
    }
}
