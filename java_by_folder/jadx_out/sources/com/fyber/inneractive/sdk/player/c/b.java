package com.fyber.inneractive.sdk.player.c;

import com.fyber.inneractive.sdk.player.c.k.t;
import com.google.android.exoplayer2.C;
import java.util.UUID;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class b {
    public static final int a;
    public static final UUID b;
    public static final UUID c;
    public static final UUID d;
    public static final UUID e;

    public static long b(long j) {
        return j == C.TIME_UNSET ? C.TIME_UNSET : j * 1000;
    }

    static {
        a = t.a < 23 ? 1020 : 6396;
        b = new UUID(0L, 0L);
        c = new UUID(1186680826959645954L, -5988876978535335093L);
        d = new UUID(-1301668207276963122L, -6645017420763422227L);
        e = new UUID(-7348484286925749626L, -6083546864340672619L);
    }

    public static long a(long j) {
        return j == C.TIME_UNSET ? C.TIME_UNSET : j / 1000;
    }
}
