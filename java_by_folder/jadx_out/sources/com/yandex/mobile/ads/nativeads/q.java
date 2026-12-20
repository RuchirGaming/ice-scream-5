package com.yandex.mobile.ads.nativeads;

import com.yandex.mobile.ads.impl.alf;
import com.yandex.mobile.ads.impl.hg;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class q {
    private final com.yandex.mobile.ads.impl.aa a;
    private final hg b;
    private final alf c;

    public q(alf alfVar, com.yandex.mobile.ads.impl.aa aaVar, hg hgVar) {
        this.a = aaVar;
        this.b = hgVar;
        this.c = alfVar;
    }

    public final hg a() {
        return this.b;
    }

    public final com.yandex.mobile.ads.impl.aa b() {
        return this.a;
    }

    public final alf c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            q qVar = (q) obj;
            com.yandex.mobile.ads.impl.aa aaVar = this.a;
            if (aaVar == null ? qVar.a != null : !aaVar.equals(qVar.a)) {
                return false;
            }
            hg hgVar = this.b;
            if (hgVar == null ? qVar.b != null : !hgVar.equals(qVar.b)) {
                return false;
            }
            alf alfVar = this.c;
            if (alfVar != null) {
                return alfVar.equals(qVar.c);
            }
            if (qVar.c == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        com.yandex.mobile.ads.impl.aa aaVar = this.a;
        int iHashCode = (aaVar != null ? aaVar.hashCode() : 0) * 31;
        hg hgVar = this.b;
        int iHashCode2 = (iHashCode + (hgVar != null ? hgVar.hashCode() : 0)) * 31;
        alf alfVar = this.c;
        return iHashCode2 + (alfVar != null ? alfVar.hashCode() : 0);
    }
}
