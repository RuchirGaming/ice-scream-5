package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.DefaultRenderersFactory;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class kw implements lg {
    private final wl a;
    private final long b;
    private final long c;
    private final long d;
    private final long e;
    private final long f;
    private final int g;
    private final boolean h;
    private final long i;
    private final boolean j;
    private int k;
    private boolean l;
    private boolean m;

    public kw() {
        this(new wl());
    }

    @Deprecated
    private kw(wl wlVar) {
        this(wlVar, (byte) 0);
    }

    private kw(wl wlVar, byte b) {
        a(2500, 0, "bufferForPlaybackMs", "0");
        a(5000, 0, "bufferForPlaybackAfterRebufferMs", "0");
        a(15000, 2500, "minBufferAudioMs", "bufferForPlaybackMs");
        a(50000, 2500, "minBufferVideoMs", "bufferForPlaybackMs");
        a(15000, 5000, "minBufferAudioMs", "bufferForPlaybackAfterRebufferMs");
        a(50000, 5000, "minBufferVideoMs", "bufferForPlaybackAfterRebufferMs");
        a(50000, 15000, "maxBufferMs", "minBufferAudioMs");
        a(50000, 50000, "maxBufferMs", "minBufferVideoMs");
        a(0, 0, "backBufferDurationMs", "0");
        this.a = wlVar;
        this.b = kv.b(15000L);
        this.c = kv.b(50000L);
        this.d = kv.b(50000L);
        this.e = kv.b(2500L);
        this.f = kv.b(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        this.g = -1;
        this.h = true;
        this.i = kv.b(0L);
        this.j = false;
    }

    @Override // com.yandex.mobile.ads.impl.lg
    public final void a() {
        a(false);
    }

    @Override // com.yandex.mobile.ads.impl.lg
    public final void b() {
        a(true);
    }

    @Override // com.yandex.mobile.ads.impl.lg
    public final void c() {
        a(true);
    }

    @Override // com.yandex.mobile.ads.impl.lg
    public final wb d() {
        return this.a;
    }

    @Override // com.yandex.mobile.ads.impl.lg
    public final long e() {
        return this.i;
    }

    @Override // com.yandex.mobile.ads.impl.lg
    public final boolean f() {
        return this.j;
    }

    @Override // com.yandex.mobile.ads.impl.lg
    public final boolean a(long j, float f) {
        boolean z = true;
        boolean z2 = this.a.e() >= this.k;
        long jMin = this.m ? this.c : this.b;
        if (f > 1.0f) {
            jMin = Math.min(yw.a(jMin, f), this.d);
        }
        if (j < jMin) {
            if (!this.h && z2) {
                z = false;
            }
            this.l = z;
        } else if (j >= this.d || z2) {
            this.l = false;
        }
        return this.l;
    }

    @Override // com.yandex.mobile.ads.impl.lg
    public final boolean a(long j, float f, boolean z) {
        long jB = yw.b(j, f);
        long j2 = z ? this.f : this.e;
        if (j2 <= 0 || jB >= j2) {
            return true;
        }
        return !this.h && this.a.e() >= this.k;
    }

    private void a(boolean z) {
        this.k = 0;
        this.l = false;
        if (z) {
            this.a.d();
        }
    }

    private static void a(int i, int i2, String str, String str2) {
        xu.a(i >= i2, str + " cannot be less than " + str2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.yandex.mobile.ads.impl.lg
    public final void a(lp[] lpVarArr, vw vwVar) {
        boolean z;
        int i = 0;
        while (true) {
            if (i >= lpVarArr.length) {
                z = false;
                break;
            } else {
                if (lpVarArr[i].a() == 2 && vwVar.a(i) != null) {
                    z = true;
                    break;
                }
                i++;
            }
        }
        this.m = z;
        int i2 = this.g;
        if (i2 == -1) {
            i2 = 0;
            for (int i3 = 0; i3 < lpVarArr.length; i3++) {
                if (vwVar.a(i3) != null) {
                    int i4 = 131072;
                    switch (lpVarArr[i3].a()) {
                        case 0:
                            i4 = 36438016;
                            i2 += i4;
                            break;
                        case 1:
                            i4 = 3538944;
                            i2 += i4;
                            break;
                        case 2:
                            i4 = 32768000;
                            i2 += i4;
                            break;
                        case 3:
                        case 4:
                        case 5:
                            i2 += i4;
                            break;
                        case 6:
                            i4 = 0;
                            i2 += i4;
                            break;
                        default:
                            throw new IllegalArgumentException();
                    }
                }
            }
        }
        this.k = i2;
        this.a.a(i2);
    }
}
