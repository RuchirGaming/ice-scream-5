package com.tapjoy.internal;

import android.graphics.Point;
import android.graphics.Rect;
import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class be {
    public static final bd<Point> a = new bd<Point>() { // from class: com.tapjoy.internal.be.1
        @Override // com.tapjoy.internal.bd
        public final /* synthetic */ Point a(bi biVar) {
            Point point = new Point();
            biVar.h();
            while (biVar.j()) {
                String strL = biVar.l();
                if ("x".equals(strL)) {
                    point.x = biVar.r();
                } else if ("y".equals(strL)) {
                    point.y = biVar.r();
                } else {
                    biVar.s();
                }
            }
            biVar.i();
            return point;
        }
    };
    public static final bd<Rect> b = new bd<Rect>() { // from class: com.tapjoy.internal.be.2
        @Override // com.tapjoy.internal.bd
        public final /* synthetic */ Rect a(bi biVar) {
            Rect rect = new Rect();
            int i = AnonymousClass3.a[biVar.k().ordinal()];
            if (i == 1) {
                biVar.f();
                rect.left = biVar.r();
                rect.top = biVar.r();
                rect.right = biVar.r();
                rect.bottom = biVar.r();
                while (biVar.j()) {
                    biVar.s();
                }
                biVar.g();
            } else if (i == 2) {
                biVar.h();
                while (biVar.j()) {
                    String strL = biVar.l();
                    if ("left".equals(strL)) {
                        rect.left = biVar.r();
                    } else if (TJAdUnitConstants.String.TOP.equals(strL)) {
                        rect.top = biVar.r();
                    } else if ("right".equals(strL)) {
                        rect.right = biVar.r();
                    } else if (TJAdUnitConstants.String.BOTTOM.equals(strL)) {
                        rect.bottom = biVar.r();
                    } else {
                        biVar.s();
                    }
                }
                biVar.i();
            } else {
                throw new IllegalStateException("Unexpected token: " + biVar.k());
            }
            return rect;
        }
    };

    /* JADX INFO: renamed from: com.tapjoy.internal.be$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[bn.values().length];
            a = iArr;
            try {
                iArr[bn.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[bn.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }
}
