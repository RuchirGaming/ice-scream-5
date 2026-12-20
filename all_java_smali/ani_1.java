package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ani {
    private static final Object a = new Object();
    private static volatile ani b;
    private final aof c;
    private String[] d;

    private ani(Context context) {
        this.c = new aof(context);
    }

    public static ani a(Context context) {
        if (b == null) {
            synchronized (a) {
                if (b == null) {
                    b = new ani(context.getApplicationContext());
                }
            }
        }
        return b;
    }

    public final String[] a() {
        if (this.d == null) {
            ArrayList arrayList = new ArrayList();
            if (this.c.a("com.android.launcher.permission.INSTALL_SHORTCUT") && this.c.a("com.android.launcher.permission.UNINSTALL_SHORTCUT")) {
                arrayList.add("shortcut");
            }
            this.d = (String[]) arrayList.toArray(new String[arrayList.size()]);
        }
        return this.d;
    }
}
