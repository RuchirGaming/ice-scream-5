package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class vz {
    public final int a;
    public final lr[] b;
    public final vw c;
    public final Object d;

    public vz(lr[] lrVarArr, vv[] vvVarArr, Object obj) {
        this.b = lrVarArr;
        this.c = new vw(vvVarArr);
        this.d = obj;
        this.a = lrVarArr.length;
    }

    public final boolean a(int i) {
        return this.b[i] != null;
    }

    public final boolean a(vz vzVar, int i) {
        return vzVar != null && yw.a(this.b[i], vzVar.b[i]) && yw.a(this.c.a(i), vzVar.c.a(i));
    }
}
