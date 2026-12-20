package com.tapjoy.internal;

import android.app.Activity;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class gv {
    public static gv a;

    protected abstract void a(Activity activity);

    public static void b(Activity activity) {
        gv gvVar = a;
        if (gvVar != null) {
            gvVar.a(activity);
        }
    }
}
