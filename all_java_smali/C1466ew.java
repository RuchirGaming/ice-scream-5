package com.yandex.metrica.impl.ob;

import android.util.Pair;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ew, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1466ew {
    private final C1710ny<C1493fw, Pair<Boolean, C1628kx.c>> a;
    private final int b;

    C1466ew(int i, int i2) {
        this.a = new C1520gw(i);
        this.b = i2;
    }

    void a(int i, String str, boolean z, C1628kx.c cVar) {
        if (str.length() <= this.b) {
            this.a.b(new C1493fw(i, str), new Pair<>(Boolean.valueOf(z), cVar));
        }
    }

    Pair<Boolean, C1628kx.c> a(int i, String str) {
        if (str.length() > this.b) {
            return null;
        }
        return this.a.b(new C1493fw(i, str));
    }

    void a() {
        this.a.a();
    }
}
