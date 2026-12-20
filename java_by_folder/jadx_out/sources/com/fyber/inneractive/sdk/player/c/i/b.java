package com.fyber.inneractive.sdk.player.c.i;

import android.graphics.Point;
import android.text.TextUtils;
import com.fyber.inneractive.sdk.player.c.g.i;
import com.fyber.inneractive.sdk.player.c.k.t;
import com.fyber.inneractive.sdk.player.c.o;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class b extends d {
    private static final int[] b = new int[0];
    private final e.a c;
    private final AtomicReference<C0110b> d;

    private static int a(int i, int i2) {
        if (i == -1) {
            return i2 == -1 ? 0 : -1;
        }
        if (i2 == -1) {
            return 1;
        }
        return i - i2;
    }

    private static boolean a(int i, boolean z) {
        int i2 = i & 3;
        if (i2 != 3) {
            return z && i2 == 2;
        }
        return true;
    }

    /* JADX INFO: renamed from: com.fyber.inneractive.sdk.player.c.i.b$b, reason: collision with other inner class name */
    public static final class C0110b {
        public final String a;
        public final String b;
        public final boolean c;
        public final boolean d;
        public final int e;
        public final int f;
        public final int g;
        public final boolean h;
        public final boolean i;
        public final int j;
        public final int k;
        public final boolean l;

        public C0110b() {
            this((byte) 0);
        }

        private C0110b(byte b) {
            this.a = null;
            this.b = null;
            this.c = false;
            this.d = true;
            this.e = Integer.MAX_VALUE;
            this.f = Integer.MAX_VALUE;
            this.g = Integer.MAX_VALUE;
            this.h = true;
            this.i = true;
            this.j = Integer.MAX_VALUE;
            this.k = Integer.MAX_VALUE;
            this.l = true;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                C0110b c0110b = (C0110b) obj;
                if (this.c == c0110b.c && this.d == c0110b.d && this.e == c0110b.e && this.f == c0110b.f && this.h == c0110b.h && this.i == c0110b.i && this.l == c0110b.l && this.j == c0110b.j && this.k == c0110b.k && this.g == c0110b.g && TextUtils.equals(this.a, c0110b.a) && TextUtils.equals(this.b, c0110b.b)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return (((((((((((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0)) * 31) + (this.l ? 1 : 0)) * 31) + this.j) * 31) + this.k;
        }
    }

    public b() {
        this((byte) 0);
    }

    private b(byte b2) {
        this.c = null;
        this.d = new AtomicReference<>(new C0110b());
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0123 A[LOOP:1: B:19:0x0059->B:47:0x0123, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x014b  */
    /* JADX WARN: Code duplicated, block: B:55:0x0165  */
    /* JADX WARN: Code duplicated, block: B:56:0x0167  */
    @Override // com.fyber.inneractive.sdk.player.c.i.d
    protected final e[] a(o[] oVarArr, i[] iVarArr, int[][][] iArr) throws com.fyber.inneractive.sdk.player.c.d {
        C0110b c0110b;
        e[] eVarArr;
        C0110b c0110b2;
        int i;
        int i2;
        int i3;
        e eVarA;
        boolean z;
        com.fyber.inneractive.sdk.player.c.g.h hVar;
        List<Integer> list;
        String str;
        int[] iArrA;
        int iA;
        b bVar = this;
        o[] oVarArr2 = oVarArr;
        int length = oVarArr2.length;
        e[] eVarArr2 = new e[length];
        C0110b c0110b3 = bVar.d.get();
        int i4 = 0;
        boolean z2 = false;
        boolean z3 = false;
        while (i4 < length) {
            if (2 == oVarArr2[i4].a()) {
                if (z2) {
                    eVarArr = eVarArr2;
                    c0110b2 = c0110b3;
                    i = i4;
                } else {
                    o oVar = oVarArr2[i4];
                    i iVar = iVarArr[i4];
                    int[][] iArr2 = iArr[i4];
                    int i5 = c0110b3.e;
                    int i6 = c0110b3.f;
                    int i7 = c0110b3.g;
                    boolean z4 = c0110b3.d;
                    boolean z5 = c0110b3.c;
                    int i8 = c0110b3.j;
                    int i9 = c0110b3.k;
                    boolean z6 = c0110b3.l;
                    e.a aVar = bVar.c;
                    boolean z7 = c0110b3.h;
                    eVarArr = eVarArr2;
                    boolean z8 = c0110b3.i;
                    if (aVar != null) {
                        int i10 = z4 ? 12 : 8;
                        boolean z9 = z5 && (oVar.m() & i10) != 0;
                        int i11 = i6;
                        int i12 = 0;
                        while (true) {
                            if (i12 < iVar.b) {
                                com.fyber.inneractive.sdk.player.c.g.h hVar2 = iVar.c[i12];
                                int[] iArr3 = iArr2[i12];
                                int i13 = i5;
                                c0110b2 = c0110b3;
                                if (hVar2.a < 2) {
                                    iArrA = b;
                                    i = i4;
                                } else {
                                    List<Integer> listA = a(hVar2, i8, i9, z6);
                                    i = i4;
                                    if (listA.size() < 2) {
                                        iArrA = b;
                                    } else {
                                        if (z9) {
                                            hVar = hVar2;
                                            list = listA;
                                            i2 = i11;
                                            i3 = i13;
                                            str = null;
                                        } else {
                                            HashSet hashSet = new HashSet();
                                            int i14 = 0;
                                            int i15 = 0;
                                            String str2 = null;
                                            while (i14 < listA.size()) {
                                                List<Integer> list2 = listA;
                                                String str3 = hVar2.b[listA.get(i14).intValue()].f;
                                                com.fyber.inneractive.sdk.player.c.g.h hVar3 = hVar2;
                                                int i16 = i11;
                                                int i17 = i13;
                                                if (hashSet.add(str3) && (iA = a(hVar2, iArr3, i10, str3, i17, i16, i7, list2)) > i15) {
                                                    str2 = str3;
                                                    i15 = iA;
                                                }
                                                i14++;
                                                i11 = i16;
                                                hVar2 = hVar3;
                                                i13 = i17;
                                                listA = list2;
                                            }
                                            hVar = hVar2;
                                            list = listA;
                                            i2 = i11;
                                            i3 = i13;
                                            str = str2;
                                        }
                                        b(hVar, iArr3, i10, str, i3, i2, i7, list);
                                        iArrA = list.size() < 2 ? b : t.a(list);
                                    }
                                    if (iArrA.length > 0) {
                                        eVarA = aVar.a();
                                        break;
                                    }
                                    i12++;
                                    c0110b3 = c0110b2;
                                    i4 = i;
                                    z9 = z9;
                                    z8 = z8;
                                    i11 = i2;
                                    i5 = i3;
                                }
                                z9 = z9;
                                i2 = i11;
                                i3 = i13;
                                if (iArrA.length > 0) {
                                    eVarA = aVar.a();
                                    break;
                                }
                                i12++;
                                c0110b3 = c0110b2;
                                i4 = i;
                                z9 = z9;
                                z8 = z8;
                                i11 = i2;
                                i5 = i3;
                            } else {
                                z8 = z8;
                                c0110b2 = c0110b3;
                                i = i4;
                                i3 = i5;
                                i2 = i11;
                            }
                        }
                        if (eVarA == null) {
                            eVarA = a(iVar, iArr2, i3, i2, i7, i8, i9, z6, z7, z8);
                        }
                        eVarArr[i] = eVarA;
                        if (eVarArr[i] != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        z2 = z;
                    } else {
                        z8 = z8;
                        c0110b2 = c0110b3;
                        i = i4;
                        i2 = i6;
                        i3 = i5;
                    }
                    eVarA = null;
                    if (eVarA == null) {
                        eVarA = a(iVar, iArr2, i3, i2, i7, i8, i9, z6, z7, z8);
                    }
                    eVarArr[i] = eVarA;
                    if (eVarArr[i] != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z2 = z;
                }
                z3 |= iVarArr[i].b > 0;
            } else {
                length = length;
                eVarArr = eVarArr2;
                c0110b2 = c0110b3;
                i = i4;
            }
            i4 = i + 1;
            bVar = this;
            oVarArr2 = oVarArr;
            length = length;
            eVarArr2 = eVarArr;
            c0110b3 = c0110b2;
        }
        e[] eVarArr3 = eVarArr2;
        C0110b c0110b4 = c0110b3;
        boolean z10 = z3;
        int i18 = length;
        int i19 = 0;
        boolean z11 = false;
        boolean z12 = false;
        while (i19 < i18) {
            int iA2 = oVarArr[i19].a();
            if (iA2 == 1) {
                c0110b = c0110b4;
                if (!z11) {
                    eVarArr3[i19] = a(iVarArr[i19], iArr[i19], c0110b.a, c0110b.i, c0110b.c, z10 ? null : this.c);
                    z11 = eVarArr3[i19] != null;
                }
                i19++;
                c0110b4 = c0110b;
            } else if (iA2 == 2) {
                c0110b = c0110b4;
            } else if (iA2 != 3) {
                c0110b = c0110b4;
                eVarArr3[i19] = a(iVarArr[i19], iArr[i19], c0110b.i);
            } else {
                c0110b = c0110b4;
                if (!z12) {
                    eVarArr3[i19] = a(iVarArr[i19], iArr[i19], c0110b.b, c0110b.a, c0110b.i);
                    z12 = eVarArr3[i19] != null;
                }
            }
            i19++;
            c0110b4 = c0110b;
        }
        return eVarArr3;
    }

    private static int a(com.fyber.inneractive.sdk.player.c.g.h hVar, int[] iArr, int i, String str, int i2, int i3, int i4, List<Integer> list) {
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            int iIntValue = list.get(i6).intValue();
            if (a(hVar.b[iIntValue], str, iArr[iIntValue], i, i2, i3, i4)) {
                i5++;
            }
        }
        return i5;
    }

    private static void b(com.fyber.inneractive.sdk.player.c.g.h hVar, int[] iArr, int i, String str, int i2, int i3, int i4, List<Integer> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            int iIntValue = list.get(size).intValue();
            if (!a(hVar.b[iIntValue], str, iArr[iIntValue], i, i2, i3, i4)) {
                list.remove(size);
            }
        }
    }

    private static boolean a(com.fyber.inneractive.sdk.player.c.h hVar, String str, int i, int i2, int i3, int i4, int i5) {
        return a(i, false) && (i & i2) != 0 && (str == null || t.a(hVar.f, str)) && ((hVar.j == -1 || hVar.j <= i3) && ((hVar.k == -1 || hVar.k <= i4) && (hVar.b == -1 || hVar.b <= i5)));
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0067  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c1  */
    private static e a(i iVar, int[][] iArr, int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, boolean z3) {
        com.fyber.inneractive.sdk.player.c.g.h hVar;
        boolean z4;
        int iA;
        com.fyber.inneractive.sdk.player.c.g.h hVar2 = null;
        int i6 = 0;
        int i7 = 0;
        int iA2 = -1;
        int i8 = -1;
        for (int i9 = 0; i9 < iVar.b; i9++) {
            com.fyber.inneractive.sdk.player.c.g.h hVar3 = iVar.c[i9];
            List<Integer> listA = a(hVar3, i4, i5, z);
            int[] iArr2 = iArr[i9];
            int i10 = 0;
            while (i10 < hVar3.a) {
                if (a(iArr2[i10], z3)) {
                    com.fyber.inneractive.sdk.player.c.h hVar4 = hVar3.b[i10];
                    boolean z5 = true;
                    if (listA.contains(Integer.valueOf(i10)) && (hVar4.j == -1 || hVar4.j <= i)) {
                        if (hVar4.k == -1 || hVar4.k <= i2) {
                            z4 = hVar4.b == -1 || hVar4.b <= i3;
                        }
                    }
                    if (z4 || z2) {
                        int i11 = z4 ? 2 : 1;
                        hVar = hVar3;
                        boolean zA = a(iArr2[i10], false);
                        if (zA) {
                            i11 += 1000;
                        }
                        boolean z6 = i11 > i7;
                        if (i11 == i7) {
                            if (hVar4.a() != iA2) {
                                iA = a(hVar4.a(), iA2);
                            } else {
                                iA = a(hVar4.b, i8);
                            }
                            if (!zA || !z4 ? iA >= 0 : iA <= 0) {
                                z5 = false;
                            }
                            z6 = z5;
                        }
                        if (z6) {
                            i8 = hVar4.b;
                            i6 = i10;
                            i7 = i11;
                            iA2 = hVar4.a();
                            hVar2 = hVar;
                        }
                    } else {
                        hVar2 = hVar2;
                        hVar = hVar3;
                    }
                    hVar2 = hVar2;
                } else {
                    hVar2 = hVar2;
                    hVar = hVar3;
                    hVar2 = hVar2;
                }
                i10++;
                hVar3 = hVar;
            }
        }
        if (hVar2 == null) {
            return null;
        }
        return new c(hVar2, i6);
    }

    private static e a(i iVar, int[][] iArr, String str, boolean z, boolean z2, e.a aVar) {
        int[] iArr2;
        int iA;
        int i = -1;
        int i2 = -1;
        int i3 = 0;
        for (int i4 = 0; i4 < iVar.b; i4++) {
            com.fyber.inneractive.sdk.player.c.g.h hVar = iVar.c[i4];
            int[] iArr3 = iArr[i4];
            for (int i5 = 0; i5 < hVar.a; i5++) {
                if (a(iArr3[i5], z)) {
                    com.fyber.inneractive.sdk.player.c.h hVar2 = hVar.b[i5];
                    int i6 = iArr3[i5];
                    boolean z3 = (hVar2.x & 1) != 0;
                    int i7 = a(hVar2, str) ? z3 ? 4 : 3 : z3 ? 2 : 1;
                    if (a(i6, false)) {
                        i7 += 1000;
                    }
                    if (i7 > i3) {
                        i = i4;
                        i2 = i5;
                        i3 = i7;
                    }
                }
            }
        }
        if (i == -1) {
            return null;
        }
        com.fyber.inneractive.sdk.player.c.g.h hVar3 = iVar.c[i];
        if (aVar != null) {
            int[] iArr4 = iArr[i];
            HashSet hashSet = new HashSet();
            a aVar2 = null;
            int i8 = 0;
            for (int i9 = 0; i9 < hVar3.a; i9++) {
                com.fyber.inneractive.sdk.player.c.h hVar4 = hVar3.b[i9];
                a aVar3 = new a(hVar4.r, hVar4.s, z2 ? null : hVar4.f);
                if (hashSet.add(aVar3) && (iA = a(hVar3, iArr4, aVar3)) > i8) {
                    i8 = iA;
                    aVar2 = aVar3;
                }
            }
            if (i8 > 1) {
                iArr2 = new int[i8];
                int i10 = 0;
                for (int i11 = 0; i11 < hVar3.a; i11++) {
                    if (a(hVar3.b[i11], iArr4[i11], aVar2)) {
                        iArr2[i10] = i11;
                        i10++;
                    }
                }
            } else {
                iArr2 = b;
            }
            if (iArr2.length > 0) {
                return aVar.a();
            }
        }
        return new c(hVar3, i2);
    }

    private static int a(com.fyber.inneractive.sdk.player.c.g.h hVar, int[] iArr, a aVar) {
        int i = 0;
        for (int i2 = 0; i2 < hVar.a; i2++) {
            if (a(hVar.b[i2], iArr[i2], aVar)) {
                i++;
            }
        }
        return i;
    }

    private static boolean a(com.fyber.inneractive.sdk.player.c.h hVar, int i, a aVar) {
        return a(i, false) && hVar.r == aVar.a && hVar.s == aVar.b && (aVar.c == null || TextUtils.equals(aVar.c, hVar.f));
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0072 A[SYNTHETIC] */
    private static e a(i iVar, int[][] iArr, String str, String str2, boolean z) {
        com.fyber.inneractive.sdk.player.c.g.h hVar = null;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < iVar.b; i3++) {
            com.fyber.inneractive.sdk.player.c.g.h hVar2 = iVar.c[i3];
            int[] iArr2 = iArr[i3];
            for (int i4 = 0; i4 < hVar2.a; i4++) {
                if (a(iArr2[i4], z)) {
                    com.fyber.inneractive.sdk.player.c.h hVar3 = hVar2.b[i4];
                    int i5 = 1;
                    boolean z2 = (hVar3.x & 1) != 0;
                    boolean z3 = (hVar3.x & 2) != 0;
                    if (a(hVar3, str)) {
                        i5 = z2 ? 6 : !z3 ? 5 : 4;
                    } else if (z2) {
                        i5 = 3;
                    } else if (z3) {
                        if (a(hVar3, str2)) {
                            i5 = 2;
                        }
                        if (a(iArr2[i4], false)) {
                            i5 += 1000;
                        }
                        if (i5 > i2) {
                            hVar = hVar2;
                            i = i4;
                            i2 = i5;
                        }
                    }
                    if (a(iArr2[i4], false)) {
                        i5 += 1000;
                    }
                    if (i5 > i2) {
                        hVar = hVar2;
                        i = i4;
                        i2 = i5;
                    }
                }
            }
        }
        if (hVar == null) {
            return null;
        }
        return new c(hVar, i);
    }

    private static e a(i iVar, int[][] iArr, boolean z) {
        com.fyber.inneractive.sdk.player.c.g.h hVar = null;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < iVar.b; i3++) {
            com.fyber.inneractive.sdk.player.c.g.h hVar2 = iVar.c[i3];
            int[] iArr2 = iArr[i3];
            for (int i4 = 0; i4 < hVar2.a; i4++) {
                if (a(iArr2[i4], z)) {
                    int i5 = (hVar2.b[i4].x & 1) != 0 ? 2 : 1;
                    if (a(iArr2[i4], false)) {
                        i5 += 1000;
                    }
                    if (i5 > i2) {
                        hVar = hVar2;
                        i = i4;
                        i2 = i5;
                    }
                }
            }
        }
        if (hVar == null) {
            return null;
        }
        return new c(hVar, i);
    }

    private static boolean a(com.fyber.inneractive.sdk.player.c.h hVar, String str) {
        return str != null && TextUtils.equals(str, t.b(hVar.y));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0049  */
    private static List<Integer> a(com.fyber.inneractive.sdk.player.c.g.h hVar, int i, int i2, boolean z) {
        int i3;
        int i4;
        Point point;
        ArrayList arrayList = new ArrayList(hVar.a);
        for (int i5 = 0; i5 < hVar.a; i5++) {
            arrayList.add(Integer.valueOf(i5));
        }
        if (i != Integer.MAX_VALUE && i2 != Integer.MAX_VALUE) {
            int i6 = 0;
            int i7 = Integer.MAX_VALUE;
            while (true) {
                if (i6 >= hVar.a) {
                    break;
                }
                com.fyber.inneractive.sdk.player.c.h hVar2 = hVar.b[i6];
                if (hVar2.j > 0 && hVar2.k > 0) {
                    int i8 = hVar2.j;
                    int i9 = hVar2.k;
                    if (!z) {
                        i3 = i;
                        i4 = i2;
                    } else if ((i8 > i9) != (i > i2)) {
                        i4 = i;
                        i3 = i2;
                    } else {
                        i3 = i;
                        i4 = i2;
                    }
                    int i10 = i8 * i4;
                    int i11 = i9 * i3;
                    if (i10 >= i11) {
                        point = new Point(i3, t.a(i11, i8));
                    } else {
                        point = new Point(t.a(i10, i9), i4);
                    }
                    int i12 = hVar2.j * hVar2.k;
                    if (hVar2.j >= ((int) (point.x * 0.98f)) && hVar2.k >= ((int) (point.y * 0.98f)) && i12 < i7) {
                        i7 = i12;
                    }
                }
                i6++;
            }
            if (i7 != Integer.MAX_VALUE) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    int iA = hVar.b[((Integer) arrayList.get(size)).intValue()].a();
                    if (iA == -1 || iA > i7) {
                        arrayList.remove(size);
                    }
                }
            }
        }
        return arrayList;
    }

    private static final class a {
        public final int a;
        public final int b;
        public final String c;

        public a(int i, int i2, String str) {
            this.a = i;
            this.b = i2;
            this.c = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                a aVar = (a) obj;
                if (this.a == aVar.a && this.b == aVar.b && TextUtils.equals(this.c, aVar.c)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            int i = ((this.a * 31) + this.b) * 31;
            String str = this.c;
            return i + (str != null ? str.hashCode() : 0);
        }
    }
}
