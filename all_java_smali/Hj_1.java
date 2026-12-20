package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Hj extends Kj {
    private final Io c;
    private final Io d;

    @Deprecated
    private final Io e;

    public Hj(Ni ni) {
        super(ni);
        this.c = new Io("init_event_pref_key");
        this.d = new Io("first_event_pref_key");
        this.e = new Io("first_event_description_key");
    }

    public boolean c() {
        return e(null) != null;
    }

    public boolean d() {
        return f(null) != null;
    }

    public void e() {
        b(this.d.a(), "DONE").a();
    }

    public void f() {
        b(this.c.a(), "DONE").a();
    }

    @Deprecated
    public void g(String str) {
        b(this.e.a(), str).a();
    }

    public String e(String str) {
        return a(this.d.a(), str);
    }

    public String f(String str) {
        return a(this.c.a(), str);
    }
}
