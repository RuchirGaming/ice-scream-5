package com.yandex.mobile.ads.impl;

import android.util.Pair;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class vu extends vy {
    private a a;

    protected abstract Pair<lr[], vv[]> a(a aVar, int[][][] iArr, int[] iArr2) throws kz;

    public static final class a {

        @Deprecated
        public final int a;
        private final int b;
        private final int[] c;
        private final tv[] d;
        private final int[] e;
        private final int[][][] f;
        private final tv g;

        a(int[] iArr, tv[] tvVarArr, int[] iArr2, int[][][] iArr3, tv tvVar) {
            this.c = iArr;
            this.d = tvVarArr;
            this.f = iArr3;
            this.e = iArr2;
            this.g = tvVar;
            int length = iArr.length;
            this.b = length;
            this.a = length;
        }

        public final int a() {
            return this.b;
        }

        public final int a(int i) {
            return this.c[i];
        }

        public final tv b(int i) {
            return this.d[i];
        }
    }

    @Override // com.yandex.mobile.ads.impl.vy
    public final void a(Object obj) {
        this.a = (a) obj;
    }

    @Override // com.yandex.mobile.ads.impl.vy
    public final vz a(lq[] lqVarArr, tv tvVar) throws kz {
        int[] iArr;
        tv tvVar2 = tvVar;
        int[] iArr2 = new int[lqVarArr.length + 1];
        int length = lqVarArr.length + 1;
        tu[][] tuVarArr = new tu[length][];
        int[][][] iArr3 = new int[lqVarArr.length + 1][][];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            tuVarArr[i2] = new tu[tvVar2.b];
            iArr3[i2] = new int[tvVar2.b][];
        }
        int length2 = lqVarArr.length;
        int[] iArr4 = new int[length2];
        for (int i3 = 0; i3 < length2; i3++) {
            iArr4[i3] = lqVarArr[i3].o();
        }
        int i4 = 0;
        while (i4 < tvVar2.b) {
            tu tuVarA = tvVar2.a(i4);
            boolean z = yh.f(tuVarA.a(i).i) == 4;
            int length3 = lqVarArr.length;
            int i5 = 0;
            int i6 = 0;
            boolean z2 = true;
            while (i5 < lqVarArr.length) {
                lq lqVar = lqVarArr[i5];
                int iMax = 0;
                while (i < tuVarA.a) {
                    iMax = Math.max(iMax, lqVar.a(tuVarA.a(i)) & 7);
                    i++;
                }
                boolean z3 = iArr2[i5] == 0;
                if (iMax > i6 || (iMax == i6 && z && !z2 && z3)) {
                    z2 = z3;
                    i6 = iMax;
                    length3 = i5;
                }
                i5++;
                i = 0;
            }
            if (length3 == lqVarArr.length) {
                iArr = new int[tuVarA.a];
            } else {
                lq lqVar2 = lqVarArr[length3];
                int[] iArr5 = new int[tuVarA.a];
                for (int i7 = 0; i7 < tuVarA.a; i7++) {
                    iArr5[i7] = lqVar2.a(tuVarA.a(i7));
                }
                iArr = iArr5;
            }
            int i8 = iArr2[length3];
            tuVarArr[length3][i8] = tuVarA;
            iArr3[length3][i8] = iArr;
            iArr2[length3] = iArr2[length3] + 1;
            i4++;
            tvVar2 = tvVar;
            i = 0;
        }
        tv[] tvVarArr = new tv[lqVarArr.length];
        int[] iArr6 = new int[lqVarArr.length];
        for (int i9 = 0; i9 < lqVarArr.length; i9++) {
            int i10 = iArr2[i9];
            tvVarArr[i9] = new tv((tu[]) yw.a(tuVarArr[i9], i10));
            iArr3[i9] = (int[][]) yw.a(iArr3[i9], i10);
            iArr6[i9] = lqVarArr[i9].a();
        }
        a aVar = new a(iArr6, tvVarArr, iArr4, iArr3, new tv((tu[]) yw.a(tuVarArr[lqVarArr.length], iArr2[lqVarArr.length])));
        Pair<lr[], vv[]> pairA = a(aVar, iArr3, iArr4);
        return new vz((lr[]) pairA.first, (vv[]) pairA.second, aVar);
    }
}
