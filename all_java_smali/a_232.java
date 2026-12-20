package com.fyber.inneractive.sdk.player.c.g;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
import com.fyber.inneractive.sdk.player.c.d.l;
import com.fyber.inneractive.sdk.player.c.d.m;
import com.fyber.inneractive.sdk.player.c.d.n;
import com.fyber.inneractive.sdk.player.c.j.r;
import com.fyber.inneractive.sdk.player.c.j.s;
import com.fyber.inneractive.sdk.player.c.j.s.b;
import com.fyber.inneractive.sdk.player.c.k.t;
import com.google.android.exoplayer2.C;
import java.io.EOFException;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class a implements com.fyber.inneractive.sdk.player.c.d.d.c, com.fyber.inneractive.sdk.player.c.d.h, com.fyber.inneractive.sdk.player.c.g.c, s.a<C0108a> {
    private final com.fyber.inneractive.sdk.player.c.j.b A;
    private boolean C;
    private int D;
    private int G;
    final com.fyber.inneractive.sdk.player.c.g.b.a a;
    final d.a b;
    final String c;
    final b e;
    com.fyber.inneractive.sdk.player.c.g.c.a j;
    m k;
    boolean l;
    boolean m;
    boolean n;
    i o;
    long p;
    boolean[] q;
    boolean[] r;
    boolean s;
    long t;
    boolean u;
    boolean v;
    private final Uri w;
    private final com.fyber.inneractive.sdk.player.c.j.g x;
    private final int y;
    private final Handler z;
    final s d = new s("Loader:ExtractorMediaPeriod");
    final com.fyber.inneractive.sdk.player.c.k.d f = new com.fyber.inneractive.sdk.player.c.k.d();
    private final Runnable B = new Runnable() { // from class: com.fyber.inneractive.sdk.player.c.g.a.1
        @Override // java.lang.Runnable
        public final void run() {
            a aVar = a.this;
            if (aVar.v || aVar.m || aVar.k == null || !aVar.l) {
                return;
            }
            int size = aVar.i.size();
            for (int i = 0; i < size; i++) {
                if (aVar.i.valueAt(i).b.c() == null) {
                    return;
                }
            }
            aVar.f.b();
            h[] hVarArr = new h[size];
            aVar.r = new boolean[size];
            aVar.q = new boolean[size];
            aVar.p = aVar.k.b();
            int i2 = 0;
            while (true) {
                boolean z = true;
                if (i2 >= size) {
                    aVar.o = new i(hVarArr);
                    aVar.m = true;
                    aVar.b.a(new g(aVar.p, aVar.k.d_()));
                    aVar.j.a((com.fyber.inneractive.sdk.player.c.g.c) aVar);
                    return;
                }
                com.fyber.inneractive.sdk.player.c.h hVarC = aVar.i.valueAt(i2).b.c();
                hVarArr[i2] = new h(hVarC);
                String str = hVarC.f;
                if (!com.fyber.inneractive.sdk.player.c.k.h.b(str) && !com.fyber.inneractive.sdk.player.c.k.h.a(str)) {
                    z = false;
                }
                aVar.r[i2] = z;
                aVar.s = z | aVar.s;
                i2++;
            }
        }
    };
    final Runnable g = new Runnable() { // from class: com.fyber.inneractive.sdk.player.c.g.a.2
        @Override // java.lang.Runnable
        public final void run() {
            if (a.this.v) {
                return;
            }
            a.this.j.a(a.this);
        }
    };
    final Handler h = new Handler();
    private long F = C.TIME_UNSET;
    final SparseArray<com.fyber.inneractive.sdk.player.c.d.d> i = new SparseArray<>();
    private long E = -1;

    @Override // com.fyber.inneractive.sdk.player.c.j.s.a
    public final /* synthetic */ int a(s.c cVar, final IOException iOException) {
        m mVar;
        C0108a c0108a = (C0108a) cVar;
        a(c0108a);
        Handler handler = this.z;
        if (handler != null && this.a != null) {
            handler.post(new Runnable() { // from class: com.fyber.inneractive.sdk.player.c.g.a.4
                @Override // java.lang.Runnable
                public final void run() {
                    a.this.a.a(iOException);
                }
            });
        }
        if ((iOException instanceof j) || (iOException instanceof r.e) || ((iOException instanceof r.c) && iOException.getCause() != null && ((iOException.getCause() instanceof MalformedURLException) || (iOException.getCause() instanceof UnknownHostException)))) {
            return 3;
        }
        boolean z = l() > this.G;
        if (this.E == -1 && ((mVar = this.k) == null || mVar.b() == C.TIME_UNSET)) {
            this.t = 0L;
            this.n = this.m;
            int size = this.i.size();
            for (int i = 0; i < size; i++) {
                this.i.valueAt(i).a(!this.m || this.q[i]);
            }
            c0108a.a(0L, 0L);
        }
        this.G = l();
        return z ? 1 : 0;
    }

    @Override // com.fyber.inneractive.sdk.player.c.j.s.a
    public final /* synthetic */ void a(s.c cVar) {
        a((C0108a) cVar);
        this.u = true;
        if (this.p == C.TIME_UNSET) {
            long jM = m();
            long j = jM == Long.MIN_VALUE ? 0L : jM + 10000;
            this.p = j;
            this.b.a(new g(j, this.k.d_()));
        }
        this.j.a(this);
    }

    @Override // com.fyber.inneractive.sdk.player.c.j.s.a
    public final /* synthetic */ void a(s.c cVar, boolean z) {
        a((C0108a) cVar);
        if (z || this.D <= 0) {
            return;
        }
        int size = this.i.size();
        for (int i = 0; i < size; i++) {
            this.i.valueAt(i).a(this.q[i]);
        }
        this.j.a(this);
    }

    public a(Uri uri, com.fyber.inneractive.sdk.player.c.j.g gVar, com.fyber.inneractive.sdk.player.c.d.f[] fVarArr, int i, Handler handler, com.fyber.inneractive.sdk.player.c.g.b.a aVar, d.a aVar2, com.fyber.inneractive.sdk.player.c.j.b bVar, String str) {
        this.w = uri;
        this.x = gVar;
        this.y = i;
        this.z = handler;
        this.a = aVar;
        this.b = aVar2;
        this.A = bVar;
        this.c = str;
        this.e = new b(fVarArr, this);
    }

    @Override // com.fyber.inneractive.sdk.player.c.g.c
    public final void a(com.fyber.inneractive.sdk.player.c.g.c.a aVar) {
        this.j = aVar;
        this.f.a();
        k();
    }

    @Override // com.fyber.inneractive.sdk.player.c.g.c
    public final void c() throws IOException {
        i();
    }

    @Override // com.fyber.inneractive.sdk.player.c.g.c
    public final i d() {
        return this.o;
    }

    @Override // com.fyber.inneractive.sdk.player.c.g.c
    public final long a(com.fyber.inneractive.sdk.player.c.i.e[] eVarArr, boolean[] zArr, e[] eVarArr2, boolean[] zArr2, long j) {
        com.fyber.inneractive.sdk.player.c.k.a.b(this.m);
        for (int i = 0; i < eVarArr.length; i++) {
            if (eVarArr2[i] != null && (eVarArr[i] == null || !zArr[i])) {
                int i2 = ((c) eVarArr2[i]).a;
                com.fyber.inneractive.sdk.player.c.k.a.b(this.q[i2]);
                this.D--;
                this.q[i2] = false;
                this.i.valueAt(i2).a();
                eVarArr2[i] = null;
            }
        }
        boolean z = false;
        for (int i3 = 0; i3 < eVarArr.length; i3++) {
            if (eVarArr2[i3] == null && eVarArr[i3] != null) {
                com.fyber.inneractive.sdk.player.c.i.e eVar = eVarArr[i3];
                com.fyber.inneractive.sdk.player.c.k.a.b(eVar.b() == 1);
                com.fyber.inneractive.sdk.player.c.k.a.b(eVar.b(0) == 0);
                int iA = this.o.a(eVar.a());
                com.fyber.inneractive.sdk.player.c.k.a.b(!this.q[iA]);
                this.D++;
                this.q[iA] = true;
                eVarArr2[i3] = new c(iA);
                zArr2[i3] = true;
                z = true;
            }
        }
        if (!this.C) {
            int size = this.i.size();
            for (int i4 = 0; i4 < size; i4++) {
                if (!this.q[i4]) {
                    this.i.valueAt(i4).a();
                }
            }
        }
        if (this.D == 0) {
            this.n = false;
            if (this.d.a()) {
                this.d.b();
            }
        } else if (!this.C ? j != 0 : z) {
            j = a(j);
            for (int i5 = 0; i5 < eVarArr2.length; i5++) {
                if (eVarArr2[i5] != null) {
                    zArr2[i5] = true;
                }
            }
        }
        this.C = true;
        return j;
    }

    @Override // com.fyber.inneractive.sdk.player.c.g.c
    public final boolean e() {
        if (this.u) {
            return false;
        }
        if (this.m && this.D == 0) {
            return false;
        }
        boolean zA = this.f.a();
        if (this.d.a()) {
            return zA;
        }
        k();
        return true;
    }

    @Override // com.fyber.inneractive.sdk.player.c.g.c
    public final long f() {
        if (this.D == 0) {
            return Long.MIN_VALUE;
        }
        return h();
    }

    @Override // com.fyber.inneractive.sdk.player.c.g.c
    public final long g() {
        if (!this.n) {
            return C.TIME_UNSET;
        }
        this.n = false;
        return this.t;
    }

    @Override // com.fyber.inneractive.sdk.player.c.g.c
    public final long h() {
        long jM;
        if (this.u) {
            return Long.MIN_VALUE;
        }
        if (j()) {
            return this.F;
        }
        if (this.s) {
            jM = Long.MAX_VALUE;
            int size = this.i.size();
            for (int i = 0; i < size; i++) {
                if (this.r[i]) {
                    jM = Math.min(jM, this.i.valueAt(i).b.d());
                }
            }
        } else {
            jM = m();
        }
        return jM == Long.MIN_VALUE ? this.t : jM;
    }

    @Override // com.fyber.inneractive.sdk.player.c.g.c
    public final long a(long j) {
        if (!this.k.d_()) {
            j = 0;
        }
        this.t = j;
        int size = this.i.size();
        boolean zA = !j();
        for (int i = 0; zA && i < size; i++) {
            if (this.q[i]) {
                zA = this.i.valueAt(i).a(j, false);
            }
        }
        if (!zA) {
            this.F = j;
            this.u = false;
            if (this.d.a()) {
                this.d.b();
            } else {
                for (int i2 = 0; i2 < size; i2++) {
                    this.i.valueAt(i2).a(this.q[i2]);
                }
            }
        }
        this.n = false;
        return j;
    }

    final void i() throws IOException {
        s sVar = this.d;
        if (sVar.c != null) {
            throw sVar.c;
        }
        if (sVar.b != null) {
            s.b<? extends s.c> bVar = sVar.b;
            int i = sVar.b.a;
            if (bVar.b != null && bVar.c > i) {
                throw bVar.b;
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.h
    public final n a(int i) {
        com.fyber.inneractive.sdk.player.c.d.d dVar = this.i.get(i);
        if (dVar != null) {
            return dVar;
        }
        com.fyber.inneractive.sdk.player.c.d.d dVar2 = new com.fyber.inneractive.sdk.player.c.d.d(this.A);
        dVar2.h = this;
        this.i.put(i, dVar2);
        return dVar2;
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.h
    public final void b() {
        this.l = true;
        this.h.post(this.B);
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.h
    public final void a(m mVar) {
        this.k = mVar;
        this.h.post(this.B);
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.d.c
    public final void a() {
        this.h.post(this.B);
    }

    private void a(C0108a c0108a) {
        if (this.E == -1) {
            this.E = c0108a.a;
        }
    }

    private void k() {
        m mVar;
        C0108a c0108a = new C0108a(this.w, this.x, this.e, this.f);
        if (this.m) {
            com.fyber.inneractive.sdk.player.c.k.a.b(j());
            long j = this.p;
            if (j != C.TIME_UNSET && this.F >= j) {
                this.u = true;
                this.F = C.TIME_UNSET;
                return;
            } else {
                c0108a.a(this.k.a(this.F), this.F);
                this.F = C.TIME_UNSET;
            }
        }
        this.G = l();
        int i = this.y;
        if (i == -1) {
            i = (this.m && this.E == -1 && ((mVar = this.k) == null || mVar.b() == C.TIME_UNSET)) ? 6 : 3;
        }
        int i2 = i;
        s sVar = this.d;
        Looper looperMyLooper = Looper.myLooper();
        com.fyber.inneractive.sdk.player.c.k.a.b(looperMyLooper != null);
        sVar.new b(looperMyLooper, c0108a, this, i2, SystemClock.elapsedRealtime()).a(0L);
    }

    private int l() {
        int size = this.i.size();
        int iA = 0;
        for (int i = 0; i < size; i++) {
            iA += this.i.valueAt(i).b.a();
        }
        return iA;
    }

    private long m() {
        int size = this.i.size();
        long jMax = Long.MIN_VALUE;
        for (int i = 0; i < size; i++) {
            jMax = Math.max(jMax, this.i.valueAt(i).b.d());
        }
        return jMax;
    }

    final boolean j() {
        return this.F != C.TIME_UNSET;
    }

    private final class c implements e {
        final int a;

        public c(int i) {
            this.a = i;
        }

        @Override // com.fyber.inneractive.sdk.player.c.g.e
        public final boolean a() {
            a aVar = a.this;
            int i = this.a;
            if (aVar.u) {
                return true;
            }
            return (aVar.j() || aVar.i.valueAt(i).b.b()) ? false : true;
        }

        @Override // com.fyber.inneractive.sdk.player.c.g.e
        public final void b() throws IOException {
            a.this.i();
        }

        @Override // com.fyber.inneractive.sdk.player.c.g.e
        public final int a(com.fyber.inneractive.sdk.player.c.i iVar, com.fyber.inneractive.sdk.player.c.b.d dVar, boolean z) {
            int iE;
            a aVar = a.this;
            int i = this.a;
            if (aVar.n || aVar.j()) {
                return -3;
            }
            com.fyber.inneractive.sdk.player.c.d.d dVarValueAt = aVar.i.valueAt(i);
            boolean z2 = aVar.u;
            long j = aVar.t;
            int iA = dVarValueAt.b.a(iVar, dVar, z, z2, dVarValueAt.g, dVarValueAt.d);
            if (iA == -5) {
                dVarValueAt.g = iVar.a;
                return -5;
            }
            if (iA != -4) {
                if (iA == -3) {
                    return -3;
                }
                throw new IllegalStateException();
            }
            if (!dVar.c()) {
                if (dVar.d < j) {
                    dVar.a |= Integer.MIN_VALUE;
                }
                if (dVar.e()) {
                    com.fyber.inneractive.sdk.player.c.d.d.a aVar2 = dVarValueAt.d;
                    long j2 = aVar2.b;
                    dVarValueAt.e.a(1);
                    dVarValueAt.a(j2, dVarValueAt.e.a, 1);
                    long j3 = j2 + 1;
                    byte b = dVarValueAt.e.a[0];
                    boolean z3 = (b & 128) != 0;
                    int i2 = b & 127;
                    if (dVar.b.a == null) {
                        dVar.b.a = new byte[16];
                    }
                    dVarValueAt.a(j3, dVar.b.a, i2);
                    long j4 = j3 + ((long) i2);
                    if (z3) {
                        dVarValueAt.e.a(2);
                        dVarValueAt.a(j4, dVarValueAt.e.a, 2);
                        j4 += 2;
                        iE = dVarValueAt.e.e();
                    } else {
                        iE = 1;
                    }
                    int[] iArr = dVar.b.d;
                    if (iArr == null || iArr.length < iE) {
                        iArr = new int[iE];
                    }
                    int[] iArr2 = dVar.b.e;
                    if (iArr2 == null || iArr2.length < iE) {
                        iArr2 = new int[iE];
                    }
                    if (z3) {
                        int i3 = iE * 6;
                        dVarValueAt.e.a(i3);
                        dVarValueAt.a(j4, dVarValueAt.e.a, i3);
                        j4 += (long) i3;
                        dVarValueAt.e.c(0);
                        for (int i4 = 0; i4 < iE; i4++) {
                            iArr[i4] = dVarValueAt.e.e();
                            iArr2[i4] = dVarValueAt.e.n();
                        }
                    } else {
                        iArr[0] = 0;
                        iArr2[0] = aVar2.a - ((int) (j4 - aVar2.b));
                    }
                    com.fyber.inneractive.sdk.player.c.b.b bVar = dVar.b;
                    byte[] bArr = aVar2.d;
                    byte[] bArr2 = dVar.b.a;
                    bVar.f = iE;
                    bVar.d = iArr;
                    bVar.e = iArr2;
                    bVar.b = bArr;
                    bVar.a = bArr2;
                    bVar.c = 1;
                    bVar.g = 0;
                    bVar.h = 0;
                    if (t.a >= 16) {
                        bVar.i.numSubSamples = bVar.f;
                        bVar.i.numBytesOfClearData = bVar.d;
                        bVar.i.numBytesOfEncryptedData = bVar.e;
                        bVar.i.key = bVar.b;
                        bVar.i.iv = bVar.a;
                        bVar.i.mode = bVar.c;
                        if (t.a >= 24) {
                            com.fyber.inneractive.sdk.player.c.b.b.a aVar3 = bVar.j;
                            aVar3.b.set(bVar.g, bVar.h);
                            aVar3.a.setPattern(aVar3.b);
                        }
                    }
                    int i5 = (int) (j4 - aVar2.b);
                    aVar2.b += (long) i5;
                    aVar2.a -= i5;
                }
                int i6 = dVarValueAt.d.a;
                if (dVar.c == null) {
                    dVar.c = dVar.b(i6);
                } else {
                    int iCapacity = dVar.c.capacity();
                    int iPosition = dVar.c.position();
                    int i7 = i6 + iPosition;
                    if (iCapacity < i7) {
                        ByteBuffer byteBufferB = dVar.b(i7);
                        if (iPosition > 0) {
                            dVar.c.position(0);
                            dVar.c.limit(iPosition);
                            byteBufferB.put(dVar.c);
                        }
                        dVar.c = byteBufferB;
                    }
                }
                long j5 = dVarValueAt.d.b;
                ByteBuffer byteBuffer = dVar.c;
                int i8 = dVarValueAt.d.a;
                while (i8 > 0) {
                    dVarValueAt.a(j5);
                    int i9 = (int) (j5 - dVarValueAt.f);
                    int iMin = Math.min(i8, dVarValueAt.a - i9);
                    com.fyber.inneractive.sdk.player.c.j.a aVarPeek = dVarValueAt.c.peek();
                    byteBuffer.put(aVarPeek.a, aVarPeek.b + i9, iMin);
                    j5 += (long) iMin;
                    i8 -= iMin;
                }
                dVarValueAt.a(dVarValueAt.d.c);
            }
            return -4;
        }

        @Override // com.fyber.inneractive.sdk.player.c.g.e
        public final void a(long j) {
            a aVar = a.this;
            com.fyber.inneractive.sdk.player.c.d.d dVarValueAt = aVar.i.valueAt(this.a);
            if (!aVar.u || j <= dVarValueAt.b.d()) {
                dVarValueAt.a(j, true);
                return;
            }
            long jE = dVarValueAt.b.e();
            if (jE != -1) {
                dVarValueAt.a(jE);
            }
        }
    }

    /* JADX INFO: renamed from: com.fyber.inneractive.sdk.player.c.g.a$a, reason: collision with other inner class name */
    final class C0108a implements s.c {
        private final Uri c;
        private final com.fyber.inneractive.sdk.player.c.j.g d;
        private final b e;
        private final com.fyber.inneractive.sdk.player.c.k.d f;
        private volatile boolean h;
        private long j;
        private final l g = new l();
        private boolean i = true;
        long a = -1;

        public C0108a(Uri uri, com.fyber.inneractive.sdk.player.c.j.g gVar, b bVar, com.fyber.inneractive.sdk.player.c.k.d dVar) {
            this.c = (Uri) com.fyber.inneractive.sdk.player.c.k.a.a(uri);
            this.d = (com.fyber.inneractive.sdk.player.c.j.g) com.fyber.inneractive.sdk.player.c.k.a.a(gVar);
            this.e = (b) com.fyber.inneractive.sdk.player.c.k.a.a(bVar);
            this.f = dVar;
        }

        public final void a(long j, long j2) {
            this.g.a = j;
            this.j = j2;
            this.i = true;
        }

        @Override // com.fyber.inneractive.sdk.player.c.j.s.c
        public final void a() {
            this.h = true;
        }

        @Override // com.fyber.inneractive.sdk.player.c.j.s.c
        public final boolean b() {
            return this.h;
        }

        @Override // com.fyber.inneractive.sdk.player.c.j.s.c
        public final void c() throws Throwable {
            int iA = 0;
            while (iA == 0 && !this.h) {
                com.fyber.inneractive.sdk.player.c.d.b bVar = null;
                try {
                    long jC = this.g.a;
                    long jA = this.d.a(new com.fyber.inneractive.sdk.player.c.j.i(this.c, jC, a.this.c));
                    this.a = jA;
                    if (jA != -1) {
                        this.a = jA + jC;
                    }
                    com.fyber.inneractive.sdk.player.c.d.b bVar2 = new com.fyber.inneractive.sdk.player.c.d.b(this.d, jC, this.a);
                    try {
                        com.fyber.inneractive.sdk.player.c.d.f fVarA = this.e.a(bVar2, this.d.a());
                        if (this.i) {
                            fVarA.a(jC, this.j);
                            this.i = false;
                        }
                        while (iA == 0 && !this.h) {
                            this.f.c();
                            iA = fVarA.a(bVar2, this.g);
                            if (bVar2.c() > PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED + jC) {
                                jC = bVar2.c();
                                this.f.b();
                                a.this.h.post(a.this.g);
                            }
                        }
                        if (iA == 1) {
                            iA = 0;
                        } else {
                            this.g.a = bVar2.c();
                        }
                        t.a(this.d);
                    } catch (Throwable th) {
                        th = th;
                        bVar = bVar2;
                        if (iA != 1 && bVar != null) {
                            this.g.a = bVar.c();
                        }
                        t.a(this.d);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class b {
        com.fyber.inneractive.sdk.player.c.d.f a;
        private final com.fyber.inneractive.sdk.player.c.d.f[] b;
        private final com.fyber.inneractive.sdk.player.c.d.h c;

        public b(com.fyber.inneractive.sdk.player.c.d.f[] fVarArr, com.fyber.inneractive.sdk.player.c.d.h hVar) {
            this.b = fVarArr;
            this.c = hVar;
        }

        public final com.fyber.inneractive.sdk.player.c.d.f a(com.fyber.inneractive.sdk.player.c.d.g gVar, Uri uri) throws InterruptedException, IOException {
            com.fyber.inneractive.sdk.player.c.d.f fVar = this.a;
            if (fVar != null) {
                return fVar;
            }
            for (com.fyber.inneractive.sdk.player.c.d.f fVar2 : this.b) {
                try {
                    if (fVar2.a(gVar)) {
                        this.a = fVar2;
                        gVar.a();
                        break;
                    }
                    continue;
                } catch (EOFException unused) {
                } catch (Throwable th) {
                    gVar.a();
                    throw th;
                }
                gVar.a();
            }
            com.fyber.inneractive.sdk.player.c.d.f fVar3 = this.a;
            if (fVar3 == null) {
                throw new j("None of the available extractors (" + t.a(this.b) + ") could read the stream.", uri);
            }
            fVar3.a(this.c);
            return this.a;
        }
    }
}
