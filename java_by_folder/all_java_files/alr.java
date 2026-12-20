package com.yandex.mobile.ads.impl;

import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class alr {
    private final List<als> a;

    public alr(List<als> list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.a.equals(((alr) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
