package com.tapjoy.internal;

import android.graphics.Point;
import java.net.URL;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class hx {
    public static final bd<hx> d = new bd<hx>() { // from class: com.tapjoy.internal.hx.1
        private static Point b(bi biVar) {
            biVar.h();
            Point point = null;
            while (biVar.j()) {
                if ("offset".equals(biVar.l())) {
                    biVar.h();
                    int iR = 0;
                    int iR2 = 0;
                    while (biVar.j()) {
                        String strL = biVar.l();
                        if ("x".equals(strL)) {
                            iR = biVar.r();
                        } else if ("y".equals(strL)) {
                            iR2 = biVar.r();
                        } else {
                            biVar.s();
                        }
                    }
                    biVar.i();
                    point = new Point(iR, iR2);
                } else {
                    biVar.s();
                }
            }
            biVar.i();
            return point;
        }

        @Override // com.tapjoy.internal.bd
        public final /* synthetic */ hx a(bi biVar) {
            biVar.h();
            hz hzVar = null;
            Point pointB = null;
            Point pointB2 = null;
            while (biVar.j()) {
                String strL = biVar.l();
                if ("image".equals(strL)) {
                    String strM = biVar.m();
                    if (!js.c(strM)) {
                        hzVar = new hz(new URL(strM));
                    }
                } else if ("landscape".equals(strL)) {
                    pointB = b(biVar);
                } else if ("portrait".equals(strL)) {
                    pointB2 = b(biVar);
                } else {
                    biVar.s();
                }
            }
            biVar.i();
            return new hx(hzVar, pointB, pointB2);
        }
    };
    public final hz a;
    public final Point b;
    public final Point c;

    public hx(hz hzVar, Point point, Point point2) {
        this.a = hzVar;
        this.b = point;
        this.c = point2;
    }
}
