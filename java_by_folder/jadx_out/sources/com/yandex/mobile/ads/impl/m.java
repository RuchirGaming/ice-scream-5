package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.Intent;
import android.view.Window;
import android.widget.RelativeLayout;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class m {
    private static final Object a = new Object();
    private static volatile m b;
    private final Map<String, l> c = new HashMap();

    public static m a() {
        if (b == null) {
            synchronized (a) {
                if (b == null) {
                    b = new m();
                }
            }
        }
        return b;
    }

    private m() {
        a("window_type_browser", new j());
    }

    public final synchronized void a(String str, l lVar) {
        if (!this.c.containsKey(str)) {
            this.c.put(str, lVar);
        }
    }

    public final synchronized k a(Context context, RelativeLayout relativeLayout, n nVar, Intent intent, Window window) {
        l lVar;
        String stringExtra = intent.getStringExtra("window_type");
        if (stringExtra == null || (lVar = this.c.get(stringExtra)) == null) {
            return null;
        }
        return lVar.a(context, relativeLayout, nVar, intent, window);
    }
}
