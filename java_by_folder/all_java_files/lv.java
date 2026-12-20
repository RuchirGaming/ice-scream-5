package com.yandex.mobile.ads.impl;

import android.util.Pair;
import com.google.android.exoplayer2.C;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class lv {
    public static final lv a = new lv() { // from class: com.yandex.mobile.ads.impl.lv.1
        @Override // com.yandex.mobile.ads.impl.lv
        public final int a(Object obj) {
            return -1;
        }

        @Override // com.yandex.mobile.ads.impl.lv
        public final int b() {
            return 0;
        }

        @Override // com.yandex.mobile.ads.impl.lv
        public final int d() {
            return 0;
        }

        @Override // com.yandex.mobile.ads.impl.lv
        public final b a(int i, b bVar, long j) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.yandex.mobile.ads.impl.lv
        public final a a(int i, a aVar, boolean z) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.yandex.mobile.ads.impl.lv
        public final Object a(int i) {
            throw new IndexOutOfBoundsException();
        }
    };

    public abstract int a(Object obj);

    public abstract a a(int i, a aVar, boolean z);

    public abstract b a(int i, b bVar, long j);

    public abstract Object a(int i);

    public abstract int b();

    public abstract int d();

    public static final class b {
        public static final Object a = new Object();
        public Object b = a;
        public Object c;
        public Object d;
        public long e;
        public long f;
        public boolean g;
        public boolean h;
        public boolean i;
        public int j;
        public int k;
        public long l;
        public long m;
        public long n;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass().equals(obj.getClass())) {
                b bVar = (b) obj;
                if (yw.a(this.b, bVar.b) && yw.a(this.c, bVar.c) && yw.a(this.d, bVar.d) && this.e == bVar.e && this.f == bVar.f && this.g == bVar.g && this.h == bVar.h && this.i == bVar.i && this.l == bVar.l && this.m == bVar.m && this.j == bVar.j && this.k == bVar.k && this.n == bVar.n) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            int iHashCode = (this.b.hashCode() + 217) * 31;
            Object obj = this.c;
            int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.d;
            int iHashCode3 = obj2 != null ? obj2.hashCode() : 0;
            long j = this.e;
            int i = (((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.f;
            int i2 = (((((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0)) * 31;
            long j3 = this.l;
            int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            long j4 = this.m;
            int i4 = (((((i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + this.j) * 31) + this.k) * 31;
            long j5 = this.n;
            return i4 + ((int) (j5 ^ (j5 >>> 32)));
        }
    }

    public static final class a {
        public Object a;
        public Object b;
        public int c;
        public long d;
        private long e;
        private tx f = tx.a;

        public final a a(Object obj, long j, long j2) {
            tx txVar = tx.a;
            this.a = null;
            this.b = obj;
            this.c = 0;
            this.d = j;
            this.e = j2;
            this.f = txVar;
            return this;
        }

        public final long a() {
            return kv.a(this.e);
        }

        public final long b() {
            return this.e;
        }

        public final long a(int i) {
            return this.f.c[i];
        }

        public final int b(int i) {
            return this.f.d[i].a(-1);
        }

        public final int a(int i, int i2) {
            return this.f.d[i].a(i2);
        }

        public final int a(long j) {
            tx txVar = this.f;
            long j2 = this.d;
            int length = txVar.c.length - 1;
            while (length >= 0) {
                boolean z = false;
                if (j != Long.MIN_VALUE) {
                    long j3 = txVar.c[length];
                    if (j3 != Long.MIN_VALUE ? j < j3 : !(j2 != C.TIME_UNSET && j >= j2)) {
                        z = true;
                    }
                }
                if (!z) {
                    break;
                }
                length--;
            }
            if (length < 0 || !txVar.d[length].a()) {
                return -1;
            }
            return length;
        }

        public final int b(long j) {
            tx txVar = this.f;
            long j2 = this.d;
            if (j != Long.MIN_VALUE && (j2 == C.TIME_UNSET || j < j2)) {
                int i = 0;
                while (i < txVar.c.length && txVar.c[i] != Long.MIN_VALUE && (j >= txVar.c[i] || !txVar.d[i].a())) {
                    i++;
                }
                if (i < txVar.c.length) {
                    return i;
                }
            }
            return -1;
        }

        public final int c(int i) {
            return this.f.d[i].a;
        }

        public final boolean b(int i, int i2) {
            tx.a aVar = this.f.d[i];
            return (aVar.a == -1 || aVar.c[i2] == 0) ? false : true;
        }

        public final long c(int i, int i2) {
            tx.a aVar = this.f.d[i];
            return aVar.a != -1 ? aVar.d[i2] : C.TIME_UNSET;
        }

        public final long c() {
            return this.f.e;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass().equals(obj.getClass())) {
                a aVar = (a) obj;
                if (yw.a(this.a, aVar.a) && yw.a(this.b, aVar.b) && this.c == aVar.c && this.d == aVar.d && this.e == aVar.e && yw.a(this.f, aVar.f)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            Object obj = this.a;
            int iHashCode = ((obj == null ? 0 : obj.hashCode()) + 217) * 31;
            Object obj2 = this.b;
            int iHashCode2 = (((iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31) + this.c) * 31;
            long j = this.d;
            int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.e;
            int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            tx txVar = this.f;
            return i2 + (txVar != null ? txVar.hashCode() : 0);
        }
    }

    public final boolean a() {
        return b() == 0;
    }

    private int e() {
        if (a()) {
            return -1;
        }
        return b() - 1;
    }

    public final int c() {
        return a() ? -1 : 0;
    }

    public final boolean b(int i, a aVar, b bVar, int i2) {
        return a(i, aVar, bVar, i2) == -1;
    }

    public final Pair<Object, Long> a(b bVar, a aVar, int i, long j) {
        return (Pair) xu.b(a(bVar, aVar, i, j, 0L));
    }

    public final Pair<Object, Long> a(b bVar, a aVar, int i, long j, long j2) {
        xu.a(i, b());
        a(i, bVar, j2);
        if (j == C.TIME_UNSET) {
            j = bVar.l;
            if (j == C.TIME_UNSET) {
                return null;
            }
        }
        int i2 = bVar.j;
        long j3 = bVar.n + j;
        long j4 = a(i2, aVar, true).d;
        while (j4 != C.TIME_UNSET && j3 >= j4 && i2 < bVar.k) {
            j3 -= j4;
            i2++;
            j4 = a(i2, aVar, true).d;
        }
        return Pair.create(xu.b(aVar.b), Long.valueOf(j3));
    }

    public final a a(Object obj, a aVar) {
        return a(a(obj), aVar, true);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lv)) {
            return false;
        }
        lv lvVar = (lv) obj;
        if (lvVar.b() != b() || lvVar.d() != d()) {
            return false;
        }
        b bVar = new b();
        a aVar = new a();
        b bVar2 = new b();
        a aVar2 = new a();
        for (int i = 0; i < b(); i++) {
            if (!a(i, bVar, 0L).equals(lvVar.a(i, bVar2, 0L))) {
                return false;
            }
        }
        for (int i2 = 0; i2 < d(); i2++) {
            if (!a(i2, aVar, true).equals(lvVar.a(i2, aVar2, true))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        b bVar = new b();
        a aVar = new a();
        int iB = b() + 217;
        for (int i = 0; i < b(); i++) {
            iB = (iB * 31) + a(i, bVar, 0L).hashCode();
        }
        int iD = (iB * 31) + d();
        for (int i2 = 0; i2 < d(); i2++) {
            iD = (iD * 31) + a(i2, aVar, true).hashCode();
        }
        return iD;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    public final int a(int i, a aVar, b bVar, int i2) {
        int iC = a(i, aVar, false).c;
        if (a(iC, bVar, 0L).k != i) {
            return i + 1;
        }
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    if (iC == e()) {
                        iC = c();
                    } else {
                        iC++;
                    }
                } else {
                    throw new IllegalStateException();
                }
            }
        } else if (iC == e()) {
            iC = -1;
        } else {
            iC++;
        }
        if (iC == -1) {
            return -1;
        }
        return a(iC, bVar, 0L).j;
    }
}
