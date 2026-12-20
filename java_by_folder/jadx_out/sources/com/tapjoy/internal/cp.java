package com.tapjoy.internal;

import android.webkit.WebView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class cp {
    public final cv a;
    final String e;
    public final String f;
    public final String g;
    public final cq h;
    public final List<cw> c = new ArrayList();
    public final Map<String, cw> d = new HashMap();
    final WebView b = null;

    public cp(cv cvVar, String str, List<cw> list, String str2, String str3, cq cqVar) {
        this.a = cvVar;
        this.e = str;
        this.h = cqVar;
        if (list != null) {
            this.c.addAll(list);
            for (cw cwVar : list) {
                this.d.put(UUID.randomUUID().toString(), cwVar);
            }
        }
        this.g = str2;
        this.f = str3;
    }
}
