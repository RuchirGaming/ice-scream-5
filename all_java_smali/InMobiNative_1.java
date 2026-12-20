package com.inmobi.ads;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.ads.exceptions.SdkNotInitializedException;
import com.inmobi.ads.listeners.NativeAdEventListener;
import com.inmobi.ads.listeners.VideoEventListener;
import com.inmobi.media.ac;
import com.inmobi.media.ae;
import com.inmobi.media.ba;
import com.inmobi.media.dd;
import com.inmobi.media.fq;
import com.inmobi.media.gq;
import com.inmobi.media.gu;
import com.inmobi.media.gv;
import com.inmobi.media.ha;
import com.inmobi.media.hj;
import com.inmobi.media.hl;
import com.inmobi.media.k;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class InMobiNative {
    private static final String a = InMobiNative.class.getSimpleName();
    private ae b;
    private NativeCallbacks c;
    private NativeAdEventListener d;
    private VideoEventListener e;
    private WeakReference<View> f;
    private boolean g;
    private ba h = new ba();
    private WeakReference<Context> i;
    private LockScreenListener j;

    public interface LockScreenListener {
        void onActionRequired(InMobiNative inMobiNative);
    }

    public InMobiNative(Context context, long j, NativeAdEventListener nativeAdEventListener) throws SdkNotInitializedException {
        if (gu.b()) {
            this.h.a = j;
            this.i = new WeakReference<>(context);
            this.d = nativeAdEventListener;
            this.c = new NativeCallbacks(this);
            this.b = new ae(this.c);
            return;
        }
        throw new SdkNotInitializedException(a);
    }

    public final void setListener(NativeAdEventListener nativeAdEventListener) {
        this.d = nativeAdEventListener;
    }

    public final void setVideoEventListener(VideoEventListener videoEventListener) {
        this.e = videoEventListener;
    }

    private boolean a(boolean z) {
        if (!z ? this.d == null : !(this.b != null || this.d != null)) {
            ha.a((byte) 1, a, "Listener supplied is null, your call is ignored.");
            return false;
        }
        WeakReference<Context> weakReference = this.i;
        if (weakReference != null && weakReference.get() != null) {
            return true;
        }
        ha.a((byte) 1, a, "Context supplied is null, your call is ignored.");
        return false;
    }

    public final void getSignals() {
        if (a(false)) {
            this.c.a();
            b();
            this.b.b(this.c);
        }
    }

    public final void load(byte[] bArr) {
        if (a(false)) {
            if (Build.VERSION.SDK_INT >= 29) {
                WeakReference<Context> weakReference = this.i;
                hj.a(weakReference == null ? null : weakReference.get());
            }
            this.h.e = "AB";
            b();
            this.c.a();
            this.b.a(bArr, this.c);
        }
    }

    private void b() {
        WeakReference<Context> weakReference = this.i;
        Context context = weakReference == null ? null : weakReference.get();
        if (context == null) {
            return;
        }
        this.b.a(this.h, context);
    }

    public final void load() {
        try {
            if (a(true)) {
                this.c.a();
                if (this.g) {
                    this.b.a(this.b.m(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD));
                    ha.a((byte) 1, a, "You can call load() on an instance of InMobiNative only once if the ad request has been successful. Ignoring InMobiNative.load()");
                    return;
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    hj.a(this.i == null ? null : this.i.get());
                }
                this.h.e = "NonAB";
                b();
                this.b.n();
            }
        } catch (Exception e) {
            fq.a().a(new gq(e));
            ha.a((byte) 1, "InMobi", "Could not load ad; SDK encountered an unexpected error");
        }
    }

    public final void load(Context context) {
        if (a(true)) {
            this.i = new WeakReference<>(context);
            load();
        }
    }

    public final void showOnLockScreen(LockScreenListener lockScreenListener) {
        WeakReference<Context> weakReference = this.i;
        if (weakReference == null || weakReference.get() == null) {
            ha.a((byte) 1, a, "InMobiNative is not initialized. Provided context is null. Ignoring showOnLockScreen");
            return;
        }
        try {
            this.b.b(this.h, this.i.get());
            this.j = lockScreenListener;
        } catch (Exception unused) {
            ha.a((byte) 1, a, "SDK encountered unexpected error in showOnLockScreen");
        }
    }

    public final void takeAction() {
        try {
            this.b.p();
        } catch (Exception unused) {
            ha.a((byte) 1, a, "SDK encountered unexpected error in takeAction");
        }
    }

    public final void pause() {
        try {
            this.b.q();
        } catch (Exception unused) {
            ha.a((byte) 1, a, "Could not pause ad; SDK encountered an unexpected error");
        }
    }

    public final void resume() {
        try {
            this.b.r();
        } catch (Exception unused) {
            ha.a((byte) 1, a, "Could not resume ad; SDK encountered an unexpected error");
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00d7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00d8 A[Catch: Exception -> 0x00db, TRY_LEAVE, TryCatch #0 {Exception -> 0x00db, blocks: (B:4:0x0006, B:6:0x000e, B:11:0x0022, B:13:0x002a, B:15:0x0044, B:17:0x004a, B:35:0x00ca, B:38:0x00d8, B:19:0x0050, B:21:0x0056, B:22:0x005f, B:24:0x0065, B:26:0x006c, B:28:0x0077, B:30:0x0081, B:31:0x0092, B:33:0x0096, B:34:0x00b7, B:9:0x0018), top: B:43:0x0004 }] */
    public final View getPrimaryViewOfWidth(Context context, View view, ViewGroup viewGroup, int i) {
        View view2;
        View view3;
        View view4;
        try {
            if (context == null) {
                ha.a((byte) 1, a, "View can not be rendered using null context");
                return null;
            }
            final ac acVar = this.b.m() == null ? null : (ac) this.b.m();
            if (acVar == null) {
                ha.a((byte) 1, a, "InMobiNative is not initialized. Ignoring InMobiNative.getPrimaryView()");
                return null;
            }
            this.i = new WeakReference<>(context);
            acVar.a(context);
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                if (!hl.h()) {
                    acVar.Y();
                } else if (acVar.q()) {
                    ha.a((byte) 1, "InMobi", "Ad has expired, please create a new instance.");
                    acVar.Y();
                } else {
                    if (!acVar.Z() && acVar.j() != 6) {
                        ha.a((byte) 1, ac.x, "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling getPrimaryView().");
                        if (acVar.y != null && (view4 = acVar.y.get()) != null) {
                            view2 = new View(gu.c());
                            view2.setLayoutParams(view4.getLayoutParams());
                        }
                    } else {
                        k kVar = acVar.g;
                        if (kVar != null) {
                            kVar.r = acVar.z;
                            kVar.q = i;
                            final dd viewableAd = kVar.getViewableAd();
                            View viewA = viewableAd.a(view, viewGroup, true);
                            acVar.y = new WeakReference<>(viewA);
                            acVar.i.post(new Runnable() { // from class: com.inmobi.media.ac.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    viewableAd.a(new View[0]);
                                }
                            });
                            view2 = viewA;
                        }
                    }
                    WeakReference<View> weakReference = new WeakReference<>(view2);
                    this.f = weakReference;
                    view3 = weakReference.get();
                    if (view3 == null) {
                        return null;
                    }
                    this.g = true;
                    return view3;
                }
            } else {
                ha.a((byte) 1, "InMobi", "Please ensure that you call getPrimaryView() on the UI thread");
                acVar.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.CALLED_FROM_WRONG_THREAD), false, (byte) 44);
            }
            view2 = null;
            WeakReference<View> weakReference2 = new WeakReference<>(view2);
            this.f = weakReference2;
            view3 = weakReference2.get();
            if (view3 == null) {
                return null;
            }
            this.g = true;
            return view3;
        } catch (Exception e) {
            fq.a().a(new gq(e));
            ha.a((byte) 1, "InMobi", "Could not pause ad; SDK encountered an unexpected error");
            return null;
        }
    }

    @Deprecated
    public final View getPrimaryViewOfWidth(View view, ViewGroup viewGroup, int i) {
        ha.a((byte) 1, a, String.format("The %s API has been deprecated and API will be removed in the subsequent versions", "getPrimaryViewOfWidth(View, ViewGroup, int)"));
        WeakReference<Context> weakReference = this.i;
        if (weakReference == null || weakReference.get() == null) {
            ha.a((byte) 1, a, "InMobiNative is not initialized or provided context is null.");
            return null;
        }
        return getPrimaryViewOfWidth(this.i.get(), view, viewGroup, i);
    }

    public final JSONObject getCustomAdContent() {
        try {
            return this.b.s();
        } catch (Exception e) {
            ha.a((byte) 1, a, "Could not get the ad customJson ; SDK encountered unexpected error");
            fq.a().a(new gq(e));
            return null;
        }
    }

    public final String getAdTitle() {
        try {
            return this.b.t();
        } catch (Exception e) {
            ha.a((byte) 1, a, "Could not get the ad title; SDK encountered unexpected error");
            fq.a().a(new gq(e));
            return null;
        }
    }

    public final String getAdDescription() {
        try {
            return this.b.u();
        } catch (Exception e) {
            ha.a((byte) 1, a, "Could not get the description; SDK encountered unexpected error");
            fq.a().a(new gq(e));
            return null;
        }
    }

    public final String getAdIconUrl() {
        try {
            return this.b.v();
        } catch (Exception e) {
            ha.a((byte) 1, a, "Could not get the iconUrl; SDK encountered unexpected error");
            fq.a().a(new gq(e));
            return null;
        }
    }

    public final String getAdLandingPageUrl() {
        try {
            return this.b.w();
        } catch (Exception e) {
            ha.a((byte) 1, a, "Could not get the adLandingPageUrl; SDK encountered unexpected error");
            fq.a().a(new gq(e));
            return null;
        }
    }

    public final String getAdCtaText() {
        try {
            return this.b.x();
        } catch (Exception e) {
            ha.a((byte) 1, a, "Could not get the ctaText; SDK encountered unexpected error");
            fq.a().a(new gq(e));
            return null;
        }
    }

    public final float getAdRating() {
        try {
            return this.b.y();
        } catch (Exception e) {
            fq.a().a(new gq(e));
            ha.a((byte) 1, "InMobi", "Could not get rating; SDK encountered an unexpected error");
            return 0.0f;
        }
    }

    public final boolean isAppDownload() {
        try {
            return this.b.z();
        } catch (Exception e) {
            ha.a((byte) 1, a, "Could not get isAppDownload; SDK encountered unexpected error");
            fq.a().a(new gq(e));
            return false;
        }
    }

    public final Boolean isVideo() {
        try {
            return this.b.A();
        } catch (Exception e) {
            ha.a((byte) 1, a, "Could not get isVideo; SDK encountered unexpected error");
            fq.a().a(new gq(e));
            return null;
        }
    }

    public final void reportAdClickAndOpenLandingPage() {
        try {
            this.b.B();
        } catch (Exception e) {
            ha.a((byte) 1, a, "reportAdClickAndOpenLandingPage failed; SDK encountered unexpected error");
            fq.a().a(new gq(e));
        }
    }

    public final boolean isReady() {
        return this.b.l();
    }

    @Deprecated
    public final JSONObject getAdMetaInfo() {
        return this.b.D();
    }

    public final void setExtras(Map<String, String> map) {
        if (map != null) {
            gv.a(map.get("tp"));
            gv.b(map.get("tp-ver"));
        }
        this.h.c = map;
    }

    public final void setKeywords(String str) {
        this.h.b = str;
    }

    public final void destroy() {
        try {
            View view = this.f == null ? null : this.f.get();
            if (view != null) {
                ((ViewGroup) view).removeAllViews();
            }
            this.b.o();
            this.d = null;
            this.e = null;
            this.g = false;
        } catch (Exception e) {
            ha.a((byte) 1, a, "Failed to destroy ad; SDK encountered an unexpected error");
            fq.a().a(new gq(e));
        }
    }

    @Deprecated
    public final String getCreativeId() {
        return this.b.C();
    }

    public static final class NativeCallbacks extends PublisherCallbacks {
        private WeakReference<InMobiNative> a;
        private boolean b = true;

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public final byte getType() {
            return (byte) 0;
        }

        NativeCallbacks(InMobiNative inMobiNative) {
            this.a = new WeakReference<>(inMobiNative);
        }

        final void a() {
            this.b = false;
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public final void onAdFetchSuccessful(AdMetaInfo adMetaInfo) {
            InMobiNative inMobiNative = this.a.get();
            if (inMobiNative == null) {
                ha.a((byte) 1, InMobiNative.a, "Lost reference to InMobiNative! callback cannot be given");
                return;
            }
            if (inMobiNative.d != null) {
                inMobiNative.d.onAdReceived(inMobiNative);
            }
            if (inMobiNative.d != null) {
                inMobiNative.d.onAdFetchSuccessful(inMobiNative, adMetaInfo);
            }
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public final void onAdFetchFailed(InMobiAdRequestStatus inMobiAdRequestStatus) {
            onAdLoadFailed(inMobiAdRequestStatus);
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public final void onAdLoadSucceeded(AdMetaInfo adMetaInfo) {
            InMobiNative inMobiNative = this.a.get();
            if (inMobiNative == null) {
                ha.a((byte) 1, InMobiNative.a, "Lost reference to InMobiNative! callback cannot be given");
                return;
            }
            if (this.b) {
                return;
            }
            this.b = true;
            if (inMobiNative.d != null) {
                inMobiNative.d.onAdLoadSucceeded(inMobiNative);
            }
            if (inMobiNative.d != null) {
                inMobiNative.d.onAdLoadSucceeded(inMobiNative, adMetaInfo);
            }
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public final void onAdLoadFailed(InMobiAdRequestStatus inMobiAdRequestStatus) {
            InMobiNative inMobiNative = this.a.get();
            if (inMobiNative == null) {
                ha.a((byte) 1, InMobiNative.a, "Lost reference to InMobiNative! callback cannot be given");
            } else {
                if (this.b) {
                    return;
                }
                this.b = true;
                if (inMobiNative.d != null) {
                    inMobiNative.d.onAdLoadFailed(inMobiNative, inMobiAdRequestStatus);
                }
            }
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public final void onAdWillDisplay() {
            InMobiNative inMobiNative = this.a.get();
            if (inMobiNative == null) {
                ha.a((byte) 1, InMobiNative.a, "Lost reference to InMobiNative! callback cannot be given");
                return;
            }
            if (inMobiNative.j != null) {
                inMobiNative.j.onActionRequired(inMobiNative);
            }
            if (inMobiNative.d != null) {
                inMobiNative.d.onAdFullScreenWillDisplay(inMobiNative);
            }
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public final void onAdDisplayed(AdMetaInfo adMetaInfo) {
            InMobiNative inMobiNative = this.a.get();
            if (inMobiNative == null) {
                ha.a((byte) 1, InMobiNative.a, "Lost reference to InMobiNative! callback cannot be given");
            } else if (inMobiNative.d != null) {
                inMobiNative.d.onAdFullScreenDisplayed(inMobiNative);
            }
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public final void onAdDismissed() {
            InMobiNative inMobiNative = this.a.get();
            if (inMobiNative == null) {
                ha.a((byte) 1, InMobiNative.a, "Lost reference to InMobiNative! callback cannot be given");
            } else if (inMobiNative.d != null) {
                inMobiNative.d.onAdFullScreenDismissed(inMobiNative);
            }
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public final void onAdClicked(Map<Object, Object> map) {
            InMobiNative inMobiNative = this.a.get();
            if (inMobiNative == null) {
                ha.a((byte) 1, InMobiNative.a, "Lost reference to InMobiNative! callback cannot be given");
            } else if (inMobiNative.d != null) {
                inMobiNative.d.onAdClicked(inMobiNative);
            }
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public final void onUserLeftApplication() {
            InMobiNative inMobiNative = this.a.get();
            if (inMobiNative == null) {
                ha.a((byte) 1, InMobiNative.a, "Lost reference to InMobiNative! callback cannot be given");
                return;
            }
            if (inMobiNative.j != null) {
                inMobiNative.j.onActionRequired(inMobiNative);
            }
            if (inMobiNative.d != null) {
                inMobiNative.d.onUserWillLeaveApplication(inMobiNative);
            }
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public final void onAdImpressed() {
            InMobiNative inMobiNative = this.a.get();
            if (inMobiNative == null) {
                ha.a((byte) 1, InMobiNative.a, "Lost reference to InMobiNative! callback cannot be given");
            } else if (inMobiNative.d != null) {
                inMobiNative.d.onAdImpressed(inMobiNative);
            }
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public final void onVideoCompleted() {
            InMobiNative inMobiNative = this.a.get();
            if (inMobiNative == null) {
                ha.a((byte) 1, InMobiNative.a, "Lost reference to InMobiNative! callback cannot be given");
            } else if (inMobiNative.e != null) {
                inMobiNative.e.onVideoCompleted(inMobiNative);
            }
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public final void onVideoSkipped() {
            InMobiNative inMobiNative = this.a.get();
            if (inMobiNative == null) {
                ha.a((byte) 1, InMobiNative.a, "Lost reference to InMobiNative! callback cannot be given");
            } else if (inMobiNative.e != null) {
                inMobiNative.e.onVideoSkipped(inMobiNative);
            }
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public final void onAudioStateChanged(boolean z) {
            InMobiNative inMobiNative = this.a.get();
            if (inMobiNative == null) {
                ha.a((byte) 1, InMobiNative.a, "Lost reference to InMobiNative! callback cannot be given");
            } else if (inMobiNative.e != null) {
                inMobiNative.e.onAudioStateChanged(inMobiNative, z);
            }
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public final void onRequestPayloadCreated(byte[] bArr) {
            InMobiNative inMobiNative = this.a.get();
            if (inMobiNative == null) {
                ha.a((byte) 1, InMobiNative.a, "Lost reference to InMobiNative! callback cannot be given");
            } else if (inMobiNative.d != null) {
                inMobiNative.d.onRequestPayloadCreated(bArr);
            }
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public final void onRequestPayloadCreationFailed(InMobiAdRequestStatus inMobiAdRequestStatus) {
            InMobiNative inMobiNative = this.a.get();
            if (inMobiNative == null) {
                ha.a((byte) 1, InMobiNative.a, "Lost reference to InMobiNative! callback cannot be given");
            } else if (inMobiNative.d != null) {
                inMobiNative.d.onRequestPayloadCreationFailed(inMobiAdRequestStatus);
            }
        }
    }
}
