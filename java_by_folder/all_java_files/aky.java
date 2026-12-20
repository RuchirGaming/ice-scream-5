package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aky {
    private final String a;
    private final com.yandex.mobile.ads.nativeads.bb.a b;

    public aky(com.yandex.mobile.ads.nativeads.bb.a aVar, String str) {
        this.b = aVar;
        this.a = str;
    }

    public final String a() {
        return this.a;
    }

    public final com.yandex.mobile.ads.nativeads.bb.a b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            aky akyVar = (aky) obj;
            String str = this.a;
            if (str == null ? akyVar.a != null : !str.equals(akyVar.a)) {
                return false;
            }
            if (this.b == akyVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        com.yandex.mobile.ads.nativeads.bb.a aVar = this.b;
        return iHashCode + (aVar != null ? aVar.hashCode() : 0);
    }
}
