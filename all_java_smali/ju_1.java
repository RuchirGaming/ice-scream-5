package com.yandex.mobile.ads.impl;

import android.location.Location;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ju {
    private final Object a;

    ju(Object obj) {
        this.a = obj;
    }

    final boolean a() {
        Object objA = km.a(this.a, "isComplete", new Object[0]);
        if (objA instanceof Boolean) {
            return ((Boolean) objA).booleanValue();
        }
        return false;
    }

    final Location b() {
        Object objA = km.a(this.a, "getResult", new Object[0]);
        if (objA instanceof Location) {
            return (Location) objA;
        }
        return null;
    }
}
