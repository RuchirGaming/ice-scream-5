package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class jq {
    private final Object a;

    jq(Object obj) {
        this.a = obj;
    }

    final ju a() {
        Object objA = km.a(this.a, "getLastLocation", new Object[0]);
        if (objA != null) {
            return new ju(objA);
        }
        return null;
    }
}
