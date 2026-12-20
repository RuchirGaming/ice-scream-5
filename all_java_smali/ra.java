package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ra implements rl {
    private final qs a;
    private final yj b = new yj(new byte[10]);
    private int c = 0;
    private int d;
    private yu e;
    private boolean f;
    private boolean g;
    private boolean h;
    private int i;
    private int j;
    private boolean k;
    private long l;

    public ra(qs qsVar) {
        this.a = qsVar;
    }

    @Override // com.yandex.mobile.ads.impl.rl
    public final void a(yu yuVar, od odVar, rl.d dVar) {
        this.e = yuVar;
        this.a.a(odVar, dVar);
    }

    @Override // com.yandex.mobile.ads.impl.rl
    public final void a() {
        this.c = 0;
        this.d = 0;
        this.h = false;
        this.a.a();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    /* JADX WARN: Code duplicated, block: B:22:0x0058  */
    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX WARN: Code duplicated, block: B:25:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x005f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0068  */
    /* JADX WARN: Code duplicated, block: B:31:0x006c  */
    /* JADX WARN: Code duplicated, block: B:34:0x007e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0092  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:77:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0083 -> B:37:0x0088). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.yandex.mobile.ads.impl.rl
    public final void a(com.yandex.mobile.ads.impl.yk r17, int r18) throws com.yandex.mobile.ads.impl.lk {
        /*
            Method dump skipped, instruction units count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.mobile.ads.impl.ra.a(com.yandex.mobile.ads.impl.yk, int):void");
    }

    private void a(int i) {
        this.c = i;
        this.d = 0;
    }

    private boolean a(yk ykVar, byte[] bArr, int i) {
        int iMin = Math.min(ykVar.b(), i - this.d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            ykVar.d(iMin);
        } else {
            ykVar.a(bArr, this.d, iMin);
        }
        int i2 = this.d + iMin;
        this.d = i2;
        return i2 == i;
    }
}
