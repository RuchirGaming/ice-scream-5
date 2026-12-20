package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class asq<R, T> extends asp<T> {
    private final R a;
    private final kd<R, T> b;
    private final ka c;

    protected abstract aro<T> a(arl arlVar, int i);

    public asq(Context context, int i, String str, asp.a<T> aVar, R r, kd<R, T> kdVar) {
        super(i, str, aVar);
        this.a = r;
        this.b = kdVar;
        this.c = ka.a(context);
        this.c.a(this.b.a(this.a));
    }

    @Override // com.yandex.mobile.ads.impl.arm
    protected final aro<T> a_(arl arlVar) {
        int i = arlVar.a;
        aro<T> aroVarA = a(arlVar, i);
        kc kcVarA = this.b.a(aroVarA, i, this.a);
        new fl(kcVarA.a()).b("server_log_id", cb.a(arlVar.c, are.YMAD_SERVER_LOG_ID));
        this.c.a(kcVarA);
        return aroVarA;
    }

    @Override // com.yandex.mobile.ads.impl.arm
    protected arz a(arz arzVar) {
        this.c.a(this.b.a(null, arzVar.a != null ? arzVar.a.a : -1, this.a));
        return super.a(arzVar);
    }
}
