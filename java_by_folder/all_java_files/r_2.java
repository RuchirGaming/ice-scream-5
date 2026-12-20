package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class r extends arz {
    private static final long serialVersionUID = 9076708591501334094L;
    private final int b;

    private static boolean a(int i) {
        return i >= 500 && i <= 599;
    }

    public r(arl arlVar, int i) {
        super(arlVar);
        this.b = i;
    }

    r() {
        this.b = 11;
    }

    public final int a() {
        return this.b;
    }

    public static r a(arl arlVar) {
        r rVar;
        int i = arlVar != null ? arlVar.a : -1;
        if (204 == i) {
            rVar = new r(arlVar, 6);
        } else if (403 == i) {
            rVar = new r(arlVar, 10);
        } else if (404 == i) {
            rVar = new r(arlVar, 4);
        } else if (a(i)) {
            rVar = new r(arlVar, 9);
        } else if (-1 == i) {
            rVar = new r(arlVar, 7);
        } else {
            rVar = new r(arlVar, 8);
        }
        Integer.valueOf(i);
        return rVar;
    }

    public static r b(arl arlVar) {
        int i;
        int i2 = arlVar != null ? arlVar.a : -1;
        if (a(i2)) {
            i = 9;
        } else {
            i = -1 == i2 ? 7 : 8;
        }
        Integer.valueOf(i2);
        return new r(arlVar, i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.b == ((r) obj).b;
    }

    public final int hashCode() {
        return this.b;
    }
}
