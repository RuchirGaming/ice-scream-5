package com.yandex.mobile.ads.impl;

import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class oh {

    public static final class a {
        public yc a;

        public a(yc ycVar) {
            this.a = ycVar;
        }
    }

    public static rx a(oc ocVar, boolean z) throws Throwable {
        rx rxVarA = new ok().a(ocVar, z ? null : sr.a);
        if (rxVarA == null || rxVarA.a() == 0) {
            return null;
        }
        return rxVarA;
    }

    public static yc.a a(yk ykVar) {
        ykVar.d(1);
        int iK = ykVar.k();
        long jD = ykVar.d() + iK;
        int i = iK / 18;
        long[] jArrCopyOf = new long[i];
        long[] jArrCopyOf2 = new long[i];
        for (int i2 = 0; i2 < i; i2++) {
            long jQ = ykVar.q();
            if (jQ == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i2);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i2);
                break;
            }
            jArrCopyOf[i2] = jQ;
            jArrCopyOf2[i2] = ykVar.q();
            ykVar.d(2);
        }
        ykVar.d((int) (jD - ((long) ykVar.d())));
        return new yc.a(jArrCopyOf, jArrCopyOf2);
    }
}
