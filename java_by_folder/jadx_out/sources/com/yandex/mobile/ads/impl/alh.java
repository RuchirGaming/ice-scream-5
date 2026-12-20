package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class alh {
    private final avo<apm> a;

    public alh(avo<apm> avoVar) {
        this.a = avoVar;
    }

    public final avo<apm> a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.a.equals(((alh) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
