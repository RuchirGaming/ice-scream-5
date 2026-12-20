package com.yandex.metrica.impl.ob;

import android.text.TextUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
/* synthetic */ class Rw {
    static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[TextUtils.TruncateAt.values().length];
        a = iArr;
        try {
            iArr[TextUtils.TruncateAt.START.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[TextUtils.TruncateAt.END.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[TextUtils.TruncateAt.MIDDLE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[TextUtils.TruncateAt.MARQUEE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
