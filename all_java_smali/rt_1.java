package com.yandex.mobile.ads.impl;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import com.google.android.exoplayer2.C;
import com.google.common.base.Ascii;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class rt extends ku {
    private static final byte[] b = {0, 0, 1, 103, 66, -64, Ascii.VT, -38, 37, -112, 0, 0, 1, 104, -50, Ascii.SI, 19, 32, 0, 0, 1, 101, -120, -124, Ascii.CR, -50, 113, Ascii.CAN, -96, 0, 47, -65, Ascii.FS, 49, -61, 39, 93, 120};
    private rs A;
    private int B;
    private boolean C;
    private boolean D;
    private boolean E;
    private boolean F;
    private boolean G;
    private boolean H;
    private boolean I;
    private boolean J;
    private boolean K;
    private boolean L;
    private ByteBuffer[] M;
    private ByteBuffer[] N;
    private long O;
    private int P;
    private int Q;
    private ByteBuffer R;
    private boolean S;
    private boolean T;
    private boolean U;
    private int V;
    private int W;
    private int X;
    private boolean Y;
    private boolean Z;
    protected nd a;
    private boolean aa;
    private long ab;
    private long ac;
    private boolean ad;
    private boolean ae;
    private boolean af;
    private boolean ag;
    private boolean ah;
    private boolean ai;
    private boolean aj;
    private final ru c;
    private final nm<nq> d;
    private final boolean e;
    private final boolean f;
    private final float g;
    private final ne h;
    private final ne i;
    private final yt<le> j;
    private final ArrayList<Long> k;
    private final MediaCodec.BufferInfo l;
    private boolean m;
    private le n;
    private le o;
    private nl<nq> p;
    private nl<nq> q;
    private MediaCrypto r;
    private boolean s;
    private long t;
    private float u;
    private MediaCodec v;
    private le w;
    private float x;
    private ArrayDeque<rs> y;
    private a z;

    protected boolean B() {
        return false;
    }

    protected float a(float f, le[] leVarArr) {
        return -1.0f;
    }

    protected int a(rs rsVar, le leVar, le leVar2) {
        return 0;
    }

    protected abstract int a(ru ruVar, nm<nq> nmVar, le leVar) throws rv.b;

    protected abstract List<rs> a(ru ruVar, le leVar, boolean z) throws rv.b;

    protected void a(MediaCodec mediaCodec, MediaFormat mediaFormat) throws kz {
    }

    protected void a(ne neVar) {
    }

    protected abstract void a(rs rsVar, MediaCodec mediaCodec, le leVar, MediaCrypto mediaCrypto, float f);

    protected void a(String str, long j, long j2) {
    }

    protected abstract boolean a(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z, boolean z2) throws kz;

    protected boolean a(rs rsVar) {
        return true;
    }

    protected void b(ne neVar) throws kz {
    }

    protected void c(long j) {
    }

    @Override // com.yandex.mobile.ads.impl.ku, com.yandex.mobile.ads.impl.lq
    public final int o() {
        return 8;
    }

    @Override // com.yandex.mobile.ads.impl.ku
    protected void p() {
    }

    @Override // com.yandex.mobile.ads.impl.ku
    protected void q() {
    }

    protected void z() throws kz {
    }

    public static class a extends Exception {
        public final String a;
        public final boolean b;
        public final rs c;
        public final String d;
        public final a e;

        public a(le leVar, Throwable th, boolean z, int i) {
            this("Decoder init failed: [" + i + "], " + leVar, th, leVar.i, z, null, "com.yandex.mobile.ads.exo.mediacodec.MediaCodecRenderer_" + (i < 0 ? "neg_" : "") + Math.abs(i), null);
        }

        public a(le leVar, Throwable th, boolean z, rs rsVar) {
            this("Decoder init failed: " + rsVar.a + ", " + leVar, th, leVar.i, z, rsVar, (yw.a < 21 || !(th instanceof MediaCodec.CodecException)) ? null : ((MediaCodec.CodecException) th).getDiagnosticInfo(), null);
        }

        private a(String str, Throwable th, String str2, boolean z, rs rsVar, String str3, a aVar) {
            super(str, th);
            this.a = str2;
            this.b = z;
            this.c = rsVar;
            this.d = str3;
            this.e = aVar;
        }

        static /* synthetic */ a a(a aVar, a aVar2) {
            return new a(aVar.getMessage(), aVar.getCause(), aVar.a, aVar.b, aVar.c, aVar.d, aVar2);
        }
    }

    public rt(int i, ru ruVar, nm<nq> nmVar, boolean z, boolean z2, float f) {
        super(i);
        this.c = (ru) xu.b(ruVar);
        this.d = nmVar;
        this.e = z;
        this.f = z2;
        this.g = f;
        this.h = new ne(0);
        this.i = new ne(0);
        this.j = new yt<>();
        this.k = new ArrayList<>();
        this.l = new MediaCodec.BufferInfo();
        this.V = 0;
        this.W = 0;
        this.X = 0;
        this.x = -1.0f;
        this.u = 1.0f;
        this.t = C.TIME_UNSET;
    }

    @Override // com.yandex.mobile.ads.impl.lq
    public final int a(le leVar) throws kz {
        try {
            return a(this.c, this.d, leVar);
        } catch (rv.b e) {
            throw a(e, leVar);
        }
    }

    protected final void A() throws kz {
        if (this.v != null || this.n == null) {
            return;
        }
        b(this.q);
        String str = this.n.i;
        nl<nq> nlVar = this.p;
        if (nlVar != null) {
            if (this.r == null) {
                nq nqVar = (nq) nlVar.f();
                if (nqVar == null) {
                    if (this.p.e() == null) {
                        return;
                    }
                } else {
                    try {
                        this.r = new MediaCrypto(nqVar.b, nqVar.c);
                        this.s = !nqVar.d && this.r.requiresSecureDecoderComponent(str);
                    } catch (MediaCryptoException e) {
                        throw a(e, this.n);
                    }
                }
            }
            if (nq.a) {
                int iC = this.p.c();
                if (iC == 1) {
                    throw a(this.p.e(), this.n);
                }
                if (iC != 4) {
                    return;
                }
            }
        }
        try {
            a(this.r, this.s);
        } catch (a e2) {
            throw a(e2, this.n);
        }
    }

    protected final le d(long j) {
        le leVarA = this.j.a(j);
        if (leVarA != null) {
            this.o = leVarA;
        }
        return leVarA;
    }

    protected final MediaCodec C() {
        return this.v;
    }

    protected final rs D() {
        return this.A;
    }

    @Override // com.yandex.mobile.ads.impl.ku
    protected void a(boolean z) throws kz {
        nm<nq> nmVar = this.d;
        if (nmVar != null && !this.m) {
            this.m = true;
            nmVar.a();
        }
        this.a = new nd();
    }

    @Override // com.yandex.mobile.ads.impl.ku
    protected void a(long j, boolean z) throws kz {
        this.ad = false;
        this.ae = false;
        this.aj = false;
        F();
        this.j.a();
    }

    @Override // com.yandex.mobile.ads.impl.ku, com.yandex.mobile.ads.impl.lp
    public final void a(float f) throws kz {
        this.u = f;
        if (this.v == null || this.X == 3 || d_() == 0) {
            return;
        }
        N();
    }

    @Override // com.yandex.mobile.ads.impl.ku
    protected void r() {
        this.n = null;
        if (this.q != null || this.p != null) {
            s();
        } else {
            G();
        }
    }

    @Override // com.yandex.mobile.ads.impl.ku
    protected void s() {
        try {
            E();
            a((nl<nq>) null);
            nm<nq> nmVar = this.d;
            if (nmVar == null || !this.m) {
                return;
            }
            this.m = false;
            nmVar.b();
        } catch (Throwable th) {
            a((nl<nq>) null);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void E() {
        this.y = null;
        this.A = null;
        this.w = null;
        this.aa = false;
        K();
        L();
        I();
        this.af = false;
        this.O = C.TIME_UNSET;
        this.k.clear();
        this.ab = C.TIME_UNSET;
        this.ac = C.TIME_UNSET;
        try {
            if (this.v != null) {
                this.a.b++;
                try {
                    if (!this.ai) {
                        this.v.stop();
                    }
                    this.v.release();
                } catch (Throwable th) {
                    this.v.release();
                    throw th;
                }
            }
            this.v = null;
            try {
                if (this.r != null) {
                    this.r.release();
                }
            } finally {
                this.r = null;
                this.s = false;
                b((nl<nq>) null);
            }
        } catch (Throwable th2) {
            this.v = null;
            try {
                if (this.r != null) {
                    this.r.release();
                }
                throw th2;
            } finally {
                this.r = null;
                this.s = false;
                b((nl<nq>) null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0074  */
    @Override // com.yandex.mobile.ads.impl.lp
    public final void a(long j, long j2) throws kz {
        boolean z = false;
        if (this.aj) {
            this.aj = false;
            Q();
        }
        try {
            if (this.ae) {
                z();
                return;
            }
            if (this.n != null || b(true)) {
                A();
                if (this.v != null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    yv.a("drainAndFeed");
                    while (b(j, j2)) {
                    }
                    while (M()) {
                        if (!(this.t == C.TIME_UNSET || SystemClock.elapsedRealtime() - jElapsedRealtime < this.t)) {
                            break;
                        }
                    }
                    yv.a();
                    return;
                }
                this.a.d += b(j);
                b(false);
            }
        } catch (IllegalStateException e) {
            if (yw.a < 21 || !(e instanceof MediaCodec.CodecException)) {
                StackTraceElement[] stackTrace = e.getStackTrace();
                if (stackTrace.length > 0 && stackTrace[0].getClassName().equals("android.media.MediaCodec")) {
                    z = true;
                }
            } else {
                z = true;
            }
            if (!z) {
                throw e;
            }
            throw a(e, this.n);
        }
    }

    protected final boolean F() throws kz {
        boolean zG = G();
        if (zG) {
            A();
        }
        return zG;
    }

    protected boolean G() {
        if (this.v == null) {
            return false;
        }
        if (this.X == 3 || this.E || ((this.F && !this.aa) || (this.G && this.Z))) {
            E();
            return true;
        }
        this.v.flush();
        K();
        L();
        this.O = C.TIME_UNSET;
        this.Z = false;
        this.Y = false;
        this.ag = true;
        this.J = false;
        this.K = false;
        this.S = false;
        this.T = false;
        this.af = false;
        this.k.clear();
        this.ab = C.TIME_UNSET;
        this.ac = C.TIME_UNSET;
        this.W = 0;
        this.X = 0;
        this.V = this.U ? 1 : 0;
        return false;
    }

    private boolean b(boolean z) throws kz {
        lf lfVarT = t();
        this.i.a();
        int iA = a(lfVarT, this.i, z);
        if (iA == -5) {
            a(lfVarT);
            return true;
        }
        if (iA != -4 || !this.i.c()) {
            return false;
        }
        this.ad = true;
        Q();
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0150 A[Catch: Exception -> 0x0306, TryCatch #4 {Exception -> 0x0306, blocks: (B:54:0x0128, B:56:0x0130, B:58:0x013a, B:60:0x0144, B:79:0x0191, B:81:0x019d, B:85:0x01a8, B:87:0x01b0, B:89:0x01b8, B:93:0x01c3, B:95:0x01cd, B:97:0x01d1, B:99:0x01d9, B:101:0x01e1, B:103:0x01e5, B:105:0x01ef, B:107:0x01f7, B:112:0x0201, B:114:0x0209, B:118:0x0214, B:120:0x021a, B:134:0x024d, B:136:0x0253, B:140:0x025e, B:142:0x0266, B:144:0x026a, B:148:0x0275, B:150:0x027f, B:165:0x02b2, B:170:0x02bc, B:172:0x02d0, B:174:0x02d9, B:152:0x0287, B:154:0x028d, B:156:0x0295, B:158:0x029f, B:160:0x02a9, B:122:0x0222, B:124:0x0226, B:126:0x0230, B:128:0x023a, B:130:0x0242, B:63:0x0150, B:65:0x0156, B:67:0x015e, B:69:0x0166, B:71:0x0170, B:73:0x017a, B:75:0x0184), top: B:211:0x0128 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0190  */
    private void a(MediaCrypto mediaCrypto, boolean z) throws a {
        MediaCodec mediaCodecCreateByCodecName;
        int i;
        ArrayDeque<rs> arrayDeque = null;
        if (this.y == null) {
            try {
                List<rs> listA = a(this.c, this.n, z);
                if (listA.isEmpty() && z) {
                    listA = a(this.c, this.n, false);
                    if (!listA.isEmpty()) {
                        ye.c("MediaCodecRenderer", "Drm session requires secure decoder for " + this.n.i + ", but no secure decoder available. Trying to proceed with " + listA + ".");
                    }
                }
                ArrayDeque<rs> arrayDeque2 = new ArrayDeque<>();
                this.y = arrayDeque2;
                if (this.f) {
                    arrayDeque2.addAll(listA);
                } else if (!listA.isEmpty()) {
                    this.y.add(listA.get(0));
                }
                this.z = null;
            } catch (rv.b e) {
                throw new a(this.n, e, z, -49998);
            }
        }
        if (this.y.isEmpty()) {
            throw new a(this.n, (Throwable) null, z, -49999);
        }
        while (this.v == null) {
            rs rsVarPeekFirst = this.y.peekFirst();
            if (!a(rsVarPeekFirst)) {
                return;
            }
            try {
                String str = rsVarPeekFirst.a;
                float fA = yw.a < 23 ? -1.0f : a(this.u, u());
                float f = fA <= this.g ? -1.0f : fA;
                try {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    yv.a("createCodec:".concat(String.valueOf(str)));
                    mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
                    try {
                        yv.a();
                        yv.a("configureCodec");
                        try {
                            a(rsVarPeekFirst, mediaCodecCreateByCodecName, this.n, mediaCrypto, f);
                            yv.a();
                            yv.a("startCodec");
                            mediaCodecCreateByCodecName.start();
                            yv.a();
                            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                            if (yw.a < 21) {
                                try {
                                    this.M = mediaCodecCreateByCodecName.getInputBuffers();
                                    this.N = mediaCodecCreateByCodecName.getOutputBuffers();
                                } catch (Exception e2) {
                                    e = e2;
                                    mediaCodecCreateByCodecName = mediaCodecCreateByCodecName;
                                    if (mediaCodecCreateByCodecName != null) {
                                        I();
                                        mediaCodecCreateByCodecName.release();
                                    }
                                    throw e;
                                }
                            }
                            this.v = mediaCodecCreateByCodecName;
                            this.A = rsVarPeekFirst;
                            this.x = f;
                            this.w = this.n;
                            if (yw.a <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
                                try {
                                    if (yw.d.startsWith("SM-T585") || yw.d.startsWith("SM-A510") || yw.d.startsWith("SM-A520") || yw.d.startsWith("SM-J700")) {
                                        i = 2;
                                    } else if (yw.a < 24) {
                                        i = 0;
                                    } else {
                                        i = 0;
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    ye.a("MediaCodecRenderer", "Failed to initialize decoder: ".concat(String.valueOf(rsVarPeekFirst)), e);
                                    this.y.removeFirst();
                                    a aVar = new a(this.n, e, z, rsVarPeekFirst);
                                    a aVar2 = this.z;
                                    if (aVar2 == null) {
                                        this.z = aVar;
                                    } else {
                                        this.z = a.a(aVar2, aVar);
                                    }
                                    if (this.y.isEmpty()) {
                                        throw this.z;
                                    }
                                }
                            } else if (yw.a < 24 || !(("OMX.Nvidia.h264.decode".equals(str) || "OMX.Nvidia.h264.decode.secure".equals(str)) && ("flounder".equals(yw.b) || "flounder_lte".equals(yw.b) || "grouper".equals(yw.b) || "tilapia".equals(yw.b)))) {
                                i = 0;
                            } else {
                                i = 1;
                            }
                            this.B = i;
                            this.C = yw.d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str);
                            this.D = yw.a < 21 && this.w.k.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
                            this.E = yw.a < 18 || (yw.a == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) || (yw.a == 19 && yw.d.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str)));
                            this.F = yw.a == 29 && "c2.android.aac.decoder".equals(str);
                            this.G = (yw.a <= 23 && "OMX.google.vorbis.decoder".equals(str)) || (yw.a <= 19 && (("hb2000".equals(yw.b) || "stvm8".equals(yw.b)) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str))));
                            this.H = yw.a == 21 && "OMX.google.aac.decoder".equals(str);
                            this.I = yw.a <= 18 && this.w.v == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
                            String str2 = rsVarPeekFirst.a;
                            this.L = ((yw.a <= 25 && "OMX.rk.video_decoder.avc".equals(str2)) || ((yw.a <= 17 && "OMX.allwinner.video.decoder.avc".equals(str2)) || ("Amazon".equals(yw.c) && "AFTS".equals(yw.d) && rsVarPeekFirst.g))) || B();
                            K();
                            L();
                            this.O = d_() == 2 ? SystemClock.elapsedRealtime() + 1000 : -9223372036854775807L;
                            this.U = false;
                            this.V = 0;
                            this.Z = false;
                            this.Y = false;
                            this.ab = C.TIME_UNSET;
                            this.ac = C.TIME_UNSET;
                            this.W = 0;
                            this.X = 0;
                            this.J = false;
                            this.K = false;
                            this.S = false;
                            this.T = false;
                            this.ag = true;
                            this.a.a++;
                            a(str, jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
                            arrayDeque = null;
                        } catch (Exception e4) {
                            e = e4;
                            mediaCodecCreateByCodecName = mediaCodecCreateByCodecName;
                        }
                    } catch (Exception e5) {
                        e = e5;
                    }
                } catch (Exception e6) {
                    e = e6;
                    mediaCodecCreateByCodecName = null;
                }
            } catch (Exception e7) {
                e = e7;
            }
        }
        this.y = arrayDeque;
    }

    private void I() {
        if (yw.a < 21) {
            this.M = null;
            this.N = null;
        }
    }

    private boolean J() {
        return this.Q >= 0;
    }

    private void K() {
        this.P = -1;
        this.h.b = null;
    }

    private void L() {
        this.Q = -1;
        this.R = null;
    }

    private void a(nl<nq> nlVar) {
        nl.CC.a(this.q, nlVar);
        this.q = nlVar;
    }

    private void b(nl<nq> nlVar) {
        nl.CC.a(this.p, nlVar);
        this.p = nlVar;
    }

    /* JADX WARN: Code duplicated, block: B:93:0x0160  */
    private boolean M() throws kz {
        int iPosition;
        int iA;
        boolean z;
        ByteBuffer inputBuffer;
        MediaCodec mediaCodec = this.v;
        if (mediaCodec == null || this.W == 2 || this.ad) {
            return false;
        }
        if (this.P < 0) {
            int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(0L);
            this.P = iDequeueInputBuffer;
            if (iDequeueInputBuffer < 0) {
                return false;
            }
            ne neVar = this.h;
            if (yw.a >= 21) {
                inputBuffer = this.v.getInputBuffer(iDequeueInputBuffer);
            } else {
                inputBuffer = this.M[iDequeueInputBuffer];
            }
            neVar.b = inputBuffer;
            this.h.a();
        }
        if (this.W == 1) {
            if (!this.L) {
                this.Z = true;
                this.v.queueInputBuffer(this.P, 0, 0, 0L, 4);
                K();
            }
            this.W = 2;
            return false;
        }
        if (this.J) {
            this.J = false;
            this.h.b.put(b);
            this.v.queueInputBuffer(this.P, 0, b.length, 0L, 0);
            K();
            this.Y = true;
            return true;
        }
        lf lfVarT = t();
        if (this.af) {
            iA = -4;
            iPosition = 0;
        } else {
            if (this.V == 1) {
                for (int i = 0; i < this.w.k.size(); i++) {
                    this.h.b.put(this.w.k.get(i));
                }
                this.V = 2;
            }
            iPosition = this.h.b.position();
            iA = a(lfVarT, this.h, false);
        }
        if (g()) {
            this.ac = this.ab;
        }
        if (iA == -3) {
            return false;
        }
        if (iA == -5) {
            if (this.V == 2) {
                this.h.a();
                this.V = 1;
            }
            a(lfVarT);
            return true;
        }
        if (this.h.c()) {
            if (this.V == 2) {
                this.h.a();
                this.V = 1;
            }
            this.ad = true;
            if (!this.Y) {
                Q();
                return false;
            }
            try {
                if (!this.L) {
                    this.Z = true;
                    this.v.queueInputBuffer(this.P, 0, 0, 0L, 4);
                    K();
                }
                return false;
            } catch (MediaCodec.CryptoException e) {
                throw a(e, this.n);
            }
        }
        if (this.ag && !this.h.d()) {
            this.h.a();
            if (this.V == 2) {
                this.V = 1;
            }
            return true;
        }
        this.ag = false;
        boolean zH = this.h.h();
        nl<nq> nlVar = this.p;
        if (nlVar == null || (!zH && (this.e || nlVar.d()))) {
            z = false;
        } else {
            int iC = this.p.c();
            if (iC == 1) {
                throw a(this.p.e(), this.n);
            }
            if (iC != 4) {
                z = true;
            } else {
                z = false;
            }
        }
        this.af = z;
        if (z) {
            return false;
        }
        if (this.D && !zH) {
            yi.a(this.h.b);
            if (this.h.b.position() == 0) {
                return true;
            }
            this.D = false;
        }
        try {
            long j = this.h.d;
            if (this.h.f_()) {
                this.k.add(Long.valueOf(j));
            }
            if (this.ah) {
                this.j.a(j, this.n);
                this.ah = false;
            }
            this.ab = Math.max(this.ab, j);
            this.h.i();
            if (this.h.e()) {
                b(this.h);
            }
            a(this.h);
            if (!zH) {
                this.v.queueInputBuffer(this.P, 0, this.h.b.limit(), j, 0);
            } else {
                MediaCodec.CryptoInfo cryptoInfoA = this.h.a.a();
                if (iPosition != 0) {
                    if (cryptoInfoA.numBytesOfClearData == null) {
                        cryptoInfoA.numBytesOfClearData = new int[1];
                    }
                    int[] iArr = cryptoInfoA.numBytesOfClearData;
                    iArr[0] = iArr[0] + iPosition;
                }
                this.v.queueSecureInputBuffer(this.P, 0, cryptoInfoA, j, 0);
            }
            K();
            this.Y = true;
            this.V = 0;
            this.a.c++;
            return true;
        } catch (MediaCodec.CryptoException e2) {
            throw a(e2, this.n);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void a(lf lfVar) throws kz {
        boolean z = true;
        this.ah = true;
        le leVar = (le) xu.b(lfVar.c);
        if (lfVar.a) {
            a((nl<nq>) lfVar.b);
        } else {
            this.q = a(this.n, leVar, this.d, this.q);
        }
        this.n = leVar;
        if (this.v == null) {
            A();
            return;
        }
        if ((this.q == null && this.p != null) || ((this.q != null && this.p == null) || ((this.q != this.p && !this.A.g && a(this.q, leVar)) || (yw.a < 23 && this.q != this.p)))) {
            P();
            return;
        }
        int iA = a(this.A, this.w, leVar);
        if (iA == 0) {
            P();
            return;
        }
        if (iA == 1) {
            this.w = leVar;
            N();
            if (this.q != this.p) {
                O();
                return;
            } else {
                if (this.Y) {
                    this.W = 1;
                    this.X = 1;
                    return;
                }
                return;
            }
        }
        if (iA != 2) {
            if (iA == 3) {
                this.w = leVar;
                N();
                if (this.q != this.p) {
                    O();
                    return;
                }
                return;
            }
            throw new IllegalStateException();
        }
        if (this.C) {
            P();
            return;
        }
        this.U = true;
        this.V = 1;
        int i = this.B;
        if (i != 2 && (i != 1 || leVar.n != this.w.n || leVar.o != this.w.o)) {
            z = false;
        }
        this.J = z;
        this.w = leVar;
        N();
        if (this.q != this.p) {
            O();
        }
    }

    @Override // com.yandex.mobile.ads.impl.lp
    public boolean y() {
        return this.ae;
    }

    @Override // com.yandex.mobile.ads.impl.lp
    public boolean x() {
        if (this.n == null || this.af) {
            return false;
        }
        if (w() || J()) {
            return true;
        }
        return this.O != C.TIME_UNSET && SystemClock.elapsedRealtime() < this.O;
    }

    private void N() throws kz {
        if (yw.a < 23) {
            return;
        }
        float fA = a(this.u, u());
        float f = this.x;
        if (f != fA) {
            if (fA == -1.0f) {
                P();
                return;
            }
            if (f != -1.0f || fA > this.g) {
                Bundle bundle = new Bundle();
                bundle.putFloat("operating-rate", fA);
                this.v.setParameters(bundle);
                this.x = fA;
            }
        }
    }

    private void O() throws kz {
        if (yw.a < 23) {
            P();
        } else if (this.Y) {
            this.W = 1;
            this.X = 2;
        } else {
            S();
        }
    }

    private void P() throws kz {
        if (this.Y) {
            this.W = 1;
            this.X = 3;
        } else {
            R();
        }
    }

    private boolean b(long j, long j2) throws kz {
        boolean zA;
        int iDequeueOutputBuffer;
        ByteBuffer outputBuffer;
        boolean z;
        if (!J()) {
            if (this.H && this.Z) {
                try {
                    iDequeueOutputBuffer = this.v.dequeueOutputBuffer(this.l, 0L);
                } catch (IllegalStateException unused) {
                    Q();
                    if (this.ae) {
                        E();
                    }
                    return false;
                }
            } else {
                iDequeueOutputBuffer = this.v.dequeueOutputBuffer(this.l, 0L);
            }
            if (iDequeueOutputBuffer < 0) {
                if (iDequeueOutputBuffer != -2) {
                    if (iDequeueOutputBuffer != -3) {
                        if (this.L && (this.ad || this.W == 2)) {
                            Q();
                        }
                        return false;
                    }
                    if (yw.a < 21) {
                        this.N = this.v.getOutputBuffers();
                    }
                    return true;
                }
                this.aa = true;
                MediaFormat outputFormat = this.v.getOutputFormat();
                if (this.B != 0 && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
                    this.K = true;
                } else {
                    if (this.I) {
                        outputFormat.setInteger("channel-count", 1);
                    }
                    a(this.v, outputFormat);
                }
                return true;
            }
            if (this.K) {
                this.K = false;
                this.v.releaseOutputBuffer(iDequeueOutputBuffer, false);
                return true;
            }
            if (this.l.size == 0 && (this.l.flags & 4) != 0) {
                Q();
                return false;
            }
            this.Q = iDequeueOutputBuffer;
            if (yw.a >= 21) {
                outputBuffer = this.v.getOutputBuffer(iDequeueOutputBuffer);
            } else {
                outputBuffer = this.N[iDequeueOutputBuffer];
            }
            this.R = outputBuffer;
            if (outputBuffer != null) {
                outputBuffer.position(this.l.offset);
                this.R.limit(this.l.offset + this.l.size);
            }
            long j3 = this.l.presentationTimeUs;
            int size = this.k.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = false;
                    break;
                }
                if (this.k.get(i).longValue() == j3) {
                    this.k.remove(i);
                    z = true;
                    break;
                }
                i++;
            }
            this.S = z;
            this.T = this.ac == this.l.presentationTimeUs;
            d(this.l.presentationTimeUs);
        }
        if (this.H && this.Z) {
            try {
                zA = a(j, j2, this.v, this.R, this.Q, this.l.flags, this.l.presentationTimeUs, this.S, this.T);
            } catch (IllegalStateException unused2) {
                Q();
                if (this.ae) {
                    E();
                }
                return false;
            }
        } else {
            zA = a(j, j2, this.v, this.R, this.Q, this.l.flags, this.l.presentationTimeUs, this.S, this.T);
        }
        if (zA) {
            c(this.l.presentationTimeUs);
            boolean z2 = (this.l.flags & 4) != 0;
            L();
            if (!z2) {
                return true;
            }
            Q();
        }
        return false;
    }

    private void Q() throws kz {
        int i = this.X;
        if (i == 1) {
            F();
            return;
        }
        if (i == 2) {
            S();
        } else if (i == 3) {
            R();
        } else {
            this.ae = true;
            z();
        }
    }

    protected final void H() {
        this.aj = true;
    }

    private void R() throws kz {
        E();
        A();
    }

    private void S() throws kz {
        nq nqVar = (nq) this.q.f();
        if (nqVar == null) {
            R();
            return;
        }
        if (kv.e.equals(nqVar.b)) {
            R();
            return;
        }
        if (F()) {
            return;
        }
        try {
            this.r.setMediaDrmSession(nqVar.c);
            b(this.q);
            this.W = 0;
            this.X = 0;
        } catch (MediaCryptoException e) {
            throw a(e, this.n);
        }
    }

    private static boolean a(nl<nq> nlVar, le leVar) {
        nq nqVar = (nq) nlVar.f();
        if (nqVar == null) {
            return true;
        }
        if (nqVar.d) {
            return false;
        }
        try {
            MediaCrypto mediaCrypto = new MediaCrypto(nqVar.b, nqVar.c);
            try {
                return mediaCrypto.requiresSecureDecoderComponent(leVar.i);
            } finally {
                mediaCrypto.release();
            }
        } catch (MediaCryptoException unused) {
            return true;
        }
    }
}
