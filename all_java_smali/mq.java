package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.view.Surface;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class mq extends rt implements yg {
    private final Context b;
    private final mg.a c;
    private final mh d;
    private final long[] e;
    private int f;
    private boolean g;
    private boolean h;
    private boolean i;
    private MediaFormat j;
    private le k;
    private long l;
    private boolean m;
    private boolean n;
    private long o;
    private int p;

    @Override // com.yandex.mobile.ads.impl.ku, com.yandex.mobile.ads.impl.lp
    public final yg c() {
        return this;
    }

    static /* synthetic */ boolean b(mq mqVar) {
        mqVar.n = true;
        return true;
    }

    @Deprecated
    public mq(Context context, ru ruVar, nm<nq> nmVar, boolean z, boolean z2, Handler handler, mg mgVar, mh mhVar) {
        super(1, ruVar, nmVar, z, z2, 44100.0f);
        this.b = context.getApplicationContext();
        this.d = mhVar;
        this.o = C.TIME_UNSET;
        this.e = new long[10];
        this.c = new mg.a(handler, mgVar);
        mhVar.a(new a(this, (byte) 0));
    }

    @Override // com.yandex.mobile.ads.impl.rt
    protected final int a(ru ruVar, nm<nq> nmVar, le leVar) throws rv.b {
        String str = leVar.i;
        if (!yh.a(str)) {
            return 0;
        }
        int i = yw.a >= 21 ? 32 : 0;
        boolean z = leVar.l == null || nq.class.equals(leVar.C) || (leVar.C == null && a(nmVar, leVar.l));
        if (z && a(leVar.v, str) && ruVar.a() != null) {
            return i | 12;
        }
        if ((MimeTypes.AUDIO_RAW.equals(str) && !this.d.a(leVar.v, leVar.x)) || !this.d.a(leVar.v, 2)) {
            return 1;
        }
        List<rs> listA = a(ruVar, leVar, false);
        if (listA.isEmpty()) {
            return 1;
        }
        if (!z) {
            return 2;
        }
        rs rsVar = listA.get(0);
        boolean zA = rsVar.a(leVar);
        return ((zA && rsVar.b(leVar)) ? 16 : 8) | (zA ? 4 : 3) | i;
    }

    @Override // com.yandex.mobile.ads.impl.rt
    protected final List<rs> a(ru ruVar, le leVar, boolean z) throws rv.b {
        rs rsVarA;
        String str = leVar.i;
        if (str == null) {
            return Collections.emptyList();
        }
        if (a(leVar.v, str) && (rsVarA = ruVar.a()) != null) {
            return Collections.singletonList(rsVarA);
        }
        List<rs> listA = rv.a(ruVar.a(str, z, false), leVar);
        if (MimeTypes.AUDIO_E_AC3_JOC.equals(str)) {
            ArrayList arrayList = new ArrayList(listA);
            arrayList.addAll(ruVar.a(MimeTypes.AUDIO_E_AC3, z, false));
            listA = arrayList;
        }
        return Collections.unmodifiableList(listA);
    }

    private boolean a(int i, String str) {
        return b(i, str) != 0;
    }

    @Override // com.yandex.mobile.ads.impl.rt
    protected final void a(rs rsVar, MediaCodec mediaCodec, le leVar, MediaCrypto mediaCrypto, float f) {
        le[] leVarArrU = u();
        int iA = a(rsVar, leVar);
        if (leVarArrU.length != 1) {
            for (le leVar2 : leVarArrU) {
                if (rsVar.a(leVar, leVar2, false)) {
                    iA = Math.max(iA, a(rsVar, leVar2));
                }
            }
        }
        this.f = iA;
        this.h = yw.a < 24 && "OMX.SEC.aac.dec".equals(rsVar.a) && "samsung".equals(yw.c) && (yw.b.startsWith("zeroflte") || yw.b.startsWith("herolte") || yw.b.startsWith("heroqlte"));
        this.i = yw.a < 21 && "OMX.SEC.mp3.dec".equals(rsVar.a) && "samsung".equals(yw.c) && (yw.b.startsWith("baffin") || yw.b.startsWith("grand") || yw.b.startsWith("fortuna") || yw.b.startsWith("gprimelte") || yw.b.startsWith("j2y18lte") || yw.b.startsWith("ms01"));
        boolean z = rsVar.h;
        this.g = z;
        String str = z ? MimeTypes.AUDIO_RAW : rsVar.c;
        int i = this.f;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("channel-count", leVar.v);
        mediaFormat.setInteger("sample-rate", leVar.w);
        rw.a(mediaFormat, leVar.k);
        rw.a(mediaFormat, "max-input-size", i);
        if (yw.a >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f != -1.0f) {
                if (!(yw.a == 23 && ("ZTE B2017G".equals(yw.d) || "AXON 7 mini".equals(yw.d)))) {
                    mediaFormat.setFloat("operating-rate", f);
                }
            }
        }
        if (yw.a <= 28 && MimeTypes.AUDIO_AC4.equals(leVar.i)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        mediaCodec.configure(mediaFormat, (Surface) null, mediaCrypto, 0);
        if (this.g) {
            this.j = mediaFormat;
            mediaFormat.setString("mime", leVar.i);
        } else {
            this.j = null;
        }
    }

    @Override // com.yandex.mobile.ads.impl.rt
    protected final int a(rs rsVar, le leVar, le leVar2) {
        if (a(rsVar, leVar2) <= this.f && leVar.y == 0 && leVar.z == 0 && leVar2.y == 0 && leVar2.z == 0) {
            if (rsVar.a(leVar, leVar2, true)) {
                return 3;
            }
            if (yw.a((Object) leVar.i, (Object) leVar2.i) && leVar.v == leVar2.v && leVar.w == leVar2.w && leVar.x == leVar2.x && leVar.a(leVar2) && !MimeTypes.AUDIO_OPUS.equals(leVar.i)) {
                return 1;
            }
        }
        return 0;
    }

    @Override // com.yandex.mobile.ads.impl.rt
    protected final float a(float f, le[] leVarArr) {
        int iMax = -1;
        for (le leVar : leVarArr) {
            int i = leVar.w;
            if (i != -1) {
                iMax = Math.max(iMax, i);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return iMax * f;
    }

    @Override // com.yandex.mobile.ads.impl.rt
    protected final void a(String str, long j, long j2) {
        this.c.a(str, j, j2);
    }

    @Override // com.yandex.mobile.ads.impl.rt
    protected final void a(lf lfVar) throws kz {
        super.a(lfVar);
        le leVar = lfVar.c;
        this.k = leVar;
        this.c.a(leVar);
    }

    @Override // com.yandex.mobile.ads.impl.rt
    protected final void a(MediaCodec mediaCodec, MediaFormat mediaFormat) throws kz {
        int iB;
        int iB2;
        int[] iArr;
        MediaFormat mediaFormat2 = this.j;
        if (mediaFormat2 != null) {
            iB = b(mediaFormat2.getInteger("channel-count"), mediaFormat2.getString("mime"));
            mediaFormat = mediaFormat2;
        } else {
            if (mediaFormat.containsKey("v-bits-per-sample")) {
                iB2 = yw.b(mediaFormat.getInteger("v-bits-per-sample"));
            } else {
                le leVar = this.k;
                if (MimeTypes.AUDIO_RAW.equals(leVar.i)) {
                    iB2 = leVar.x;
                } else {
                    iB = 2;
                }
            }
            iB = iB2;
        }
        int integer = mediaFormat.getInteger("channel-count");
        int integer2 = mediaFormat.getInteger("sample-rate");
        if (this.h && integer == 6 && this.k.v < 6) {
            iArr = new int[this.k.v];
            for (int i = 0; i < this.k.v; i++) {
                iArr[i] = i;
            }
        } else {
            iArr = null;
        }
        try {
            this.d.a(iB, integer, integer2, iArr, this.k.y, this.k.z);
        } catch (mh.a e) {
            throw a(e, this.k);
        }
    }

    private int b(int i, String str) {
        if (MimeTypes.AUDIO_E_AC3_JOC.equals(str)) {
            if (this.d.a(-1, 18)) {
                return yh.g(MimeTypes.AUDIO_E_AC3_JOC);
            }
            str = MimeTypes.AUDIO_E_AC3;
        }
        int iG = yh.g(str);
        if (this.d.a(i, iG)) {
            return iG;
        }
        return 0;
    }

    @Override // com.yandex.mobile.ads.impl.rt, com.yandex.mobile.ads.impl.ku
    protected final void a(boolean z) throws kz {
        super.a(z);
        this.c.a(this.a);
        int i = v().b;
        if (i != 0) {
            this.d.a(i);
        } else {
            this.d.g();
        }
    }

    @Override // com.yandex.mobile.ads.impl.ku
    protected final void a(le[] leVarArr, long j) throws kz {
        super.a(leVarArr, j);
        if (this.o != C.TIME_UNSET) {
            int i = this.p;
            if (i == this.e.length) {
                ye.c("MediaCodecAudioRenderer", "Too many stream changes, so dropping change at " + this.e[this.p - 1]);
            } else {
                this.p = i + 1;
            }
            this.e[this.p - 1] = this.o;
        }
    }

    @Override // com.yandex.mobile.ads.impl.rt, com.yandex.mobile.ads.impl.ku
    protected final void a(long j, boolean z) throws kz {
        super.a(j, z);
        this.d.i();
        this.l = j;
        this.m = true;
        this.n = true;
        this.o = C.TIME_UNSET;
        this.p = 0;
    }

    @Override // com.yandex.mobile.ads.impl.rt, com.yandex.mobile.ads.impl.ku
    protected final void p() {
        super.p();
        this.d.a();
    }

    @Override // com.yandex.mobile.ads.impl.rt, com.yandex.mobile.ads.impl.ku
    protected final void q() {
        I();
        this.d.h();
        super.q();
    }

    @Override // com.yandex.mobile.ads.impl.rt, com.yandex.mobile.ads.impl.ku
    protected final void r() {
        try {
            this.o = C.TIME_UNSET;
            this.p = 0;
            this.d.i();
            try {
                super.r();
            } finally {
                this.c.b(this.a);
            }
        } catch (Throwable th) {
            try {
                super.r();
                throw th;
            } finally {
                this.c.b(this.a);
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.rt, com.yandex.mobile.ads.impl.ku
    protected final void s() {
        try {
            super.s();
        } finally {
            this.d.j();
        }
    }

    @Override // com.yandex.mobile.ads.impl.rt, com.yandex.mobile.ads.impl.lp
    public final boolean y() {
        return super.y() && this.d.d();
    }

    @Override // com.yandex.mobile.ads.impl.rt, com.yandex.mobile.ads.impl.lp
    public final boolean x() {
        return this.d.e() || super.x();
    }

    @Override // com.yandex.mobile.ads.impl.yg
    public final long c_() {
        if (d_() == 2) {
            I();
        }
        return this.l;
    }

    @Override // com.yandex.mobile.ads.impl.yg
    public final void a(lm lmVar) {
        this.d.a(lmVar);
    }

    @Override // com.yandex.mobile.ads.impl.yg
    public final lm d() {
        return this.d.f();
    }

    @Override // com.yandex.mobile.ads.impl.rt
    protected final void a(ne neVar) {
        if (this.m && !neVar.f_()) {
            if (Math.abs(neVar.d - this.l) > 500000) {
                this.l = neVar.d;
            }
            this.m = false;
        }
        this.o = Math.max(neVar.d, this.o);
    }

    @Override // com.yandex.mobile.ads.impl.rt
    protected final void c(long j) {
        while (this.p != 0 && j >= this.e[0]) {
            this.d.b();
            int i = this.p - 1;
            this.p = i;
            long[] jArr = this.e;
            System.arraycopy(jArr, 1, jArr, 0, i);
        }
    }

    @Override // com.yandex.mobile.ads.impl.rt
    protected final boolean a(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z, boolean z2) throws kz {
        if (this.i && j3 == 0 && (i2 & 4) != 0) {
            long j4 = this.o;
            if (j4 != C.TIME_UNSET) {
                j3 = j4;
            }
        }
        if (this.g && (i2 & 2) != 0) {
            mediaCodec.releaseOutputBuffer(i, false);
            return true;
        }
        if (z) {
            mediaCodec.releaseOutputBuffer(i, false);
            this.a.f++;
            this.d.b();
            return true;
        }
        try {
            if (!this.d.a(byteBuffer, j3)) {
                return false;
            }
            mediaCodec.releaseOutputBuffer(i, false);
            this.a.e++;
            return true;
        } catch (mh.b | mh.d e) {
            throw a(e, this.k);
        }
    }

    @Override // com.yandex.mobile.ads.impl.rt
    protected final void z() throws kz {
        try {
            this.d.c();
        } catch (mh.d e) {
            throw a(e, this.k);
        }
    }

    @Override // com.yandex.mobile.ads.impl.ku, com.yandex.mobile.ads.impl.lo.b
    public final void a(int i, Object obj) throws kz {
        if (i == 2) {
            this.d.a(((Float) obj).floatValue());
            return;
        }
        if (i == 3) {
            this.d.a((mc) obj);
        } else if (i == 5) {
            this.d.a((mk) obj);
        } else {
            super.a(i, obj);
        }
    }

    private int a(rs rsVar, le leVar) {
        if (!"OMX.google.raw.decoder".equals(rsVar.a) || yw.a >= 24 || (yw.a == 23 && yw.c(this.b))) {
            return leVar.j;
        }
        return -1;
    }

    private void I() {
        long jA = this.d.a(y());
        if (jA != Long.MIN_VALUE) {
            if (!this.n) {
                jA = Math.max(this.l, jA);
            }
            this.l = jA;
            this.n = false;
        }
    }

    private final class a implements mh.c {
        private a() {
        }

        /* synthetic */ a(mq mqVar, byte b) {
            this();
        }

        @Override // com.yandex.mobile.ads.impl.mh.c
        public final void a(int i) {
            mq.this.c.a(i);
        }

        @Override // com.yandex.mobile.ads.impl.mh.c
        public final void a() {
            mq.b(mq.this);
        }

        @Override // com.yandex.mobile.ads.impl.mh.c
        public final void a(int i, long j, long j2) {
            mq.this.c.a(i, j, j2);
        }
    }
}
