package com.yandex.mobile.ads.impl;

import android.util.Pair;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class rq {
    public static rp a(oc ocVar) throws InterruptedException, IOException {
        a aVarA;
        byte[] bArr;
        xu.b(ocVar);
        yk ykVar = new yk(16);
        if (a.a(ocVar, ykVar).a != 1380533830) {
            return null;
        }
        ocVar.d(ykVar.a, 0, 4);
        ykVar.c(0);
        int iO = ykVar.o();
        if (iO != 1463899717) {
            ye.d("WavHeaderReader", "Unsupported RIFF format: ".concat(String.valueOf(iO)));
            return null;
        }
        while (true) {
            aVarA = a.a(ocVar, ykVar);
            if (aVarA.a == 1718449184) {
                break;
            }
            ocVar.c((int) aVarA.b);
        }
        xu.b(aVarA.b >= 16);
        ocVar.d(ykVar.a, 0, 16);
        ykVar.c(0);
        int i = ykVar.i();
        int i2 = ykVar.i();
        int iV = ykVar.v();
        int iV2 = ykVar.v();
        int i3 = ykVar.i();
        int i4 = ykVar.i();
        int i5 = ((int) aVarA.b) - 16;
        if (i5 > 0) {
            byte[] bArr2 = new byte[i5];
            ocVar.d(bArr2, 0, i5);
            bArr = bArr2;
        } else {
            bArr = yw.f;
        }
        return new rp(i, i2, iV, iV2, i3, i4, bArr);
    }

    public static Pair<Long, Long> b(oc ocVar) throws InterruptedException, IOException {
        xu.b(ocVar);
        ocVar.a();
        yk ykVar = new yk(8);
        a aVarA = a.a(ocVar, ykVar);
        while (aVarA.a != 1684108385) {
            if (aVarA.a != 1380533830 && aVarA.a != 1718449184) {
                ye.c("WavHeaderReader", "Ignoring unknown WAV chunk: " + aVarA.a);
            }
            long j = aVarA.b + 8;
            if (aVarA.a == 1380533830) {
                j = 12;
            }
            if (j > 2147483647L) {
                throw new lk("Chunk is too large (~2GB+) to skip; id: " + aVarA.a);
            }
            ocVar.b((int) j);
            aVarA = a.a(ocVar, ykVar);
        }
        ocVar.b(8);
        long jC = ocVar.c();
        long j2 = aVarA.b + jC;
        long jD = ocVar.d();
        if (jD != -1 && j2 > jD) {
            ye.c("WavHeaderReader", "Data exceeds input length: " + j2 + ", " + jD);
            j2 = jD;
        }
        return Pair.create(Long.valueOf(jC), Long.valueOf(j2));
    }

    private static final class a {
        public final int a;
        public final long b;

        private a(int i, long j) {
            this.a = i;
            this.b = j;
        }

        public static a a(oc ocVar, yk ykVar) throws InterruptedException, IOException {
            ocVar.d(ykVar.a, 0, 8);
            ykVar.c(0);
            return new a(ykVar.o(), ykVar.n());
        }
    }
}
