package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.C;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ll {
    private static final tk.a n = new tk.a(new Object());
    public final lv a;
    public final tk.a b;
    public final long c;
    public final long d;
    public final int e;
    public final kz f;
    public final boolean g;
    public final tv h;
    public final vz i;
    public final tk.a j;
    public volatile long k;
    public volatile long l;
    public volatile long m;

    public static ll a(long j, vz vzVar) {
        return new ll(lv.a, n, j, C.TIME_UNSET, 1, null, false, tv.a, vzVar, n, j, 0L, j);
    }

    public ll(lv lvVar, tk.a aVar, long j, long j2, int i, kz kzVar, boolean z, tv tvVar, vz vzVar, tk.a aVar2, long j3, long j4, long j5) {
        this.a = lvVar;
        this.b = aVar;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = kzVar;
        this.g = z;
        this.h = tvVar;
        this.i = vzVar;
        this.j = aVar2;
        this.k = j3;
        this.l = j4;
        this.m = j5;
    }

    public final tk.a a(lv.b bVar, lv.a aVar) {
        if (this.a.a()) {
            return n;
        }
        int iC = this.a.c();
        int i = this.a.a(iC, bVar, 0L).j;
        int iA = this.a.a(this.b.a);
        long j = -1;
        if (iA != -1 && iC == this.a.a(iA, aVar, false).c) {
            j = this.b.d;
        }
        return new tk.a(this.a.a(i), j);
    }

    public final ll a(tk.a aVar, long j, long j2, long j3) {
        return new ll(this.a, aVar, j, aVar.a() ? j2 : -9223372036854775807L, this.e, this.f, this.g, this.h, this.i, this.j, this.k, j3, j);
    }

    public final ll a(int i) {
        return new ll(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m);
    }

    public final ll a(kz kzVar) {
        return new ll(this.a, this.b, this.c, this.d, this.e, kzVar, this.g, this.h, this.i, this.j, this.k, this.l, this.m);
    }

    public final ll a(boolean z) {
        return new ll(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m);
    }

    public final ll a(tv tvVar, vz vzVar) {
        return new ll(this.a, this.b, this.c, this.d, this.e, this.f, this.g, tvVar, vzVar, this.j, this.k, this.l, this.m);
    }

    public final ll a(tk.a aVar) {
        return new ll(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, aVar, this.k, this.l, this.m);
    }
}
