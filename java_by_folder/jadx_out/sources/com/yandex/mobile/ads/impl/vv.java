package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface vv {

    public interface b {
        vv[] a(a[] aVarArr, wd wdVar);
    }

    le a(int i);

    void a();

    void a(float f);

    int b();

    int b(int i);

    tu c();

    int d();

    le e();

    public static final class a {
        public final tu a;
        public final int[] b;
        public final int c;
        public final Object d;

        public a(tu tuVar, int... iArr) {
            this(tuVar, iArr, 0, null);
        }

        public a(tu tuVar, int[] iArr, int i, Object obj) {
            this.a = tuVar;
            this.b = iArr;
            this.c = i;
            this.d = obj;
        }
    }
}
