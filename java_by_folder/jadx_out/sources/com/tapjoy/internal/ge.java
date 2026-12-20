package com.tapjoy.internal;

import android.content.Context;
import com.tapjoy.TJPlacementListener;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
abstract class ge {
    private static final ge a;
    private static ge b;

    public abstract Object a(Context context, String str, TJPlacementListener tJPlacementListener);

    public abstract Object b();

    ge() {
    }

    static {
        gf gfVar = new gf();
        a = gfVar;
        b = gfVar;
    }

    static ge a() {
        return b;
    }
}
