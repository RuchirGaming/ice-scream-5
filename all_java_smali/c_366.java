package com.fyber.inneractive.sdk.player.c.l;

import com.fyber.inneractive.sdk.player.c.k.i;
import com.fyber.inneractive.sdk.player.c.k.k;
import com.fyber.inneractive.sdk.player.c.l;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class c {
    public final List<byte[]> a;
    public final int b;

    public static c a(k kVar) throws l {
        try {
            kVar.d(21);
            int iD = kVar.d() & 3;
            int iD2 = kVar.d();
            int i = kVar.b;
            int i2 = 0;
            for (int i3 = 0; i3 < iD2; i3++) {
                kVar.d(1);
                int iE = kVar.e();
                for (int i4 = 0; i4 < iE; i4++) {
                    int iE2 = kVar.e();
                    i2 += iE2 + 4;
                    kVar.d(iE2);
                }
            }
            kVar.c(i);
            byte[] bArr = new byte[i2];
            int i5 = 0;
            for (int i6 = 0; i6 < iD2; i6++) {
                kVar.d(1);
                int iE3 = kVar.e();
                for (int i7 = 0; i7 < iE3; i7++) {
                    int iE4 = kVar.e();
                    System.arraycopy(i.a, 0, bArr, i5, i.a.length);
                    int length = i5 + i.a.length;
                    System.arraycopy(kVar.a, kVar.b, bArr, length, iE4);
                    i5 = length + iE4;
                    kVar.d(iE4);
                }
            }
            return new c(i2 == 0 ? null : Collections.singletonList(bArr), iD + 1);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new l("Error parsing HEVC config", e);
        }
    }

    private c(List<byte[]> list, int i) {
        this.a = list;
        this.b = i;
    }
}
