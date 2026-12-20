package com.yandex.mobile.ads.impl;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.exoplayer2.C;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class nv {
    protected final a a;
    protected final f b;
    protected c c;
    private final int d;

    public static final class b implements d {
        @Override // com.yandex.mobile.ads.impl.nv.d
        public final long timeUsToTargetTime(long j) {
            return j;
        }
    }

    protected interface d {
        long timeUsToTargetTime(long j);
    }

    protected interface f {

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.nv$f$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static void $default$a(f fVar) {
            }
        }

        e a(oc ocVar, long j) throws InterruptedException, IOException;

        void a();
    }

    protected nv(d dVar, f fVar, long j, long j2, long j3, long j4, long j5, int i) {
        this.b = fVar;
        this.d = i;
        this.a = new a(dVar, j, j2, j3, j4, j5);
    }

    public final on a() {
        return this.a;
    }

    public final void a(long j) {
        c cVar = this.c;
        if (cVar == null || cVar.a != j) {
            this.c = new c(j, this.a.b(j), this.a.c, this.a.d, this.a.e, this.a.f, this.a.g);
        }
    }

    public final boolean b() {
        return this.c != null;
    }

    public final int a(oc ocVar, om omVar) throws InterruptedException, IOException {
        f fVar = (f) xu.b(this.b);
        while (true) {
            c cVar = (c) xu.b(this.c);
            long j = cVar.f;
            long j2 = cVar.g;
            long j3 = cVar.h;
            if (j2 - j <= this.d) {
                c();
                return a(ocVar, j, omVar);
            }
            if (!a(ocVar, j3)) {
                return a(ocVar, j3, omVar);
            }
            ocVar.a();
            e eVarA = fVar.a(ocVar, cVar.b);
            int i = eVarA.b;
            if (i == -3) {
                c();
                return a(ocVar, j3, omVar);
            }
            if (i == -2) {
                c.b(cVar, eVarA.c, eVarA.d);
            } else {
                if (i != -1) {
                    if (i != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    long unused = eVarA.d;
                    c();
                    a(ocVar, eVarA.d);
                    return a(ocVar, eVarA.d, omVar);
                }
                c.a(cVar, eVarA.c, eVarA.d);
            }
        }
    }

    private void c() {
        this.c = null;
        this.b.a();
    }

    private static boolean a(oc ocVar, long j) throws InterruptedException, IOException {
        long jC = j - ocVar.c();
        if (jC < 0 || jC > PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            return false;
        }
        ocVar.b((int) jC);
        return true;
    }

    private static int a(oc ocVar, long j, om omVar) {
        if (j == ocVar.c()) {
            return 0;
        }
        omVar.a = j;
        return 1;
    }

    protected static class c {
        private final long a;
        private final long b;
        private final long c;
        private long d;
        private long e;
        private long f;
        private long g;
        private long h;

        protected static long a(long j, long j2, long j3, long j4, long j5, long j6) {
            if (j4 + 1 >= j5 || j2 + 1 >= j3) {
                return j4;
            }
            long j7 = (long) ((j - j2) * ((j5 - j4) / (j3 - j2)));
            return yw.a(((j7 + j4) - j6) - (j7 / 20), j4, j5 - 1);
        }

        protected c(long j, long j2, long j3, long j4, long j5, long j6, long j7) {
            this.a = j;
            this.b = j2;
            this.d = j3;
            this.e = j4;
            this.f = j5;
            this.g = j6;
            this.c = j7;
            this.h = a(j2, j3, j4, j5, j6, j7);
        }

        private void a() {
            this.h = a(this.b, this.d, this.e, this.f, this.g, this.c);
        }

        static /* synthetic */ void a(c cVar, long j, long j2) {
            cVar.e = j;
            cVar.g = j2;
            cVar.a();
        }

        static /* synthetic */ void b(c cVar, long j, long j2) {
            cVar.d = j;
            cVar.f = j2;
            cVar.a();
        }
    }

    public static final class e {
        public static final e a = new e(-3, C.TIME_UNSET, -1);
        private final int b;
        private final long c;
        private final long d;

        private e(int i, long j, long j2) {
            this.b = i;
            this.c = j;
            this.d = j2;
        }

        public static e a(long j, long j2) {
            return new e(-1, j, j2);
        }

        public static e b(long j, long j2) {
            return new e(-2, j, j2);
        }

        public static e a(long j) {
            return new e(0, C.TIME_UNSET, j);
        }
    }

    public static class a implements on {
        private final d a;
        private final long b;
        private final long c = 0;
        private final long d;
        private final long e;
        private final long f;
        private final long g;

        @Override // com.yandex.mobile.ads.impl.on
        public final boolean a() {
            return true;
        }

        public a(d dVar, long j, long j2, long j3, long j4, long j5) {
            this.a = dVar;
            this.b = j;
            this.d = j2;
            this.e = j3;
            this.f = j4;
            this.g = j5;
        }

        @Override // com.yandex.mobile.ads.impl.on
        public final on.a a(long j) {
            return new on.a(new oo(j, c.a(this.a.timeUsToTargetTime(j), this.c, this.d, this.e, this.f, this.g)));
        }

        @Override // com.yandex.mobile.ads.impl.on
        public final long b() {
            return this.b;
        }

        public final long b(long j) {
            return this.a.timeUsToTargetTime(j);
        }
    }
}
