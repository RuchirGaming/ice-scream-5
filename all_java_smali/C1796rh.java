package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.rh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1796rh {
    private final Jj a;

    public C1796rh(Jj jj) {
        this.a = jj;
    }

    public long a() {
        long jN = this.a.n();
        long j = jN >= 10000000000L ? 1 + jN : 10000000000L;
        this.a.f(j).a();
        return j;
    }
}
