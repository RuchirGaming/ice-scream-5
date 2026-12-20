package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.VerificationScriptResource;
import com.iab.omid.library.inmobi.adsession.video.VastProperties;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: compiled from: OmidTrackedNativeV2VideoAd.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ea extends dc {
    private static final String d = ea.class.getSimpleName();
    private final VastProperties e;
    private final WeakReference<Context> f;
    private final dd g;
    private du h;
    private WeakReference<View> i;

    public ea(Context context, dd ddVar, l lVar, du duVar, VastProperties vastProperties) {
        super(lVar);
        this.f = new WeakReference<>(context);
        this.g = ddVar;
        this.h = duVar;
        this.e = vastProperties;
    }

    @Override // com.inmobi.media.dd
    public final View c() {
        return this.g.c();
    }

    @Override // com.inmobi.media.dd
    public final View a(View view, ViewGroup viewGroup, boolean z) {
        return this.g.a(view, viewGroup, z);
    }

    @Override // com.inmobi.media.dd
    public final View b() {
        return this.g.b();
    }

    @Override // com.inmobi.media.dd
    public final dd.a a() {
        return this.g.a();
    }

    @Override // com.inmobi.media.dd
    public final void a(Context context, byte b) {
        this.g.a(context, b);
    }

    @Override // com.inmobi.media.dd
    public final void e() {
        super.e();
        try {
            try {
                this.f.clear();
                if (this.i != null) {
                    this.i.clear();
                }
                this.h = null;
            } catch (Exception e) {
                fq.a().a(new gq(e));
            }
        } finally {
            this.g.e();
        }
    }

    public static du a(List<VerificationScriptResource> list, String str) {
        return new dv("native_video_ad", eb.a.a.a(list, str));
    }

    @Override // com.inmobi.media.dd
    public final void a(View... viewArr) {
        et etVar;
        try {
            try {
                if (this.c.viewability.omidConfig.omidEnabled && eb.a.a.a() && (this.a instanceof l) && (etVar = (et) this.a.getVideoContainerView()) != null) {
                    WeakReference<View> weakReference = new WeakReference<>(etVar);
                    this.i = weakReference;
                    this.h.a(weakReference.get(), null, this.g.b());
                    this.h.hashCode();
                }
            } catch (Exception e) {
                fq.a().a(new gq(e));
            }
        } finally {
            this.g.a(viewArr);
        }
    }

    @Override // com.inmobi.media.dd
    public final void d() {
        try {
            try {
                if (!((l) this.a).l()) {
                    this.h.a();
                    this.h.hashCode();
                }
            } catch (Exception e) {
                fq.a().a(new gq(e));
            }
        } finally {
            this.g.d();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0062, code lost:
    
        if (((com.inmobi.media.l) r6.a).l() != false) goto L22;
     */
    @Override // com.inmobi.media.dd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(byte r7) {
        /*
            r6 = this;
            r0 = 0
            r1 = 5
            r2 = 0
            r3 = 1065353216(0x3f800000, float:1.0)
            if (r7 == r1) goto L54
            r1 = 6
            if (r7 == r1) goto L11
            r1 = 13
            if (r7 == r1) goto L6c
            r1 = 14
            goto L6a
        L11:
            com.inmobi.media.h r1 = r6.a     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            boolean r1 = r1 instanceof com.inmobi.media.l     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            if (r1 == 0) goto L6a
            com.inmobi.media.h r1 = r6.a     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            android.view.View r1 = r1.getVideoContainerView()     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            com.inmobi.media.et r1 = (com.inmobi.media.et) r1     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            if (r1 == 0) goto L6a
            com.inmobi.media.es r0 = r1.getVideoView()     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            int r0 = r0.getDuration()     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            com.inmobi.media.es r1 = r1.getVideoView()     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            java.lang.Object r1 = r1.getTag()     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            com.inmobi.media.bu r1 = (com.inmobi.media.bu) r1     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            java.util.Map<java.lang.String, java.lang.Object> r4 = r1.v     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            java.lang.String r5 = "currentMediaVolume"
            java.lang.Object r4 = r4.get(r5)     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            int r4 = r4.intValue()     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            if (r4 <= 0) goto L6c
            java.util.Map<java.lang.String, java.lang.Object> r1 = r1.v     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            java.lang.String r4 = "lastMediaVolume"
            java.lang.Object r1 = r1.get(r4)     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            int r1 = r1.intValue()     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            if (r1 != 0) goto L6c
            goto L6a
        L54:
            com.inmobi.media.h r1 = r6.a     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            boolean r1 = r1 instanceof com.inmobi.media.l     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            if (r1 == 0) goto L6a
            com.inmobi.media.h r1 = r6.a     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            com.inmobi.media.l r1 = (com.inmobi.media.l) r1     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            boolean r1 = r1.l()     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            if (r1 == 0) goto L6a
        L64:
            com.inmobi.media.dd r0 = r6.g
            r0.a(r7)
            return
        L6a:
            r2 = 1065353216(0x3f800000, float:1.0)
        L6c:
            com.inmobi.media.du r1 = r6.h     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            com.iab.omid.library.inmobi.adsession.video.VastProperties r3 = r6.e     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            r1.a(r7, r0, r2, r3)     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            goto L64
        L74:
            r0 = move-exception
            goto L84
        L76:
            r0 = move-exception
            com.inmobi.media.fq r1 = com.inmobi.media.fq.a()     // Catch: java.lang.Throwable -> L74
            com.inmobi.media.gq r2 = new com.inmobi.media.gq     // Catch: java.lang.Throwable -> L74
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L74
            r1.a(r2)     // Catch: java.lang.Throwable -> L74
            goto L64
        L84:
            com.inmobi.media.dd r1 = r6.g
            r1.a(r7)
            goto L8b
        L8a:
            throw r0
        L8b:
            goto L8a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.ea.a(byte):void");
    }
}
