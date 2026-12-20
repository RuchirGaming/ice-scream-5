package com.yandex.mobile.ads.impl;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.ConditionVariable;
import android.os.SystemClock;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.audio.Ac4Util;
import com.google.android.exoplayer2.audio.DtsUtil;
import com.ironsource.sdk.constants.Constants;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class mn implements mh {
    public static boolean a = false;
    public static boolean b = false;
    private long A;
    private long B;
    private int C;
    private int D;
    private long E;
    private float F;
    private mf[] G;
    private ByteBuffer[] H;
    private ByteBuffer I;
    private ByteBuffer J;
    private byte[] K;
    private int L;
    private int M;
    private boolean N;
    private boolean O;
    private boolean P;
    private int Q;
    private mk R;
    private boolean S;
    private long T;
    private final md c;
    private final a d;
    private final boolean e;
    private final mm f;
    private final mv g;
    private final mf[] h;
    private final mf[] i;
    private final ConditionVariable j;
    private final mj k;
    private final ArrayDeque<e> l;
    private mh.c m;
    private AudioTrack n;
    private b o;
    private b p;
    private AudioTrack q;
    private mc r;
    private lm s;
    private lm t;
    private long u;
    private long v;
    private ByteBuffer w;
    private int x;
    private long y;
    private long z;

    public interface a {
        long a(long j);

        lm a(lm lmVar);

        mf[] a();

        long b();
    }

    public static final class d extends RuntimeException {
        /* synthetic */ d(String str, byte b) {
            this(str);
        }

        private d(String str) {
            super(str);
        }
    }

    public static class c implements a {
        private final mf[] a;
        private final ms b;
        private final mu c;

        public c(mf... mfVarArr) {
            this(mfVarArr, new ms(), new mu());
        }

        private c(mf[] mfVarArr, ms msVar, mu muVar) {
            mf[] mfVarArr2 = new mf[mfVarArr.length + 2];
            this.a = mfVarArr2;
            System.arraycopy(mfVarArr, 0, mfVarArr2, 0, mfVarArr.length);
            this.b = msVar;
            this.c = muVar;
            mf[] mfVarArr3 = this.a;
            mfVarArr3[mfVarArr.length] = msVar;
            mfVarArr3[mfVarArr.length + 1] = muVar;
        }

        @Override // com.yandex.mobile.ads.impl.mn.a
        public final mf[] a() {
            return this.a;
        }

        @Override // com.yandex.mobile.ads.impl.mn.a
        public final lm a(lm lmVar) {
            this.b.a(lmVar.d);
            return new lm(this.c.a(lmVar.b), this.c.b(lmVar.c), lmVar.d);
        }

        @Override // com.yandex.mobile.ads.impl.mn.a
        public final long a(long j) {
            return this.c.a(j);
        }

        @Override // com.yandex.mobile.ads.impl.mn.a
        public final long b() {
            return this.b.k();
        }
    }

    public mn(md mdVar, mf[] mfVarArr) {
        this(mdVar, mfVarArr, (byte) 0);
    }

    private mn(md mdVar, mf[] mfVarArr, byte b2) {
        this(mdVar, new c(mfVarArr));
    }

    private mn(md mdVar, a aVar) {
        this.c = mdVar;
        this.d = (a) xu.b(aVar);
        this.e = false;
        this.j = new ConditionVariable(true);
        this.k = new mj(new f(this, (byte) 0));
        this.f = new mm();
        this.g = new mv();
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new mr(), this.f, this.g);
        Collections.addAll(arrayList, aVar.a());
        this.h = (mf[]) arrayList.toArray(new mf[0]);
        this.i = new mf[]{new mp()};
        this.F = 1.0f;
        this.D = 0;
        this.r = mc.a;
        this.Q = 0;
        this.R = new mk();
        this.t = lm.a;
        this.M = -1;
        this.G = new mf[0];
        this.H = new ByteBuffer[0];
        this.l = new ArrayDeque<>();
    }

    @Override // com.yandex.mobile.ads.impl.mh
    public final void a(mh.c cVar) {
        this.m = cVar;
    }

    @Override // com.yandex.mobile.ads.impl.mh
    public final boolean a(int i, int i2) {
        if (yw.c(i2)) {
            return i2 != 4 || yw.a >= 21;
        }
        md mdVar = this.c;
        return mdVar != null && mdVar.a(i2) && (i == -1 || i <= this.c.a());
    }

    @Override // com.yandex.mobile.ads.impl.mh
    public final long a(boolean z) {
        long j;
        long jA;
        long j2;
        if (!p() || this.D == 0) {
            return Long.MIN_VALUE;
        }
        long jMin = Math.min(this.k.a(z), this.p.a(r()));
        long j3 = this.E;
        e eVarRemove = null;
        while (!this.l.isEmpty() && jMin >= this.l.getFirst().c) {
            eVarRemove = this.l.remove();
        }
        if (eVarRemove != null) {
            this.t = eVarRemove.a;
            this.v = eVarRemove.c;
            this.u = eVarRemove.b - this.E;
        }
        if (this.t.b == 1.0f) {
            j2 = (jMin + this.u) - this.v;
        } else {
            if (this.l.isEmpty()) {
                j = this.u;
                jA = this.d.a(jMin - this.v);
            } else {
                j = this.u;
                jA = yw.a(jMin - this.v, this.t.b);
            }
            j2 = jA + j;
        }
        return j3 + j2 + this.p.a(this.d.b());
    }

    /* JADX WARN: Code duplicated, block: B:47:0x009b  */
    @Override // com.yandex.mobile.ads.impl.mh
    public final void a(int i, int i2, int i3, int[] iArr, int i4, int i5) throws mh.a {
        int[] iArr2;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z = false;
        if (yw.a < 21 && i2 == 8 && iArr == null) {
            iArr2 = new int[6];
            for (int i10 = 0; i10 < 6; i10++) {
                iArr2[i10] = i10;
            }
        } else {
            iArr2 = iArr;
        }
        boolean zC = yw.c(i);
        boolean z2 = this.e && a(i2, 4) && yw.d(i);
        mf[] mfVarArr = z2 ? this.i : this.h;
        if (zC) {
            this.g.a(i4, i5);
            this.f.a(iArr2);
            mf.a aVar = new mf.a(i3, i2, i);
            for (mf mfVar : mfVarArr) {
                try {
                    mf.a aVarA = mfVar.a(aVar);
                    if (mfVar.a()) {
                        aVar = aVarA;
                    }
                } catch (mf.b e2) {
                    throw new mh.a(e2);
                }
            }
            i8 = aVar.b;
            i6 = aVar.c;
            i7 = aVar.d;
        } else {
            i6 = i2;
            i7 = i;
            i8 = i3;
        }
        if (yw.a > 28 || zC) {
            i9 = i6;
        } else if (i6 == 7) {
            i9 = 8;
        } else if (i6 == 3 || i6 == 4 || i6 == 5) {
            i9 = 6;
        } else {
            i9 = i6;
        }
        if (yw.a <= 26 && "fugu".equals(yw.b) && !zC && i9 == 1) {
            i9 = 2;
        }
        int iE = yw.e(i9);
        if (iE == 0) {
            throw new mh.a("Unsupported channel count: ".concat(String.valueOf(i6)));
        }
        int iC = zC ? yw.c(i, i2) : -1;
        int iC2 = zC ? yw.c(i7, i6) : -1;
        if (zC && !z2) {
            z = true;
        }
        b bVar = new b(zC, iC, i3, iC2, i8, iE, i7, zC, z, mfVarArr);
        if (p()) {
            this.o = bVar;
        } else {
            this.p = bVar;
        }
    }

    private void k() {
        mf[] mfVarArr = this.p.k;
        ArrayList arrayList = new ArrayList();
        for (mf mfVar : mfVarArr) {
            if (mfVar.a()) {
                arrayList.add(mfVar);
            } else {
                mfVar.e();
            }
        }
        int size = arrayList.size();
        this.G = (mf[]) arrayList.toArray(new mf[size]);
        this.H = new ByteBuffer[size];
        l();
    }

    private void l() {
        int i = 0;
        while (true) {
            mf[] mfVarArr = this.G;
            if (i >= mfVarArr.length) {
                return;
            }
            mf mfVar = mfVarArr[i];
            mfVar.e();
            this.H[i] = mfVar.c();
            i++;
        }
    }

    @Override // com.yandex.mobile.ads.impl.mh
    public final void a() {
        this.P = true;
        if (p()) {
            this.k.a();
            this.q.play();
        }
    }

    @Override // com.yandex.mobile.ads.impl.mh
    public final void b() {
        if (this.D == 1) {
            this.D = 2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:76:0x0144  */
    @Override // com.yandex.mobile.ads.impl.mh
    public final boolean a(ByteBuffer byteBuffer, long j) throws mh.d, mh.b {
        int iA;
        ByteBuffer byteBuffer2 = this.I;
        xu.a(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.o != null) {
            if (!m()) {
                return false;
            }
            b bVar = this.o;
            b bVar2 = this.p;
            if (!(bVar2.g == bVar.g && bVar2.e == bVar.e && bVar2.f == bVar.f)) {
                s();
                if (e()) {
                    return false;
                }
                i();
            } else {
                this.p = this.o;
                this.o = null;
            }
            a(this.t, j);
        }
        if (!p()) {
            this.j.block();
            AudioTrack audioTrackA = ((b) xu.b(this.p)).a(this.S, this.r, this.Q);
            this.q = audioTrackA;
            int audioSessionId = audioTrackA.getAudioSessionId();
            if (a && yw.a < 21) {
                AudioTrack audioTrack = this.n;
                if (audioTrack != null && audioSessionId != audioTrack.getAudioSessionId()) {
                    o();
                }
                if (this.n == null) {
                    this.n = new AudioTrack(3, 4000, 4, 2, 2, 0, audioSessionId);
                }
            }
            if (this.Q != audioSessionId) {
                this.Q = audioSessionId;
                mh.c cVar = this.m;
                if (cVar != null) {
                    cVar.a(audioSessionId);
                }
            }
            a(this.t, j);
            this.k.a(this.q, this.p.g, this.p.d, this.p.h);
            n();
            if (this.R.a != 0) {
                this.q.attachAuxEffect(this.R.a);
                this.q.setAuxEffectSendLevel(this.R.b);
            }
            if (this.P) {
                a();
            }
        }
        if (!this.k.a(r())) {
            return false;
        }
        if (this.I == null) {
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            if (!this.p.a && this.C == 0) {
                int i = this.p.g;
                if (i == 14) {
                    int iB = ma.b(byteBuffer);
                    iA = iB == -1 ? 0 : ma.a(byteBuffer, iB) * 16;
                } else if (i == 17) {
                    iA = mb.a(byteBuffer);
                } else if (i != 18) {
                    switch (i) {
                        case 5:
                        case 6:
                            iA = ma.a(byteBuffer);
                            break;
                        case 7:
                        case 8:
                            iA = mo.a(byteBuffer);
                            break;
                        case 9:
                            iA = ol.b(byteBuffer.get(byteBuffer.position()));
                            break;
                        default:
                            throw new IllegalStateException("Unexpected audio encoding: ".concat(String.valueOf(i)));
                    }
                } else {
                    iA = ma.a(byteBuffer);
                }
                this.C = iA;
                if (iA == 0) {
                    return true;
                }
            }
            if (this.s != null) {
                if (!m()) {
                    return false;
                }
                lm lmVar = this.s;
                this.s = null;
                a(lmVar, j);
            }
            if (this.D == 0) {
                this.E = Math.max(0L, j);
                this.D = 1;
            } else {
                long jQ = this.E + (((q() - this.g.l()) * 1000000) / ((long) this.p.c));
                if (this.D == 1 && Math.abs(jQ - j) > 200000) {
                    ye.d("AudioTrack", "Discontinuity detected [expected " + jQ + ", got " + j + Constants.RequestParameters.RIGHT_BRACKETS);
                    this.D = 2;
                }
                if (this.D == 2) {
                    long j2 = j - jQ;
                    this.E += j2;
                    this.D = 1;
                    mh.c cVar2 = this.m;
                    if (cVar2 != null && j2 != 0) {
                        cVar2.a();
                    }
                }
            }
            if (this.p.a) {
                this.y += (long) byteBuffer.remaining();
            } else {
                this.z += (long) this.C;
            }
            this.I = byteBuffer;
        }
        if (this.p.i) {
            a(j);
        } else {
            b(this.I, j);
        }
        if (!this.I.hasRemaining()) {
            this.I = null;
            return true;
        }
        if (!this.k.c(r())) {
            return false;
        }
        ye.c("AudioTrack", "Resetting stalled audio track");
        i();
        return true;
    }

    private void a(long j) throws mh.d {
        ByteBuffer byteBuffer;
        int length = this.G.length;
        int i = length;
        while (i >= 0) {
            if (i > 0) {
                byteBuffer = this.H[i - 1];
            } else {
                byteBuffer = this.I;
                if (byteBuffer == null) {
                    byteBuffer = mf.a;
                }
            }
            if (i == length) {
                b(byteBuffer, j);
            } else {
                mf mfVar = this.G[i];
                mfVar.a(byteBuffer);
                ByteBuffer byteBufferC = mfVar.c();
                this.H[i] = byteBufferC;
                if (byteBufferC.hasRemaining()) {
                    i++;
                }
            }
            if (byteBuffer.hasRemaining()) {
                return;
            } else {
                i--;
            }
        }
    }

    private void b(ByteBuffer byteBuffer, long j) throws mh.d {
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer2 = this.J;
            int iWrite = 0;
            if (byteBuffer2 != null) {
                xu.a(byteBuffer2 == byteBuffer);
            } else {
                this.J = byteBuffer;
                if (yw.a < 21) {
                    int iRemaining = byteBuffer.remaining();
                    byte[] bArr = this.K;
                    if (bArr == null || bArr.length < iRemaining) {
                        this.K = new byte[iRemaining];
                    }
                    int iPosition = byteBuffer.position();
                    byteBuffer.get(this.K, 0, iRemaining);
                    byteBuffer.position(iPosition);
                    this.L = 0;
                }
            }
            int iRemaining2 = byteBuffer.remaining();
            if (yw.a < 21) {
                int iB = this.k.b(this.A);
                if (iB > 0) {
                    iWrite = this.q.write(this.K, this.L, Math.min(iRemaining2, iB));
                    if (iWrite > 0) {
                        this.L += iWrite;
                        byteBuffer.position(byteBuffer.position() + iWrite);
                    }
                }
            } else if (this.S) {
                xu.b(j != C.TIME_UNSET);
                iWrite = a(this.q, byteBuffer, iRemaining2, j);
            } else {
                iWrite = this.q.write(byteBuffer, iRemaining2, 1);
            }
            this.T = SystemClock.elapsedRealtime();
            if (iWrite < 0) {
                throw new mh.d(iWrite);
            }
            if (this.p.a) {
                this.A += (long) iWrite;
            }
            if (iWrite == iRemaining2) {
                if (!this.p.a) {
                    this.B += (long) this.C;
                }
                this.J = null;
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.mh
    public final void c() throws mh.d {
        if (!this.N && p() && m()) {
            s();
            this.N = true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    /* JADX WARN: Code duplicated, block: B:15:0x0027  */
    /* JADX WARN: Code duplicated, block: B:18:0x0033 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0034  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0034 -> B:9:0x0014). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private boolean m() throws com.yandex.mobile.ads.impl.mh.d {
        /*
            r9 = this;
            int r0 = r9.M
            r1 = -1
            r2 = 1
            r3 = 0
            if (r0 != r1) goto L16
            com.yandex.mobile.ads.impl.mn$b r0 = r9.p
            boolean r0 = r0.i
            if (r0 == 0) goto Lf
            r0 = 0
            goto L12
        Lf:
            com.yandex.mobile.ads.impl.mf[] r0 = r9.G
            int r0 = r0.length
        L12:
            r9.M = r0
        L14:
            r0 = 1
            goto L17
        L16:
            r0 = 0
        L17:
            int r4 = r9.M
            com.yandex.mobile.ads.impl.mf[] r5 = r9.G
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L3a
            r4 = r5[r4]
            if (r0 == 0) goto L2a
            r4.b()
        L2a:
            r9.a(r7)
            boolean r0 = r4.d()
            if (r0 != 0) goto L34
            return r3
        L34:
            int r0 = r9.M
            int r0 = r0 + r2
            r9.M = r0
            goto L14
        L3a:
            java.nio.ByteBuffer r0 = r9.J
            if (r0 == 0) goto L46
            r9.b(r0, r7)
            java.nio.ByteBuffer r0 = r9.J
            if (r0 == 0) goto L46
            return r3
        L46:
            r9.M = r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.mobile.ads.impl.mn.m():boolean");
    }

    @Override // com.yandex.mobile.ads.impl.mh
    public final boolean d() {
        if (p()) {
            return this.N && !e();
        }
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.mh
    public final boolean e() {
        return p() && this.k.e(r());
    }

    @Override // com.yandex.mobile.ads.impl.mh
    public final void a(lm lmVar) {
        b bVar = this.p;
        if (bVar != null && !bVar.j) {
            this.t = lm.a;
        } else {
            if (lmVar.equals(f())) {
                return;
            }
            if (p()) {
                this.s = lmVar;
            } else {
                this.t = lmVar;
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.mh
    public final lm f() {
        lm lmVar = this.s;
        if (lmVar != null) {
            return lmVar;
        }
        return !this.l.isEmpty() ? this.l.getLast().a : this.t;
    }

    @Override // com.yandex.mobile.ads.impl.mh
    public final void a(mc mcVar) {
        if (this.r.equals(mcVar)) {
            return;
        }
        this.r = mcVar;
        if (this.S) {
            return;
        }
        i();
        this.Q = 0;
    }

    @Override // com.yandex.mobile.ads.impl.mh
    public final void a(mk mkVar) {
        if (this.R.equals(mkVar)) {
            return;
        }
        int i = mkVar.a;
        float f2 = mkVar.b;
        if (this.q != null) {
            if (this.R.a != i) {
                this.q.attachAuxEffect(i);
            }
            if (i != 0) {
                this.q.setAuxEffectSendLevel(f2);
            }
        }
        this.R = mkVar;
    }

    @Override // com.yandex.mobile.ads.impl.mh
    public final void a(int i) {
        xu.b(yw.a >= 21);
        if (this.S && this.Q == i) {
            return;
        }
        this.S = true;
        this.Q = i;
        i();
    }

    @Override // com.yandex.mobile.ads.impl.mh
    public final void g() {
        if (this.S) {
            this.S = false;
            this.Q = 0;
            i();
        }
    }

    @Override // com.yandex.mobile.ads.impl.mh
    public final void a(float f2) {
        if (this.F != f2) {
            this.F = f2;
            n();
        }
    }

    private void n() {
        if (p()) {
            if (yw.a < 21) {
                AudioTrack audioTrack = this.q;
                float f2 = this.F;
                audioTrack.setStereoVolume(f2, f2);
                return;
            }
            this.q.setVolume(this.F);
        }
    }

    @Override // com.yandex.mobile.ads.impl.mh
    public final void h() {
        this.P = false;
        if (p() && this.k.c()) {
            this.q.pause();
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.yandex.mobile.ads.impl.mn$1] */
    @Override // com.yandex.mobile.ads.impl.mh
    public final void i() {
        if (p()) {
            this.y = 0L;
            this.z = 0L;
            this.A = 0L;
            this.B = 0L;
            this.C = 0;
            lm lmVar = this.s;
            if (lmVar != null) {
                this.t = lmVar;
                this.s = null;
            } else if (!this.l.isEmpty()) {
                this.t = this.l.getLast().a;
            }
            this.l.clear();
            this.u = 0L;
            this.v = 0L;
            this.g.k();
            l();
            this.I = null;
            this.J = null;
            this.O = false;
            this.N = false;
            this.M = -1;
            this.w = null;
            this.x = 0;
            this.D = 0;
            if (this.k.b()) {
                this.q.pause();
            }
            final AudioTrack audioTrack = this.q;
            this.q = null;
            b bVar = this.o;
            if (bVar != null) {
                this.p = bVar;
                this.o = null;
            }
            this.k.d();
            this.j.close();
            new Thread() { // from class: com.yandex.mobile.ads.impl.mn.1
                @Override // java.lang.Thread, java.lang.Runnable
                public final void run() {
                    try {
                        audioTrack.flush();
                        audioTrack.release();
                    } finally {
                        mn.this.j.open();
                    }
                }
            }.start();
        }
    }

    @Override // com.yandex.mobile.ads.impl.mh
    public final void j() {
        i();
        o();
        for (mf mfVar : this.h) {
            mfVar.f();
        }
        for (mf mfVar2 : this.i) {
            mfVar2.f();
        }
        this.Q = 0;
        this.P = false;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.yandex.mobile.ads.impl.mn$2] */
    private void o() {
        final AudioTrack audioTrack = this.n;
        if (audioTrack == null) {
            return;
        }
        this.n = null;
        new Thread() { // from class: com.yandex.mobile.ads.impl.mn.2
            @Override // java.lang.Thread, java.lang.Runnable
            public final void run() {
                audioTrack.release();
            }
        }.start();
    }

    private void a(lm lmVar, long j) {
        this.l.add(new e(this.p.j ? this.d.a(lmVar) : lm.a, Math.max(0L, j), this.p.a(r()), (byte) 0));
        k();
    }

    private boolean p() {
        return this.q != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long q() {
        return this.p.a ? this.y / ((long) this.p.b) : this.z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long r() {
        return this.p.a ? this.A / ((long) this.p.d) : this.B;
    }

    private int a(AudioTrack audioTrack, ByteBuffer byteBuffer, int i, long j) {
        if (yw.a >= 26) {
            return audioTrack.write(byteBuffer, i, 1, j * 1000);
        }
        if (this.w == null) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            this.w = byteBufferAllocate;
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
            this.w.putInt(1431633921);
        }
        if (this.x == 0) {
            this.w.putInt(4, i);
            this.w.putLong(8, j * 1000);
            this.w.position(0);
            this.x = i;
        }
        int iRemaining = this.w.remaining();
        if (iRemaining > 0) {
            int iWrite = audioTrack.write(this.w, iRemaining, 1);
            if (iWrite < 0) {
                this.x = 0;
                return iWrite;
            }
            if (iWrite < iRemaining) {
                return 0;
            }
        }
        int iWrite2 = audioTrack.write(byteBuffer, i, 1);
        if (iWrite2 < 0) {
            this.x = 0;
            return iWrite2;
        }
        this.x -= iWrite2;
        return iWrite2;
    }

    private void s() {
        if (this.O) {
            return;
        }
        this.O = true;
        this.k.d(r());
        this.q.stop();
        this.x = 0;
    }

    private static final class e {
        private final lm a;
        private final long b;
        private final long c;

        /* synthetic */ e(lm lmVar, long j, long j2, byte b) {
            this(lmVar, j, j2);
        }

        private e(lm lmVar, long j, long j2) {
            this.a = lmVar;
            this.b = j;
            this.c = j2;
        }
    }

    private final class f implements mj.a {
        private f() {
        }

        /* synthetic */ f(mn mnVar, byte b) {
            this();
        }

        @Override // com.yandex.mobile.ads.impl.mj.a
        public final void a(long j, long j2, long j3, long j4) {
            String str = "Spurious audio timestamp (frame position mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + mn.this.q() + ", " + mn.this.r();
            if (mn.b) {
                throw new d(str, (byte) 0);
            }
            ye.c("AudioTrack", str);
        }

        @Override // com.yandex.mobile.ads.impl.mj.a
        public final void b(long j, long j2, long j3, long j4) {
            String str = "Spurious audio timestamp (system clock mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + mn.this.q() + ", " + mn.this.r();
            if (mn.b) {
                throw new d(str, (byte) 0);
            }
            ye.c("AudioTrack", str);
        }

        @Override // com.yandex.mobile.ads.impl.mj.a
        public final void a(long j) {
            ye.c("AudioTrack", "Ignoring impossibly large audio latency: ".concat(String.valueOf(j)));
        }

        @Override // com.yandex.mobile.ads.impl.mj.a
        public final void a(int i, long j) {
            if (mn.this.m != null) {
                mn.this.m.a(i, j, SystemClock.elapsedRealtime() - mn.this.T);
            }
        }
    }

    private static final class b {
        public final boolean a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final boolean i;
        public final boolean j;
        public final mf[] k;

        public b(boolean z, int i, int i2, int i3, int i4, int i5, int i6, boolean z2, boolean z3, mf[] mfVarArr) {
            int iA;
            this.a = z;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
            this.f = i5;
            this.g = i6;
            if (z) {
                int minBufferSize = AudioTrack.getMinBufferSize(i4, i5, i6);
                xu.b(minBufferSize != -2);
                iA = yw.a(minBufferSize * 4, ((int) b(250000L)) * this.d, (int) Math.max(minBufferSize, b(750000L) * ((long) this.d)));
            } else {
                int iB = mn.b(i6);
                iA = (int) ((((long) (this.g == 5 ? iB * 2 : iB)) * 250000) / 1000000);
            }
            this.h = iA;
            this.i = z2;
            this.j = z3;
            this.k = mfVarArr;
        }

        public final long a(long j) {
            return (j * 1000000) / ((long) this.e);
        }

        private long b(long j) {
            return (j * ((long) this.e)) / 1000000;
        }

        public final AudioTrack a(boolean z, mc mcVar, int i) throws mh.b {
            AudioTrack audioTrack;
            AudioAttributes audioAttributesA;
            if (yw.a < 21) {
                int iF = yw.f(mcVar.d);
                if (i == 0) {
                    audioTrack = new AudioTrack(iF, this.e, this.f, this.g, this.h, 1);
                } else {
                    audioTrack = new AudioTrack(iF, this.e, this.f, this.g, this.h, 1, i);
                }
            } else {
                if (z) {
                    audioAttributesA = new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
                } else {
                    audioAttributesA = mcVar.a();
                }
                audioTrack = new AudioTrack(audioAttributesA, new AudioFormat.Builder().setChannelMask(this.f).setEncoding(this.g).setSampleRate(this.e).build(), this.h, 1, i != 0 ? i : 0);
            }
            int state = audioTrack.getState();
            if (state == 1) {
                return audioTrack;
            }
            try {
                audioTrack.release();
            } catch (Exception unused) {
            }
            throw new mh.b(state, this.e, this.f, this.h);
        }
    }

    static /* synthetic */ int b(int i) {
        if (i == 5) {
            return Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND;
        }
        if (i == 6) {
            return Ac3Util.E_AC3_MAX_RATE_BYTES_PER_SECOND;
        }
        if (i == 7) {
            return DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND;
        }
        if (i == 8) {
            return DtsUtil.DTS_HD_MAX_RATE_BYTES_PER_SECOND;
        }
        if (i == 14) {
            return Ac3Util.TRUEHD_MAX_RATE_BYTES_PER_SECOND;
        }
        if (i == 17) {
            return Ac4Util.MAX_RATE_BYTES_PER_SECOND;
        }
        if (i == 18) {
            return Ac3Util.E_AC3_MAX_RATE_BYTES_PER_SECOND;
        }
        throw new IllegalArgumentException();
    }
}
