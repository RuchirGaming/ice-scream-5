package com.inmobi.ads;

import android.content.Context;
import android.os.Build;
import com.inmobi.ads.exceptions.SdkNotInitializedException;
import com.inmobi.ads.listeners.InterstitialAdEventListener;
import com.inmobi.media.aa;
import com.inmobi.media.ba;
import com.inmobi.media.e;
import com.inmobi.media.fq;
import com.inmobi.media.gq;
import com.inmobi.media.gu;
import com.inmobi.media.gv;
import com.inmobi.media.ha;
import com.inmobi.media.hj;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class InMobiInterstitial {
    private static final String b = InMobiInterstitial.class.getSimpleName();
    public InterstitialAdEventListener a;
    private aa c;
    private Context d;
    private WeakReference<Context> f;
    private boolean e = false;
    private ba g = new ba();
    private a h = new a(this);
    private PreloadManager i = new PreloadManager() { // from class: com.inmobi.ads.InMobiInterstitial.1
        private e b;

        {
            this.b = new e(InMobiInterstitial.this);
        }

        @Override // com.inmobi.ads.PreloadManager
        public final void preload() {
            InMobiInterstitial.a(InMobiInterstitial.this);
            InMobiInterstitial.this.g.e = "NonAB";
            InMobiInterstitial.this.c.a(InMobiInterstitial.this.g, InMobiInterstitial.this.d);
            InMobiInterstitial.this.c.a(this.b);
        }

        @Override // com.inmobi.ads.PreloadManager
        public final void load() {
            try {
                InMobiInterstitial.this.c.l();
            } catch (IllegalStateException e) {
                ha.a((byte) 1, InMobiInterstitial.b, e.getMessage());
                InMobiInterstitial.this.a.onAdLoadFailed(InMobiInterstitial.this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            }
        }
    };

    static /* synthetic */ boolean a(InMobiInterstitial inMobiInterstitial) {
        inMobiInterstitial.e = true;
        return true;
    }

    public InMobiInterstitial(Context context, long j, InterstitialAdEventListener interstitialAdEventListener) throws SdkNotInitializedException {
        if (gu.b()) {
            this.d = context.getApplicationContext();
            this.g.a = j;
            this.f = new WeakReference<>(context);
            this.a = interstitialAdEventListener;
            this.c = new aa();
            return;
        }
        throw new SdkNotInitializedException(b);
    }

    public final void setListener(InterstitialAdEventListener interstitialAdEventListener) {
        this.a = interstitialAdEventListener;
    }

    public final void setKeywords(String str) {
        this.g.b = str;
    }

    public final void getSignals() {
        this.c.a(this.g, this.d);
        this.c.b(this.h);
    }

    public final PreloadManager getPreloadManager() {
        return this.i;
    }

    public final void load(byte[] bArr) {
        this.e = true;
        this.g.e = "AB";
        this.c.a(this.g, this.d);
        if (Build.VERSION.SDK_INT >= 29) {
            WeakReference<Context> weakReference = this.f;
            hj.a(weakReference == null ? null : weakReference.get());
        }
        this.c.a(bArr, this.h);
    }

    public final void load() {
        try {
            this.e = true;
            this.g.e = "NonAB";
            this.c.a(this.g, this.d);
            if (Build.VERSION.SDK_INT >= 29) {
                hj.a(this.f == null ? null : this.f.get());
            }
            this.c.a(this.h);
        } catch (Exception e) {
            ha.a((byte) 1, b, "Unable to load ad; SDK encountered an unexpected error");
            fq.a().a(new gq(e));
        }
    }

    public final void show() {
        try {
            if (!this.e) {
                ha.a((byte) 1, b, "load() must be called before trying to show the ad");
            } else {
                this.c.o();
            }
        } catch (Exception e) {
            ha.a((byte) 1, b, "Unable to show ad; SDK encountered an unexpected error");
            fq.a().a(new gq(e));
        }
    }

    @Deprecated
    public final void show(int i, int i2) {
        ha.a((byte) 1, b, String.format("The %s API has been deprecated and API will be removed in the subsequent versions", "show(int, int)"));
        show();
    }

    public final boolean isReady() {
        return this.c.n();
    }

    @Deprecated
    public final JSONObject getAdMetaInfo() {
        return this.c.D();
    }

    @Deprecated
    public final String getCreativeId() {
        return this.c.C();
    }

    public final void setExtras(Map<String, String> map) {
        if (map != null) {
            gv.a(map.get("tp"));
            gv.b(map.get("tp-ver"));
        }
        this.g.c = map;
    }

    public final void disableHardwareAcceleration() {
        this.g.d = true;
    }

    public static final class a extends e {
        @Override // com.inmobi.media.e, com.inmobi.ads.controllers.PublisherCallbacks
        public final byte getType() {
            return (byte) 0;
        }

        a(InMobiInterstitial inMobiInterstitial) {
            super(inMobiInterstitial);
        }

        @Override // com.inmobi.media.e, com.inmobi.ads.controllers.PublisherCallbacks
        public final void onAdFetchSuccessful(AdMetaInfo adMetaInfo) {
            super.onAdFetchSuccessful(adMetaInfo);
            InMobiInterstitial inMobiInterstitial = this.a.get();
            if (inMobiInterstitial != null) {
                try {
                    inMobiInterstitial.c.l();
                } catch (IllegalStateException e) {
                    ha.a((byte) 1, InMobiInterstitial.b, e.getMessage());
                    inMobiInterstitial.a.onAdLoadFailed(inMobiInterstitial, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                }
            }
        }

        @Override // com.inmobi.media.e, com.inmobi.ads.controllers.PublisherCallbacks
        public final void onAdFetchFailed(InMobiAdRequestStatus inMobiAdRequestStatus) {
            InMobiInterstitial inMobiInterstitial = this.a.get();
            if (inMobiInterstitial == null || inMobiInterstitial.a == null) {
                return;
            }
            inMobiInterstitial.a.onAdLoadFailed(inMobiInterstitial, inMobiAdRequestStatus);
        }
    }
}
