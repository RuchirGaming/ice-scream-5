package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ri extends nv {
    public ri(yu yuVar, long j, long j2, int i) {
        super(new nv.b(), new a(i, yuVar), j, j + 1, 0L, j2, 188L, 940);
    }

    private static final class a implements nv.f {
        private final yu a;
        private final yk b = new yk();
        private final int c;

        public a(int i, yu yuVar) {
            this.c = i;
            this.a = yuVar;
        }

        @Override // com.yandex.mobile.ads.impl.nv.f
        public final nv.e a(oc ocVar, long j) throws InterruptedException, IOException {
            int iA;
            int iA2;
            long jC = ocVar.c();
            int iMin = (int) Math.min(112800L, ocVar.d() - jC);
            this.b.a(iMin);
            ocVar.d(this.b.a, 0, iMin);
            yk ykVar = this.b;
            int iC = ykVar.c();
            long j2 = -1;
            long j3 = -1;
            long j4 = -9223372036854775807L;
            while (ykVar.b() >= 188 && (iA2 = (iA = rm.a(ykVar.a, ykVar.d(), iC)) + TsExtractor.TS_PACKET_SIZE) <= iC) {
                long jA = rm.a(ykVar, iA, this.c);
                if (jA != C.TIME_UNSET) {
                    long jB = this.a.b(jA);
                    if (jB > j) {
                        if (j4 == C.TIME_UNSET) {
                            return nv.e.a(jB, jC);
                        }
                        return nv.e.a(jC + j3);
                    }
                    if (100000 + jB > j) {
                        return nv.e.a(jC + ((long) iA));
                    }
                    j3 = iA;
                    j4 = jB;
                }
                ykVar.c(iA2);
                j2 = iA2;
            }
            if (j4 != C.TIME_UNSET) {
                return nv.e.b(j4, jC + j2);
            }
            return nv.e.a;
        }

        @Override // com.yandex.mobile.ads.impl.nv.f
        public final void a() {
            this.b.a(yw.f);
        }
    }
}
