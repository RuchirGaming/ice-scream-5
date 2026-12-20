package com.yandex.metrica.impl.ob;

import android.os.SystemClock;
import java.util.GregorianCalendar;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class C1495fy {
    public static final long a() {
        return System.currentTimeMillis() - SystemClock.elapsedRealtime();
    }

    public static long b() {
        return System.currentTimeMillis() / 1000;
    }

    public static long c() {
        return SystemClock.elapsedRealtime() / 1000;
    }

    public static long d() {
        return C1361ay.b().c();
    }

    public static int a(long j) {
        return ((GregorianCalendar) GregorianCalendar.getInstance()).getTimeZone().getOffset(j * 1000) / 1000;
    }
}
