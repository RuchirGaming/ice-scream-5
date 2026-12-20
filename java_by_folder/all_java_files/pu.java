package com.yandex.mobile.ads.impl;

import java.util.UUID;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class pu {

    private static class a {
        private final UUID a;
        private final int b;
        private final byte[] c;

        public a(UUID uuid, int i, byte[] bArr) {
            this.a = uuid;
            this.b = i;
            this.c = bArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000e  */
    public static UUID a(byte[] bArr) {
        a aVar;
        yk ykVar = new yk(bArr);
        if (ykVar.c() < 32) {
            aVar = null;
        } else {
            ykVar.c(0);
            if (ykVar.o() == ykVar.b() + 4 && ykVar.o() == 1886614376) {
                int iA = pm.a(ykVar.o());
                if (iA > 1) {
                    ye.c("PsshAtomUtil", "Unsupported pssh version: ".concat(String.valueOf(iA)));
                } else {
                    UUID uuid = new UUID(ykVar.q(), ykVar.q());
                    if (iA == 1) {
                        ykVar.d(ykVar.u() * 16);
                    }
                    int iU = ykVar.u();
                    if (iU == ykVar.b()) {
                        byte[] bArr2 = new byte[iU];
                        ykVar.a(bArr2, 0, iU);
                        aVar = new a(uuid, iA, bArr2);
                    }
                }
                aVar = null;
            } else {
                aVar = null;
            }
        }
        if (aVar == null) {
            return null;
        }
        return aVar.a;
    }
}
