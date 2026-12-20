package com.yandex.metrica.impl.ob;

import android.telephony.CellInfo;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1914vv implements InterfaceC1599jv<CellInfo> {
    private C1415cy a;

    public C1914vv() {
        this(new C1415cy());
    }

    public void a(CellInfo cellInfo, Vu.a aVar) {
        aVar.a(a(cellInfo.getTimeStamp())).a(cellInfo.isRegistered());
    }

    C1914vv(C1415cy c1415cy) {
        this.a = c1415cy;
    }

    private Long a(long j) {
        Long lValueOf = null;
        if (j <= 0) {
            return null;
        }
        long jE = this.a.e(j, TimeUnit.NANOSECONDS);
        if (jE > 0 && jE < TimeUnit.HOURS.toSeconds(1L)) {
            lValueOf = Long.valueOf(jE);
        }
        if (lValueOf != null) {
            return lValueOf;
        }
        long jB = this.a.b(j, TimeUnit.NANOSECONDS);
        return (jB <= 0 || jB >= TimeUnit.HOURS.toSeconds(1L)) ? lValueOf : Long.valueOf(jB);
    }
}
