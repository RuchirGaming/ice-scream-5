package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.C;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class tt extends lv {
    private static final Object b = new Object();
    private final long c;
    private final long d;
    private final long e;
    private final long f;
    private final long g;
    private final long h;
    private final boolean i;
    private final boolean j;
    private final boolean k;
    private final Object l;
    private final Object m;

    @Override // com.yandex.mobile.ads.impl.lv
    public final int b() {
        return 1;
    }

    @Override // com.yandex.mobile.ads.impl.lv
    public final int d() {
        return 1;
    }

    public tt(long j, boolean z, boolean z2, Object obj) {
        this(j, j, z, z2, obj);
    }

    private tt(long j, long j2, boolean z, boolean z2, Object obj) {
        this(j, j2, z, z2, obj, (byte) 0);
    }

    private tt(long j, long j2, boolean z, boolean z2, Object obj, byte b2) {
        this.c = C.TIME_UNSET;
        this.d = C.TIME_UNSET;
        this.e = j;
        this.f = j2;
        this.g = 0L;
        this.h = 0L;
        this.i = z;
        this.j = false;
        this.k = z2;
        this.m = null;
        this.l = obj;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    @Override // com.yandex.mobile.ads.impl.lv
    public final lv.b a(int i, lv.b bVar, long j) {
        xu.a(i, 1);
        long j2 = this.h;
        if (this.j && j != 0) {
            long j3 = this.f;
            if (j3 == C.TIME_UNSET) {
                j2 = -9223372036854775807L;
            } else {
                j2 += j;
                if (j2 > j3) {
                    j2 = -9223372036854775807L;
                }
            }
        }
        Object obj = lv.b.a;
        Object obj2 = this.l;
        Object obj3 = this.m;
        long j4 = this.c;
        long j5 = this.d;
        boolean z = this.i;
        boolean z2 = this.j;
        boolean z3 = this.k;
        long j6 = this.f;
        long j7 = this.g;
        bVar.b = obj;
        bVar.c = obj2;
        bVar.d = obj3;
        bVar.e = j4;
        bVar.f = j5;
        bVar.g = z;
        bVar.h = z2;
        bVar.i = z3;
        bVar.l = j2;
        bVar.m = j6;
        bVar.j = 0;
        bVar.k = 0;
        bVar.n = j7;
        return bVar;
    }

    @Override // com.yandex.mobile.ads.impl.lv
    public final lv.a a(int i, lv.a aVar, boolean z) {
        xu.a(i, 1);
        return aVar.a(z ? b : null, this.e, -this.g);
    }

    @Override // com.yandex.mobile.ads.impl.lv
    public final int a(Object obj) {
        return b.equals(obj) ? 0 : -1;
    }

    @Override // com.yandex.mobile.ads.impl.lv
    public final Object a(int i) {
        xu.a(i, 1);
        return b;
    }
}
