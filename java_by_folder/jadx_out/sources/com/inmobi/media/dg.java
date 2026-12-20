package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: ViewableNativeV2VideoAd.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class dg extends dd {
    private final l d;
    private boolean e;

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

    public dg(l lVar) {
        super(lVar);
        this.e = false;
        this.d = lVar;
    }

    @Override // com.inmobi.media.dd
    public final View a(View view, ViewGroup viewGroup, boolean z) {
        Context contextM;
        if (this.e || (contextM = this.d.m()) == null) {
            return null;
        }
        ez ezVar = this.c;
        l lVar = this.d;
        this.b = new ek(contextM, ezVar, lVar, lVar.k());
        View viewA = this.b.a(view, viewGroup, false, null);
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
        super.e();
    }
}
