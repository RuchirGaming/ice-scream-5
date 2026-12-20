package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class os implements ob {
    public static final of a = new of() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$os$AoJ6yriyitAzawxnuog4cwjwxcg
        @Override // com.yandex.mobile.ads.impl.of
        public final ob[] createExtractors() {
            return os.a();
        }
    };
    private static final int[] b = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    private static final int[] c = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    private static final byte[] d = yw.c("#!AMR\n");
    private static final byte[] e = yw.c("#!AMR-WB\n");
    private static final int f = c[8];
    private final byte[] g;
    private final int h;
    private boolean i;
    private long j;
    private int k;
    private int l;
    private boolean m;
    private long n;
    private int o;
    private int p;
    private long q;
    private od r;
    private op s;
    private on t;
    private boolean u;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ob[] a() {
        return new ob[]{new os()};
    }

    public os() {
        this(0);
    }

    public os(int i) {
        this.h = i;
        this.g = new byte[1];
        this.o = -1;
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final boolean a(oc ocVar) throws InterruptedException, IOException {
        return b(ocVar);
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final void a(od odVar) {
        this.r = odVar;
        this.s = odVar.a(0);
        odVar.a();
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final int a(oc ocVar, om omVar) throws InterruptedException, IOException {
        int i;
        if (ocVar.c() == 0 && !b(ocVar)) {
            throw new lk("Could not find AMR header.");
        }
        if (!this.u) {
            this.u = true;
            this.s.a(le.a(null, this.i ? MimeTypes.AUDIO_AMR_WB : MimeTypes.AUDIO_AMR_NB, -1, f, 1, this.i ? AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND : 8000, -1, null, null, 0, null));
        }
        int iC = c(ocVar);
        long jD = ocVar.d();
        if (!this.m) {
            if ((this.h & 1) == 0 || jD == -1 || ((i = this.o) != -1 && i != this.k)) {
                on.b bVar = new on.b(C.TIME_UNSET);
                this.t = bVar;
                this.r.a(bVar);
                this.m = true;
            } else if (this.p >= 20 || iC == -1) {
                int i2 = this.o;
                nx nxVar = new nx(jD, this.n, (int) ((((long) (i2 * 8)) * 1000000) / SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US), i2);
                this.t = nxVar;
                this.r.a(nxVar);
                this.m = true;
            }
        }
        return iC;
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final void a(long j, long j2) {
        this.j = 0L;
        this.k = 0;
        this.l = 0;
        if (j != 0) {
            on onVar = this.t;
            if (onVar instanceof nx) {
                this.q = ((nx) onVar).b(j);
                return;
            }
        }
        this.q = 0L;
    }

    private boolean b(oc ocVar) throws InterruptedException, IOException {
        if (a(ocVar, d)) {
            this.i = false;
            ocVar.b(d.length);
            return true;
        }
        if (!a(ocVar, e)) {
            return false;
        }
        this.i = true;
        ocVar.b(e.length);
        return true;
    }

    private static boolean a(oc ocVar, byte[] bArr) throws InterruptedException, IOException {
        ocVar.a();
        byte[] bArr2 = new byte[bArr.length];
        ocVar.d(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0044  */
    private int c(oc ocVar) throws InterruptedException, IOException {
        boolean z;
        if (this.l == 0) {
            try {
                ocVar.a();
                ocVar.d(this.g, 0, 1);
                byte b2 = this.g[0];
                if ((b2 & 131) > 0) {
                    throw new lk("Invalid padding bits for frame header ".concat(String.valueOf((int) b2)));
                }
                int i = (b2 >> 3) & 15;
                if (i < 0 || i > 15) {
                    z = false;
                } else {
                    if (!(this.i && (i < 10 || i > 13))) {
                        if (!(!this.i && (i < 12 || i > 14))) {
                            z = false;
                        }
                    }
                    z = true;
                }
                if (!z) {
                    StringBuilder sb = new StringBuilder("Illegal AMR ");
                    sb.append(this.i ? "WB" : "NB");
                    sb.append(" frame type ");
                    sb.append(i);
                    throw new lk(sb.toString());
                }
                int i2 = this.i ? c[i] : b[i];
                this.k = i2;
                this.l = i2;
                if (this.o == -1) {
                    this.n = ocVar.c();
                    this.o = this.k;
                }
                if (this.o == this.k) {
                    this.p++;
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iA = this.s.a(ocVar, this.l, true);
        if (iA == -1) {
            return -1;
        }
        int i3 = this.l - iA;
        this.l = i3;
        if (i3 > 0) {
            return 0;
        }
        this.s.a(this.j + this.q, 1, this.k, 0, null);
        this.j += SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US;
        return 0;
    }
}
