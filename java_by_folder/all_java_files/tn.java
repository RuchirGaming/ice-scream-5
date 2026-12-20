package com.yandex.mobile.ads.impl;

import android.net.Uri;
import android.os.Handler;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class tn implements od, tj, tq.b, wv.a<a>, wv.e {
    private static final Map<String, String> a;
    private static final le b;
    private boolean B;
    private boolean C;
    private boolean D;
    private int E;
    private boolean H;
    private long I;
    private boolean K;
    private int L;
    private boolean M;
    private boolean N;
    private final Uri c;
    private final wi d;
    private final nm<?> e;
    private final wu f;
    private final tl.a g;
    private final c h;
    private final wb i;
    private final String j;
    private final long k;
    private final b m;
    private tj.a r;
    private on s;
    private sj t;
    private boolean w;
    private boolean x;
    private d y;
    private boolean z;
    private final wv l = new wv("Loader:ProgressiveMediaPeriod");
    private final xz n = new xz();
    private final Runnable o = new Runnable() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$tn$qbVnSs7fR43IN3L5X4tloytrjcY
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.n();
        }
    };
    private final Runnable p = new Runnable() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$tn$bINTiSnwOJRB_IH4Gt-QB2-hTuE
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.t();
        }
    };
    private final Handler q = new Handler();
    private f[] v = new f[0];
    private tq[] u = new tq[0];
    private long J = C.TIME_UNSET;
    private long G = -1;
    private long F = C.TIME_UNSET;
    private int A = 1;

    interface c {
        void a(long j, boolean z, boolean z2);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0073  */
    @Override // com.yandex.mobile.ads.impl.wv.a
    public final /* synthetic */ wv.b a(wv.d dVar, long j, long j2, IOException iOException, int i) {
        wv.b bVarA;
        on onVar;
        a aVar = (a) dVar;
        a(aVar);
        long jA = this.f.a(iOException, i);
        if (jA == C.TIME_UNSET) {
            bVarA = wv.d;
        } else {
            int iQ = q();
            int i2 = 0;
            boolean z = iQ > this.L;
            if (this.G != -1 || ((onVar = this.s) != null && onVar.b() != C.TIME_UNSET)) {
                this.L = iQ;
            } else {
                if (this.x && !m()) {
                    this.K = true;
                } else {
                    this.C = this.x;
                    this.I = 0L;
                    this.L = 0;
                    tq[] tqVarArr = this.u;
                    int length = tqVarArr.length;
                    while (i2 < length) {
                        tqVarArr[i2].b();
                        i2++;
                    }
                    a.a(aVar, 0L, 0L);
                }
                if (i2 != 0) {
                    bVarA = wv.a(z, jA);
                } else {
                    bVarA = wv.c;
                }
            }
            i2 = 1;
            if (i2 != 0) {
                bVarA = wv.a(z, jA);
            } else {
                bVarA = wv.c;
            }
        }
        this.g.a(aVar.k, aVar.c.e(), aVar.c.f(), aVar.j, this.F, j, j2, aVar.c.d(), iOException, !bVarA.a());
        return bVarA;
    }

    @Override // com.yandex.mobile.ads.impl.wv.a
    public final /* synthetic */ void a(wv.d dVar, long j, long j2) {
        on onVar;
        a aVar = (a) dVar;
        if (this.F == C.TIME_UNSET && (onVar = this.s) != null) {
            boolean zA = onVar.a();
            long jR = r();
            long j3 = jR == Long.MIN_VALUE ? 0L : jR + 10000;
            this.F = j3;
            this.h.a(j3, zA, this.H);
        }
        this.g.a(aVar.k, aVar.c.e(), aVar.c.f(), aVar.j, this.F, j, j2, aVar.c.d());
        a(aVar);
        this.M = true;
        ((tj.a) xu.b(this.r)).a(this);
    }

    @Override // com.yandex.mobile.ads.impl.wv.a
    public final /* synthetic */ void a(wv.d dVar, long j, long j2, boolean z) {
        a aVar = (a) dVar;
        this.g.b(aVar.k, aVar.c.e(), aVar.c.f(), aVar.j, this.F, j, j2, aVar.c.d());
        if (z) {
            return;
        }
        a(aVar);
        for (tq tqVar : this.u) {
            tqVar.b();
        }
        if (this.E > 0) {
            ((tj.a) xu.b(this.r)).a(this);
        }
    }

    public tn(Uri uri, wi wiVar, ob[] obVarArr, nm<?> nmVar, wu wuVar, tl.a aVar, c cVar, wb wbVar, String str, int i) {
        this.c = uri;
        this.d = wiVar;
        this.e = nmVar;
        this.f = wuVar;
        this.g = aVar;
        this.h = cVar;
        this.i = wbVar;
        this.j = str;
        this.k = i;
        this.m = new b(obVarArr);
        aVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t() {
        if (this.N) {
            return;
        }
        ((tj.a) xu.b(this.r)).a(this);
    }

    public final void g() {
        if (this.x) {
            for (tq tqVar : this.u) {
                tqVar.d();
            }
        }
        this.l.a(this);
        this.q.removeCallbacksAndMessages(null);
        this.r = null;
        this.N = true;
        this.g.b();
    }

    @Override // com.yandex.mobile.ads.impl.wv.e
    public final void h() {
        for (tq tqVar : this.u) {
            tqVar.a();
        }
        this.m.a();
    }

    @Override // com.yandex.mobile.ads.impl.tj
    public final void a(tj.a aVar, long j) {
        this.r = aVar;
        this.n.a();
        p();
    }

    @Override // com.yandex.mobile.ads.impl.tj
    public final void e_() throws IOException {
        if (this.M && !this.x) {
            throw new lk("Loading finished before preparation is complete.");
        }
    }

    @Override // com.yandex.mobile.ads.impl.tj
    public final tv b() {
        return o().b;
    }

    @Override // com.yandex.mobile.ads.impl.tj
    public final long a(vv[] vvVarArr, boolean[] zArr, tr[] trVarArr, boolean[] zArr2, long j) {
        d dVarO = o();
        tv tvVar = dVarO.b;
        boolean[] zArr3 = dVarO.d;
        int i = this.E;
        int i2 = 0;
        for (int i3 = 0; i3 < vvVarArr.length; i3++) {
            if (trVarArr[i3] != null && (vvVarArr[i3] == null || !zArr[i3])) {
                int i4 = ((e) trVarArr[i3]).b;
                xu.b(zArr3[i4]);
                this.E--;
                zArr3[i4] = false;
                trVarArr[i3] = null;
            }
        }
        boolean z = !this.B ? j == 0 : i != 0;
        for (int i5 = 0; i5 < vvVarArr.length; i5++) {
            if (trVarArr[i5] == null && vvVarArr[i5] != null) {
                vv vvVar = vvVarArr[i5];
                xu.b(vvVar.d() == 1);
                xu.b(vvVar.b(0) == 0);
                int iA = tvVar.a(vvVar.c());
                xu.b(!zArr3[iA]);
                this.E++;
                zArr3[iA] = true;
                trVarArr[i5] = new e(iA);
                zArr2[i5] = true;
                if (!z) {
                    tq tqVar = this.u[iA];
                    z = (tqVar.a(j, true) || tqVar.f() == 0) ? false : true;
                }
            }
        }
        if (this.E == 0) {
            this.K = false;
            this.C = false;
            if (this.l.c()) {
                tq[] tqVarArr = this.u;
                int length = tqVarArr.length;
                while (i2 < length) {
                    tqVarArr[i2].k();
                    i2++;
                }
                this.l.d();
            } else {
                tq[] tqVarArr2 = this.u;
                int length2 = tqVarArr2.length;
                while (i2 < length2) {
                    tqVarArr2[i2].b();
                    i2++;
                }
            }
        } else if (z) {
            j = a(j);
            while (i2 < trVarArr.length) {
                if (trVarArr[i2] != null) {
                    zArr2[i2] = true;
                }
                i2++;
            }
        }
        this.B = true;
        return j;
    }

    @Override // com.yandex.mobile.ads.impl.tj
    public final void a(long j, boolean z) {
        if (s()) {
            return;
        }
        boolean[] zArr = o().d;
        int length = this.u.length;
        for (int i = 0; i < length; i++) {
            this.u[i].a(j, z, zArr[i]);
        }
    }

    @Override // com.yandex.mobile.ads.impl.tj
    public final boolean b(long j) {
        if (this.M || this.l.a() || this.K) {
            return false;
        }
        if (this.x && this.E == 0) {
            return false;
        }
        boolean zA = this.n.a();
        if (this.l.c()) {
            return zA;
        }
        p();
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.tj
    public final boolean f() {
        return this.l.c() && this.n.d();
    }

    @Override // com.yandex.mobile.ads.impl.tj
    public final long e() {
        if (this.E == 0) {
            return Long.MIN_VALUE;
        }
        return d();
    }

    @Override // com.yandex.mobile.ads.impl.tj
    public final long c() {
        if (!this.D) {
            this.g.c();
            this.D = true;
        }
        if (!this.C) {
            return C.TIME_UNSET;
        }
        if (!this.M && q() <= this.L) {
            return C.TIME_UNSET;
        }
        this.C = false;
        return this.I;
    }

    @Override // com.yandex.mobile.ads.impl.tj
    public final long d() {
        long jR;
        boolean[] zArr = o().c;
        if (this.M) {
            return Long.MIN_VALUE;
        }
        if (s()) {
            return this.J;
        }
        if (this.z) {
            int length = this.u.length;
            jR = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                if (zArr[i] && !this.u[i].i()) {
                    jR = Math.min(jR, this.u[i].h());
                }
            }
        } else {
            jR = Long.MAX_VALUE;
        }
        if (jR == Long.MAX_VALUE) {
            jR = r();
        }
        return jR == Long.MIN_VALUE ? this.I : jR;
    }

    @Override // com.yandex.mobile.ads.impl.tj
    public final long a(long j) {
        d dVarO = o();
        on onVar = dVarO.a;
        boolean[] zArr = dVarO.c;
        if (!onVar.a()) {
            j = 0;
        }
        this.C = false;
        this.I = j;
        if (s()) {
            this.J = j;
            return j;
        }
        if (this.A != 7 && a(zArr, j)) {
            return j;
        }
        this.K = false;
        this.J = j;
        this.M = false;
        if (this.l.c()) {
            this.l.d();
        } else {
            this.l.b();
            for (tq tqVar : this.u) {
                tqVar.b();
            }
        }
        return j;
    }

    @Override // com.yandex.mobile.ads.impl.tj
    public final long a(long j, lt ltVar) {
        on onVar = o().a;
        if (!onVar.a()) {
            return 0L;
        }
        on.a aVarA = onVar.a(j);
        return yw.a(j, ltVar, aVarA.a.b, aVarA.b.b);
    }

    final boolean b(int i) {
        return !m() && this.u[i].a(this.M);
    }

    final void c(int i) throws IOException {
        this.u[i].e();
    }

    final int a(int i, lf lfVar, ne neVar, boolean z) {
        if (m()) {
            return -3;
        }
        d(i);
        int iA = this.u[i].a(lfVar, neVar, z, this.M, this.I);
        if (iA == -3) {
            e(i);
        }
        return iA;
    }

    final int a(int i, long j) {
        int iA;
        if (m()) {
            return 0;
        }
        d(i);
        tq tqVar = this.u[i];
        if (this.M && j > tqVar.h()) {
            iA = tqVar.j();
        } else {
            iA = tqVar.a(j);
        }
        if (iA == 0) {
            e(i);
        }
        return iA;
    }

    private void d(int i) {
        d dVarO = o();
        boolean[] zArr = dVarO.e;
        if (zArr[i]) {
            return;
        }
        le leVarA = dVarO.b.a(i).a(0);
        this.g.a(yh.f(leVarA.i), leVarA, this.I);
        zArr[i] = true;
    }

    private void e(int i) {
        boolean[] zArr = o().c;
        if (this.K && zArr[i]) {
            if (this.u[i].a(false)) {
                return;
            }
            this.J = 0L;
            this.K = false;
            this.C = true;
            this.I = 0L;
            this.L = 0;
            for (tq tqVar : this.u) {
                tqVar.b();
            }
            ((tj.a) xu.b(this.r)).a(this);
        }
    }

    private boolean m() {
        return this.C || s();
    }

    @Override // com.yandex.mobile.ads.impl.od
    public final op a(int i) {
        return a(new f(i, false));
    }

    @Override // com.yandex.mobile.ads.impl.od
    public final void a() {
        this.w = true;
        this.q.post(this.o);
    }

    @Override // com.yandex.mobile.ads.impl.od
    public final void a(on onVar) {
        if (this.t != null) {
            onVar = new on.b(C.TIME_UNSET);
        }
        this.s = onVar;
        this.q.post(this.o);
    }

    final op i() {
        return a(new f(0, true));
    }

    @Override // com.yandex.mobile.ads.impl.tq.b
    public final void j() {
        this.q.post(this.o);
    }

    private op a(f fVar) {
        int length = this.u.length;
        for (int i = 0; i < length; i++) {
            if (fVar.equals(this.v[i])) {
                return this.u[i];
            }
        }
        tq tqVar = new tq(this.i, this.q.getLooper(), this.e);
        tqVar.a(this);
        int i2 = length + 1;
        f[] fVarArr = (f[]) Arrays.copyOf(this.v, i2);
        fVarArr[length] = fVar;
        this.v = (f[]) yw.a((Object[]) fVarArr);
        tq[] tqVarArr = (tq[]) Arrays.copyOf(this.u, i2);
        tqVarArr[length] = tqVar;
        this.u = (tq[]) yw.a((Object[]) tqVarArr);
        return tqVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        rx rxVarA;
        on onVar = this.s;
        if (this.N || this.x || !this.w || onVar == null) {
            return;
        }
        boolean z = false;
        for (tq tqVar : this.u) {
            if (tqVar.g() == null) {
                return;
            }
        }
        this.n.b();
        int length = this.u.length;
        tu[] tuVarArr = new tu[length];
        boolean[] zArr = new boolean[length];
        this.F = onVar.b();
        for (int i = 0; i < length; i++) {
            le leVarG = this.u[i].g();
            String str = leVarG.i;
            boolean zA = yh.a(str);
            boolean z2 = zA || yh.b(str);
            zArr[i] = z2;
            this.z = z2 | this.z;
            sj sjVar = this.t;
            if (sjVar != null) {
                if (zA || this.v[i].b) {
                    rx rxVar = leVarG.g;
                    if (rxVar == null) {
                        rxVarA = new rx(sjVar);
                    } else {
                        rxVarA = rxVar.a(sjVar);
                    }
                    leVarG = leVarG.a(rxVarA);
                }
                if (zA && leVarG.e == -1 && sjVar.a != -1) {
                    leVarG = leVarG.b(sjVar.a);
                }
            }
            if (leVarG.l != null) {
                leVarG = leVarG.a(this.e.b(leVarG.l));
            }
            tuVarArr[i] = new tu(leVarG);
        }
        if (this.G == -1 && onVar.b() == C.TIME_UNSET) {
            z = true;
        }
        this.H = z;
        this.A = z ? 7 : 1;
        this.y = new d(onVar, new tv(tuVarArr), zArr);
        this.x = true;
        this.h.a(this.F, onVar.a(), this.H);
        ((tj.a) xu.b(this.r)).a((tj) this);
    }

    private d o() {
        return (d) xu.b(this.y);
    }

    private void a(a aVar) {
        if (this.G == -1) {
            this.G = aVar.l;
        }
    }

    private void p() {
        a aVar = new a(this.c, this.d, this.m, this, this.n);
        if (this.x) {
            on onVar = o().a;
            xu.b(s());
            long j = this.F;
            if (j != C.TIME_UNSET && this.J > j) {
                this.M = true;
                this.J = C.TIME_UNSET;
                return;
            } else {
                a.a(aVar, onVar.a(this.J).a.c, this.J);
                this.J = C.TIME_UNSET;
            }
        }
        this.L = q();
        this.g.a(aVar.k, aVar.j, this.F, this.l.a(aVar, this, this.f.a(this.A)));
    }

    private boolean a(boolean[] zArr, long j) {
        int length = this.u.length;
        for (int i = 0; i < length; i++) {
            if (!this.u[i].a(j, false) && (zArr[i] || !this.z)) {
                return false;
            }
        }
        return true;
    }

    private int q() {
        int iC = 0;
        for (tq tqVar : this.u) {
            iC += tqVar.c();
        }
        return iC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long r() {
        long jMax = Long.MIN_VALUE;
        for (tq tqVar : this.u) {
            jMax = Math.max(jMax, tqVar.h());
        }
        return jMax;
    }

    private boolean s() {
        return this.J != C.TIME_UNSET;
    }

    private final class e implements tr {
        private final int b;

        public e(int i) {
            this.b = i;
        }

        @Override // com.yandex.mobile.ads.impl.tr
        public final boolean b() {
            return tn.this.b(this.b);
        }

        @Override // com.yandex.mobile.ads.impl.tr
        public final void c() throws IOException {
            tn.this.c(this.b);
        }

        @Override // com.yandex.mobile.ads.impl.tr
        public final int a(lf lfVar, ne neVar, boolean z) {
            return tn.this.a(this.b, lfVar, neVar, z);
        }

        @Override // com.yandex.mobile.ads.impl.tr
        public final int a(long j) {
            return tn.this.a(this.b, j);
        }
    }

    final class a implements ti.a, wv.d {
        private final Uri b;
        private final wx c;
        private final b d;
        private final od e;
        private final xz f;
        private volatile boolean h;
        private long j;
        private op m;
        private boolean n;
        private final om g = new om();
        private boolean i = true;
        private long l = -1;
        private wk k = a(0);

        public a(Uri uri, wi wiVar, b bVar, od odVar, xz xzVar) {
            this.b = uri;
            this.c = new wx(wiVar);
            this.d = bVar;
            this.e = odVar;
            this.f = xzVar;
        }

        @Override // com.yandex.mobile.ads.impl.wv.d
        public final void a() {
            this.h = true;
        }

        @Override // com.yandex.mobile.ads.impl.wv.d
        public final void b() throws Throwable {
            int iA = 0;
            while (iA == 0 && !this.h) {
                ny nyVar = null;
                try {
                    long jC = this.g.a;
                    wk wkVarA = a(jC);
                    this.k = wkVarA;
                    long jA = this.c.a(wkVarA);
                    this.l = jA;
                    if (jA != -1) {
                        this.l = jA + jC;
                    }
                    Uri uri = (Uri) xu.b(this.c.a());
                    tn.this.t = sj.a(this.c.b());
                    wi tiVar = this.c;
                    if (tn.this.t != null && tn.this.t.f != -1) {
                        tiVar = new ti(this.c, tn.this.t.f, this);
                        op opVarI = tn.this.i();
                        this.m = opVarI;
                        opVarI.a(tn.b);
                    }
                    ny nyVar2 = new ny(tiVar, jC, this.l);
                    try {
                        ob obVarA = this.d.a(nyVar2, this.e, uri);
                        if (tn.this.t != null && (obVarA instanceof pi)) {
                            ((pi) obVarA).a();
                        }
                        if (this.i) {
                            obVarA.a(jC, this.j);
                            this.i = false;
                        }
                        while (iA == 0 && !this.h) {
                            this.f.c();
                            iA = obVarA.a(nyVar2, this.g);
                            if (nyVar2.c() > tn.this.k + jC) {
                                jC = nyVar2.c();
                                this.f.b();
                                tn.this.q.post(tn.this.p);
                            }
                        }
                        if (iA == 1) {
                            iA = 0;
                        } else {
                            this.g.a = nyVar2.c();
                        }
                        yw.a((wi) this.c);
                    } catch (Throwable th) {
                        th = th;
                        nyVar = nyVar2;
                        if (iA != 1 && nyVar != null) {
                            this.g.a = nyVar.c();
                        }
                        yw.a((wi) this.c);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }

        @Override // com.yandex.mobile.ads.impl.ti.a
        public final void a(yk ykVar) {
            long jMax = !this.n ? this.j : Math.max(tn.this.r(), this.j);
            int iB = ykVar.b();
            op opVar = (op) xu.b(this.m);
            opVar.a(ykVar, iB);
            opVar.a(jMax, 1, iB, 0, null);
            this.n = true;
        }

        private wk a(long j) {
            return new wk(this.b, j, tn.this.j, tn.a);
        }

        static /* synthetic */ void a(a aVar, long j, long j2) {
            aVar.g.a = j;
            aVar.j = j2;
            aVar.i = true;
            aVar.n = false;
        }
    }

    private static final class b {
        private final ob[] a;
        private ob b;

        public b(ob[] obVarArr) {
            this.a = obVarArr;
        }

        public final ob a(oc ocVar, od odVar, Uri uri) throws InterruptedException, IOException {
            ob obVar = this.b;
            if (obVar != null) {
                return obVar;
            }
            ob[] obVarArr = this.a;
            if (obVarArr.length == 1) {
                this.b = obVarArr[0];
            } else {
                for (ob obVar2 : obVarArr) {
                    try {
                        if (obVar2.a(ocVar)) {
                            this.b = obVar2;
                            ocVar.a();
                            break;
                        }
                        continue;
                    } catch (EOFException unused) {
                    } catch (Throwable th) {
                        ocVar.a();
                        throw th;
                    }
                    ocVar.a();
                }
                if (this.b == null) {
                    throw new tw("None of the available extractors (" + yw.b(this.a) + ") could read the stream.", uri);
                }
            }
            this.b.a(odVar);
            return this.b;
        }

        public final void a() {
            if (this.b != null) {
                this.b = null;
            }
        }
    }

    private static final class d {
        public final on a;
        public final tv b;
        public final boolean[] c;
        public final boolean[] d;
        public final boolean[] e;

        public d(on onVar, tv tvVar, boolean[] zArr) {
            this.a = onVar;
            this.b = tvVar;
            this.c = zArr;
            this.d = new boolean[tvVar.b];
            this.e = new boolean[tvVar.b];
        }
    }

    private static final class f {
        public final int a;
        public final boolean b;

        public f(int i, boolean z) {
            this.a = i;
            this.b = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                f fVar = (f) obj;
                if (this.a == fVar.a && this.b == fVar.b) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return (this.a * 31) + (this.b ? 1 : 0);
        }
    }

    static {
        HashMap map = new HashMap();
        map.put(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_NAME, "1");
        a = Collections.unmodifiableMap(map);
        b = le.a("icy", MimeTypes.APPLICATION_ICY, Long.MAX_VALUE);
    }
}
