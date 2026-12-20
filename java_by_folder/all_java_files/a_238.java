package com.fyber.inneractive.sdk.player.c.h.a;

import android.util.Log;
import com.fyber.inneractive.sdk.player.c.d.n;
import com.fyber.inneractive.sdk.player.c.k.k;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class a {
    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    public static void a(long j, k kVar, n[] nVarArr) {
        boolean z;
        while (kVar.b() > 1) {
            int iA = a(kVar);
            int iA2 = a(kVar);
            if (iA2 == -1 || iA2 > kVar.b()) {
                Log.w("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                kVar.c(kVar.c);
            } else {
                if (iA != 4 || iA2 < 8) {
                    z = false;
                } else {
                    int i = kVar.b;
                    int iD = kVar.d();
                    int iE = kVar.e();
                    int iJ = kVar.j();
                    int iD2 = kVar.d();
                    kVar.c(i);
                    if (iD == 181 && iE == 49 && iJ == 1195456820 && iD2 == 3) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    kVar.d(8);
                    int iD3 = kVar.d() & 31;
                    kVar.d(1);
                    int i2 = iD3 * 3;
                    int i3 = kVar.b;
                    for (n nVar : nVarArr) {
                        kVar.c(i3);
                        nVar.a(kVar, i2);
                        nVar.a(j, 1, i2, 0, null);
                    }
                    kVar.d(iA2 - (i2 + 10));
                } else {
                    kVar.d(iA2);
                }
            }
        }
    }

    private static int a(k kVar) {
        int i = 0;
        while (kVar.b() != 0) {
            int iD = kVar.d();
            i += iD;
            if (iD != 255) {
                return i;
            }
        }
        return -1;
    }
}
