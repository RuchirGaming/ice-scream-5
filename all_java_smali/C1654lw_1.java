package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.lw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1654lw {
    private final C1627kw a;
    private final C1627kw b;
    private final C1627kw c;
    private final C1627kw d;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.lw$a */
    static class a {
        a() {
        }

        C1654lw a(C1600jw c1600jw, Xw xw) {
            return new C1654lw(c1600jw, xw);
        }
    }

    C1654lw(C1600jw c1600jw, Xw xw) {
        this(new C1627kw(c1600jw.c(), a(xw.e)), new C1627kw(c1600jw.b(), a(xw.f)), new C1627kw(c1600jw.d(), a(xw.h)), new C1627kw(c1600jw.a(), a(xw.g)));
    }

    C1627kw a() {
        return this.d;
    }

    C1627kw b() {
        return this.b;
    }

    C1627kw c() {
        return this.a;
    }

    C1627kw d() {
        return this.c;
    }

    private static int a(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    C1654lw(C1627kw c1627kw, C1627kw c1627kw2, C1627kw c1627kw3, C1627kw c1627kw4) {
        this.a = c1627kw;
        this.b = c1627kw2;
        this.c = c1627kw3;
        this.d = c1627kw4;
    }
}
