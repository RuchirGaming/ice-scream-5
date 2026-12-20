package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.C;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class yu {
    private long a;
    private long b;
    private volatile long c = C.TIME_UNSET;

    public yu(long j) {
        a(j);
    }

    public final synchronized void a(long j) {
        xu.b(this.c == C.TIME_UNSET);
        this.a = j;
    }

    public final long a() {
        return this.a;
    }

    public final long b() {
        if (this.c != C.TIME_UNSET) {
            return this.c + this.b;
        }
        long j = this.a;
        return j != Long.MAX_VALUE ? j : C.TIME_UNSET;
    }

    public final long c() {
        if (this.a == Long.MAX_VALUE) {
            return 0L;
        }
        return this.c == C.TIME_UNSET ? C.TIME_UNSET : this.b;
    }

    public final void d() {
        this.c = C.TIME_UNSET;
    }

    public final long b(long j) {
        if (j == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        if (this.c != C.TIME_UNSET) {
            long j2 = (this.c * 90000) / 1000000;
            long j3 = (4294967296L + j2) / 8589934592L;
            long j4 = ((j3 - 1) * 8589934592L) + j;
            j += j3 * 8589934592L;
            if (Math.abs(j4 - j2) < Math.abs(j - j2)) {
                j = j4;
            }
        }
        return c((j * 1000000) / 90000);
    }

    public final long c(long j) {
        if (j == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        if (this.c != C.TIME_UNSET) {
            this.c = j;
        } else {
            long j2 = this.a;
            if (j2 != Long.MAX_VALUE) {
                this.b = j2 - j;
            }
            synchronized (this) {
                this.c = j;
                notifyAll();
            }
        }
        return j + this.b;
    }
}
