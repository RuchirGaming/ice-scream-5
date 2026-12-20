package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Ve {
    private final Jj a;

    public Ve(Jj jj) {
        this.a = jj;
    }

    public int a() {
        int iG = this.a.g();
        this.a.c(iG + 1).a();
        return iG;
    }

    public int a(int i) {
        int iA = this.a.a(i);
        this.a.a(i, iA + 1).a();
        return iA;
    }
}
