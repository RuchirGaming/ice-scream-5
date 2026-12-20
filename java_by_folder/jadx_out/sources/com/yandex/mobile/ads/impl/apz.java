package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class apz {
    private static final Object a = new Object();
    private static volatile apz b;
    private final apy c = new apy();
    private xb d;

    private apz() {
    }

    public static apz a() {
        if (b == null) {
            synchronized (a) {
                if (b == null) {
                    b = new apz();
                }
            }
        }
        return b;
    }

    public final xb a(Context context) {
        if (this.d == null) {
            File fileA = ca.a(context, "mobileads-video-cache");
            this.d = new xs(fileA, new xr(fi.a(fileA, 20971520L)), new my(context));
        }
        return this.d;
    }
}
