package com.fyber.inneractive.sdk.dv;

import com.fyber.inneractive.sdk.config.a.s;
import com.fyber.inneractive.sdk.config.u;
import com.google.android.gms.ads.AdRequest;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class a<T> extends com.fyber.inneractive.sdk.d.g<f> {
    protected c a;
    protected e b;
    protected T c;

    @Override // com.fyber.inneractive.sdk.d.g
    public boolean c() {
        return false;
    }

    @Override // com.fyber.inneractive.sdk.d.g
    public boolean isVideoAd() {
        return false;
    }

    public a(u uVar, s sVar, f fVar) {
        super(uVar, sVar);
        a(fVar);
    }

    @Override // com.fyber.inneractive.sdk.d.g
    public final void a() {
        this.a = null;
        this.c = null;
    }

    public final f b() {
        return (f) super.e();
    }

    public final T d() {
        return this.c;
    }

    public void a(AdRequest adRequest, c cVar) {
        this.a = cVar;
    }

    public void a(e eVar) {
        this.b = eVar;
    }

    @Override // com.fyber.inneractive.sdk.d.g
    public final /* bridge */ /* synthetic */ com.fyber.inneractive.sdk.j.e e() {
        return (f) super.e();
    }
}
