package com.yandex.mobile.ads.nativeads;

import com.yandex.mobile.ads.impl.aky;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class bb {
    private final String a;
    private final a b;

    public enum a {
        TEXT,
        IMAGE
    }

    bb(aky akyVar) {
        this.a = akyVar.a();
        this.b = akyVar.b();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            bb bbVar = (bb) obj;
            String str = this.a;
            if (str == null ? bbVar.a != null : !str.equals(bbVar.a)) {
                return false;
            }
            if (this.b == bbVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.a;
        return ((str != null ? str.hashCode() : 0) * 31) + this.b.hashCode();
    }
}
