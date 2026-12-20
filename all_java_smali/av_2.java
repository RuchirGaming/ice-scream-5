package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class av {
    private static final Object a = new Object();
    private static volatile av b;
    private final List<String> c = new ArrayList();
    private final List<String> d = new ArrayList();

    private av() {
    }

    public static av a() {
        if (b == null) {
            synchronized (a) {
                if (b == null) {
                    b = new av();
                }
            }
        }
        return b;
    }

    public final void a(String str) {
        synchronized (a) {
            this.c.add(str);
        }
    }

    public final void b(String str) {
        synchronized (a) {
            this.d.add(str);
        }
    }

    public final List<String> b() {
        ArrayList arrayList;
        synchronized (a) {
            arrayList = new ArrayList(this.c);
        }
        return arrayList;
    }

    public final List<String> c() {
        ArrayList arrayList;
        synchronized (a) {
            arrayList = new ArrayList(this.d);
        }
        return arrayList;
    }
}
