package com.yandex.mobile.ads.impl;

import com.google.android.gms.ads.AdError;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class fl {
    private final Map<String, Object> a;

    public fl(Map<String, Object> map) {
        this.a = map;
    }

    public final void a(String str, Object obj) {
        if (obj == null) {
            a(str);
        } else {
            this.a.put(str, obj);
        }
    }

    public final void b(String str, Object obj) {
        if (obj != null) {
            this.a.put(str, obj);
        }
    }

    public final void a(String str) {
        this.a.put(str, AdError.UNDEFINED_DOMAIN);
    }

    public final void a(Map<String, Object> map) {
        this.a.putAll(map);
    }

    public final Map<String, Object> a() {
        return this.a;
    }
}
