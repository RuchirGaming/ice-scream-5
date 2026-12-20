package com.yandex.mobile.ads.impl;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class qb extends qh {
    private yc a;
    private a b;

    qb() {
    }

    public static boolean a(yk ykVar) {
        return ykVar.b() >= 5 && ykVar.g() == 127 && ykVar.m() == 1179402563;
    }

    @Override // com.yandex.mobile.ads.impl.qh
    protected final void a(boolean z) {
        super.a(z);
        if (z) {
            this.a = null;
            this.b = null;
        }
    }

    private static boolean a(byte[] bArr) {
        return bArr[0] == -1;
    }

    @Override // com.yandex.mobile.ads.impl.qh
    protected final long b(yk ykVar) {
        if (!a(ykVar.a)) {
            return -1L;
        }
        int i = (ykVar.a[2] & 255) >> 4;
        if (i == 6 || i == 7) {
            ykVar.d(4);
            ykVar.z();
        }
        int iA = og.a(ykVar, i);
        ykVar.c(0);
        return iA;
    }

    @Override // com.yandex.mobile.ads.impl.qh
    protected final boolean a(yk ykVar, long j, qh.a aVar) {
        byte[] bArr = ykVar.a;
        if (this.a == null) {
            this.a = new yc(bArr, 17);
            aVar.a = this.a.a(Arrays.copyOfRange(bArr, 9, ykVar.c()), (rx) null);
            return true;
        }
        if ((bArr[0] & 127) == 3) {
            this.b = new a();
            this.a = this.a.a(oh.a(ykVar));
            return true;
        }
        if (!a(bArr)) {
            return true;
        }
        a aVar2 = this.b;
        if (aVar2 != null) {
            aVar2.b(j);
            aVar.b = this.b;
        }
        return false;
    }

    private class a implements qf {
        private long b = -1;
        private long c = -1;

        public a() {
        }

        public final void b(long j) {
            this.b = j;
        }

        @Override // com.yandex.mobile.ads.impl.qf
        public final long a(oc ocVar) throws InterruptedException, IOException {
            long j = this.c;
            if (j < 0) {
                return -1L;
            }
            long j2 = -(j + 2);
            this.c = -1L;
            return j2;
        }

        @Override // com.yandex.mobile.ads.impl.qf
        public final void a(long j) {
            xu.b(qb.this.a.k);
            long[] jArr = qb.this.a.k.a;
            this.c = jArr[yw.a(jArr, j, true)];
        }

        @Override // com.yandex.mobile.ads.impl.qf
        public final on a() {
            xu.b(this.b != -1);
            return new oi(qb.this.a, this.b);
        }
    }
}
