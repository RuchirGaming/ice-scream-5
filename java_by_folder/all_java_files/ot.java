package com.yandex.mobile.ads.impl;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ot extends nv {
    public ot(final yc ycVar, int i, long j, long j2) {
        long j3;
        long j4;
        ycVar.getClass();
        nv.d dVar = new nv.d() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$PVK4QRzw_Yq-EmvQZKMMWvW3s4A
            @Override // com.yandex.mobile.ads.impl.nv.d
            public final long timeUsToTargetTime(long j5) {
                return ycVar.a(j5);
            }
        };
        a aVar = new a(ycVar, i, (byte) 0);
        long jA = ycVar.a();
        long j5 = ycVar.j;
        if (ycVar.d > 0) {
            j3 = (((long) ycVar.d) + ((long) ycVar.c)) / 2;
            j4 = 1;
        } else {
            j3 = ((((ycVar.a != ycVar.b || ycVar.a <= 0) ? PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM : ycVar.a) * ((long) ycVar.g)) * ((long) ycVar.h)) / 8;
            j4 = 64;
        }
        super(dVar, aVar, jA, j5, j, j2, j3 + j4, Math.max(6, ycVar.c));
    }

    private static final class a implements nv.f {
        private final yc a;
        private final int b;
        private final og.a c;

        @Override // com.yandex.mobile.ads.impl.nv.f
        public /* synthetic */ void a() {
            nv.f.CC.$default$a(this);
        }

        /* synthetic */ a(yc ycVar, int i, byte b) {
            this(ycVar, i);
        }

        private a(yc ycVar, int i) {
            this.a = ycVar;
            this.b = i;
            this.c = new og.a();
        }

        @Override // com.yandex.mobile.ads.impl.nv.f
        public final nv.e a(oc ocVar, long j) throws InterruptedException, IOException {
            long jC = ocVar.c();
            long jA = a(ocVar);
            long jB = ocVar.b();
            ocVar.c(Math.max(6, this.a.c));
            long jA2 = a(ocVar);
            long jB2 = ocVar.b();
            if (jA <= j && jA2 > j) {
                return nv.e.a(jB);
            }
            if (jA2 <= j) {
                return nv.e.b(jA2, jB2);
            }
            return nv.e.a(jA, jC);
        }

        private long a(oc ocVar) throws InterruptedException, IOException {
            while (ocVar.b() < ocVar.d() - 6 && !og.a(ocVar, this.a, this.b, this.c)) {
                ocVar.c(1);
            }
            if (ocVar.b() >= ocVar.d() - 6) {
                ocVar.c((int) (ocVar.d() - ocVar.b()));
                return this.a.j;
            }
            return this.c.a;
        }
    }
}
