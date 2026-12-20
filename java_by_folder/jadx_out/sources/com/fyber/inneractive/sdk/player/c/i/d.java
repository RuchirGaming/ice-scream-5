package com.fyber.inneractive.sdk.player.c.i;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.fyber.inneractive.sdk.player.c.g.i;
import com.fyber.inneractive.sdk.player.c.o;
import com.fyber.inneractive.sdk.player.c.p;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class d extends g {
    private final SparseArray<Map<i, b>> b = new SparseArray<>();
    private final SparseBooleanArray c = new SparseBooleanArray();
    private int d = 0;
    private a e;

    public static final class b {
        public final e.a a;
    }

    protected abstract e[] a(o[] oVarArr, i[] iVarArr, int[][][] iArr) throws com.fyber.inneractive.sdk.player.c.d;

    /* JADX WARN: Code duplicated, block: B:96:0x0196  */
    @Override // com.fyber.inneractive.sdk.player.c.i.g
    public final h a(o[] oVarArr, i iVar) throws com.fyber.inneractive.sdk.player.c.d {
        int i;
        boolean z;
        boolean z2;
        int[] iArr;
        o[] oVarArr2 = oVarArr;
        int[] iArr2 = new int[oVarArr2.length + 1];
        int length = oVarArr2.length + 1;
        com.fyber.inneractive.sdk.player.c.g.h[][] hVarArr = new com.fyber.inneractive.sdk.player.c.g.h[length][];
        int[][][] iArr3 = new int[oVarArr2.length + 1][][];
        for (int i2 = 0; i2 < length; i2++) {
            hVarArr[i2] = new com.fyber.inneractive.sdk.player.c.g.h[iVar.b];
            iArr3[i2] = new int[iVar.b][];
        }
        int length2 = oVarArr2.length;
        int[] iArr4 = new int[length2];
        for (int i3 = 0; i3 < length2; i3++) {
            iArr4[i3] = oVarArr2[i3].m();
        }
        for (int i4 = 0; i4 < iVar.b; i4++) {
            com.fyber.inneractive.sdk.player.c.g.h hVar = iVar.c[i4];
            int length3 = oVarArr2.length;
            int i5 = 0;
            for (int i6 = 0; i6 < oVarArr2.length; i6++) {
                o oVar = oVarArr2[i6];
                for (int i7 = 0; i7 < hVar.a; i7++) {
                    int iA = oVar.a(hVar.b[i7]) & 3;
                    if (iA > i5) {
                        length3 = i6;
                        if (iA == 3) {
                            break;
                        }
                        i5 = iA;
                    }
                }
            }
            if (length3 == oVarArr2.length) {
                iArr = new int[hVar.a];
            } else {
                o oVar2 = oVarArr2[length3];
                int[] iArr5 = new int[hVar.a];
                for (int i8 = 0; i8 < hVar.a; i8++) {
                    iArr5[i8] = oVar2.a(hVar.b[i8]);
                }
                iArr = iArr5;
            }
            int i9 = iArr2[length3];
            hVarArr[length3][i9] = hVar;
            iArr3[length3][i9] = iArr;
            iArr2[length3] = iArr2[length3] + 1;
        }
        i[] iVarArr = new i[oVarArr2.length];
        int[] iArr6 = new int[oVarArr2.length];
        for (int i10 = 0; i10 < oVarArr2.length; i10++) {
            int i11 = iArr2[i10];
            iVarArr[i10] = new i((com.fyber.inneractive.sdk.player.c.g.h[]) Arrays.copyOf(hVarArr[i10], i11));
            iArr3[i10] = (int[][]) Arrays.copyOf(iArr3[i10], i11);
            iArr6[i10] = oVarArr2[i10].a();
        }
        i iVar2 = new i((com.fyber.inneractive.sdk.player.c.g.h[]) Arrays.copyOf(hVarArr[oVarArr2.length], iArr2[oVarArr2.length]));
        e[] eVarArrA = a(oVarArr2, iVarArr, iArr3);
        int i12 = 0;
        while (true) {
            e eVarA = null;
            if (i12 >= oVarArr2.length) {
                break;
            }
            if (!this.c.get(i12)) {
                i iVar3 = iVarArr[i12];
                Map<i, b> map = this.b.get(i12);
                if (map != null && map.containsKey(iVar3)) {
                    b bVar = this.b.get(i12).get(iVar3);
                    if (bVar != null) {
                        e.a aVar = bVar.a;
                        com.fyber.inneractive.sdk.player.c.g.h[] hVarArr2 = iVar3.c;
                        eVarA = aVar.a();
                    }
                    eVarArrA[i12] = eVarA;
                }
            } else {
                eVarArrA[i12] = eVarA;
            }
            i12++;
        }
        a aVar2 = new a(iArr6, iVarArr, iArr4, iArr3, iVar2);
        p[] pVarArr = new p[oVarArr2.length];
        for (int i13 = 0; i13 < oVarArr2.length; i13++) {
            pVarArr[i13] = eVarArrA[i13] != null ? p.a : null;
        }
        int i14 = this.d;
        if (i14 != 0) {
            int i15 = 0;
            int i16 = -1;
            int i17 = -1;
            while (true) {
                if (i15 >= oVarArr2.length) {
                    i = -1;
                    z = true;
                    break;
                }
                int iA2 = oVarArr2[i15].a();
                e eVar = eVarArrA[i15];
                if ((iA2 == 1 || iA2 == 2) && eVar != null) {
                    int[][] iArr7 = iArr3[i15];
                    i iVar4 = iVarArr[i15];
                    if (eVar == null) {
                        z2 = false;
                        break;
                    }
                    int iA3 = iVar4.a(eVar.a());
                    int i18 = 0;
                    while (true) {
                        if (i18 >= eVar.b()) {
                            z2 = true;
                            break;
                        }
                        int i19 = iA3;
                        if ((iArr7[iA3][eVar.b(i18)] & 16) != 16) {
                            z2 = false;
                            break;
                        }
                        i18++;
                        iA3 = i19;
                    }
                    if (z2) {
                        if (iA2 == 1) {
                            i = -1;
                            if (i17 != -1) {
                                z = false;
                                break;
                            }
                            i17 = i15;
                        } else {
                            i = -1;
                            if (i16 != -1) {
                                z = false;
                                break;
                            }
                            i16 = i15;
                        }
                    }
                }
                i15++;
                oVarArr2 = oVarArr;
            }
            if (z & ((i17 == i || i16 == i) ? false : true)) {
                p pVar = new p(i14);
                pVarArr[i17] = pVar;
                pVarArr[i16] = pVar;
            }
        }
        return new h(iVar, new f(eVarArrA), aVar2, pVarArr);
    }

    @Override // com.fyber.inneractive.sdk.player.c.i.g
    public final void a(Object obj) {
        this.e = (a) obj;
    }

    public static final class a {
        public final int a;
        private final int[] b;
        private final i[] c;
        private final int[] d;
        private final int[][][] e;
        private final i f;

        a(int[] iArr, i[] iVarArr, int[] iArr2, int[][][] iArr3, i iVar) {
            this.b = iArr;
            this.c = iVarArr;
            this.e = iArr3;
            this.d = iArr2;
            this.f = iVar;
            this.a = iVarArr.length;
        }
    }
}
