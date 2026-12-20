package com.yandex.metrica.impl.ob;

import android.location.Location;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1672mn extends AbstractC1689nd<Location> {
    public static final long c = TimeUnit.MINUTES.toMillis(2);
    public static final List<String> d = Arrays.asList("gps", "network");
    private a e;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mn$a */
    public static class a {
        public final long a;
        public final long b;
        public final long c;

        public a(long j, long j2, long j3) {
            this.a = j;
            this.b = j2;
            this.c = j3;
        }
    }

    public C1672mn(Bt bt) {
        this(new a(c, 200L, 50L), bt != null ? bt.c : B.a.a.d);
    }

    C1672mn(a aVar, long j) {
        super(j);
        this.e = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.yandex.metrica.impl.ob.Ca
    public boolean a(Location location) {
        return d.contains(location.getProvider()) && (this.a.c() || this.a.b() || a(location, (Location) this.a.a()));
    }

    @Override // com.yandex.metrica.impl.ob.Ca
    protected long a(Bt bt) {
        return bt.c;
    }

    private boolean a(Location location, Location location2) {
        a aVar = this.e;
        return a(location, location2, aVar.a, aVar.b);
    }

    public static boolean a(Location location, Location location2, long j, long j2) {
        if (location2 == null) {
            return true;
        }
        if (location == null) {
            return false;
        }
        long time = location.getTime() - location2.getTime();
        boolean z = time > j;
        boolean z2 = time < (-j);
        boolean z3 = time > 0;
        if (z) {
            return true;
        }
        if (z2) {
            return false;
        }
        int accuracy = (int) (location.getAccuracy() - location2.getAccuracy());
        boolean z4 = accuracy > 0;
        boolean z5 = accuracy < 0;
        boolean z6 = ((long) accuracy) > j2;
        boolean zA = a(location.getProvider(), location2.getProvider());
        if (z5) {
            return true;
        }
        if (!z3 || z4) {
            return z3 && !z6 && zA;
        }
        return true;
    }

    static boolean a(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equals(str2);
    }
}
