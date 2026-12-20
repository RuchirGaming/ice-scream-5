package com.fyber.inneractive.sdk.player.c.l;

import com.fyber.inneractive.sdk.player.c.k.i;
import com.fyber.inneractive.sdk.player.c.k.k;
import com.fyber.inneractive.sdk.player.c.l;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class a {
    public final List<byte[]> a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;

    public static a a(k kVar) throws l {
        int i;
        int i2;
        float f;
        try {
            kVar.d(4);
            int iD = (kVar.d() & 3) + 1;
            if (iD == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iD2 = kVar.d() & 31;
            for (int i3 = 0; i3 < iD2; i3++) {
                arrayList.add(b(kVar));
            }
            int iD3 = kVar.d();
            for (int i4 = 0; i4 < iD3; i4++) {
                arrayList.add(b(kVar));
            }
            if (iD2 > 0) {
                i.b bVarA = i.a((byte[]) arrayList.get(0), iD, ((byte[]) arrayList.get(0)).length);
                int i5 = bVarA.b;
                int i6 = bVarA.c;
                f = bVarA.d;
                i = i5;
                i2 = i6;
            } else {
                i = -1;
                i2 = -1;
                f = 1.0f;
            }
            return new a(arrayList, iD, i, i2, f);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new l("Error parsing AVC config", e);
        }
    }

    private a(List<byte[]> list, int i, int i2, int i3, float f) {
        this.a = list;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = f;
    }

    private static byte[] b(k kVar) {
        int iE = kVar.e();
        int i = kVar.b;
        kVar.d(iE);
        return com.fyber.inneractive.sdk.player.c.k.c.a(kVar.a, i, iE);
    }
}
