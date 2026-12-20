package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: InMobiTrackedNativeV2DisplayAd.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class dk extends dc {
    private static final String d = dk.class.getSimpleName();
    private final WeakReference<Context> e;
    private final dd f;
    private final dm g;
    private final k h;

    public dk(Context context, k kVar, dd ddVar) {
        super(kVar);
        this.e = new WeakReference<>(context);
        this.f = ddVar;
        this.h = kVar;
        this.g = new dm((byte) 1);
    }

    @Override // com.inmobi.media.dd
    public final View b() {
        return this.f.b();
    }

    @Override // com.inmobi.media.dd
    public final dd.a a() {
        return this.f.a();
    }

    @Override // com.inmobi.media.dd
    public final void a(View... viewArr) {
        try {
            try {
                Context context = this.e.get();
                View viewB = this.f.b();
                ez.k kVar = this.c.viewability;
                k kVar2 = (k) this.a;
                if (context != null && viewB != null && !kVar2.j) {
                    this.g.a(context, viewB, kVar2, kVar);
                    this.g.a(context, viewB, this.h, this.h.v, kVar);
                }
            } catch (Exception e) {
                fq.a().a(new gq(e));
            }
        } finally {
            this.f.a(viewArr);
        }
    }

    @Override // com.inmobi.media.dd
    public final void a(byte b) {
        this.f.a(b);
    }

    @Override // com.inmobi.media.dd
    public final void a(Context context, byte b) {
        try {
            if (b == 0) {
                dm.b(context);
            } else {
                if (b != 1) {
                    if (b == 2) {
                        this.g.a(context);
                    }
                }
                dm.c(context);
            }
        } catch (Exception e) {
            fq.a().a(new gq(e));
        } finally {
            this.f.a(context, b);
        }
    }

    @Override // com.inmobi.media.dd
    public final void e() {
        this.g.a(this.h.g(), this.f.b(), this.h);
        super.e();
        this.e.clear();
        this.f.e();
    }

    @Override // com.inmobi.media.dd
    public final View a(View view, ViewGroup viewGroup, boolean z) {
        View viewB = this.f.b();
        if (viewB != null) {
            this.g.a(this.h.g(), viewB, this.h);
        }
        return this.f.a(view, viewGroup, z);
    }

    @Override // com.inmobi.media.dd
    public final void d() {
        try {
            try {
                k kVar = (k) this.a;
                if (!kVar.j) {
                    this.g.a(this.e.get(), kVar);
                }
            } catch (Exception e) {
                fq.a().a(new gq(e));
            }
        } finally {
            this.f.d();
        }
    }
}
