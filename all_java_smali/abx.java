package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class abx {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.abx$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ar.a.values().length];
            a = iArr;
            try {
                iArr[ar.a.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ar.a.STICKY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ar.a.FLEXIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ar.a.SCREEN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static boolean a(Context context, ar arVar) {
        return a(context, arVar, fo.c(context), fo.d(context));
    }

    public static boolean b(Context context, ar arVar) {
        return a(context, arVar, fo.d(context), fo.c(context));
    }

    private static boolean a(Context context, ar arVar, int i, int i2) {
        if (arVar != null) {
            int iB = arVar.b(context);
            int iA = arVar.a(context);
            if (iB <= i && iA <= i2) {
                return true;
            }
        }
        return false;
    }

    public static boolean a(Context context, ar arVar, ar arVar2) {
        int iB = arVar2.b(context);
        int iA = arVar2.a(context);
        int iB2 = arVar.b(context);
        int iA2 = arVar.a(context);
        int i = AnonymousClass1.a[arVar2.c().ordinal()];
        return (i == 1 ? !(iB2 > iB || iB <= 0 || iA2 > iA) : !(i == 2 || i == 3 ? iB2 > iB || iB <= 0 || (iA2 > iA && iA != 0) : i != 4)) && a(context, arVar);
    }
}
