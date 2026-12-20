package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class vs extends vu {
    private static final int[] a = new int[0];
    private final vv.b b;
    private final AtomicReference<c> c;
    private boolean d;

    static /* synthetic */ int a(int i, int i2) {
        if (i > i2) {
            return 1;
        }
        return i2 > i ? -1 : 0;
    }

    protected static boolean a(int i, boolean z) {
        int i2 = i & 7;
        if (i2 != 4) {
            return z && i2 == 3;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int c(int i, int i2) {
        if (i == -1) {
            return i2 == -1 ? 0 : -1;
        }
        if (i2 == -1) {
            return 1;
        }
        return i - i2;
    }

    public static final class d extends vx.a {
        private final SparseBooleanArray A;
        private int f;
        private int g;
        private int h;
        private int i;
        private boolean j;
        private boolean k;
        private boolean l;
        private int m;
        private int n;
        private boolean o;
        private int p;
        private int q;
        private boolean r;
        private boolean s;
        private boolean t;
        private boolean u;
        private boolean v;
        private boolean w;
        private boolean x;
        private int y;
        private final SparseArray<Map<tv, e>> z;

        @Deprecated
        public d() {
            c();
            this.z = new SparseArray<>();
            this.A = new SparseBooleanArray();
        }

        public d(Context context) {
            super(context);
            c();
            this.z = new SparseArray<>();
            this.A = new SparseBooleanArray();
            Point pointD = yw.d(context);
            int i = pointD.x;
            int i2 = pointD.y;
            this.m = i;
            this.n = i2;
            this.o = true;
        }

        @Override // com.yandex.mobile.ads.impl.vx.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final c b() {
            return new c(this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.a, this.p, this.q, this.r, this.s, this.t, this.u, this.b, this.c, this.d, this.e, this.v, this.w, this.x, this.y, this.z, this.A);
        }

        private void c() {
            this.f = Integer.MAX_VALUE;
            this.g = Integer.MAX_VALUE;
            this.h = Integer.MAX_VALUE;
            this.i = Integer.MAX_VALUE;
            this.j = true;
            this.k = false;
            this.l = true;
            this.m = Integer.MAX_VALUE;
            this.n = Integer.MAX_VALUE;
            this.o = true;
            this.p = Integer.MAX_VALUE;
            this.q = Integer.MAX_VALUE;
            this.r = true;
            this.s = false;
            this.t = false;
            this.u = false;
            this.v = false;
            this.w = false;
            this.x = true;
            this.y = 0;
        }

        @Override // com.yandex.mobile.ads.impl.vx.a
        public final /* bridge */ /* synthetic */ vx.a a(Context context) {
            super.a(context);
            return this;
        }
    }

    public static final class c extends vx {
        public static final Parcelable.Creator<c> CREATOR;
        public static final c a;

        @Deprecated
        public static final c b;

        @Deprecated
        public static final c c;
        private final SparseArray<Map<tv, e>> G;
        private final SparseBooleanArray H;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final boolean h;
        public final boolean i;
        public final boolean j;
        public final int k;
        public final int l;
        public final boolean m;
        public final int n;
        public final int o;
        public final boolean p;
        public final boolean q;
        public final boolean r;
        public final boolean s;
        public final boolean t;
        public final boolean u;

        @Deprecated
        public final boolean v;

        @Deprecated
        public final boolean w;
        public final boolean x;
        public final int y;

        @Override // com.yandex.mobile.ads.impl.vx, android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        static {
            c cVarB = new d().b();
            a = cVarB;
            b = cVarB;
            c = cVarB;
            CREATOR = new Parcelable.Creator<c>() { // from class: com.yandex.mobile.ads.impl.vs.c.1
                @Override // android.os.Parcelable.Creator
                public final /* bridge */ /* synthetic */ c[] newArray(int i) {
                    return new c[i];
                }

                @Override // android.os.Parcelable.Creator
                public final /* synthetic */ c createFromParcel(Parcel parcel) {
                    return new c(parcel);
                }
            };
        }

        public static c a(Context context) {
            return new d(context).b();
        }

        c(int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, int i5, int i6, boolean z4, String str, int i7, int i8, boolean z5, boolean z6, boolean z7, boolean z8, String str2, int i9, boolean z9, int i10, boolean z10, boolean z11, boolean z12, int i11, SparseArray<Map<tv, e>> sparseArray, SparseBooleanArray sparseBooleanArray) {
            super(str, str2, i9, z9, i10);
            this.d = i;
            this.e = i2;
            this.f = i3;
            this.g = i4;
            this.h = z;
            this.i = z2;
            this.j = z3;
            this.k = i5;
            this.l = i6;
            this.m = z4;
            this.n = i7;
            this.o = i8;
            this.p = z5;
            this.q = z6;
            this.r = z7;
            this.s = z8;
            this.t = z10;
            this.u = z11;
            this.x = z12;
            this.y = i11;
            this.v = z2;
            this.w = z3;
            this.G = sparseArray;
            this.H = sparseBooleanArray;
        }

        c(Parcel parcel) {
            super(parcel);
            this.d = parcel.readInt();
            this.e = parcel.readInt();
            this.f = parcel.readInt();
            this.g = parcel.readInt();
            this.h = yw.a(parcel);
            this.i = yw.a(parcel);
            this.j = yw.a(parcel);
            this.k = parcel.readInt();
            this.l = parcel.readInt();
            this.m = yw.a(parcel);
            this.n = parcel.readInt();
            this.o = parcel.readInt();
            this.p = yw.a(parcel);
            this.q = yw.a(parcel);
            this.r = yw.a(parcel);
            this.s = yw.a(parcel);
            this.t = yw.a(parcel);
            this.u = yw.a(parcel);
            this.x = yw.a(parcel);
            this.y = parcel.readInt();
            int i = parcel.readInt();
            SparseArray<Map<tv, e>> sparseArray = new SparseArray<>(i);
            for (int i2 = 0; i2 < i; i2++) {
                int i3 = parcel.readInt();
                int i4 = parcel.readInt();
                HashMap map = new HashMap(i4);
                for (int i5 = 0; i5 < i4; i5++) {
                    map.put((tv) xu.b(parcel.readParcelable(tv.class.getClassLoader())), (e) parcel.readParcelable(e.class.getClassLoader()));
                }
                sparseArray.put(i3, map);
            }
            this.G = sparseArray;
            this.H = (SparseBooleanArray) yw.a(parcel.readSparseBooleanArray());
            this.v = this.i;
            this.w = this.j;
        }

        public final boolean a(int i) {
            return this.H.get(i);
        }

        public final boolean a(int i, tv tvVar) {
            Map<tv, e> map = this.G.get(i);
            return map != null && map.containsKey(tvVar);
        }

        public final e b(int i, tv tvVar) {
            Map<tv, e> map = this.G.get(i);
            if (map != null) {
                return map.get(tvVar);
            }
            return null;
        }

        @Override // com.yandex.mobile.ads.impl.vx
        public final boolean equals(Object obj) {
            boolean z;
            boolean z2;
            boolean z3;
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                c cVar = (c) obj;
                if (super.equals(obj) && this.d == cVar.d && this.e == cVar.e && this.f == cVar.f && this.g == cVar.g && this.h == cVar.h && this.i == cVar.i && this.j == cVar.j && this.m == cVar.m && this.k == cVar.k && this.l == cVar.l && this.n == cVar.n && this.o == cVar.o && this.p == cVar.p && this.q == cVar.q && this.r == cVar.r && this.s == cVar.s && this.t == cVar.t && this.u == cVar.u && this.x == cVar.x && this.y == cVar.y) {
                    SparseBooleanArray sparseBooleanArray = this.H;
                    SparseBooleanArray sparseBooleanArray2 = cVar.H;
                    int size = sparseBooleanArray.size();
                    if (sparseBooleanArray2.size() == size) {
                        int i = 0;
                        while (true) {
                            if (i >= size) {
                                z = true;
                                break;
                            }
                            if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i)) < 0) {
                                z = false;
                                break;
                            }
                            i++;
                        }
                    } else {
                        z = false;
                        break;
                    }
                    if (z) {
                        SparseArray<Map<tv, e>> sparseArray = this.G;
                        SparseArray<Map<tv, e>> sparseArray2 = cVar.G;
                        int size2 = sparseArray.size();
                        if (sparseArray2.size() == size2) {
                            int i2 = 0;
                            while (true) {
                                if (i2 < size2) {
                                    int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i2));
                                    if (iIndexOfKey >= 0) {
                                        Map<tv, e> mapValueAt = sparseArray.valueAt(i2);
                                        Map<tv, e> mapValueAt2 = sparseArray2.valueAt(iIndexOfKey);
                                        if (mapValueAt2.size() == mapValueAt.size()) {
                                            Iterator<Map.Entry<tv, e>> it = mapValueAt.entrySet().iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    z3 = true;
                                                    break;
                                                }
                                                Map.Entry<tv, e> next = it.next();
                                                tv key = next.getKey();
                                                if (!mapValueAt2.containsKey(key) || !yw.a(next.getValue(), mapValueAt2.get(key))) {
                                                    z3 = false;
                                                    break;
                                                }
                                            }
                                        } else {
                                            z3 = false;
                                            break;
                                        }
                                        if (z3) {
                                            i2++;
                                        }
                                    }
                                    z2 = false;
                                    break;
                                }
                                z2 = true;
                                break;
                            }
                        }
                        z2 = false;
                        break;
                        if (z2) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }

        @Override // com.yandex.mobile.ads.impl.vx
        public final int hashCode() {
            return (((((((((((((((((((((((((((((((((((((((super.hashCode() * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0)) * 31) + (this.j ? 1 : 0)) * 31) + (this.m ? 1 : 0)) * 31) + this.k) * 31) + this.l) * 31) + this.n) * 31) + this.o) * 31) + (this.p ? 1 : 0)) * 31) + (this.q ? 1 : 0)) * 31) + (this.r ? 1 : 0)) * 31) + (this.s ? 1 : 0)) * 31) + (this.t ? 1 : 0)) * 31) + (this.u ? 1 : 0)) * 31) + (this.x ? 1 : 0)) * 31) + this.y;
        }

        @Override // com.yandex.mobile.ads.impl.vx, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.d);
            parcel.writeInt(this.e);
            parcel.writeInt(this.f);
            parcel.writeInt(this.g);
            yw.a(parcel, this.h);
            yw.a(parcel, this.i);
            yw.a(parcel, this.j);
            parcel.writeInt(this.k);
            parcel.writeInt(this.l);
            yw.a(parcel, this.m);
            parcel.writeInt(this.n);
            parcel.writeInt(this.o);
            yw.a(parcel, this.p);
            yw.a(parcel, this.q);
            yw.a(parcel, this.r);
            yw.a(parcel, this.s);
            yw.a(parcel, this.t);
            yw.a(parcel, this.u);
            yw.a(parcel, this.x);
            parcel.writeInt(this.y);
            SparseArray<Map<tv, e>> sparseArray = this.G;
            int size = sparseArray.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                int iKeyAt = sparseArray.keyAt(i2);
                Map<tv, e> mapValueAt = sparseArray.valueAt(i2);
                int size2 = mapValueAt.size();
                parcel.writeInt(iKeyAt);
                parcel.writeInt(size2);
                for (Map.Entry<tv, e> entry : mapValueAt.entrySet()) {
                    parcel.writeParcelable(entry.getKey(), 0);
                    parcel.writeParcelable(entry.getValue(), 0);
                }
            }
            parcel.writeSparseBooleanArray(this.H);
        }
    }

    public static final class e implements Parcelable {
        public static final Parcelable.Creator<e> CREATOR = new Parcelable.Creator<e>() { // from class: com.yandex.mobile.ads.impl.vs.e.1
            @Override // android.os.Parcelable.Creator
            public final /* bridge */ /* synthetic */ e[] newArray(int i) {
                return new e[i];
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }
        };
        public final int a;
        public final int[] b;
        public final int c;
        public final int d;
        public final int e;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        e(Parcel parcel) {
            this.a = parcel.readInt();
            int i = parcel.readByte();
            this.c = i;
            int[] iArr = new int[i];
            this.b = iArr;
            parcel.readIntArray(iArr);
            this.d = parcel.readInt();
            this.e = parcel.readInt();
        }

        public final int hashCode() {
            return (((((this.a * 31) + Arrays.hashCode(this.b)) * 31) + this.d) * 31) + this.e;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                e eVar = (e) obj;
                if (this.a == eVar.a && Arrays.equals(this.b, eVar.b) && this.d == eVar.d && this.e == eVar.e) {
                    return true;
                }
            }
            return false;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.a);
            parcel.writeInt(this.b.length);
            parcel.writeIntArray(this.b);
            parcel.writeInt(this.d);
            parcel.writeInt(this.e);
        }
    }

    @Deprecated
    public vs() {
        this(new vq.c());
    }

    @Deprecated
    private vs(vv.b bVar) {
        this(c.a, bVar);
    }

    public vs(Context context) {
        this(context, new vq.c());
    }

    private vs(Context context, vv.b bVar) {
        this(c.a(context), bVar);
    }

    private vs(c cVar, vv.b bVar) {
        this.b = bVar;
        this.c = new AtomicReference<>(cVar);
    }

    /* JADX WARN: Code duplicated, block: B:112:0x022a  */
    @Override // com.yandex.mobile.ads.impl.vu
    protected final Pair<lr[], vv[]> a(vu.a aVar, int[][][] iArr, int[] iArr2) throws kz {
        vv.a aVar2;
        int i;
        int i2;
        vv.a[] aVarArr;
        int i3;
        boolean z;
        int i4;
        vv.a aVarA;
        String str;
        int[] iArrA;
        HashSet hashSet;
        vu.a aVar3 = aVar;
        c cVar = this.c.get();
        int iA = aVar.a();
        int iA2 = aVar.a();
        vv.a[] aVarArr2 = new vv.a[iA2];
        int i5 = 0;
        boolean z2 = false;
        boolean z3 = false;
        while (i5 < iA2) {
            if (2 == aVar3.a(i5)) {
                if (z2) {
                    i = iA;
                    i2 = iA2;
                    aVarArr = aVarArr2;
                    z = z3;
                    i3 = i5;
                } else {
                    tv tvVarB = aVar3.b(i5);
                    int[][] iArr3 = iArr[i5];
                    int i6 = iArr2[i5];
                    if (cVar.u || cVar.t) {
                        i = iA;
                        i2 = iA2;
                        aVarArr = aVarArr2;
                        i4 = i5;
                        z = z3;
                        aVarA = null;
                        break;
                    }
                    int i7 = cVar.j ? 24 : 16;
                    boolean z4 = cVar.i && (i6 & i7) != 0;
                    int i8 = 0;
                    while (true) {
                        if (i8 >= tvVarB.b) {
                            i = iA;
                            i2 = iA2;
                            aVarArr = aVarArr2;
                            i4 = i5;
                            z = z3;
                            aVarA = null;
                            break;
                        }
                        tu tuVarA = tvVarB.a(i8);
                        int[] iArr4 = iArr3[i8];
                        int i9 = cVar.d;
                        i = iA;
                        int i10 = cVar.e;
                        int i11 = cVar.f;
                        int i12 = cVar.g;
                        i2 = iA2;
                        int i13 = cVar.k;
                        z = z3;
                        int i14 = cVar.l;
                        boolean z5 = cVar.m;
                        aVarArr = aVarArr2;
                        i4 = i5;
                        if (tuVarA.a < 2) {
                            iArrA = a;
                        } else {
                            List<Integer> listA = a(tuVarA, i13, i14, z5);
                            if (listA.size() < 2) {
                                iArrA = a;
                            } else {
                                if (z4) {
                                    str = null;
                                } else {
                                    HashSet hashSet2 = new HashSet();
                                    int i15 = 0;
                                    int i16 = 0;
                                    String str2 = null;
                                    while (i15 < listA.size()) {
                                        String str3 = tuVarA.a(listA.get(i15).intValue()).i;
                                        if (hashSet2.add(str3)) {
                                            hashSet = hashSet2;
                                            int iA3 = a(tuVarA, iArr4, i7, str3, i9, i10, i11, i12, listA);
                                            if (iA3 > i16) {
                                                i16 = iA3;
                                                str2 = str3;
                                            }
                                        } else {
                                            hashSet = hashSet2;
                                        }
                                        i15++;
                                        hashSet2 = hashSet;
                                    }
                                    str = str2;
                                }
                                b(tuVarA, iArr4, i7, str, i9, i10, i11, i12, listA);
                                iArrA = listA.size() < 2 ? a : yw.a(listA);
                            }
                        }
                        if (iArrA.length > 0) {
                            aVarA = new vv.a(tuVarA, iArrA);
                            break;
                        }
                        i8++;
                        iA = i;
                        iA2 = i2;
                        z3 = z;
                        aVarArr2 = aVarArr;
                        i5 = i4;
                    }
                    if (aVarA == null) {
                        aVarA = a(tvVarB, iArr3, cVar);
                    }
                    aVarArr[i4] = aVarA;
                    z2 = aVarArr[i4] != null;
                    i3 = i4;
                }
                z3 = z | (aVar.b(i3).b > 0);
            } else {
                aVar = aVar3;
                i = iA;
                i2 = iA2;
                aVarArr = aVarArr2;
                i3 = i5;
            }
            i5 = i3 + 1;
            aVar3 = aVar;
            iA = i;
            iA2 = i2;
            aVarArr2 = aVarArr;
        }
        vu.a aVar4 = aVar3;
        int i17 = iA;
        int i18 = iA2;
        vv.a[] aVarArr3 = aVarArr2;
        boolean z6 = z3;
        String str4 = null;
        b bVar = null;
        int i19 = -1;
        for (int i20 = 0; i20 < i18; i20++) {
            if (1 == aVar4.a(i20)) {
                Pair<vv.a, b> pairA = a(aVar4.b(i20), iArr[i20], cVar, this.d || !z6);
                if (pairA != null && (bVar == null || ((b) pairA.second).compareTo(bVar) > 0)) {
                    if (i19 != -1) {
                        aVarArr3[i19] = null;
                    }
                    vv.a aVar5 = (vv.a) pairA.first;
                    aVarArr3[i20] = aVar5;
                    str4 = aVar5.a.a(aVar5.b[0]).A;
                    bVar = (b) pairA.second;
                    i19 = i20;
                }
            }
        }
        f fVar = null;
        int i21 = -1;
        for (int i22 = 0; i22 < i18; i22++) {
            int iA4 = aVar4.a(i22);
            if (iA4 != 1 && iA4 != 2) {
                if (iA4 == 3) {
                    Pair<vv.a, f> pairA2 = a(aVar4.b(i22), iArr[i22], cVar, str4);
                    if (pairA2 != null && (fVar == null || ((f) pairA2.second).compareTo(fVar) > 0)) {
                        if (i21 != -1) {
                            aVarArr3[i21] = null;
                        }
                        aVarArr3[i22] = (vv.a) pairA2.first;
                        fVar = (f) pairA2.second;
                        i21 = i22;
                    }
                } else {
                    aVarArr3[i22] = b(aVar4.b(i22), iArr[i22], cVar);
                }
            }
        }
        for (int i23 = 0; i23 < i17; i23++) {
            if (cVar.a(i23)) {
                aVar2 = null;
                aVarArr3[i23] = aVar2;
            } else {
                tv tvVarB2 = aVar4.b(i23);
                if (cVar.a(i23, tvVarB2)) {
                    e eVarB = cVar.b(i23, tvVarB2);
                    if (eVarB == null) {
                        aVar2 = null;
                    } else {
                        aVar2 = new vv.a(tvVarB2.a(eVarB.a), eVarB.b, eVarB.d, Integer.valueOf(eVarB.e));
                    }
                    aVarArr3[i23] = aVar2;
                }
            }
        }
        vv[] vvVarArrA = this.b.a(aVarArr3, a());
        lr[] lrVarArr = new lr[i17];
        for (int i24 = 0; i24 < i17; i24++) {
            lrVarArr[i24] = !cVar.a(i24) && (aVar4.a(i24) == 6 || vvVarArrA[i24] != null) ? lr.a : null;
        }
        a(aVar4, iArr, lrVarArr, vvVarArrA, cVar.y);
        return Pair.create(lrVarArr, vvVarArrA);
    }

    private static int a(tu tuVar, int[] iArr, int i, String str, int i2, int i3, int i4, int i5, List<Integer> list) {
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            int iIntValue = list.get(i7).intValue();
            if (a(tuVar.a(iIntValue), str, iArr[iIntValue], i, i2, i3, i4, i5)) {
                i6++;
            }
        }
        return i6;
    }

    private static void b(tu tuVar, int[] iArr, int i, String str, int i2, int i3, int i4, int i5, List<Integer> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            int iIntValue = list.get(size).intValue();
            if (!a(tuVar.a(iIntValue), str, iArr[iIntValue], i, i2, i3, i4, i5)) {
                list.remove(size);
            }
        }
    }

    private static boolean a(le leVar, String str, int i, int i2, int i3, int i4, int i5, int i6) {
        return (leVar.d & 16384) == 0 && a(i, false) && (i & i2) != 0 && (str == null || yw.a((Object) leVar.i, (Object) str)) && ((leVar.n == -1 || leVar.n <= i3) && ((leVar.o == -1 || leVar.o <= i4) && ((leVar.p == -1.0f || leVar.p <= ((float) i5)) && (leVar.e == -1 || leVar.e <= i6))));
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a3  */
    private static vv.a a(tv tvVar, int[][] iArr, c cVar) {
        int i;
        int iC;
        int i2 = -1;
        int i3 = 0;
        tu tuVar = null;
        int i4 = 0;
        int i5 = 0;
        int i6 = -1;
        int iA = -1;
        while (i3 < tvVar.b) {
            tu tuVarA = tvVar.a(i3);
            List<Integer> listA = a(tuVarA, cVar.k, cVar.l, cVar.m);
            int[] iArr2 = iArr[i3];
            int i7 = 0;
            while (i7 < tuVarA.a) {
                le leVarA = tuVarA.a(i7);
                if ((leVarA.d & 16384) == 0 && a(iArr2[i7], cVar.x)) {
                    boolean z = listA.contains(Integer.valueOf(i7)) && (leVarA.n == i2 || leVarA.n <= cVar.d) && ((leVarA.o == i2 || leVarA.o <= cVar.e) && ((leVarA.p == -1.0f || leVarA.p <= ((float) cVar.f)) && (leVarA.e == i2 || leVarA.e <= cVar.g)));
                    if (z || cVar.h) {
                        int i8 = z ? 2 : 1;
                        boolean zA = a(iArr2[i7], false);
                        if (zA) {
                            i8 += 1000;
                        }
                        boolean z2 = i8 > i5;
                        if (i8 == i5) {
                            int iC2 = c(leVarA.e, i6);
                            i = i8;
                            if (!cVar.t || iC2 == 0) {
                                int iA2 = leVarA.a();
                                if (iA2 != iA) {
                                    iC = c(iA2, iA);
                                } else {
                                    iC = c(leVarA.e, i6);
                                }
                                if (!(zA && z) ? iC < 0 : iC > 0) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                            } else if (iC2 < 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            i = i8;
                        }
                        if (z2) {
                            i6 = leVarA.e;
                            iA = leVarA.a();
                            tuVar = tuVarA;
                            i4 = i7;
                            i5 = i;
                        }
                    }
                }
                i7++;
                i2 = -1;
            }
            i3++;
            i2 = -1;
        }
        if (tuVar == null) {
            return null;
        }
        return new vv.a(tuVar, i4);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00ee  */
    private static Pair<vv.a, b> a(tv tvVar, int[][] iArr, c cVar, boolean z) throws kz {
        vv.a aVar;
        int[] iArr2;
        int i;
        int i2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        b bVar = null;
        int i3 = -1;
        int i4 = -1;
        for (int i5 = 0; i5 < tvVar.b; i5++) {
            tu tuVarA = tvVar.a(i5);
            int[] iArr3 = iArr[i5];
            for (int i6 = 0; i6 < tuVarA.a; i6++) {
                if (a(iArr3[i6], cVar.x)) {
                    b bVar2 = new b(tuVarA.a(i6), cVar, iArr3[i6]);
                    if ((bVar2.a || cVar.p) && (bVar == null || bVar2.compareTo(bVar) > 0)) {
                        i3 = i5;
                        i4 = i6;
                        bVar = bVar2;
                    }
                }
            }
        }
        if (i3 == -1) {
            return null;
        }
        tu tuVarA2 = tvVar.a(i3);
        if (cVar.u || cVar.t || !z) {
            aVar = null;
        } else {
            int[] iArr4 = iArr[i3];
            int i7 = cVar.o;
            boolean z4 = cVar.q;
            boolean z5 = cVar.r;
            boolean z6 = cVar.s;
            HashSet hashSet2 = new HashSet();
            a aVar2 = null;
            int iA = 0;
            int i8 = 0;
            while (i8 < tuVarA2.a) {
                le leVarA = tuVarA2.a(i8);
                a aVar3 = new a(leVarA.v, leVarA.w, leVarA.i);
                if (hashSet2.add(aVar3)) {
                    i = iA;
                    i2 = i8;
                    hashSet = hashSet2;
                    z2 = z5;
                    z3 = z4;
                    iA = a(tuVarA2, iArr4, aVar3, i7, z4, z5, z6);
                    if (iA > i) {
                        aVar2 = aVar3;
                    }
                    i8 = i2 + 1;
                    hashSet2 = hashSet;
                    z5 = z2;
                    z4 = z3;
                } else {
                    i = iA;
                    i2 = i8;
                    hashSet = hashSet2;
                    z2 = z5;
                    z3 = z4;
                }
                iA = i;
                i8 = i2 + 1;
                hashSet2 = hashSet;
                z5 = z2;
                z4 = z3;
            }
            int i9 = iA;
            boolean z7 = z5;
            boolean z8 = z4;
            if (i9 > 1) {
                xu.b(aVar2);
                iArr2 = new int[i9];
                int i10 = 0;
                for (int i11 = 0; i11 < tuVarA2.a; i11++) {
                    if (a(tuVarA2.a(i11), iArr4[i11], aVar2, i7, z8, z7, z6)) {
                        iArr2[i10] = i11;
                        i10++;
                    }
                }
            } else {
                iArr2 = a;
            }
            if (iArr2.length > 0) {
                aVar = new vv.a(tuVarA2, iArr2);
            } else {
                aVar = null;
            }
        }
        if (aVar == null) {
            aVar = new vv.a(tuVarA2, i4);
        }
        return Pair.create(aVar, xu.b(bVar));
    }

    private static int a(tu tuVar, int[] iArr, a aVar, int i, boolean z, boolean z2, boolean z3) {
        int i2 = 0;
        for (int i3 = 0; i3 < tuVar.a; i3++) {
            if (a(tuVar.a(i3), iArr[i3], aVar, i, z, z2, z3)) {
                i2++;
            }
        }
        return i2;
    }

    private static boolean a(le leVar, int i, a aVar, int i2, boolean z, boolean z2, boolean z3) {
        if (a(i, false) && ((leVar.e == -1 || leVar.e <= i2) && ((z3 || (leVar.v != -1 && leVar.v == aVar.a)) && (z || (leVar.i != null && TextUtils.equals(leVar.i, aVar.c)))))) {
            if (z2) {
                return true;
            }
            if (leVar.w != -1 && leVar.w == aVar.b) {
                return true;
            }
        }
        return false;
    }

    private static Pair<vv.a, f> a(tv tvVar, int[][] iArr, c cVar, String str) throws kz {
        int i = -1;
        tu tuVar = null;
        f fVar = null;
        for (int i2 = 0; i2 < tvVar.b; i2++) {
            tu tuVarA = tvVar.a(i2);
            int[] iArr2 = iArr[i2];
            for (int i3 = 0; i3 < tuVarA.a; i3++) {
                if (a(iArr2[i3], cVar.x)) {
                    f fVar2 = new f(tuVarA.a(i3), cVar, iArr2[i3], str);
                    if (fVar2.a && (fVar == null || fVar2.compareTo(fVar) > 0)) {
                        tuVar = tuVarA;
                        i = i3;
                        fVar = fVar2;
                    }
                }
            }
        }
        if (tuVar == null) {
            return null;
        }
        return Pair.create(new vv.a(tuVar, i), xu.b(fVar));
    }

    private static vv.a b(tv tvVar, int[][] iArr, c cVar) throws kz {
        tu tuVar = null;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < tvVar.b; i3++) {
            tu tuVarA = tvVar.a(i3);
            int[] iArr2 = iArr[i3];
            for (int i4 = 0; i4 < tuVarA.a; i4++) {
                if (a(iArr2[i4], cVar.x)) {
                    int i5 = (tuVarA.a(i4).c & 1) != 0 ? 2 : 1;
                    if (a(iArr2[i4], false)) {
                        i5 += 1000;
                    }
                    if (i5 > i2) {
                        tuVar = tuVarA;
                        i = i4;
                        i2 = i5;
                    }
                }
            }
        }
        if (tuVar == null) {
            return null;
        }
        return new vv.a(tuVar, i);
    }

    private static void a(vu.a aVar, int[][][] iArr, lr[] lrVarArr, vv[] vvVarArr, int i) {
        boolean z;
        boolean z2;
        if (i == 0) {
            return;
        }
        boolean z3 = false;
        int i2 = 0;
        int i3 = -1;
        int i4 = -1;
        while (true) {
            if (i2 >= aVar.a()) {
                z = true;
                break;
            }
            int iA = aVar.a(i2);
            vv vvVar = vvVarArr[i2];
            if ((iA == 1 || iA == 2) && vvVar != null) {
                int[][] iArr2 = iArr[i2];
                tv tvVarB = aVar.b(i2);
                if (vvVar != null) {
                    int iA2 = tvVarB.a(vvVar.c());
                    int i5 = 0;
                    while (true) {
                        if (i5 >= vvVar.d()) {
                            z2 = true;
                            break;
                        } else {
                            if ((iArr2[iA2][vvVar.b(i5)] & 32) != 32) {
                                z2 = false;
                                break;
                            }
                            i5++;
                        }
                    }
                } else {
                    z2 = false;
                    break;
                }
                if (!z2) {
                    continue;
                } else if (iA == 1) {
                    if (i4 != -1) {
                        z = false;
                        break;
                    }
                    i4 = i2;
                } else {
                    if (i3 != -1) {
                        z = false;
                        break;
                    }
                    i3 = i2;
                }
            }
            i2++;
        }
        if (i4 != -1 && i3 != -1) {
            z3 = true;
        }
        if (z && z3) {
            lr lrVar = new lr(i);
            lrVarArr[i4] = lrVar;
            lrVarArr[i3] = lrVar;
        }
    }

    protected static String a(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, C.LANGUAGE_UNDETERMINED)) {
            return null;
        }
        return str;
    }

    protected static int a(le leVar, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(leVar.A)) {
            return 4;
        }
        String strA = a(str);
        String strA2 = a(leVar.A);
        if (strA2 == null || strA == null) {
            return (z && strA2 == null) ? 1 : 0;
        }
        if (strA2.startsWith(strA) || strA.startsWith(strA2)) {
            return 3;
        }
        return yw.b(strA2, "-")[0].equals(yw.b(strA, "-")[0]) ? 2 : 0;
    }

    private static List<Integer> a(tu tuVar, int i, int i2, boolean z) {
        ArrayList arrayList = new ArrayList(tuVar.a);
        for (int i3 = 0; i3 < tuVar.a; i3++) {
            arrayList.add(Integer.valueOf(i3));
        }
        if (i != Integer.MAX_VALUE && i2 != Integer.MAX_VALUE) {
            int i4 = Integer.MAX_VALUE;
            for (int i5 = 0; i5 < tuVar.a; i5++) {
                le leVarA = tuVar.a(i5);
                if (leVarA.n > 0 && leVarA.o > 0) {
                    Point pointA = a(z, i, i2, leVarA.n, leVarA.o);
                    int i6 = leVarA.n * leVarA.o;
                    if (leVarA.n >= ((int) (pointA.x * 0.98f)) && leVarA.o >= ((int) (pointA.y * 0.98f)) && i6 < i4) {
                        i4 = i6;
                    }
                }
            }
            if (i4 != Integer.MAX_VALUE) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    int iA = tuVar.a(((Integer) arrayList.get(size)).intValue()).a();
                    if (iA == -1 || iA > i4) {
                        arrayList.remove(size);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0010  */
    private static Point a(boolean z, int i, int i2, int i3, int i4) {
        if (z) {
            if ((i3 > i4) == (i > i2)) {
                i2 = i;
                i = i2;
            }
        } else {
            i2 = i;
            i = i2;
        }
        int i5 = i3 * i;
        int i6 = i4 * i2;
        if (i5 >= i6) {
            return new Point(i2, yw.a(i6, i3));
        }
        return new Point(yw.a(i5, i4), i);
    }

    protected static final class b implements Comparable<b> {
        public final boolean a;
        private final String b;
        private final c c;
        private final boolean d;
        private final int e;
        private final int f;
        private final int g;
        private final boolean h;
        private final int i;
        private final int j;
        private final int k;

        public b(le leVar, c cVar, int i) {
            this.c = cVar;
            this.b = vs.a(leVar.A);
            int i2 = 0;
            this.d = vs.a(i, false);
            this.e = vs.a(leVar, cVar.B, false);
            boolean z = true;
            this.h = (leVar.c & 1) != 0;
            this.i = leVar.v;
            this.j = leVar.w;
            this.k = leVar.e;
            if ((leVar.e != -1 && leVar.e > cVar.o) || (leVar.v != -1 && leVar.v > cVar.n)) {
                z = false;
            }
            this.a = z;
            String[] strArrB = yw.b();
            int i3 = Integer.MAX_VALUE;
            for (int i4 = 0; i4 < strArrB.length; i4++) {
                int iA = vs.a(leVar, strArrB[i4], false);
                if (iA > 0) {
                    i3 = i4;
                    i2 = iA;
                    break;
                }
            }
            this.f = i3;
            this.g = i2;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final int compareTo(b bVar) {
            int iA;
            int iC;
            boolean z = this.d;
            if (z != bVar.d) {
                return z ? 1 : -1;
            }
            int i = this.e;
            int i2 = bVar.e;
            if (i != i2) {
                return vs.a(i, i2);
            }
            boolean z2 = this.a;
            if (z2 != bVar.a) {
                return z2 ? 1 : -1;
            }
            if (this.c.t && (iC = vs.c(this.k, bVar.k)) != 0) {
                return iC > 0 ? -1 : 1;
            }
            boolean z3 = this.h;
            if (z3 != bVar.h) {
                return z3 ? 1 : -1;
            }
            int i3 = this.f;
            int i4 = bVar.f;
            if (i3 != i4) {
                return -vs.a(i3, i4);
            }
            int i5 = this.g;
            int i6 = bVar.g;
            if (i5 != i6) {
                return vs.a(i5, i6);
            }
            int i7 = (this.a && this.d) ? 1 : -1;
            int i8 = this.i;
            int i9 = bVar.i;
            if (i8 != i9) {
                iA = vs.a(i8, i9);
            } else {
                int i10 = this.j;
                int i11 = bVar.j;
                if (i10 != i11) {
                    iA = vs.a(i10, i11);
                } else {
                    if (!yw.a((Object) this.b, (Object) bVar.b)) {
                        return 0;
                    }
                    iA = vs.a(this.k, bVar.k);
                }
            }
            return i7 * iA;
        }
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

    protected static final class f implements Comparable<f> {
        public final boolean a;
        private final boolean b;
        private final boolean c;
        private final boolean d;
        private final int e;
        private final int f;
        private final int g;
        private final boolean h;

        public f(le leVar, c cVar, int i, String str) {
            boolean z = false;
            this.b = vs.a(i, false);
            int i2 = leVar.c & (cVar.F ^ (-1));
            this.c = (i2 & 1) != 0;
            boolean z2 = (i2 & 2) != 0;
            this.e = vs.a(leVar, cVar.C, cVar.E);
            this.f = Integer.bitCount(leVar.d & cVar.D);
            this.h = (leVar.d & 1088) != 0;
            this.d = (this.e > 0 && !z2) || (this.e == 0 && z2);
            this.g = vs.a(leVar, str, vs.a(str) == null);
            if (this.e > 0 || ((cVar.C == null && this.f > 0) || this.c || (z2 && this.g > 0))) {
                z = true;
            }
            this.a = z;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final int compareTo(f fVar) {
            boolean z;
            boolean z2 = this.b;
            if (z2 != fVar.b) {
                return z2 ? 1 : -1;
            }
            int i = this.e;
            int i2 = fVar.e;
            if (i != i2) {
                return vs.a(i, i2);
            }
            int i3 = this.f;
            int i4 = fVar.f;
            if (i3 != i4) {
                return vs.a(i3, i4);
            }
            boolean z3 = this.c;
            if (z3 != fVar.c) {
                return z3 ? 1 : -1;
            }
            boolean z4 = this.d;
            if (z4 != fVar.d) {
                return z4 ? 1 : -1;
            }
            int i5 = this.g;
            int i6 = fVar.g;
            if (i5 != i6) {
                return vs.a(i5, i6);
            }
            if (i3 != 0 || (z = this.h) == fVar.h) {
                return 0;
            }
            return z ? -1 : 1;
        }
    }
}
