package com.yandex.metrica.impl.ob;

import android.location.Location;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1958xn {
    public final C1377bn.a a;
    private Long b;
    private long c;
    private long d;
    private Location e;
    private C1996z.a.EnumC0200a f;

    public C1958xn(C1377bn.a aVar, long j, long j2, Location location, C1996z.a.EnumC0200a enumC0200a) {
        this(aVar, j, j2, location, enumC0200a, null);
    }

    public C1996z.a.EnumC0200a a() {
        return this.f;
    }

    public Long b() {
        return this.b;
    }

    public Location c() {
        return this.e;
    }

    public long d() {
        return this.d;
    }

    public long e() {
        return this.c;
    }

    public String toString() {
        return "LocationWrapper{collectionMode=" + this.a + ", mIncrementalId=" + this.b + ", mReceiveTimestamp=" + this.c + ", mReceiveElapsedRealtime=" + this.d + ", mLocation=" + this.e + ", mChargeType=" + this.f + '}';
    }

    public C1958xn(C1377bn.a aVar, long j, long j2, Location location, C1996z.a.EnumC0200a enumC0200a, Long l) {
        this.a = aVar;
        this.b = l;
        this.c = j;
        this.d = j2;
        this.e = location;
        this.f = enumC0200a;
    }
}
