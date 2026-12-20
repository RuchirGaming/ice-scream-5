package com.pgl.sys.ces.d;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class c {
    private static b a;

    public static b a(Context context, String str, int i, a aVar) {
        if (a == null) {
            synchronized (c.class) {
                if (a == null) {
                    a = com.pgl.sys.ces.b.a(context, str, i, aVar);
                }
            }
        }
        return a;
    }
}
