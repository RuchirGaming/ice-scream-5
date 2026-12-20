package com.yandex.mobile.ads.impl;

import android.util.Pair;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.IOException;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ro implements ob {
    public static final of a = new of() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$ro$P49AEglgXuiHI9mo_p97qxStEeY
        @Override // com.yandex.mobile.ads.impl.of
        public final ob[] createExtractors() {
            return ro.a();
        }
    };
    private od b;
    private op c;
    private b d;
    private int e = -1;
    private long f = -1;

    private interface b {
        void a(int i, long j) throws lk;

        void a(long j);

        boolean a(oc ocVar, long j) throws InterruptedException, IOException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ob[] a() {
        return new ob[]{new ro()};
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final boolean a(oc ocVar) throws InterruptedException, IOException {
        return rq.a(ocVar) != null;
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final void a(od odVar) {
        this.b = odVar;
        this.c = odVar.a(0);
        odVar.a();
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final void a(long j, long j2) {
        b bVar = this.d;
        if (bVar != null) {
            bVar.a(j2);
        }
    }

    private static final class c implements b {
        private final od a;
        private final op b;
        private final rp c;
        private final le d;
        private final int e;
        private long f;
        private int g;
        private long h;

        public c(od odVar, op opVar, rp rpVar, String str, int i) throws lk {
            this.a = odVar;
            this.b = opVar;
            this.c = rpVar;
            int i2 = (rpVar.b * rpVar.f) / 8;
            if (rpVar.e != i2) {
                throw new lk("Expected block size: " + i2 + "; got: " + rpVar.e);
            }
            this.e = Math.max(i2, (rpVar.c * i2) / 10);
            this.d = le.a(null, str, rpVar.c * i2 * 8, this.e, rpVar.b, rpVar.c, i, null, null, 0, null);
        }

        @Override // com.yandex.mobile.ads.impl.ro.b
        public final void a(long j) {
            this.f = j;
            this.g = 0;
            this.h = 0L;
        }

        @Override // com.yandex.mobile.ads.impl.ro.b
        public final void a(int i, long j) {
            this.a.a(new rr(this.c, 1, i, j));
            this.b.a(this.d);
        }

        @Override // com.yandex.mobile.ads.impl.ro.b
        public final boolean a(oc ocVar, long j) throws InterruptedException, IOException {
            int i;
            int i2;
            long j2 = j;
            while (j2 > 0 && (i = this.g) < (i2 = this.e)) {
                int iA = this.b.a(ocVar, (int) Math.min(i2 - i, j2), true);
                if (iA == -1) {
                    j2 = 0;
                } else {
                    this.g += iA;
                    j2 -= (long) iA;
                }
            }
            int i3 = this.c.e;
            int i4 = this.g / i3;
            if (i4 > 0) {
                long jB = this.f + yw.b(this.h, 1000000L, this.c.c);
                int i5 = i4 * i3;
                int i6 = this.g - i5;
                this.b.a(jB, 1, i5, i6, null);
                this.h += (long) i4;
                this.g = i6;
            }
            return j2 <= 0;
        }
    }

    private static final class a implements b {
        private static final int[] a = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
        private static final int[] b = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, TsExtractor.TS_STREAM_TYPE_HDMV_DTS, 143, 157, 173, 190, 209, 230, 253, 279, StatusLine.HTTP_TEMP_REDIRECT, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, IronSourceError.ERROR_DO_RV_LOAD_MISSING_ACTIVITY, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
        private final od c;
        private final op d;
        private final rp e;
        private final int f;
        private final byte[] g;
        private final yk h;
        private final int i;
        private final le j;
        private int k;
        private long l;
        private int m;
        private long n;

        public a(od odVar, op opVar, rp rpVar) throws lk {
            this.c = odVar;
            this.d = opVar;
            this.e = rpVar;
            this.i = Math.max(1, rpVar.c / 10);
            yk ykVar = new yk(rpVar.g);
            ykVar.i();
            this.f = ykVar.i();
            int i = rpVar.b;
            int i2 = (((rpVar.e - (i * 4)) * 8) / (rpVar.f * i)) + 1;
            int i3 = this.f;
            if (i3 != i2) {
                throw new lk("Expected frames per block: " + i2 + "; got: " + this.f);
            }
            int iA = yw.a(this.i, i3);
            this.g = new byte[rpVar.e * iA];
            this.h = new yk(iA * this.f * 2 * i);
            this.j = le.a(null, MimeTypes.AUDIO_RAW, ((rpVar.c * rpVar.e) * 8) / this.f, this.i * 2 * i, rpVar.b, rpVar.c, 2, null, null, 0, null);
        }

        @Override // com.yandex.mobile.ads.impl.ro.b
        public final void a(long j) {
            this.k = 0;
            this.l = j;
            this.m = 0;
            this.n = 0L;
        }

        @Override // com.yandex.mobile.ads.impl.ro.b
        public final void a(int i, long j) {
            this.c.a(new rr(this.e, this.f, i, j));
            this.d.a(this.j);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x003e A[LOOP:0: B:6:0x0022->B:12:0x003e, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:42:0x0044 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:44:0x001f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0024  */
        /* JADX WARN: Code duplicated, block: B:9:0x0028  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003b -> B:4:0x001f). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // com.yandex.mobile.ads.impl.ro.b
        public final boolean a(com.yandex.mobile.ads.impl.oc r20, long r21) throws java.io.IOException, java.lang.InterruptedException {
            /*
                Method dump skipped, instruction units count: 360
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.yandex.mobile.ads.impl.ro.a.a(com.yandex.mobile.ads.impl.oc, long):boolean");
        }

        private void a(int i) {
            long jB = this.l + yw.b(this.n, 1000000L, this.e.c);
            int iC = c(i);
            this.d.a(jB, 1, iC, this.m - iC, null);
            this.n += (long) i;
            this.m -= iC;
        }

        private int b(int i) {
            return i / (this.e.b * 2);
        }

        private int c(int i) {
            return i * 2 * this.e.b;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    @Override // com.yandex.mobile.ads.impl.ob
    public final int a(oc ocVar, om omVar) throws InterruptedException, IOException {
        int iB;
        xu.a(this.c);
        yw.a(this.b);
        if (this.d == null) {
            rp rpVarA = rq.a(ocVar);
            if (rpVarA == null) {
                throw new lk("Unsupported or unrecognized wav header.");
            }
            if (rpVarA.a == 17) {
                this.d = new a(this.b, this.c, rpVarA);
            } else if (rpVarA.a == 6) {
                this.d = new c(this.b, this.c, rpVarA, MimeTypes.AUDIO_ALAW, -1);
            } else if (rpVarA.a == 7) {
                this.d = new c(this.b, this.c, rpVarA, MimeTypes.AUDIO_MLAW, -1);
            } else {
                int i = rpVarA.a;
                int i2 = rpVarA.f;
                if (i == 1) {
                    iB = yw.b(i2);
                } else {
                    if (i != 3) {
                        if (i == 65534) {
                            iB = yw.b(i2);
                        }
                    } else if (i2 == 32) {
                        iB = 4;
                    }
                    iB = 0;
                }
                if (iB == 0) {
                    throw new lk("Unsupported WAV format type: " + rpVarA.a);
                }
                this.d = new c(this.b, this.c, rpVarA, MimeTypes.AUDIO_RAW, iB);
            }
        }
        if (this.e == -1) {
            Pair<Long, Long> pairB = rq.b(ocVar);
            this.e = ((Long) pairB.first).intValue();
            long jLongValue = ((Long) pairB.second).longValue();
            this.f = jLongValue;
            this.d.a(this.e, jLongValue);
        } else if (ocVar.c() == 0) {
            ocVar.b(this.e);
        }
        xu.b(this.f != -1);
        return this.d.a(ocVar, this.f - ocVar.c()) ? -1 : 0;
    }
}
