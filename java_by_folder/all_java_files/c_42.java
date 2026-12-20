package com.bytedance.sdk.openadsdk.component.b;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTFeedAd;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.t;

/* JADX INFO: compiled from: TTFeedAdImpl.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class c extends com.bytedance.sdk.openadsdk.core.f.a implements TTFeedAd, com.bytedance.sdk.openadsdk.core.video.nativevideo.c.b, com.bytedance.sdk.openadsdk.core.video.nativevideo.c.InterfaceC0064c, com.bytedance.sdk.openadsdk.multipro.b.a.InterfaceC0076a {
    com.bytedance.sdk.openadsdk.multipro.b.a a;
    boolean b;
    boolean c;
    int d;
    AdSlot e;
    int f;
    private TTFeedAd.VideoAdListener m;

    c(Context context, i iVar, int i) {
        super(context, iVar, i);
        this.b = false;
        this.c = true;
        this.f = i;
        this.a = new com.bytedance.sdk.openadsdk.multipro.b.a();
        int iD = ag.d(this.h.S());
        this.d = iD;
        a(iD);
        a("embeded_ad");
    }

    c(Context context, i iVar, int i, AdSlot adSlot) {
        super(context, iVar, i);
        this.b = false;
        this.c = true;
        this.f = i;
        this.e = adSlot;
        this.a = new com.bytedance.sdk.openadsdk.multipro.b.a();
        int iD = ag.d(this.h.S());
        this.d = iD;
        a(iD);
        a("embeded_ad");
    }

    @Override // com.bytedance.sdk.openadsdk.core.f.a, com.bytedance.sdk.openadsdk.TTNativeAd
    public View getAdView() {
        NativeVideoTsView nativeVideoTsView;
        if (this.h != null && this.i != null) {
            if (i.e(this.h)) {
                try {
                    nativeVideoTsView = new NativeVideoTsView(this.i, this.h);
                    if (ac.a(this.h)) {
                        nativeVideoTsView.setVideoAdClickListener(new NativeVideoTsView.b() { // from class: com.bytedance.sdk.openadsdk.component.b.c.1
                            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.b
                            public void a(View view, int i) {
                                if (c.this.g != null) {
                                    c.this.g.a(view, i);
                                }
                            }
                        });
                    }
                    nativeVideoTsView.setControllerStatusCallBack(new NativeVideoTsView.a() { // from class: com.bytedance.sdk.openadsdk.component.b.c.2
                        @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.a
                        public void a(boolean z, long j, long j2, long j3, boolean z2) {
                            c.this.a.a = z;
                            c.this.a.e = j;
                            c.this.a.f = j2;
                            c.this.a.g = j3;
                            c.this.a.d = z2;
                        }
                    });
                    nativeVideoTsView.setVideoAdLoadListener(this);
                    nativeVideoTsView.setVideoAdInteractionListener(this);
                    if (5 == this.f) {
                        nativeVideoTsView.setIsAutoPlay(this.b ? this.e.isAutoPlay() : this.c);
                    } else {
                        nativeVideoTsView.setIsAutoPlay(this.c);
                    }
                    nativeVideoTsView.setIsQuiet(n.h().a(this.d));
                } catch (Exception unused) {
                    nativeVideoTsView = null;
                }
            } else {
                nativeVideoTsView = null;
            }
            if (i.e(this.h) && nativeVideoTsView != null && nativeVideoTsView.a(0L, true, false)) {
                return nativeVideoTsView;
            }
        }
        return null;
    }

    private void a(int i) {
        int iC = n.h().c(i);
        if (3 == iC) {
            this.b = false;
            this.c = false;
            return;
        }
        if (1 == iC && t.d(this.i)) {
            this.b = false;
            this.c = true;
            return;
        }
        if (2 == iC) {
            if (t.e(this.i) || t.d(this.i) || t.f(this.i)) {
                this.b = false;
                this.c = true;
                return;
            }
            return;
        }
        if (4 == iC) {
            this.b = true;
        } else if (5 == iC) {
            if (t.d(this.i) || t.f(this.i)) {
                this.c = true;
            }
        }
    }

    public void setVideoAdListener(TTFeedAd.VideoAdListener videoAdListener) {
        this.m = videoAdListener;
    }

    public double getVideoDuration() {
        if (this.h == null || this.h.B() == null) {
            return 0.0d;
        }
        return this.h.B().e();
    }

    public void h_() {
        TTFeedAd.VideoAdListener videoAdListener = this.m;
        if (videoAdListener != null) {
            videoAdListener.onVideoLoad(this);
        }
    }

    public void a(int i, int i2) {
        TTFeedAd.VideoAdListener videoAdListener = this.m;
        if (videoAdListener != null) {
            videoAdListener.onVideoError(i, i2);
        }
    }

    public void d_() {
        TTFeedAd.VideoAdListener videoAdListener = this.m;
        if (videoAdListener != null) {
            videoAdListener.onVideoAdStartPlay(this);
        }
    }

    public void e_() {
        TTFeedAd.VideoAdListener videoAdListener = this.m;
        if (videoAdListener != null) {
            videoAdListener.onVideoAdPaused(this);
        }
    }

    public void f_() {
        TTFeedAd.VideoAdListener videoAdListener = this.m;
        if (videoAdListener != null) {
            videoAdListener.onVideoAdContinuePlay(this);
        }
    }

    public void a(long j, long j2) {
        TTFeedAd.VideoAdListener videoAdListener = this.m;
        if (videoAdListener != null) {
            videoAdListener.onProgressUpdate(j, j2);
        }
    }

    public void g_() {
        TTFeedAd.VideoAdListener videoAdListener = this.m;
        if (videoAdListener != null) {
            videoAdListener.onVideoAdComplete(this);
        }
    }

    public com.bytedance.sdk.openadsdk.multipro.b.a a() {
        return this.a;
    }

    @Override // com.bytedance.sdk.openadsdk.core.f.a
    protected void a(String str) {
        super.a(str);
    }
}
