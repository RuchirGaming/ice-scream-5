package com.google.android.play.core.appupdate;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final /* synthetic */ class w {
    private static y a;

    static synchronized y a(Context context) {
        if (a == null) {
            x xVar = new x(null);
            xVar.b(new g(com.google.android.play.core.splitcompat.p.c(context)));
            a = xVar.a();
        }
        return a;
    }
}
