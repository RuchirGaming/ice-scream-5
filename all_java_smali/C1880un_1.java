package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.un, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1880un<T> implements InterfaceC1404cn<T> {
    private final AbstractC1828sn<T> a;
    private final InterfaceC1827sm<T> b;
    private final InterfaceC1932wn c;
    private final InterfaceC1957xm<T> d;
    private final Runnable e = new RunnableC1854tn(this);
    private T f;

    public C1880un(AbstractC1828sn<T> abstractC1828sn, InterfaceC1827sm<T> interfaceC1827sm, InterfaceC1932wn interfaceC1932wn, InterfaceC1957xm<T> interfaceC1957xm, T t) {
        this.a = abstractC1828sn;
        this.b = interfaceC1827sm;
        this.c = interfaceC1932wn;
        this.d = interfaceC1957xm;
        this.f = t;
    }

    private void d() {
        b();
        a();
    }

    public void a() {
        T t = this.f;
        if (t != null && this.b.a(t) && this.a.a(this.f)) {
            this.c.a();
            this.d.a(this.e, this.f);
        }
    }

    public void b() {
        this.d.a();
        this.a.a();
    }

    public void c() {
        T t = this.f;
        if (t != null && this.b.b(t)) {
            this.a.b();
        }
        a();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1404cn
    public void a(T t) {
        if (C1818sd.a(this.f, t)) {
            return;
        }
        this.f = t;
        d();
    }
}
