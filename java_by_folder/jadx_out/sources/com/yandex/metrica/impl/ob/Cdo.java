package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.do, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Cdo {
    private final Mj a;
    private final Zb.a b;

    public Cdo(Mj mj, Zb.a aVar) {
        this.a = mj;
        this.b = aVar;
    }

    public long a() {
        return this.a.a(this.b, 0L);
    }

    public int b() {
        return this.a.a(this.b, 1);
    }

    public void a(int i) {
        this.a.b(this.b, i);
    }

    public void a(long j) {
        this.a.b(this.b, j);
    }
}
