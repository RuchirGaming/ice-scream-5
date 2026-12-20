package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1741pd {
    private final InterfaceC1468ey a;

    public C1741pd() {
        this(new C1441dy());
    }

    private boolean a(long j, long j2, long j3, String str) {
        return j < j2 || j - j2 >= j3;
    }

    public boolean a(long j, long j2, String str) {
        return a(this.a.a(), j, j2, str);
    }

    public boolean b(long j, long j2, String str) {
        return a(this.a.b(), j, j2, str);
    }

    C1741pd(InterfaceC1468ey interfaceC1468ey) {
        this.a = interfaceC1468ey;
    }
}
