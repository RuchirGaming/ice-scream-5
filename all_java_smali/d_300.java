package com.iab.omid.library.adcolony.b;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class d {
    private static d b = new d();
    private Context a;

    private d() {
    }

    public static d a() {
        return b;
    }

    public void a(Context context) {
        this.a = context != null ? context.getApplicationContext() : null;
    }

    public Context b() {
        return this.a;
    }
}
