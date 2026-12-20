package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class _m {
    public final long a;
    public final float b;
    public final int c;
    public final int d;
    public final long e;
    public final int f;
    public final boolean g;
    public final long h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final Em m;
    public final Em n;
    public final Em o;
    public final Em p;
    public final Jm q;

    public _m(long j, float f, int i, int i2, long j2, int i3, boolean z, long j3, boolean z2, boolean z3, boolean z4, boolean z5, Em em, Em em2, Em em3, Em em4, Jm jm) {
        this.a = j;
        this.b = f;
        this.c = i;
        this.d = i2;
        this.e = j2;
        this.f = i3;
        this.g = z;
        this.h = j3;
        this.i = z2;
        this.j = z3;
        this.k = z4;
        this.l = z5;
        this.m = em;
        this.n = em2;
        this.o = em3;
        this.p = em4;
        this.q = jm;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || _m.class != obj.getClass()) {
            return false;
        }
        _m _mVar = (_m) obj;
        if (this.a != _mVar.a || Float.compare(_mVar.b, this.b) != 0 || this.c != _mVar.c || this.d != _mVar.d || this.e != _mVar.e || this.f != _mVar.f || this.g != _mVar.g || this.h != _mVar.h || this.i != _mVar.i || this.j != _mVar.j || this.k != _mVar.k || this.l != _mVar.l) {
            return false;
        }
        Em em = this.m;
        if (em == null ? _mVar.m != null : !em.equals(_mVar.m)) {
            return false;
        }
        Em em2 = this.n;
        if (em2 == null ? _mVar.n != null : !em2.equals(_mVar.n)) {
            return false;
        }
        Em em3 = this.o;
        if (em3 == null ? _mVar.o != null : !em3.equals(_mVar.o)) {
            return false;
        }
        Em em4 = this.p;
        if (em4 == null ? _mVar.p != null : !em4.equals(_mVar.p)) {
            return false;
        }
        Jm jm = this.q;
        Jm jm2 = _mVar.q;
        if (jm != null) {
            return jm.equals(jm2);
        }
        return jm2 == null;
    }

    public int hashCode() {
        long j = this.a;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        float f = this.b;
        int iFloatToIntBits = (((((i + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31) + this.c) * 31) + this.d) * 31;
        long j2 = this.e;
        int i2 = (((((iFloatToIntBits + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.f) * 31) + (this.g ? 1 : 0)) * 31;
        long j3 = this.h;
        int i3 = (((((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.i ? 1 : 0)) * 31) + (this.j ? 1 : 0)) * 31) + (this.k ? 1 : 0)) * 31) + (this.l ? 1 : 0)) * 31;
        Em em = this.m;
        int iHashCode = (i3 + (em != null ? em.hashCode() : 0)) * 31;
        Em em2 = this.n;
        int iHashCode2 = (iHashCode + (em2 != null ? em2.hashCode() : 0)) * 31;
        Em em3 = this.o;
        int iHashCode3 = (iHashCode2 + (em3 != null ? em3.hashCode() : 0)) * 31;
        Em em4 = this.p;
        int iHashCode4 = (iHashCode3 + (em4 != null ? em4.hashCode() : 0)) * 31;
        Jm jm = this.q;
        return iHashCode4 + (jm != null ? jm.hashCode() : 0);
    }

    public String toString() {
        return "LocationArguments{updateTimeInterval=" + this.a + ", updateDistanceInterval=" + this.b + ", recordsCountToForceFlush=" + this.c + ", maxBatchSize=" + this.d + ", maxAgeToForceFlush=" + this.e + ", maxRecordsToStoreLocally=" + this.f + ", collectionEnabled=" + this.g + ", lbsUpdateTimeInterval=" + this.h + ", lbsCollectionEnabled=" + this.i + ", passiveCollectionEnabled=" + this.j + ", allCellsCollectingEnabled=" + this.k + ", connectedCellCollectingEnabled=" + this.l + ", wifiAccessConfig=" + this.m + ", lbsAccessConfig=" + this.n + ", gpsAccessConfig=" + this.o + ", passiveAccessConfig=" + this.p + ", gplConfig=" + this.q + '}';
    }
}
