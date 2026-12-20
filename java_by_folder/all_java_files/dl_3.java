package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: InMobiTrackedNativeV2VideoAd.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class dl extends dc {
    private static final String d = dl.class.getSimpleName();
    private final WeakReference<Context> e;
    private final dd f;
    private final dm g;
    private final k h;

    public dl(l lVar, dd ddVar) {
        super(lVar);
        this.e = new WeakReference<>(lVar.m());
        this.f = ddVar;
        this.h = lVar;
        this.g = new dm((byte) 0);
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
    public final void d() {
        try {
            try {
                Context context = this.e.get();
                l lVar = (l) this.a;
                if (!lVar.j && context != null) {
                    this.g.a(context, lVar);
                }
            } catch (Exception e) {
                fq.a().a(new gq(e));
            }
        } finally {
            this.f.d();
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
        this.g.a(this.e.get(), this.f.b(), this.h);
        super.e();
        this.e.clear();
        this.f.e();
    }

    @Override // com.inmobi.media.dd
    public final View a(View view, ViewGroup viewGroup, boolean z) {
        View viewB = this.f.b();
        if (viewB != null) {
            this.g.a(this.e.get(), viewB, this.h);
        }
        return this.f.a(view, viewGroup, z);
    }

    @Override // com.inmobi.media.dd
    public final void a(View... viewArr) {
        try {
            try {
                l lVar = (l) this.a;
                et etVar = (et) lVar.getVideoContainerView();
                Context context = this.e.get();
                ez.k kVar = this.c.viewability;
                if (context != null && etVar != null && !lVar.j) {
                    es videoView = etVar.getVideoView();
                    this.g.a(context, videoView, lVar, kVar);
                    View viewB = this.f.b();
                    if (videoView.getTag() != null && viewB != null) {
                        bu buVar = (bu) videoView.getTag();
                        if (lVar.getPlacementType() == 0 && !((Boolean) buVar.v.get("isFullScreen")).booleanValue()) {
                            this.g.a(context, viewB, this.h, ((l) this.h).w, kVar);
                        }
                    }
                }
            } catch (Exception e) {
                fq.a().a(new gq(e));
            }
        } finally {
            this.f.a(viewArr);
        }
    }
}
