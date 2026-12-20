package com.yandex.mobile.ads.impl;

import android.media.AudioTrack;
import android.os.SystemClock;
import com.google.android.exoplayer2.C;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class mj {
    private long A;
    private boolean B;
    private long C;
    private long D;
    private final a a;
    private final long[] b;
    private AudioTrack c;
    private int d;
    private int e;
    private mi f;
    private int g;
    private boolean h;
    private long i;
    private long j;
    private long k;
    private Method l;
    private long m;
    private boolean n;
    private boolean o;
    private long p;
    private long q;
    private long r;
    private long s;
    private int t;
    private int u;
    private long v;
    private long w;
    private long x;
    private long y;
    private long z;

    public interface a {
        void a(int i, long j);

        void a(long j);

        void a(long j, long j2, long j3, long j4);

        void b(long j, long j2, long j3, long j4);
    }

    public mj(a aVar) {
        this.a = (a) xu.b(aVar);
        if (yw.a >= 18) {
            try {
                this.l = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.b = new long[10];
    }

    public final void a(AudioTrack audioTrack, int i, int i2, int i3) {
        this.c = audioTrack;
        this.d = i2;
        this.e = i3;
        this.f = new mi(audioTrack);
        this.g = audioTrack.getSampleRate();
        this.h = yw.a < 23 && (i == 5 || i == 6);
        boolean zC = yw.c(i);
        this.o = zC;
        this.i = zC ? f(i3 / i2) : -9223372036854775807L;
        this.q = 0L;
        this.r = 0L;
        this.s = 0L;
        this.n = false;
        this.v = C.TIME_UNSET;
        this.w = C.TIME_UNSET;
        this.p = 0L;
        this.m = 0L;
    }

    public final long a(boolean z) {
        long jG;
        long jMax;
        long j;
        Method method;
        if (((AudioTrack) xu.b(this.c)).getPlayState() == 3) {
            long jG2 = g();
            if (jG2 != 0) {
                long jNanoTime = System.nanoTime() / 1000;
                if (jNanoTime - this.k >= 30000) {
                    long[] jArr = this.b;
                    int i = this.t;
                    jArr[i] = jG2 - jNanoTime;
                    this.t = (i + 1) % 10;
                    int i2 = this.u;
                    if (i2 < 10) {
                        this.u = i2 + 1;
                    }
                    this.k = jNanoTime;
                    this.j = 0L;
                    int i3 = 0;
                    while (true) {
                        int i4 = this.u;
                        if (i3 >= i4) {
                            break;
                        }
                        this.j += this.b[i3] / ((long) i4);
                        i3++;
                    }
                }
                if (!this.h) {
                    mi miVar = (mi) xu.b(this.f);
                    if (miVar.a(jNanoTime)) {
                        long jE = miVar.e();
                        long jF = miVar.f();
                        if (Math.abs(jE - jNanoTime) > 5000000) {
                            j = jNanoTime;
                            this.a.b(jF, jE, jNanoTime, jG2);
                            miVar.a();
                        } else {
                            j = jNanoTime;
                            if (Math.abs(f(jF) - jG2) > 5000000) {
                                this.a.a(jF, jE, j, jG2);
                                miVar.a();
                            } else {
                                miVar.b();
                            }
                        }
                    } else {
                        j = jNanoTime;
                    }
                    if (this.o && (method = this.l) != null) {
                        long j2 = j;
                        if (j2 - this.p >= 500000) {
                            try {
                                long jIntValue = (((long) ((Integer) yw.a((Integer) method.invoke(xu.b(this.c), new Object[0]))).intValue()) * 1000) - this.i;
                                this.m = jIntValue;
                                long jMax2 = Math.max(jIntValue, 0L);
                                this.m = jMax2;
                                if (jMax2 > 5000000) {
                                    this.a.a(jMax2);
                                    this.m = 0L;
                                }
                            } catch (Exception unused) {
                                this.l = null;
                            }
                            this.p = j2;
                        }
                    }
                }
            }
        }
        long jNanoTime2 = System.nanoTime() / 1000;
        mi miVar2 = (mi) xu.b(this.f);
        boolean zC = miVar2.c();
        if (zC) {
            jMax = f(miVar2.f()) + (jNanoTime2 - miVar2.e());
        } else {
            if (this.u == 0) {
                jG = g();
            } else {
                jG = this.j + jNanoTime2;
            }
            jMax = !z ? Math.max(0L, jG - this.m) : jG;
        }
        if (this.B != zC) {
            this.D = this.A;
            this.C = this.z;
        }
        long j3 = jNanoTime2 - this.D;
        if (j3 < 1000000) {
            long j4 = this.C + j3;
            long j5 = (j3 * 1000) / 1000000;
            jMax = ((jMax * j5) + ((1000 - j5) * j4)) / 1000;
        }
        this.A = jNanoTime2;
        this.z = jMax;
        this.B = zC;
        return jMax;
    }

    public final void a() {
        ((mi) xu.b(this.f)).d();
    }

    public final boolean b() {
        return ((AudioTrack) xu.b(this.c)).getPlayState() == 3;
    }

    public final boolean a(long j) {
        a aVar;
        int playState = ((AudioTrack) xu.b(this.c)).getPlayState();
        if (this.h) {
            if (playState == 2) {
                this.n = false;
                return false;
            }
            if (playState == 1 && h() == 0) {
                return false;
            }
        }
        boolean z = this.n;
        boolean zE = e(j);
        this.n = zE;
        if (z && !zE && playState != 1 && (aVar = this.a) != null) {
            aVar.a(this.e, kv.a(this.i));
        }
        return true;
    }

    public final int b(long j) {
        return this.e - ((int) (j - (h() * ((long) this.d))));
    }

    public final boolean c(long j) {
        return this.w != C.TIME_UNSET && j > 0 && SystemClock.elapsedRealtime() - this.w >= 200;
    }

    public final void d(long j) {
        this.x = h();
        this.v = SystemClock.elapsedRealtime() * 1000;
        this.y = j;
    }

    public final boolean e(long j) {
        return j > h() || f();
    }

    public final boolean c() {
        e();
        if (this.v != C.TIME_UNSET) {
            return false;
        }
        ((mi) xu.b(this.f)).d();
        return true;
    }

    public final void d() {
        e();
        this.c = null;
        this.f = null;
    }

    private long f(long j) {
        return (j * 1000000) / ((long) this.g);
    }

    private void e() {
        this.j = 0L;
        this.u = 0;
        this.t = 0;
        this.k = 0L;
        this.A = 0L;
        this.D = 0L;
    }

    private boolean f() {
        return this.h && ((AudioTrack) xu.b(this.c)).getPlayState() == 2 && h() == 0;
    }

    private long g() {
        return f(h());
    }

    private long h() {
        AudioTrack audioTrack = (AudioTrack) xu.b(this.c);
        if (this.v != C.TIME_UNSET) {
            return Math.min(this.y, this.x + ((((SystemClock.elapsedRealtime() * 1000) - this.v) * ((long) this.g)) / 1000000));
        }
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = 4294967295L & ((long) audioTrack.getPlaybackHeadPosition());
        if (this.h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.s = this.q;
            }
            playbackHeadPosition += this.s;
        }
        if (yw.a <= 29) {
            if (playbackHeadPosition == 0 && this.q > 0 && playState == 3) {
                if (this.w == C.TIME_UNSET) {
                    this.w = SystemClock.elapsedRealtime();
                }
                return this.q;
            }
            this.w = C.TIME_UNSET;
        }
        if (this.q > playbackHeadPosition) {
            this.r++;
        }
        this.q = playbackHeadPosition;
        return playbackHeadPosition + (this.r << 32);
    }
}
