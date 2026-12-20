package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.tx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1864tx {
    private final Ja a;
    private final C1812rx b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.tx$a */
    static class a {
        a() {
        }

        public C1864tx a(C1812rx c1812rx) {
            return new C1864tx(c1812rx);
        }
    }

    C1864tx(C1812rx c1812rx) {
        this(c1812rx, C1490ft.a());
    }

    public void a(String str, Throwable th) {
        if (this.b.f) {
            this.a.reportError(str, th);
        }
    }

    C1864tx(C1812rx c1812rx, Ja ja) {
        this.b = c1812rx;
        this.a = ja;
    }
}
