package com.fyber.inneractive.sdk.player.c.e;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import com.fyber.inneractive.sdk.player.c.c.e;
import com.fyber.inneractive.sdk.player.c.h;
import com.fyber.inneractive.sdk.player.c.i;
import com.fyber.inneractive.sdk.player.c.k.s;
import com.fyber.inneractive.sdk.player.c.k.t;
import com.google.android.exoplayer2.C;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class b extends com.fyber.inneractive.sdk.player.c.a {
    private static final byte[] j = t.f("0000016742C00BDA259000000168CE0F13200000016588840DCE7118A0002FBF1C31C3275D78");
    private boolean A;
    private boolean B;
    private boolean C;
    private boolean D;
    private boolean E;
    private ByteBuffer[] F;
    private ByteBuffer[] G;
    private long H;
    private int I;
    private int J;
    private boolean K;
    private boolean L;
    private int M;
    private int N;
    private boolean O;
    private boolean P;
    private boolean Q;
    private boolean R;
    private boolean S;
    private boolean T;
    protected MediaCodec h;
    protected com.fyber.inneractive.sdk.player.c.b.c i;
    private final c k;
    private final com.fyber.inneractive.sdk.player.c.c.c<e> l;
    private final boolean m;
    private final com.fyber.inneractive.sdk.player.c.b.d n;
    private final com.fyber.inneractive.sdk.player.c.b.d o;
    private final i p;
    private final List<Long> q;
    private final MediaCodec.BufferInfo r;
    private h s;
    private com.fyber.inneractive.sdk.player.c.c.b<e> t;
    private com.fyber.inneractive.sdk.player.c.c.b<e> u;
    private boolean v;
    private boolean w;
    private boolean x;
    private boolean y;
    private boolean z;

    public void B() {
    }

    public abstract int a(c cVar, h hVar) throws d.b;

    public void a(MediaCodec mediaCodec, MediaFormat mediaFormat) throws com.fyber.inneractive.sdk.player.c.d {
    }

    public abstract void a(com.fyber.inneractive.sdk.player.c.e.a aVar, MediaCodec mediaCodec, h hVar, MediaCrypto mediaCrypto) throws d.b;

    public void a(String str, long j2, long j3) {
    }

    public abstract boolean a(long j2, long j3, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j4, boolean z) throws com.fyber.inneractive.sdk.player.c.d;

    public boolean a(boolean z, h hVar, h hVar2) {
        return false;
    }

    @Override // com.fyber.inneractive.sdk.player.c.a, com.fyber.inneractive.sdk.player.c.o
    public final int m() throws com.fyber.inneractive.sdk.player.c.d {
        return 4;
    }

    @Override // com.fyber.inneractive.sdk.player.c.a
    public void n() {
    }

    @Override // com.fyber.inneractive.sdk.player.c.a
    public void o() {
    }

    public void x() throws com.fyber.inneractive.sdk.player.c.d {
    }

    public static class a extends Exception {
        public final String a;
        public final boolean b;
        public final String c;
        public final String d;

        public a(h hVar, Throwable th, boolean z, int i) {
            super("Decoder init failed: [" + i + "], " + hVar, th);
            this.a = hVar.f;
            this.b = z;
            this.c = null;
            this.d = "com.google.android.exoplayer.MediaCodecTrackRenderer_" + (i < 0 ? "neg_" : "") + Math.abs(i);
        }

        public a(h hVar, Throwable th, boolean z, String str) {
            super("Decoder init failed: " + str + ", " + hVar, th);
            this.a = hVar.f;
            this.b = z;
            this.c = str;
            String diagnosticInfo = null;
            if (t.a >= 21 && (th instanceof MediaCodec.CodecException)) {
                diagnosticInfo = ((MediaCodec.CodecException) th).getDiagnosticInfo();
            }
            this.d = diagnosticInfo;
        }
    }

    public b(int i, c cVar, boolean z) {
        super(i);
        com.fyber.inneractive.sdk.player.c.k.a.b(t.a >= 16);
        this.k = (c) com.fyber.inneractive.sdk.player.c.k.a.a(cVar);
        this.l = null;
        this.m = z;
        this.n = new com.fyber.inneractive.sdk.player.c.b.d();
        this.o = new com.fyber.inneractive.sdk.player.c.b.d();
        this.p = new i();
        this.q = new ArrayList();
        this.r = new MediaCodec.BufferInfo();
        this.M = 0;
        this.N = 0;
    }

    @Override // com.fyber.inneractive.sdk.player.c.o
    public final int a(h hVar) throws com.fyber.inneractive.sdk.player.c.d {
        try {
            return a(this.k, hVar);
        } catch (d.b e) {
            throw com.fyber.inneractive.sdk.player.c.d.a(e, this.b);
        }
    }

    public com.fyber.inneractive.sdk.player.c.e.a a(c cVar, h hVar, boolean z) throws d.b {
        return cVar.a(hVar.f, z);
    }

    protected final void y() throws com.fyber.inneractive.sdk.player.c.d {
        MediaCrypto mediaCrypto;
        boolean zC;
        com.fyber.inneractive.sdk.player.c.e.a aVarA;
        if (z()) {
            this.t = this.u;
            String str = this.s.f;
            com.fyber.inneractive.sdk.player.c.c.b<e> bVar = this.t;
            boolean z = false;
            if (bVar != null) {
                int iA = bVar.a();
                if (iA == 0) {
                    throw com.fyber.inneractive.sdk.player.c.d.a(this.t.d(), this.b);
                }
                if (iA != 3 && iA != 4) {
                    return;
                }
                mediaCrypto = ((e) this.t.b()).a;
                zC = this.t.c();
            } else {
                mediaCrypto = null;
                zC = false;
            }
            try {
                aVarA = a(this.k, this.s, zC);
                if (aVarA == null && zC) {
                    try {
                        aVarA = a(this.k, this.s, false);
                        if (aVarA != null) {
                            Log.w("MediaCodecRenderer", "Drm session requires secure decoder for " + str + ", but no secure decoder available. Trying to proceed with " + aVarA.a + ".");
                        }
                    } catch (d.b e) {
                        e = e;
                        a(new a(this.s, e, zC, -49998));
                    }
                }
            } catch (d.b e2) {
                e = e2;
                aVarA = null;
            }
            if (aVarA == null) {
                a(new a(this.s, (Throwable) null, zC, -49999));
            }
            String str2 = aVarA.a;
            this.v = aVarA.b;
            this.w = t.a < 21 && this.s.h.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str2);
            this.x = t.a < 18 || (t.a == 18 && ("OMX.SEC.avc.dec".equals(str2) || "OMX.SEC.avc.dec.secure".equals(str2))) || (t.a == 19 && t.d.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str2) || "OMX.Exynos.avc.dec.secure".equals(str2)));
            this.y = t.a < 24 && ("OMX.Nvidia.h264.decode".equals(str2) || "OMX.Nvidia.h264.decode.secure".equals(str2)) && ("flounder".equals(t.b) || "flounder_lte".equals(t.b) || "grouper".equals(t.b) || "tilapia".equals(t.b));
            this.z = t.a <= 17 && ("OMX.rk.video_decoder.avc".equals(str2) || "OMX.allwinner.video.decoder.avc".equals(str2));
            this.A = (t.a <= 23 && "OMX.google.vorbis.decoder".equals(str2)) || (t.a <= 19 && "hb2000".equals(t.b) && ("OMX.amlogic.avc.decoder.awesome".equals(str2) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str2)));
            this.B = t.a == 21 && "OMX.google.aac.decoder".equals(str2);
            h hVar = this.s;
            if (t.a <= 18 && hVar.r == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str2)) {
                z = true;
            }
            this.C = z;
            try {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                s.a("createCodec:" + str2);
                this.h = MediaCodec.createByCodecName(str2);
                s.a();
                s.a("configureCodec");
                a(aVarA, this.h, this.s, mediaCrypto);
                s.a();
                s.a("startCodec");
                this.h.start();
                s.a();
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                a(str2, jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
                this.F = this.h.getInputBuffers();
                this.G = this.h.getOutputBuffers();
            } catch (Exception e3) {
                a(new a(this.s, e3, zC, str2));
            }
            this.H = this.c == 2 ? SystemClock.elapsedRealtime() + 1000 : C.TIME_UNSET;
            this.I = -1;
            this.J = -1;
            this.T = true;
            this.i.a++;
        }
    }

    public boolean z() {
        return this.h == null && this.s != null;
    }

    @Override // com.fyber.inneractive.sdk.player.c.a
    public void a(boolean z) throws com.fyber.inneractive.sdk.player.c.d {
        this.i = new com.fyber.inneractive.sdk.player.c.b.c();
    }

    @Override // com.fyber.inneractive.sdk.player.c.a
    public void a(long j2, boolean z) throws com.fyber.inneractive.sdk.player.c.d {
        this.Q = false;
        this.R = false;
        if (this.h != null) {
            this.H = C.TIME_UNSET;
            this.I = -1;
            this.J = -1;
            this.T = true;
            this.S = false;
            this.K = false;
            this.q.clear();
            this.D = false;
            this.E = false;
            if (this.x || ((this.A && this.P) || this.N != 0)) {
                A();
                y();
            } else {
                this.h.flush();
                this.O = false;
            }
            if (!this.L || this.s == null) {
                return;
            }
            this.M = 1;
        }
    }

    @Override // com.fyber.inneractive.sdk.player.c.a
    public void p() {
        this.s = null;
        try {
            A();
        } finally {
            this.t = null;
            this.u = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final void A() {
        if (this.h != null) {
            this.H = C.TIME_UNSET;
            this.I = -1;
            this.J = -1;
            this.S = false;
            this.K = false;
            this.q.clear();
            this.F = null;
            this.G = null;
            this.L = false;
            this.O = false;
            this.v = false;
            this.w = false;
            this.x = false;
            this.y = false;
            this.z = false;
            this.A = false;
            this.C = false;
            this.D = false;
            this.E = false;
            this.P = false;
            this.M = 0;
            this.N = 0;
            this.i.b++;
            this.n.c = null;
            try {
                this.h.stop();
                try {
                    this.h.release();
                } finally {
                    this.h = null;
                    com.fyber.inneractive.sdk.player.c.c.b<e> bVar = this.t;
                    if (bVar != null && this.u != bVar) {
                        this.t = null;
                    }
                }
            } catch (Throwable th) {
                try {
                    this.h.release();
                    throw th;
                } finally {
                    this.h = null;
                    com.fyber.inneractive.sdk.player.c.c.b<e> bVar2 = this.t;
                    if (bVar2 != null && this.u != bVar2) {
                        this.t = null;
                    }
                }
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.player.c.n
    public final void a(long j2, long j3) throws com.fyber.inneractive.sdk.player.c.d {
        if (this.R) {
            x();
            return;
        }
        if (this.s == null) {
            this.o.a();
            int iA = a(this.p, this.o, true);
            if (iA != -5) {
                if (iA == -4) {
                    com.fyber.inneractive.sdk.player.c.k.a.b(this.o.c());
                    this.Q = true;
                    t();
                    return;
                }
                return;
            }
            b(this.p.a);
        }
        y();
        if (this.h != null) {
            s.a("drainAndFeed");
            while (b(j2, j3)) {
            }
            while (s()) {
            }
            s.a();
        } else {
            this.d.a(j2 - this.e);
            this.o.a();
            int iA2 = a(this.p, this.o, false);
            if (iA2 == -5) {
                b(this.p.a);
            } else if (iA2 == -4) {
                com.fyber.inneractive.sdk.player.c.k.a.b(this.o.c());
                this.Q = true;
                t();
            }
        }
        this.i.a();
    }

    /* JADX WARN: Code duplicated, block: B:83:0x0140  */
    private boolean s() throws com.fyber.inneractive.sdk.player.c.d {
        int iPosition;
        int iA;
        boolean z;
        MediaCodec mediaCodec = this.h;
        if (mediaCodec == null || this.N == 2 || this.Q) {
            return false;
        }
        if (this.I < 0) {
            int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(0L);
            this.I = iDequeueInputBuffer;
            if (iDequeueInputBuffer < 0) {
                return false;
            }
            this.n.c = this.F[iDequeueInputBuffer];
            this.n.a();
        }
        if (this.N == 1) {
            if (!this.z) {
                this.P = true;
                this.h.queueInputBuffer(this.I, 0, 0, 0L, 4);
                this.I = -1;
            }
            this.N = 2;
            return false;
        }
        if (this.D) {
            this.D = false;
            this.n.c.put(j);
            this.h.queueInputBuffer(this.I, 0, j.length, 0L, 0);
            this.I = -1;
            this.O = true;
            return true;
        }
        if (this.S) {
            iA = -4;
            iPosition = 0;
        } else {
            if (this.M == 1) {
                for (int i = 0; i < this.s.h.size(); i++) {
                    this.n.c.put(this.s.h.get(i));
                }
                this.M = 2;
            }
            iPosition = this.n.c.position();
            iA = a(this.p, this.n, false);
        }
        if (iA == -3) {
            return false;
        }
        if (iA == -5) {
            if (this.M == 2) {
                this.n.a();
                this.M = 1;
            }
            b(this.p.a);
            return true;
        }
        if (this.n.c()) {
            if (this.M == 2) {
                this.n.a();
                this.M = 1;
            }
            this.Q = true;
            if (!this.O) {
                t();
                return false;
            }
            try {
                if (!this.z) {
                    this.P = true;
                    this.h.queueInputBuffer(this.I, 0, 0, 0L, 4);
                    this.I = -1;
                }
                return false;
            } catch (MediaCodec.CryptoException e) {
                throw com.fyber.inneractive.sdk.player.c.d.a(e, this.b);
            }
        }
        if (this.T && !this.n.d()) {
            this.n.a();
            if (this.M == 2) {
                this.M = 1;
            }
            return true;
        }
        this.T = false;
        boolean zE = this.n.e();
        com.fyber.inneractive.sdk.player.c.c.b<e> bVar = this.t;
        if (bVar == null) {
            z = false;
        } else {
            int iA2 = bVar.a();
            if (iA2 == 0) {
                throw com.fyber.inneractive.sdk.player.c.d.a(this.t.d(), this.b);
            }
            if (iA2 == 4 || (!zE && this.m)) {
                z = false;
            } else {
                z = true;
            }
        }
        this.S = z;
        if (z) {
            return false;
        }
        if (this.w && !zE) {
            com.fyber.inneractive.sdk.player.c.k.i.a(this.n.c);
            if (this.n.c.position() == 0) {
                return true;
            }
            this.w = false;
        }
        try {
            long j2 = this.n.d;
            if (this.n.b()) {
                this.q.add(Long.valueOf(j2));
            }
            this.n.c.flip();
            B();
            if (!zE) {
                this.h.queueInputBuffer(this.I, 0, this.n.c.limit(), j2, 0);
            } else {
                MediaCodec.CryptoInfo cryptoInfo = this.n.b.i;
                if (iPosition != 0) {
                    if (cryptoInfo.numBytesOfClearData == null) {
                        cryptoInfo.numBytesOfClearData = new int[1];
                    }
                    int[] iArr = cryptoInfo.numBytesOfClearData;
                    iArr[0] = iArr[0] + iPosition;
                }
                this.h.queueSecureInputBuffer(this.I, 0, cryptoInfo, j2, 0);
            }
            this.I = -1;
            this.O = true;
            this.M = 0;
            this.i.c++;
            return true;
        } catch (MediaCodec.CryptoException e2) {
            throw com.fyber.inneractive.sdk.player.c.d.a(e2, this.b);
        }
    }

    public void b(h hVar) throws com.fyber.inneractive.sdk.player.c.d {
        h hVar2 = this.s;
        this.s = hVar;
        if (!t.a(hVar.i, hVar2 == null ? null : hVar2.i)) {
            if (this.s.i != null) {
                com.fyber.inneractive.sdk.player.c.c.c<e> cVar = this.l;
                if (cVar == null) {
                    throw com.fyber.inneractive.sdk.player.c.d.a(new IllegalStateException("Media requires a DrmSessionManager"), this.b);
                }
                Looper.myLooper();
                com.fyber.inneractive.sdk.player.c.c.a aVar = this.s.i;
                this.u = cVar.a();
                com.fyber.inneractive.sdk.player.c.c.b<e> bVar = this.t;
            } else {
                this.u = null;
            }
        }
        if (this.u == this.t && this.h != null && a(this.v, hVar2, this.s)) {
            this.L = true;
            this.M = 1;
            this.D = this.y && this.s.j == hVar2.j && this.s.k == hVar2.k;
        } else if (this.O) {
            this.N = 1;
        } else {
            A();
            y();
        }
    }

    @Override // com.fyber.inneractive.sdk.player.c.n
    public boolean r() {
        return this.R;
    }

    @Override // com.fyber.inneractive.sdk.player.c.n
    public boolean q() {
        if (this.s == null || this.S) {
            return false;
        }
        if ((this.f ? this.g : this.d.a()) || this.J >= 0) {
            return true;
        }
        return this.H != C.TIME_UNSET && SystemClock.elapsedRealtime() < this.H;
    }

    private boolean b(long j2, long j3) throws com.fyber.inneractive.sdk.player.c.d {
        boolean zA;
        boolean z;
        if (this.J < 0) {
            if (this.B && this.P) {
                try {
                    this.J = this.h.dequeueOutputBuffer(this.r, 0L);
                } catch (IllegalStateException unused) {
                    t();
                    if (this.R) {
                        A();
                    }
                    return false;
                }
            } else {
                this.J = this.h.dequeueOutputBuffer(this.r, 0L);
            }
            int i = this.J;
            if (i < 0) {
                if (i != -2) {
                    if (i != -3) {
                        if (this.z && (this.Q || this.N == 2)) {
                            t();
                        }
                        return false;
                    }
                    this.G = this.h.getOutputBuffers();
                    return true;
                }
                MediaFormat outputFormat = this.h.getOutputFormat();
                if (this.y && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
                    this.E = true;
                } else {
                    if (this.C) {
                        outputFormat.setInteger("channel-count", 1);
                    }
                    a(this.h, outputFormat);
                }
                return true;
            }
            if (this.E) {
                this.E = false;
                this.h.releaseOutputBuffer(i, false);
                this.J = -1;
                return true;
            }
            if ((this.r.flags & 4) != 0) {
                t();
                this.J = -1;
                return false;
            }
            ByteBuffer byteBuffer = this.G[this.J];
            if (byteBuffer != null) {
                byteBuffer.position(this.r.offset);
                byteBuffer.limit(this.r.offset + this.r.size);
            }
            long j4 = this.r.presentationTimeUs;
            int size = this.q.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    z = false;
                    break;
                }
                if (this.q.get(i2).longValue() == j4) {
                    this.q.remove(i2);
                    z = true;
                    break;
                }
                i2++;
            }
            this.K = z;
        }
        if (this.B && this.P) {
            try {
                zA = a(j2, j3, this.h, this.G[this.J], this.J, this.r.flags, this.r.presentationTimeUs, this.K);
            } catch (IllegalStateException unused2) {
                t();
                if (this.R) {
                    A();
                }
                return false;
            }
        } else {
            MediaCodec mediaCodec = this.h;
            ByteBuffer[] byteBufferArr = this.G;
            int i3 = this.J;
            zA = a(j2, j3, mediaCodec, byteBufferArr[i3], i3, this.r.flags, this.r.presentationTimeUs, this.K);
        }
        if (!zA) {
            return false;
        }
        long j5 = this.r.presentationTimeUs;
        this.J = -1;
        return true;
    }

    private void t() throws com.fyber.inneractive.sdk.player.c.d {
        if (this.N == 2) {
            A();
            y();
        } else {
            this.R = true;
            x();
        }
    }

    private void a(a aVar) throws com.fyber.inneractive.sdk.player.c.d {
        throw com.fyber.inneractive.sdk.player.c.d.a(aVar, this.b);
    }
}
