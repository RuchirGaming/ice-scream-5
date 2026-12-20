package com.yandex.metrica.impl.ob;

import com.google.android.exoplayer2.offline.DownloadService;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ih, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1558ih extends AbstractC1505gh {
    C1558ih(Qe qe, C1796rh c1796rh) {
        this(qe, c1796rh, new C1926wh(qe.i(), DownloadService.KEY_FOREGROUND), C1490ft.a(), new C1441dy());
    }

    C1558ih(Qe qe, C1796rh c1796rh, C1926wh c1926wh, Ja ja, C1441dy c1441dy) {
        super(qe, c1796rh, c1926wh, C1771qh.a(EnumC1952xh.FOREGROUND).a(), ja, c1441dy);
    }
}
