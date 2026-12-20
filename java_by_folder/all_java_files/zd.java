package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.gms.common.Scopes;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class zd extends rt {
    private static final int[] c = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    private static boolean d;
    private static boolean e;
    private long A;
    private int B;
    private float C;
    private MediaFormat D;
    private int E;
    private int F;
    private int G;
    private float H;
    private int I;
    private int J;
    private int K;
    private float L;
    private boolean M;
    private int N;
    private long O;
    private long P;
    private int Q;
    private zf R;
    b b;
    private final Context f;
    private final zg g;
    private final zi.a h;
    private final long i;
    private final int j;
    private final boolean k;
    private final long[] l;
    private final long[] m;
    private a n;
    private boolean o;
    private boolean p;
    private Surface q;
    private Surface r;
    private int s;
    private boolean t;
    private long u;
    private long v;
    private long w;
    private int x;
    private int y;
    private int z;

    private static boolean f(long j) {
        return j < -30000;
    }

    @Deprecated
    public zd(Context context, ru ruVar, long j, nm<nq> nmVar, boolean z, boolean z2, Handler handler, zi ziVar) {
        super(2, ruVar, nmVar, z, z2, 30.0f);
        this.i = j;
        this.j = 50;
        Context applicationContext = context.getApplicationContext();
        this.f = applicationContext;
        this.g = new zg(applicationContext);
        this.h = new zi.a(handler, ziVar);
        this.k = "NVIDIA".equals(yw.c);
        this.l = new long[10];
        this.m = new long[10];
        this.P = C.TIME_UNSET;
        this.O = C.TIME_UNSET;
        this.v = C.TIME_UNSET;
        this.E = -1;
        this.F = -1;
        this.H = -1.0f;
        this.C = -1.0f;
        this.s = 1;
        L();
    }

    @Override // com.yandex.mobile.ads.impl.rt
    protected final int a(ru ruVar, nm<nq> nmVar, le leVar) throws rv.b {
        int i = 0;
        if (!yh.b(leVar.i)) {
            return 0;
        }
        nk nkVar = leVar.l;
        boolean z = nkVar != null;
        List<rs> listA = a(ruVar, leVar, z, false);
        if (z && listA.isEmpty()) {
            listA = a(ruVar, leVar, false, false);
        }
        if (listA.isEmpty()) {
            return 1;
        }
        if (!(nkVar == null || nq.class.equals(leVar.C) || (leVar.C == null && a(nmVar, nkVar)))) {
            return 2;
        }
        rs rsVar = listA.get(0);
        boolean zA = rsVar.a(leVar);
        int i2 = rsVar.b(leVar) ? 16 : 8;
        if (zA) {
            List<rs> listA2 = a(ruVar, leVar, z, true);
            if (!listA2.isEmpty()) {
                rs rsVar2 = listA2.get(0);
                if (rsVar2.a(leVar) && rsVar2.b(leVar)) {
                    i = 32;
                }
            }
        }
        return (zA ? 4 : 3) | i2 | i;
    }

    @Override // com.yandex.mobile.ads.impl.rt
    protected final List<rs> a(ru ruVar, le leVar, boolean z) throws rv.b {
        return a(ruVar, leVar, z, this.M);
    }

    private static List<rs> a(ru ruVar, le leVar, boolean z, boolean z2) throws rv.b {
        Pair<Integer, Integer> pairA;
        String str = leVar.i;
        if (str == null) {
            return Collections.emptyList();
        }
        List<rs> listA = rv.a(ruVar.a(str, z, z2), leVar);
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(str) && (pairA = rv.a(leVar)) != null) {
            int iIntValue = ((Integer) pairA.first).intValue();
            if (iIntValue == 16 || iIntValue == 256) {
                listA.addAll(ruVar.a(MimeTypes.VIDEO_H265, z, z2));
            } else if (iIntValue == 512) {
                listA.addAll(ruVar.a(MimeTypes.VIDEO_H264, z, z2));
            }
        }
        return Collections.unmodifiableList(listA);
    }

    @Override // com.yandex.mobile.ads.impl.rt, com.yandex.mobile.ads.impl.ku
    protected final void a(boolean z) throws kz {
        super.a(z);
        int i = this.N;
        int i2 = v().b;
        this.N = i2;
        this.M = i2 != 0;
        if (this.N != i) {
            E();
        }
        this.h.a(this.a);
        this.g.a();
    }

    @Override // com.yandex.mobile.ads.impl.ku
    protected final void a(le[] leVarArr, long j) throws kz {
        if (this.P == C.TIME_UNSET) {
            this.P = j;
        } else {
            int i = this.Q;
            if (i == this.l.length) {
                ye.c("MediaCodecVideoRenderer", "Too many stream changes, so dropping offset: " + this.l[this.Q - 1]);
            } else {
                this.Q = i + 1;
            }
            long[] jArr = this.l;
            int i2 = this.Q;
            jArr[i2 - 1] = j;
            this.m[i2 - 1] = this.O;
        }
        super.a(leVarArr, j);
    }

    @Override // com.yandex.mobile.ads.impl.rt, com.yandex.mobile.ads.impl.ku
    protected final void a(long j, boolean z) throws kz {
        super.a(j, z);
        J();
        this.u = C.TIME_UNSET;
        this.y = 0;
        this.O = C.TIME_UNSET;
        int i = this.Q;
        if (i != 0) {
            this.P = this.l[i - 1];
            this.Q = 0;
        }
        if (z) {
            I();
        } else {
            this.v = C.TIME_UNSET;
        }
    }

    @Override // com.yandex.mobile.ads.impl.rt, com.yandex.mobile.ads.impl.lp
    public final boolean x() {
        Surface surface;
        if (super.x() && (this.t || (((surface = this.r) != null && this.q == surface) || C() == null || this.M))) {
            this.v = C.TIME_UNSET;
            return true;
        }
        if (this.v == C.TIME_UNSET) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.v) {
            return true;
        }
        this.v = C.TIME_UNSET;
        return false;
    }

    @Override // com.yandex.mobile.ads.impl.rt, com.yandex.mobile.ads.impl.ku
    protected final void p() {
        super.p();
        this.x = 0;
        this.w = SystemClock.elapsedRealtime();
        this.A = SystemClock.elapsedRealtime() * 1000;
    }

    @Override // com.yandex.mobile.ads.impl.rt, com.yandex.mobile.ads.impl.ku
    protected final void q() {
        this.v = C.TIME_UNSET;
        O();
        super.q();
    }

    @Override // com.yandex.mobile.ads.impl.rt, com.yandex.mobile.ads.impl.ku
    protected final void r() {
        this.O = C.TIME_UNSET;
        this.P = C.TIME_UNSET;
        this.Q = 0;
        this.D = null;
        L();
        J();
        this.g.b();
        this.b = null;
        try {
            super.r();
        } finally {
            this.h.b(this.a);
        }
    }

    @Override // com.yandex.mobile.ads.impl.rt, com.yandex.mobile.ads.impl.ku
    protected final void s() {
        try {
            super.s();
        } finally {
            Surface surface = this.r;
            if (surface != null) {
                if (this.q == surface) {
                    this.q = null;
                }
                this.r.release();
                this.r = null;
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.ku, com.yandex.mobile.ads.impl.lo.b
    public final void a(int i, Object obj) throws kz {
        if (i != 1) {
            if (i != 4) {
                if (i == 6) {
                    this.R = (zf) obj;
                    return;
                } else {
                    super.a(i, obj);
                    return;
                }
            }
            this.s = ((Integer) obj).intValue();
            MediaCodec mediaCodecC = C();
            if (mediaCodecC != null) {
                mediaCodecC.setVideoScalingMode(this.s);
                return;
            }
            return;
        }
        Surface surfaceA = (Surface) obj;
        if (surfaceA == null) {
            Surface surface = this.r;
            if (surface != null) {
                surfaceA = surface;
            } else {
                rs rsVarD = D();
                if (rsVarD != null && b(rsVarD)) {
                    surfaceA = zb.a(this.f, rsVarD.g);
                    this.r = surfaceA;
                }
            }
        }
        if (this.q != surfaceA) {
            this.q = surfaceA;
            int iD_ = d_();
            MediaCodec mediaCodecC2 = C();
            if (mediaCodecC2 != null) {
                if (yw.a < 23 || surfaceA == null || this.o) {
                    E();
                    A();
                } else {
                    mediaCodecC2.setOutputSurface(surfaceA);
                }
            }
            if (surfaceA != null && surfaceA != this.r) {
                N();
                J();
                if (iD_ == 2) {
                    I();
                    return;
                }
                return;
            }
            L();
            J();
            return;
        }
        if (surfaceA == null || surfaceA == this.r) {
            return;
        }
        N();
        if (this.t) {
            this.h.a(this.q);
        }
    }

    @Override // com.yandex.mobile.ads.impl.rt
    protected final boolean a(rs rsVar) {
        return this.q != null || b(rsVar);
    }

    @Override // com.yandex.mobile.ads.impl.rt
    protected final boolean B() {
        return this.M && yw.a < 23;
    }

    @Override // com.yandex.mobile.ads.impl.rt
    protected final void a(rs rsVar, MediaCodec mediaCodec, le leVar, MediaCrypto mediaCrypto, float f) {
        a aVar;
        boolean z;
        Pair<Integer, Integer> pairA;
        int iA;
        String str = rsVar.c;
        le[] leVarArrU = u();
        int iMax = leVar.n;
        int iMax2 = leVar.o;
        int iB = b(rsVar, leVar);
        boolean z2 = false;
        if (leVarArrU.length == 1) {
            if (iB != -1 && (iA = a(rsVar, leVar.i, leVar.n, leVar.o)) != -1) {
                iB = Math.min((int) (iB * 1.5f), iA);
            }
            aVar = new a(iMax, iMax2, iB);
        } else {
            int length = leVarArrU.length;
            int i = 0;
            boolean z3 = false;
            while (i < length) {
                le leVar2 = leVarArrU[i];
                if (rsVar.a(leVar, leVar2, z2)) {
                    z3 |= leVar2.n == -1 || leVar2.o == -1;
                    iMax = Math.max(iMax, leVar2.n);
                    iMax2 = Math.max(iMax2, leVar2.o);
                    iB = Math.max(iB, b(rsVar, leVar2));
                }
                i++;
                z2 = false;
            }
            if (z3) {
                ye.c("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
                Point pointA = a(rsVar, leVar);
                if (pointA != null) {
                    iMax = Math.max(iMax, pointA.x);
                    iMax2 = Math.max(iMax2, pointA.y);
                    iB = Math.max(iB, a(rsVar, leVar.i, iMax, iMax2));
                    ye.c("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
                }
            }
            aVar = new a(iMax, iMax2, iB);
        }
        this.n = aVar;
        boolean z4 = this.k;
        int i2 = this.N;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", leVar.n);
        mediaFormat.setInteger("height", leVar.o);
        rw.a(mediaFormat, leVar.k);
        float f2 = leVar.p;
        if (f2 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f2);
        }
        rw.a(mediaFormat, "rotation-degrees", leVar.q);
        yz yzVar = leVar.u;
        if (yzVar != null) {
            rw.a(mediaFormat, "color-transfer", yzVar.c);
            rw.a(mediaFormat, "color-standard", yzVar.a);
            rw.a(mediaFormat, "color-range", yzVar.b);
            byte[] bArr = yzVar.d;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(leVar.i) && (pairA = rv.a(leVar)) != null) {
            rw.a(mediaFormat, Scopes.PROFILE, ((Integer) pairA.first).intValue());
        }
        mediaFormat.setInteger("max-width", aVar.a);
        mediaFormat.setInteger("max-height", aVar.b);
        rw.a(mediaFormat, "max-input-size", aVar.c);
        if (yw.a >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f != -1.0f) {
                mediaFormat.setFloat("operating-rate", f);
            }
        }
        if (z4) {
            z = true;
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        } else {
            z = true;
        }
        if (i2 != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", z);
            mediaFormat.setInteger("audio-session-id", i2);
        }
        if (this.q == null) {
            xu.b(b(rsVar));
            if (this.r == null) {
                this.r = zb.a(this.f, rsVar.g);
            }
            this.q = this.r;
        }
        mediaCodec.configure(mediaFormat, this.q, mediaCrypto, 0);
        if (yw.a < 23 || !this.M) {
            return;
        }
        this.b = new b(mediaCodec);
    }

    @Override // com.yandex.mobile.ads.impl.rt
    protected final int a(rs rsVar, le leVar, le leVar2) {
        if (!rsVar.a(leVar, leVar2, true) || leVar2.n > this.n.a || leVar2.o > this.n.b || b(rsVar, leVar2) > this.n.c) {
            return 0;
        }
        return leVar.a(leVar2) ? 3 : 2;
    }

    @Override // com.yandex.mobile.ads.impl.rt
    protected final void E() {
        try {
            super.E();
        } finally {
            this.z = 0;
        }
    }

    @Override // com.yandex.mobile.ads.impl.rt
    protected final boolean G() {
        try {
            return super.G();
        } finally {
            this.z = 0;
        }
    }

    @Override // com.yandex.mobile.ads.impl.rt
    protected final float a(float f, le[] leVarArr) {
        float fMax = -1.0f;
        for (le leVar : leVarArr) {
            float f2 = leVar.p;
            if (f2 != -1.0f) {
                fMax = Math.max(fMax, f2);
            }
        }
        if (fMax == -1.0f) {
            return -1.0f;
        }
        return fMax * f;
    }

    @Override // com.yandex.mobile.ads.impl.rt
    protected final void a(String str, long j, long j2) {
        this.h.a(str, j, j2);
        this.o = a(str);
        rs rsVar = (rs) xu.b(D());
        boolean z = false;
        if (yw.a >= 29 && MimeTypes.VIDEO_VP9.equals(rsVar.b)) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : rsVar.a()) {
                if (codecProfileLevel.profile == 16384) {
                    z = true;
                    break;
                }
            }
        }
        this.p = z;
    }

    @Override // com.yandex.mobile.ads.impl.rt
    protected final void a(lf lfVar) throws kz {
        super.a(lfVar);
        le leVar = lfVar.c;
        this.h.a(leVar);
        this.C = leVar.r;
        this.B = leVar.q;
    }

    @Override // com.yandex.mobile.ads.impl.rt
    protected final void a(ne neVar) {
        if (!this.M) {
            this.z++;
        }
        this.O = Math.max(neVar.d, this.O);
        if (yw.a >= 23 || !this.M) {
            return;
        }
        e(neVar.d);
    }

    @Override // com.yandex.mobile.ads.impl.rt
    protected final void a(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        int integer;
        int integer2;
        this.D = mediaFormat;
        boolean z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
        if (z) {
            integer = (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1;
        } else {
            integer = mediaFormat.getInteger("width");
        }
        if (z) {
            integer2 = (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1;
        } else {
            integer2 = mediaFormat.getInteger("height");
        }
        a(mediaCodec, integer, integer2);
    }

    @Override // com.yandex.mobile.ads.impl.rt
    protected final void b(ne neVar) throws kz {
        if (this.p) {
            ByteBuffer byteBuffer = (ByteBuffer) xu.b(neVar.e);
            if (byteBuffer.remaining() >= 7) {
                byte b2 = byteBuffer.get();
                short s = byteBuffer.getShort();
                short s2 = byteBuffer.getShort();
                byte b3 = byteBuffer.get();
                byte b4 = byteBuffer.get();
                byteBuffer.position(0);
                if (b2 == -75 && s == 60 && s2 == 1 && b3 == 4 && b4 == 0) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    MediaCodec mediaCodecC = C();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    mediaCodecC.setParameters(bundle);
                }
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.rt
    protected final boolean a(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z, boolean z2) throws kz {
        boolean z3;
        boolean z4;
        if (this.u == C.TIME_UNSET) {
            this.u = j;
        }
        if (z && !z2) {
            a(mediaCodec, i);
            return true;
        }
        long j4 = j3 - j;
        if (this.q == this.r) {
            if (!f(j4)) {
                return false;
            }
            a(mediaCodec, i);
            return true;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        long j5 = jElapsedRealtime - this.A;
        boolean z5 = d_() == 2;
        if (this.v != C.TIME_UNSET || j < this.P) {
            z3 = false;
        } else {
            if (this.t) {
                if (z5) {
                    if (f(j4) && j5 > 100000) {
                    }
                }
                z3 = false;
            }
            z3 = true;
        }
        if (z3) {
            long jNanoTime = System.nanoTime();
            if (yw.a >= 21) {
                a(mediaCodec, i, jNanoTime);
                return true;
            }
            b(mediaCodec, i);
            return true;
        }
        if (!z5 || j == this.u) {
            return false;
        }
        long jNanoTime2 = System.nanoTime();
        long jA = this.g.a(j3, ((j4 - (jElapsedRealtime - j2)) * 1000) + jNanoTime2);
        long j6 = (jA - jNanoTime2) / 1000;
        boolean z6 = this.v != C.TIME_UNSET;
        if (((j6 > (-500000L) ? 1 : (j6 == (-500000L) ? 0 : -1)) < 0) && !z2) {
            int iB = b(j);
            if (iB == 0) {
                z4 = false;
            } else {
                this.a.i++;
                int i3 = this.z + iB;
                if (z6) {
                    this.a.f += i3;
                } else {
                    b(i3);
                }
                F();
                z4 = true;
            }
            if (z4) {
                return false;
            }
        }
        if (f(j6) && !z2) {
            if (z6) {
                a(mediaCodec, i);
                return true;
            }
            yv.a("dropVideoBuffer");
            mediaCodec.releaseOutputBuffer(i, false);
            yv.a();
            b(1);
            return true;
        }
        if (yw.a >= 21) {
            if (j6 >= 50000) {
                return false;
            }
            a(mediaCodec, i, jA);
            return true;
        }
        if (j6 >= 30000) {
            return false;
        }
        if (j6 > 11000) {
            try {
                Thread.sleep((j6 - 10000) / 1000);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return false;
            }
        }
        b(mediaCodec, i);
        return true;
    }

    private void a(MediaCodec mediaCodec, int i, int i2) {
        this.E = i;
        this.F = i2;
        this.H = this.C;
        if (yw.a >= 21) {
            int i3 = this.B;
            if (i3 == 90 || i3 == 270) {
                int i4 = this.E;
                this.E = this.F;
                this.F = i4;
                this.H = 1.0f / this.H;
            }
        } else {
            this.G = this.B;
        }
        mediaCodec.setVideoScalingMode(this.s);
    }

    protected final void e(long j) {
        le leVarD = d(j);
        if (leVarD != null) {
            a(C(), leVarD.n, leVarD.o);
        }
        M();
        this.a.e++;
        K();
        c(j);
    }

    @Override // com.yandex.mobile.ads.impl.rt
    protected final void c(long j) {
        if (!this.M) {
            this.z--;
        }
        while (true) {
            int i = this.Q;
            if (i == 0 || j < this.m[0]) {
                return;
            }
            long[] jArr = this.l;
            this.P = jArr[0];
            int i2 = i - 1;
            this.Q = i2;
            System.arraycopy(jArr, 1, jArr, 0, i2);
            long[] jArr2 = this.m;
            System.arraycopy(jArr2, 1, jArr2, 0, this.Q);
            J();
        }
    }

    private void a(MediaCodec mediaCodec, int i) {
        yv.a("skipVideoBuffer");
        mediaCodec.releaseOutputBuffer(i, false);
        yv.a();
        this.a.f++;
    }

    private void b(int i) {
        this.a.g += i;
        this.x += i;
        this.y += i;
        this.a.h = Math.max(this.y, this.a.h);
        int i2 = this.j;
        if (i2 <= 0 || this.x < i2) {
            return;
        }
        O();
    }

    private void b(MediaCodec mediaCodec, int i) {
        M();
        yv.a("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i, true);
        yv.a();
        this.A = SystemClock.elapsedRealtime() * 1000;
        this.a.e++;
        this.y = 0;
        K();
    }

    private void a(MediaCodec mediaCodec, int i, long j) {
        M();
        yv.a("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i, j);
        yv.a();
        this.A = SystemClock.elapsedRealtime() * 1000;
        this.a.e++;
        this.y = 0;
        K();
    }

    private boolean b(rs rsVar) {
        if (yw.a < 23 || this.M || a(rsVar.a)) {
            return false;
        }
        return !rsVar.g || zb.a(this.f);
    }

    private void I() {
        this.v = this.i > 0 ? SystemClock.elapsedRealtime() + this.i : C.TIME_UNSET;
    }

    private void J() {
        MediaCodec mediaCodecC;
        this.t = false;
        if (yw.a < 23 || !this.M || (mediaCodecC = C()) == null) {
            return;
        }
        this.b = new b(mediaCodecC);
    }

    private void K() {
        if (this.t) {
            return;
        }
        this.t = true;
        this.h.a(this.q);
    }

    private void L() {
        this.I = -1;
        this.J = -1;
        this.L = -1.0f;
        this.K = -1;
    }

    private void M() {
        if (this.E == -1 && this.F == -1) {
            return;
        }
        if (this.I == this.E && this.J == this.F && this.K == this.G && this.L == this.H) {
            return;
        }
        this.h.a(this.E, this.F, this.G, this.H);
        this.I = this.E;
        this.J = this.F;
        this.K = this.G;
        this.L = this.H;
    }

    private void N() {
        if (this.I == -1 && this.J == -1) {
            return;
        }
        this.h.a(this.I, this.J, this.K, this.L);
    }

    private void O() {
        if (this.x > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.h.a(this.x, jElapsedRealtime - this.w);
            this.x = 0;
            this.w = jElapsedRealtime;
        }
    }

    private static Point a(rs rsVar, le leVar) {
        boolean z = leVar.o > leVar.n;
        int i = z ? leVar.o : leVar.n;
        int i2 = z ? leVar.n : leVar.o;
        float f = i2 / i;
        for (int i3 : c) {
            int i4 = (int) (i3 * f);
            if (i3 <= i || i4 <= i2) {
                break;
            }
            if (yw.a >= 21) {
                int i5 = z ? i4 : i3;
                if (!z) {
                    i3 = i4;
                }
                Point pointA = rsVar.a(i5, i3);
                if (rsVar.a(pointA.x, pointA.y, leVar.p)) {
                    return pointA;
                }
            } else {
                try {
                    int iA = yw.a(i3, 16) * 16;
                    int iA2 = yw.a(i4, 16) * 16;
                    if (iA * iA2 <= rv.b()) {
                        int i6 = z ? iA2 : iA;
                        if (!z) {
                            iA = iA2;
                        }
                        return new Point(i6, iA);
                    }
                } catch (rv.b unused) {
                }
            }
        }
        return null;
    }

    private static int b(rs rsVar, le leVar) {
        if (leVar.j != -1) {
            int size = leVar.k.size();
            int length = 0;
            for (int i = 0; i < size; i++) {
                length += leVar.k.get(i).length;
            }
            return leVar.j + length;
        }
        return a(rsVar, leVar.i, leVar.n, leVar.o);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x0050  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a0  */
    private static int a(rs rsVar, String str, int i, int i2) {
        byte b2;
        int iA;
        if (i == -1 || i2 == -1) {
            return -1;
        }
        int i3 = 4;
        switch (str) {
            case "video/3gpp":
                b2 = 0;
                break;
            case "video/hevc":
                b2 = 4;
                break;
            case "video/mp4v-es":
                b2 = 1;
                break;
            case "video/avc":
                b2 = 2;
                break;
            case "video/x-vnd.on2.vp8":
                b2 = 3;
                break;
            case "video/x-vnd.on2.vp9":
                b2 = 5;
                break;
            default:
                b2 = -1;
                break;
        }
        if (b2 == 0 || b2 == 1) {
            iA = i * i2;
            i3 = 2;
        } else if (b2 != 2) {
            if (b2 == 3) {
                iA = i * i2;
                i3 = 2;
            } else {
                if (b2 != 4 && b2 != 5) {
                    return -1;
                }
                iA = i * i2;
            }
        } else {
            if ("BRAVIA 4K 2015".equals(yw.d) || ("Amazon".equals(yw.c) && ("KFSOWI".equals(yw.d) || ("AFTS".equals(yw.d) && rsVar.g)))) {
                return -1;
            }
            iA = yw.a(i, 16) * yw.a(i2, 16) * 16 * 16;
            i3 = 2;
        }
        return (iA * 3) / (i3 * 2);
    }

    /* JADX WARN: Code duplicated, block: B:398:0x0612  */
    /* JADX WARN: Code duplicated, block: B:418:0x064c  */
    /* JADX WARN: Code duplicated, block: B:423:0x0654 A[Catch: all -> 0x065c, TryCatch #0 {, blocks: (B:7:0x000d, B:9:0x0011, B:11:0x001c, B:13:0x0022, B:15:0x002c, B:17:0x0030, B:18:0x0038, B:399:0x0613, B:402:0x0619, B:409:0x062f, B:412:0x0639, B:415:0x0642, B:401:0x0617, B:20:0x003d, B:23:0x0049, B:26:0x0055, B:29:0x0061, B:32:0x006b, B:35:0x0077, B:38:0x0083, B:41:0x008f, B:44:0x009b, B:47:0x00a7, B:50:0x00b3, B:53:0x00bf, B:56:0x00cb, B:59:0x00d7, B:62:0x00e3, B:65:0x00ef, B:68:0x00fb, B:71:0x0107, B:74:0x0113, B:77:0x011f, B:80:0x012b, B:83:0x0137, B:86:0x0143, B:89:0x014f, B:92:0x015b, B:95:0x0167, B:98:0x0173, B:101:0x017f, B:104:0x018b, B:107:0x0197, B:110:0x01a3, B:113:0x01af, B:116:0x01bb, B:119:0x01c7, B:122:0x01d3, B:125:0x01df, B:128:0x01eb, B:131:0x01f7, B:134:0x0202, B:137:0x020e, B:140:0x021a, B:143:0x0226, B:146:0x0232, B:149:0x023e, B:152:0x024a, B:155:0x0256, B:158:0x0262, B:161:0x026e, B:164:0x027a, B:167:0x0286, B:170:0x0292, B:173:0x029e, B:176:0x02aa, B:179:0x02b6, B:182:0x02c2, B:185:0x02cd, B:188:0x02d9, B:191:0x02e5, B:194:0x02f1, B:197:0x02fd, B:200:0x0309, B:203:0x0315, B:206:0x0321, B:209:0x032d, B:212:0x0339, B:215:0x0345, B:218:0x0350, B:221:0x035b, B:224:0x0366, B:227:0x0372, B:230:0x037e, B:233:0x038a, B:236:0x0396, B:239:0x03a2, B:242:0x03ae, B:245:0x03ba, B:248:0x03c6, B:251:0x03d2, B:254:0x03de, B:257:0x03ea, B:260:0x03f6, B:263:0x0402, B:266:0x040e, B:269:0x041a, B:272:0x0426, B:275:0x0432, B:278:0x043e, B:281:0x044a, B:284:0x0456, B:287:0x0462, B:290:0x046e, B:293:0x047a, B:296:0x0486, B:299:0x0492, B:302:0x049e, B:305:0x04aa, B:308:0x04b6, B:311:0x04c1, B:314:0x04cd, B:317:0x04d9, B:320:0x04e5, B:323:0x04f1, B:326:0x04fc, B:329:0x0507, B:332:0x0513, B:335:0x051f, B:338:0x052b, B:341:0x0537, B:344:0x0543, B:347:0x054f, B:350:0x055b, B:353:0x0567, B:356:0x0573, B:359:0x057f, B:362:0x058b, B:365:0x0597, B:368:0x05a3, B:371:0x05af, B:374:0x05ba, B:377:0x05c5, B:380:0x05d0, B:383:0x05db, B:386:0x05e6, B:389:0x05f1, B:392:0x05fc, B:395:0x0607, B:424:0x0656, B:423:0x0654, B:425:0x0658), top: B:431:0x000d }] */
    private static boolean a(String str) {
        byte b2 = 0;
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (zd.class) {
            if (!d) {
                if (!"dangal".equals(yw.b)) {
                    int i = yw.a;
                    byte b3 = Ascii.ESC;
                    if (i > 27 || !"HWEML".equals(yw.b)) {
                        if (yw.a < 27) {
                            String str2 = yw.b;
                            switch (str2.hashCode()) {
                                case -2144781245:
                                    if (!str2.equals("GIONEE_SWW1609")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 43;
                                    }
                                    break;
                                case -2144781185:
                                    if (!str2.equals("GIONEE_SWW1627")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 44;
                                    }
                                    break;
                                case -2144781160:
                                    if (!str2.equals("GIONEE_SWW1631")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 45;
                                    }
                                    break;
                                case -2097309513:
                                    if (!str2.equals("K50a40")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 63;
                                    }
                                    break;
                                case -2022874474:
                                    if (!str2.equals("CP8676_I02")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 19;
                                    }
                                    break;
                                case -1978993182:
                                    if (!str2.equals("NX541J")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 77;
                                    }
                                    break;
                                case -1978990237:
                                    if (!str2.equals("NX573J")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 78;
                                    }
                                    break;
                                case -1936688988:
                                    if (!str2.equals("PGN528")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 88;
                                    }
                                    break;
                                case -1936688066:
                                    if (!str2.equals("PGN610")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 89;
                                    }
                                    break;
                                case -1936688065:
                                    if (!str2.equals("PGN611")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 90;
                                    }
                                    break;
                                case -1931988508:
                                    if (!str2.equals("AquaPowerM")) {
                                        b3 = -1;
                                    } else {
                                        b3 = Ascii.VT;
                                    }
                                    break;
                                case -1696512866:
                                    if (!str2.equals("XT1663")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 123;
                                    }
                                    break;
                                case -1680025915:
                                    if (!str2.equals("ComioS1")) {
                                        b3 = -1;
                                    } else {
                                        b3 = Ascii.DC2;
                                    }
                                    break;
                                case -1615810839:
                                    if (!str2.equals("Phantom6")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 91;
                                    }
                                    break;
                                case -1554255044:
                                    if (!str2.equals("vernee_M5")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 116;
                                    }
                                    break;
                                case -1481772737:
                                    if (!str2.equals("panell_dl")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 84;
                                    }
                                    break;
                                case -1481772730:
                                    if (!str2.equals("panell_ds")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 85;
                                    }
                                    break;
                                case -1481772729:
                                    if (!str2.equals("panell_dt")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 86;
                                    }
                                    break;
                                case -1320080169:
                                    if (!str2.equals("GiONEE_GBL7319")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 41;
                                    }
                                    break;
                                case -1217592143:
                                    if (!str2.equals("BRAVIA_ATV2")) {
                                        b3 = -1;
                                    } else {
                                        b3 = Ascii.SI;
                                    }
                                    break;
                                case -1180384755:
                                    if (!str2.equals("iris60")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 59;
                                    }
                                    break;
                                case -1139198265:
                                    if (!str2.equals("Slate_Pro")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 104;
                                    }
                                    break;
                                case -1052835013:
                                    if (!str2.equals("namath")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 75;
                                    }
                                    break;
                                case -993250464:
                                    if (!str2.equals("A10-70F")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 3;
                                    }
                                    break;
                                case -993250458:
                                    if (!str2.equals("A10-70L")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 4;
                                    }
                                    break;
                                case -965403638:
                                    if (!str2.equals("s905x018")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 106;
                                    }
                                    break;
                                case -958336948:
                                    if (!str2.equals("ELUGA_Ray_X")) {
                                        b3 = -1;
                                    } else {
                                        b3 = Ascii.GS;
                                    }
                                    break;
                                case -879245230:
                                    if (!str2.equals("tcl_eu")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 112;
                                    }
                                    break;
                                case -842500323:
                                    if (!str2.equals("nicklaus_f")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 76;
                                    }
                                    break;
                                case -821392978:
                                    if (!str2.equals("A7000-a")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 7;
                                    }
                                    break;
                                case -797483286:
                                    if (!str2.equals("SVP-DTV15")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 105;
                                    }
                                    break;
                                case -794946968:
                                    if (!str2.equals("watson")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 117;
                                    }
                                    break;
                                case -788334647:
                                    if (!str2.equals("whyred")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 118;
                                    }
                                    break;
                                case -782144577:
                                    if (!str2.equals("OnePlus5T")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 79;
                                    }
                                    break;
                                case -575125681:
                                    if (!str2.equals("GiONEE_CBL7513")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 40;
                                    }
                                    break;
                                case -521118391:
                                    if (!str2.equals("GIONEE_GBL7360")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 42;
                                    }
                                    break;
                                case -430914369:
                                    if (!str2.equals("Pixi4-7_3G")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 92;
                                    }
                                    break;
                                case -290434366:
                                    if (!str2.equals("taido_row")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 107;
                                    }
                                    break;
                                case -282781963:
                                    if (!str2.equals("BLACK-1X")) {
                                        b3 = -1;
                                    } else {
                                        b3 = Ascii.SO;
                                    }
                                    break;
                                case -277133239:
                                    if (!str2.equals("Z12_PRO")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 124;
                                    }
                                    break;
                                case -173639913:
                                    if (!str2.equals("ELUGA_A3_Pro")) {
                                        b3 = -1;
                                    } else {
                                        b3 = Ascii.SUB;
                                    }
                                    break;
                                case -56598463:
                                    if (!str2.equals("woods_fn")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 120;
                                    }
                                    break;
                                case 2126:
                                    if (!str2.equals("C1")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 17;
                                    }
                                    break;
                                case 2564:
                                    if (!str2.equals("Q5")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 100;
                                    }
                                    break;
                                case 2715:
                                    if (!str2.equals("V1")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 113;
                                    }
                                    break;
                                case 2719:
                                    if (!str2.equals("V5")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 115;
                                    }
                                    break;
                                case 3483:
                                    if (!str2.equals("mh")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 72;
                                    }
                                    break;
                                case 73405:
                                    if (!str2.equals("JGZ")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 62;
                                    }
                                    break;
                                case 75739:
                                    if (!str2.equals("M5c")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 68;
                                    }
                                    break;
                                case 76779:
                                    if (!str2.equals("MX6")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 74;
                                    }
                                    break;
                                case 78669:
                                    if (!str2.equals("P85")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 82;
                                    }
                                    break;
                                case 79305:
                                    if (!str2.equals("PLE")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 94;
                                    }
                                    break;
                                case 80618:
                                    if (!str2.equals("QX1")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 102;
                                    }
                                    break;
                                case 88274:
                                    if (!str2.equals("Z80")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 125;
                                    }
                                    break;
                                case 98846:
                                    if (!str2.equals("cv1")) {
                                        b3 = -1;
                                    } else {
                                        b3 = Ascii.SYN;
                                    }
                                    break;
                                case 98848:
                                    if (!str2.equals("cv3")) {
                                        b3 = -1;
                                    } else {
                                        b3 = Ascii.ETB;
                                    }
                                    break;
                                case 99329:
                                    if (!str2.equals("deb")) {
                                        b3 = -1;
                                    } else {
                                        b3 = Ascii.CAN;
                                    }
                                    break;
                                case 101481:
                                    if (!str2.equals("flo")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 38;
                                    }
                                    break;
                                case 1513190:
                                    if (!str2.equals("1601")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 0;
                                    }
                                    break;
                                case 1514184:
                                    if (!str2.equals("1713")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 1;
                                    }
                                    break;
                                case 1514185:
                                    if (!str2.equals("1714")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 2;
                                    }
                                    break;
                                case 2436959:
                                    if (!str2.equals("P681")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 81;
                                    }
                                    break;
                                case 2463773:
                                    if (!str2.equals("Q350")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 96;
                                    }
                                    break;
                                case 2464648:
                                    if (!str2.equals("Q427")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 98;
                                    }
                                    break;
                                case 2689555:
                                    if (!str2.equals("XE2X")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 122;
                                    }
                                    break;
                                case 3154429:
                                    if (!str2.equals("fugu")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 39;
                                    }
                                    break;
                                case 3284551:
                                    if (!str2.equals("kate")) {
                                        b3 = -1;
                                    } else {
                                        b3 = SignedBytes.MAX_POWER_OF_TWO;
                                    }
                                    break;
                                case 3351335:
                                    if (!str2.equals("mido")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 73;
                                    }
                                    break;
                                case 3386211:
                                    if (!str2.equals("p212")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 80;
                                    }
                                    break;
                                case 41325051:
                                    if (!str2.equals("MEIZU_M5")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 71;
                                    }
                                    break;
                                case 55178625:
                                    if (!str2.equals("Aura_Note_2")) {
                                        b3 = -1;
                                    } else {
                                        b3 = Ascii.CR;
                                    }
                                    break;
                                case 61542055:
                                    if (!str2.equals("A1601")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 5;
                                    }
                                    break;
                                case 65355429:
                                    if (!str2.equals("E5643")) {
                                        b3 = -1;
                                    } else {
                                        b3 = Ascii.EM;
                                    }
                                    break;
                                case 66214468:
                                    if (!str2.equals("F3111")) {
                                        b3 = -1;
                                    } else {
                                        b3 = Ascii.US;
                                    }
                                    break;
                                case 66214470:
                                    if (!str2.equals("F3113")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 32;
                                    }
                                    break;
                                case 66214473:
                                    if (!str2.equals("F3116")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 33;
                                    }
                                    break;
                                case 66215429:
                                    if (!str2.equals("F3211")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 34;
                                    }
                                    break;
                                case 66215431:
                                    if (!str2.equals("F3213")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 35;
                                    }
                                    break;
                                case 66215433:
                                    if (!str2.equals("F3215")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 36;
                                    }
                                    break;
                                case 66216390:
                                    if (!str2.equals("F3311")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 37;
                                    }
                                    break;
                                case 76402249:
                                    if (!str2.equals("PRO7S")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 95;
                                    }
                                    break;
                                case 76404105:
                                    if (!str2.equals("Q4260")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 97;
                                    }
                                    break;
                                case 76404911:
                                    if (!str2.equals("Q4310")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 99;
                                    }
                                    break;
                                case 80963634:
                                    if (!str2.equals("V23GB")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 114;
                                    }
                                    break;
                                case 82882791:
                                    if (!str2.equals("X3_HK")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 121;
                                    }
                                    break;
                                case 98715550:
                                    if (!str2.equals("i9031")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 56;
                                    }
                                    break;
                                case 101370885:
                                    if (!str2.equals("l5460")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 65;
                                    }
                                    break;
                                case 102844228:
                                    if (!str2.equals("le_x6")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 66;
                                    }
                                    break;
                                case 165221241:
                                    if (!str2.equals("A2016a40")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 6;
                                    }
                                    break;
                                case 182191441:
                                    if (!str2.equals("CPY83_I00")) {
                                        b3 = -1;
                                    } else {
                                        b3 = Ascii.NAK;
                                    }
                                    break;
                                case 245388979:
                                    if (!str2.equals("marino_f")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 70;
                                    }
                                    break;
                                case 287431619:
                                    if (!str2.equals("griffin")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 49;
                                    }
                                    break;
                                case 307593612:
                                    if (!str2.equals("A7010a48")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 9;
                                    }
                                    break;
                                case 308517133:
                                    if (!str2.equals("A7020a48")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 10;
                                    }
                                    break;
                                case 316215098:
                                    if (!str2.equals("TB3-730F")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 108;
                                    }
                                    break;
                                case 316215116:
                                    if (!str2.equals("TB3-730X")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 109;
                                    }
                                    break;
                                case 316246811:
                                    if (!str2.equals("TB3-850F")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 110;
                                    }
                                    break;
                                case 316246818:
                                    if (!str2.equals("TB3-850M")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 111;
                                    }
                                    break;
                                case 407160593:
                                    if (!str2.equals("Pixi5-10_4G")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 93;
                                    }
                                    break;
                                case 507412548:
                                    if (!str2.equals("QM16XE_U")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 101;
                                    }
                                    break;
                                case 793982701:
                                    if (!str2.equals("GIONEE_WBL5708")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 46;
                                    }
                                    break;
                                case 794038622:
                                    if (!str2.equals("GIONEE_WBL7365")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 47;
                                    }
                                    break;
                                case 794040393:
                                    if (!str2.equals("GIONEE_WBL7519")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 48;
                                    }
                                    break;
                                case 835649806:
                                    if (!str2.equals("manning")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 69;
                                    }
                                    break;
                                case 917340916:
                                    if (!str2.equals("A7000plus")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 8;
                                    }
                                    break;
                                case 958008161:
                                    if (!str2.equals("j2xlteins")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 61;
                                    }
                                    break;
                                case 1060579533:
                                    if (!str2.equals("panell_d")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 83;
                                    }
                                    break;
                                case 1150207623:
                                    if (!str2.equals("LS-5017")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 67;
                                    }
                                    break;
                                case 1176899427:
                                    if (!str2.equals("itel_S41")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 60;
                                    }
                                    break;
                                case 1280332038:
                                    if (!str2.equals("hwALE-H")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 51;
                                    }
                                    break;
                                case 1306947716:
                                    if (!str2.equals("EverStar_S")) {
                                        b3 = -1;
                                    } else {
                                        b3 = Ascii.RS;
                                    }
                                    break;
                                case 1349174697:
                                    if (!str2.equals("htc_e56ml_dtul")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 50;
                                    }
                                    break;
                                case 1522194893:
                                    if (!str2.equals("woods_f")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 119;
                                    }
                                    break;
                                case 1691543273:
                                    if (!str2.equals("CPH1609")) {
                                        b3 = -1;
                                    } else {
                                        b3 = Ascii.DC4;
                                    }
                                    break;
                                case 1709443163:
                                    if (!str2.equals("iball8735_9806")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 57;
                                    }
                                    break;
                                case 1865889110:
                                    if (!str2.equals("santoni")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 103;
                                    }
                                    break;
                                case 1906253259:
                                    if (!str2.equals("PB2-670M")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 87;
                                    }
                                    break;
                                case 1977196784:
                                    if (!str2.equals("Infinix-X572")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 58;
                                    }
                                    break;
                                case 2006372676:
                                    if (!str2.equals("BRAVIA_ATV3_4K")) {
                                        b3 = -1;
                                    } else {
                                        b3 = Ascii.DLE;
                                    }
                                    break;
                                case 2029784656:
                                    if (!str2.equals("HWBLN-H")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 52;
                                    }
                                    break;
                                case 2030379515:
                                    if (!str2.equals("HWCAM-H")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 53;
                                    }
                                    break;
                                case 2033393791:
                                    if (!str2.equals("ASUS_X00AD_2")) {
                                        b3 = -1;
                                    } else {
                                        b3 = Ascii.FF;
                                    }
                                    break;
                                case 2047190025:
                                    if (!str2.equals("ELUGA_Note")) {
                                        b3 = -1;
                                    }
                                    break;
                                case 2047252157:
                                    if (!str2.equals("ELUGA_Prim")) {
                                        b3 = -1;
                                    } else {
                                        b3 = Ascii.FS;
                                    }
                                    break;
                                case 2048319463:
                                    if (!str2.equals("HWVNS-H")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 54;
                                    }
                                    break;
                                case 2048855701:
                                    if (!str2.equals("HWWAS-H")) {
                                        b3 = -1;
                                    } else {
                                        b3 = 55;
                                    }
                                    break;
                                default:
                                    b3 = -1;
                                    break;
                            }
                            switch (b3) {
                                case 0:
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 13:
                                case 14:
                                case 15:
                                case 16:
                                case 17:
                                case 18:
                                case 19:
                                case 20:
                                case 21:
                                case 22:
                                case 23:
                                case 24:
                                case 25:
                                case 26:
                                case 27:
                                case 28:
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                case 33:
                                case 34:
                                case 35:
                                case 36:
                                case 37:
                                case 38:
                                case 39:
                                case 40:
                                case 41:
                                case 42:
                                case 43:
                                case 44:
                                case 45:
                                case 46:
                                case 47:
                                case 48:
                                case 49:
                                case 50:
                                case 51:
                                case 52:
                                case 53:
                                case 54:
                                case 55:
                                case 56:
                                case 57:
                                case 58:
                                case 59:
                                case 60:
                                case 61:
                                case 62:
                                case 63:
                                case 64:
                                case 65:
                                case 66:
                                case 67:
                                case 68:
                                case 69:
                                case 70:
                                case 71:
                                case 72:
                                case 73:
                                case 74:
                                case 75:
                                case 76:
                                case 77:
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                case 83:
                                case 84:
                                case 85:
                                case 86:
                                case 87:
                                case 88:
                                case 89:
                                case 90:
                                case 91:
                                case 92:
                                case 93:
                                case 94:
                                case 95:
                                case 96:
                                case 97:
                                case 98:
                                case 99:
                                case 100:
                                case 101:
                                case 102:
                                case 103:
                                case 104:
                                case 105:
                                case 106:
                                case 107:
                                case 108:
                                case 109:
                                case 110:
                                case 111:
                                case 112:
                                case 113:
                                case 114:
                                case 115:
                                case 116:
                                case 117:
                                case 118:
                                case 119:
                                case 120:
                                case 121:
                                case 122:
                                case 123:
                                case 124:
                                case 125:
                                    e = true;
                                    break;
                            }
                            String str3 = yw.d;
                            int iHashCode = str3.hashCode();
                            if (iHashCode != -594534941) {
                                if (iHashCode != 2006354) {
                                    if (iHashCode == 2006367 && str3.equals("AFTN")) {
                                        b2 = 1;
                                    } else {
                                        b2 = -1;
                                    }
                                } else if (!str3.equals("AFTA")) {
                                    b2 = -1;
                                }
                            } else if (str3.equals("JSN-L21")) {
                                b2 = 2;
                            } else {
                                b2 = -1;
                            }
                            if (b2 == 0 || b2 == 1 || b2 == 2) {
                                e = true;
                            }
                        }
                    } else {
                        e = true;
                    }
                } else {
                    e = true;
                }
                d = true;
            }
        }
        return e;
    }

    protected static final class a {
        public final int a;
        public final int b;
        public final int c;

        public a(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }
    }

    private final class b implements MediaCodec.OnFrameRenderedListener, Handler.Callback {
        private final Handler b;

        public b(MediaCodec mediaCodec) {
            Handler handler = new Handler(this);
            this.b = handler;
            mediaCodec.setOnFrameRenderedListener(this, handler);
        }

        @Override // android.media.MediaCodec.OnFrameRenderedListener
        public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
            if (yw.a < 30) {
                this.b.sendMessageAtFrontOfQueue(Message.obtain(this.b, 0, (int) (j >> 32), (int) j));
            } else {
                a(j);
            }
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            a(yw.b(message.arg1, message.arg2));
            return true;
        }

        private void a(long j) {
            if (this != zd.this.b) {
                return;
            }
            if (j != Long.MAX_VALUE) {
                zd.this.e(j);
            } else {
                zd.this.H();
            }
        }
    }
}
