package com.yandex.mobile.ads.impl;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
import androidx.core.view.InputDeviceCompat;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class rd implements ob {
    public static final of a = new of() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$rd$Cnc_MA4nFMPHWDFh24QIX-P_6CM
        @Override // com.yandex.mobile.ads.impl.of
        public final ob[] createExtractors() {
            return rd.a();
        }
    };
    private final yu b;
    private final SparseArray<a> c;
    private final yk d;
    private final rc e;
    private boolean f;
    private boolean g;
    private boolean h;
    private long i;
    private rb j;
    private od k;
    private boolean l;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ob[] a() {
        return new ob[]{new rd()};
    }

    public rd() {
        this(new yu(0L));
    }

    private rd(yu yuVar) {
        this.b = yuVar;
        this.d = new yk(4096);
        this.c = new SparseArray<>();
        this.e = new rc();
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final boolean a(oc ocVar) throws InterruptedException, IOException {
        byte[] bArr = new byte[14];
        ocVar.d(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        ocVar.c(bArr[13] & 7);
        ocVar.d(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final void a(od odVar) {
        this.k = odVar;
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final void a(long j, long j2) {
        if ((this.b.c() == C.TIME_UNSET) || (this.b.a() != 0 && this.b.a() != j2)) {
            this.b.d();
            this.b.a(j2);
        }
        rb rbVar = this.j;
        if (rbVar != null) {
            rbVar.a(j2);
        }
        for (int i = 0; i < this.c.size(); i++) {
            this.c.valueAt(i).a();
        }
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final int a(oc ocVar, om omVar) throws InterruptedException, IOException {
        long jD = ocVar.d();
        if ((jD != -1) && !this.e.a()) {
            return this.e.a(ocVar, omVar);
        }
        if (!this.l) {
            this.l = true;
            if (this.e.c() != C.TIME_UNSET) {
                rb rbVar = new rb(this.e.b(), this.e.c(), jD);
                this.j = rbVar;
                this.k.a(rbVar.a());
            } else {
                this.k.a(new on.b(this.e.c()));
            }
        }
        rb rbVar2 = this.j;
        if (rbVar2 != null && rbVar2.b()) {
            return this.j.a(ocVar, omVar);
        }
        ocVar.a();
        long jB = jD != -1 ? jD - ocVar.b() : -1L;
        if ((jB != -1 && jB < 4) || !ocVar.b(this.d.a, 0, 4, true)) {
            return -1;
        }
        this.d.c(0);
        int iO = this.d.o();
        if (iO == 441) {
            return -1;
        }
        if (iO == 442) {
            ocVar.d(this.d.a, 0, 10);
            this.d.c(9);
            ocVar.b((this.d.g() & 7) + 14);
            return 0;
        }
        if (iO == 443) {
            ocVar.d(this.d.a, 0, 2);
            this.d.c(0);
            ocVar.b(this.d.h() + 6);
            return 0;
        }
        if (((iO & InputDeviceCompat.SOURCE_ANY) >> 8) != 1) {
            ocVar.b(1);
            return 0;
        }
        int i = iO & 255;
        a aVar = this.c.get(i);
        if (!this.f) {
            if (aVar == null) {
                qs qtVar = null;
                if (i == 189) {
                    qtVar = new qk();
                    this.g = true;
                    this.i = ocVar.c();
                } else if ((i & 224) == 192) {
                    qtVar = new qy();
                    this.g = true;
                    this.i = ocVar.c();
                } else if ((i & PsExtractor.VIDEO_STREAM_MASK) == 224) {
                    qtVar = new qt();
                    this.h = true;
                    this.i = ocVar.c();
                }
                if (qtVar != null) {
                    qtVar.a(this.k, new rl.d(i, 256));
                    aVar = new a(qtVar, this.b);
                    this.c.put(i, aVar);
                }
            }
            if (ocVar.c() > ((this.g && this.h) ? this.i + PlaybackStateCompat.ACTION_PLAY_FROM_URI : PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED)) {
                this.f = true;
                this.k.a();
            }
        }
        ocVar.d(this.d.a, 0, 2);
        this.d.c(0);
        int iH = this.d.h() + 6;
        if (aVar == null) {
            ocVar.b(iH);
        } else {
            this.d.a(iH);
            ocVar.b(this.d.a, 0, iH);
            this.d.c(6);
            aVar.a(this.d);
            yk ykVar = this.d;
            ykVar.b(ykVar.a.length);
        }
        return 0;
    }

    private static final class a {
        private final qs a;
        private final yu b;
        private final yj c = new yj(new byte[64]);
        private boolean d;
        private boolean e;
        private boolean f;
        private int g;
        private long h;

        public a(qs qsVar, yu yuVar) {
            this.a = qsVar;
            this.b = yuVar;
        }

        public final void a() {
            this.f = false;
            this.a.a();
        }

        public final void a(yk ykVar) throws lk {
            ykVar.a(this.c.a, 0, 3);
            this.c.a(0);
            this.c.b(8);
            this.d = this.c.e();
            this.e = this.c.e();
            this.c.b(6);
            this.g = this.c.c(8);
            ykVar.a(this.c.a, 0, this.g);
            this.c.a(0);
            this.h = 0L;
            if (this.d) {
                this.c.b(4);
                long jC = ((long) this.c.c(3)) << 30;
                this.c.b(1);
                long jC2 = jC | ((long) (this.c.c(15) << 15));
                this.c.b(1);
                long jC3 = jC2 | ((long) this.c.c(15));
                this.c.b(1);
                if (!this.f && this.e) {
                    this.c.b(4);
                    long jC4 = ((long) this.c.c(3)) << 30;
                    this.c.b(1);
                    long jC5 = jC4 | ((long) (this.c.c(15) << 15));
                    this.c.b(1);
                    long jC6 = jC5 | ((long) this.c.c(15));
                    this.c.b(1);
                    this.b.b(jC6);
                    this.f = true;
                }
                this.h = this.b.b(jC3);
            }
            this.a.a(this.h, 4);
            this.a.a(ykVar);
            this.a.b();
        }
    }
}
