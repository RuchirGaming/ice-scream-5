package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class Ca<T> implements Fa.b {
    protected final B.a<T> a;
    private Fa b;

    public Ca(long j) {
        this.a = new B.a<>(j);
    }

    private boolean c() {
        return this.a.c() || this.a.b();
    }

    protected abstract long a(Bt bt);

    public void a(Fa fa) {
        this.b = fa;
    }

    protected abstract boolean a(T t);

    public void b(T t) {
        if (a(t)) {
            this.a.a(t);
            Fa fa = this.b;
            if (fa != null) {
                fa.a();
            }
        }
    }

    @Override // com.yandex.metrica.impl.ob.Fa.b
    public boolean a() {
        return c();
    }

    public T b() {
        Fa fa;
        if (c() && (fa = this.b) != null) {
            fa.b();
        }
        return this.a.a();
    }

    public void b(Bt bt) {
        this.a.a(a(bt));
    }
}
