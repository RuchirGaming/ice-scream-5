package com.yandex.metrica.impl.ob;

import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1626kv implements N {
    private final C1914vv a;
    private final Qu<CellInfoGsm> b;
    private final Qu<CellInfoCdma> c;
    private final Qu<CellInfoLte> d;
    private final Qu<CellInfo> e;
    private final N[] f;

    public C1626kv() {
        this(new C1680mv());
    }

    public void a(CellInfo cellInfo, Vu.a aVar) {
        this.a.a(cellInfo, aVar);
        if (cellInfo instanceof CellInfoGsm) {
            this.b.a((CellInfoGsm) cellInfo, aVar);
            return;
        }
        if (cellInfo instanceof CellInfoCdma) {
            this.c.a((CellInfoCdma) cellInfo, aVar);
            return;
        }
        if (cellInfo instanceof CellInfoLte) {
            this.d.a((CellInfoLte) cellInfo, aVar);
        } else if (C1818sd.a(18) && (cellInfo instanceof CellInfoWcdma)) {
            this.e.a((CellInfoWcdma) cellInfo, aVar);
        }
    }

    private C1626kv(Qu<CellInfo> qu) {
        this(new C1914vv(), new C1707nv(), new C1653lv(), new C1733ov(), C1818sd.a(18) ? new C1759pv() : qu);
    }

    C1626kv(C1914vv c1914vv, Qu<CellInfoGsm> qu, Qu<CellInfoCdma> qu2, Qu<CellInfoLte> qu3, Qu<CellInfo> qu4) {
        this.a = c1914vv;
        this.b = qu;
        this.c = qu2;
        this.d = qu3;
        this.e = qu4;
        this.f = new N[]{qu, qu2, qu4, qu3};
    }

    @Override // com.yandex.metrica.impl.ob.N
    public void a(Gt gt) {
        for (N n : this.f) {
            n.a(gt);
        }
    }
}
