package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1708nw implements Ow {
    private final Xv a;

    C1708nw() {
        this(new Xv());
    }

    @Override // com.yandex.metrica.impl.ob.Ow
    public boolean a(String str, C1812rx c1812rx) {
        if (c1812rx.g) {
            return this.a.a(str, c1812rx);
        }
        return !C1818sd.a("allow-parsing", str);
    }

    C1708nw(Xv xv) {
        this.a = xv;
    }
}
