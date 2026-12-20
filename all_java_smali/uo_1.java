package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class uo {
    public static void a(long j, yk ykVar, op[] opVarArr) {
        while (true) {
            if (ykVar.b() <= 1) {
                return;
            }
            int iA = a(ykVar);
            int iA2 = a(ykVar);
            int iD = ykVar.d() + iA2;
            if (iA2 == -1 || iA2 > ykVar.b()) {
                ye.c("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                iD = ykVar.c();
            } else if (iA == 4 && iA2 >= 8) {
                int iG = ykVar.g();
                int iH = ykVar.h();
                int iO = iH == 49 ? ykVar.o() : 0;
                int iG2 = ykVar.g();
                if (iH == 47) {
                    ykVar.d(1);
                }
                boolean z = iG == 181 && (iH == 49 || iH == 47) && iG2 == 3;
                if (iH == 49) {
                    z &= iO == 1195456820;
                }
                if (z) {
                    b(j, ykVar, opVarArr);
                }
            }
            ykVar.c(iD);
        }
    }

    public static void b(long j, yk ykVar, op[] opVarArr) {
        int iG = ykVar.g();
        if ((iG & 64) != 0) {
            ykVar.d(1);
            int i = (iG & 31) * 3;
            int iD = ykVar.d();
            for (op opVar : opVarArr) {
                ykVar.c(iD);
                opVar.a(ykVar, i);
                opVar.a(j, 1, i, 0, null);
            }
        }
    }

    private static int a(yk ykVar) {
        int i = 0;
        while (ykVar.b() != 0) {
            int iG = ykVar.g();
            i += iG;
            if (iG != 255) {
                return i;
            }
        }
        return -1;
    }
}
