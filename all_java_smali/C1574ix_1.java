package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ix, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1574ix {
    private final InterfaceC1468ey a;
    private final Ja b;
    private final Nw c;
    private final boolean d;
    private boolean e;
    private long f;

    public C1574ix(boolean z) {
        this(z, new C1441dy(), C1490ft.a(), new Nw());
    }

    public void a() {
        this.b.reportEvent("ui_parsing_bridge_time", this.c.a(this.a.a() - this.f, this.d, this.e).toString());
    }

    public void b() {
        this.f = this.a.a();
    }

    C1574ix(boolean z, InterfaceC1468ey interfaceC1468ey, Ja ja, Nw nw) {
        this.e = false;
        this.d = z;
        this.a = interfaceC1468ey;
        this.b = ja;
        this.c = nw;
    }

    public void a(boolean z) {
        this.e = z;
    }
}
