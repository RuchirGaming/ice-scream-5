package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1905vm implements InterfaceC1932wn {
    private final InterfaceC1468ey a;
    private final Qm b;

    public C1905vm(Qm qm) {
        this(qm, new C1441dy());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1932wn
    public void a() {
        this.b.a(this.a.b());
    }

    C1905vm(Qm qm, InterfaceC1468ey interfaceC1468ey) {
        this.b = qm;
        this.a = interfaceC1468ey;
    }
}
