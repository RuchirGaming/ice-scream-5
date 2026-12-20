package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class Za {
    private static volatile Za a;
    private static final Object b = new Object();
    private String c;

    private Za(Context context) {
        this.c = C1843tc.a(context.getResources().getConfiguration().locale);
        C1742pe.a().a(this, C1975ye.class, C1871ue.a(new Ya(this)).a());
    }

    public static Za a(Context context) {
        if (a == null) {
            synchronized (b) {
                if (a == null) {
                    a = new Za(context.getApplicationContext());
                }
            }
        }
        return a;
    }

    public String a() {
        return this.c;
    }
}
