package com.fyber.inneractive.sdk.player.c.k;

import com.google.android.exoplayer2.C;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class r {
    public long a;
    public volatile long b = C.TIME_UNSET;
    private long c;

    public r(long j) {
        c(j);
    }

    private synchronized void c(long j) {
        a.b(this.b == C.TIME_UNSET);
        this.a = j;
    }

    public final long a() {
        if (this.a == Long.MAX_VALUE) {
            return 0L;
        }
        return this.b == C.TIME_UNSET ? C.TIME_UNSET : this.c;
    }

    public final long a(long j) {
        if (j == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        if (this.b != C.TIME_UNSET) {
            long j2 = (this.b * 90000) / 1000000;
            long j3 = (4294967296L + j2) / 8589934592L;
            long j4 = ((j3 - 1) * 8589934592L) + j;
            j += j3 * 8589934592L;
            if (Math.abs(j4 - j2) < Math.abs(j - j2)) {
                j = j4;
            }
        }
        return b((j * 1000000) / 90000);
    }

    public final long b(long j) {
        if (j == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        if (this.b != C.TIME_UNSET) {
            this.b = j;
        } else {
            long j2 = this.a;
            if (j2 != Long.MAX_VALUE) {
                this.c = j2 - j;
            }
            synchronized (this) {
                this.b = j;
                notifyAll();
            }
        }
        return j + this.c;
    }
}
