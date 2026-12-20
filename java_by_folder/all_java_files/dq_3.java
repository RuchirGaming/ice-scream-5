package com.inmobi.media;

import android.app.Application;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.moat.analytics.mobile.inm.WebAdTracker;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: compiled from: MoatTrackedHtmlAd.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class dq extends dc {
    private static final String d = dq.class.getSimpleName();
    private final WeakReference<Context> e;
    private final dd f;
    private final Map<String, Object> g;
    private WebAdTracker h;

    public dq(h hVar, Context context, dd ddVar, Map<String, Object> map) {
        super(hVar);
        this.e = new WeakReference<>(context);
        this.f = ddVar;
        this.g = map;
    }

    @Override // com.inmobi.media.dd
    public final View c() {
        return this.f.c();
    }

    @Override // com.inmobi.media.dd
    public final View a(View view, ViewGroup viewGroup, boolean z) {
        return this.f.a(view, viewGroup, z);
    }

    @Override // com.inmobi.media.dd
    public final View b() {
        return this.f.b();
    }

    @Override // com.inmobi.media.dd
    public final void a(View... viewArr) {
        f();
        this.f.a(viewArr);
    }

    private void f() {
        try {
            Application applicationD = gu.d();
            if (this.c.viewability.moatEnabled && applicationD != null && ((Boolean) this.g.get("enabled")).booleanValue()) {
                if (this.h == null) {
                    if (this.a instanceof k) {
                        k kVar = (k) this.a;
                        if (kVar.v() != null) {
                            this.h = dp.a(applicationD, kVar.v());
                        }
                    } else {
                        View viewB = this.f.b();
                        if (viewB != null) {
                            this.h = dp.a(applicationD, (WebView) viewB);
                        }
                    }
                }
                if (this.h != null) {
                    this.h.startTracking();
                }
            }
        } catch (Exception e) {
            fq.a().a(new gq(e));
        }
    }

    @Override // com.inmobi.media.dd
    public final void d() {
        try {
            try {
                g();
            } catch (Exception e) {
                fq.a().a(new gq(e));
            }
        } finally {
            this.f.d();
        }
    }

    private void g() {
        WebAdTracker webAdTracker = this.h;
        if (webAdTracker != null) {
            webAdTracker.stopTracking();
        }
    }

    @Override // com.inmobi.media.dd
    public final void a(byte b) {
        this.f.a(b);
    }

    @Override // com.inmobi.media.dd
    public final void a(Context context, byte b) {
        if (b == 0) {
            f();
        } else if (b == 1) {
            g();
        }
        this.f.a(context, b);
    }

    @Override // com.inmobi.media.dd
    public final void e() {
        this.h = null;
        this.e.clear();
        super.e();
        this.f.e();
    }
}
