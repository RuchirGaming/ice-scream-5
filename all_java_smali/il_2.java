package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class il implements ie, ig {
    private final String b;
    private final String c;
    private final ig d;
    private final Object a = new Object();
    private final Map<ie, Object> e = new WeakHashMap();

    public il(String str, String str2, ig igVar) {
        this.b = str;
        this.c = str2;
        this.d = igVar;
    }

    @Override // com.yandex.mobile.ads.impl.ig
    public final void a(ie ieVar) {
        synchronized (this.a) {
            this.e.put(ieVar, null);
            this.d.a(this);
        }
    }

    @Override // com.yandex.mobile.ads.impl.ig
    public final void b(ie ieVar) {
        synchronized (this.a) {
            this.e.remove(ieVar);
            if (this.e.isEmpty()) {
                this.d.b(this);
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.ie
    public final void a(ih ihVar) {
        synchronized (this.a) {
            ih ihVar2 = new ih(TextUtils.isEmpty(this.c) ? ihVar.a() : this.c, ihVar.b(), TextUtils.isEmpty(this.b) ? ihVar.c() : this.b);
            Iterator<ie> it = this.e.keySet().iterator();
            while (it.hasNext()) {
                it.next().a(ihVar2);
            }
            this.e.clear();
        }
    }
}
