package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: ViewableNativeV2DisplayAd.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class df extends dd {
    private final k d;
    private boolean e;
    private n f;

    @Override // com.inmobi.media.dd
    public final void a(byte b) {
    }

    @Override // com.inmobi.media.dd
    public final void a(Context context, byte b) {
    }

    @Override // com.inmobi.media.dd
    public final void a(View... viewArr) {
    }

    @Override // com.inmobi.media.dd
    public final void d() {
    }

    public df(k kVar, n nVar) {
        super(kVar);
        this.e = false;
        this.d = kVar;
        this.f = nVar;
    }

    @Override // com.inmobi.media.dd
    public final View a(View view, ViewGroup viewGroup, boolean z) {
        Context contextM;
        if (this.e || (contextM = this.d.m()) == null) {
            return null;
        }
        ez ezVar = this.c;
        k kVar = this.d;
        this.b = new ek(contextM, ezVar, kVar, kVar.k());
        ha.a((byte) 2, "InMobi", "Ad markup loaded into the container will be inflated into a View.");
        View viewA = this.b.a(view, viewGroup, z, this.f);
        a(viewA);
        this.d.w();
        return viewA;
    }

    @Override // com.inmobi.media.dd
    public final void e() {
        if (this.e) {
            return;
        }
        this.e = true;
        if (this.b != null) {
            this.b.a();
            this.b = null;
        }
        n nVar = this.f;
        if (nVar != null) {
            nVar.destroy();
            this.f = null;
        }
        super.e();
    }
}
