package com.yandex.metrica.impl.ob;

import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Ci implements InterfaceC1481fk<C1746pi, Sp> {
    private final Bi a;
    private final C1772qi b;
    private final C1927wi c;
    private C1979yi d;

    Ci() {
        this(new Bi(), new C1772qi(new Ai()), new C1927wi(), new C1979yi());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public /* bridge */ /* synthetic */ C1746pi b(Sp sp) {
        a(sp);
        throw null;
    }

    Ci(Bi bi, C1772qi c1772qi, C1927wi c1927wi, C1979yi c1979yi) {
        this.b = c1772qi;
        this.a = bi;
        this.c = c1927wi;
        this.d = c1979yi;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public Sp a(C1746pi c1746pi) {
        Sp sp = new Sp();
        Throwable th = c1746pi.b;
        if (th != null) {
            sp.b = this.a.a(th);
        }
        sp.c = this.b.a(c1746pi.c);
        List<StackTraceElement> list = c1746pi.d;
        if (list != null) {
            sp.f = this.d.a(list);
        }
        String str = c1746pi.e;
        if (str != null) {
            sp.d = str;
        }
        sp.e = this.c.a(c1746pi.f).intValue();
        return sp;
    }

    public C1746pi a(Sp sp) {
        throw new UnsupportedOperationException();
    }
}
