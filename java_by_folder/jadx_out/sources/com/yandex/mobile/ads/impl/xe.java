package com.yandex.mobile.ads.impl;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.cache.ContentMetadata;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class xe implements wi {
    private final xb a;
    private final wi b;
    private final wi c;
    private final wi d;
    private final xj e;
    private final a f;
    private final boolean g;
    private final boolean h;
    private final boolean i;
    private wi j;
    private boolean k;
    private Uri l;
    private Uri m;
    private int n;
    private byte[] o;
    private Map<String, String> p = Collections.emptyMap();
    private int q;
    private String r;
    private long s;
    private long t;
    private xk u;
    private boolean v;
    private boolean w;
    private long x;
    private long y;

    public interface a {
    }

    public xe(xb xbVar, wi wiVar, wi wiVar2, wh whVar, int i, a aVar, xj xjVar) {
        this.a = xbVar;
        this.b = wiVar2;
        this.e = xjVar == null ? xl.a : xjVar;
        this.g = (i & 1) != 0;
        this.h = (i & 2) != 0;
        this.i = (i & 4) != 0;
        this.d = wiVar;
        if (whVar != null) {
            this.c = new wy(wiVar, whVar);
        } else {
            this.c = null;
        }
        this.f = aVar;
    }

    @Override // com.yandex.mobile.ads.impl.wi
    public final void a(wz wzVar) {
        this.b.a(wzVar);
        this.d.a(wzVar);
    }

    @Override // com.yandex.mobile.ads.impl.wi
    public final long a(wk wkVar) throws IOException {
        byte b;
        try {
            this.r = this.e.buildCacheKey(wkVar);
            Uri uri = wkVar.a;
            this.l = uri;
            String strA = this.a.a(this.r).a(ContentMetadata.KEY_REDIRECTED_URI);
            Uri uri2 = strA == null ? null : Uri.parse(strA);
            if (uri2 != null) {
                uri = uri2;
            }
            this.m = uri;
            this.n = wkVar.b;
            this.o = wkVar.c;
            this.p = wkVar.d;
            this.q = wkVar.i;
            this.s = wkVar.f;
            boolean z = true;
            if (this.h && this.v) {
                b = 0;
            } else {
                b = (this.i && wkVar.g == -1) ? (byte) 1 : (byte) -1;
            }
            if (b == -1) {
                z = false;
            }
            this.w = z;
            if (wkVar.g != -1 || this.w) {
                this.t = wkVar.g;
            } else {
                long jA = xo.CC.a(this.a.a(this.r));
                this.t = jA;
                if (jA != -1) {
                    long j = jA - wkVar.f;
                    this.t = j;
                    if (j <= 0) {
                        throw new wj();
                    }
                }
            }
            a(false);
            return this.t;
        } catch (Throwable th) {
            a(th);
            throw th;
        }
    }

    @Override // com.yandex.mobile.ads.impl.wi
    public final int a(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        if (this.t == 0) {
            return -1;
        }
        try {
            if (this.s >= this.y) {
                a(true);
            }
            int iA = this.j.a(bArr, i, i2);
            if (iA != -1) {
                if (g()) {
                    this.x += (long) iA;
                }
                long j = iA;
                this.s += j;
                if (this.t != -1) {
                    this.t -= j;
                }
            } else if (this.k) {
                d();
            } else {
                if (this.t <= 0) {
                    if (this.t == -1) {
                    }
                }
                i();
                a(false);
                return a(bArr, i, i2);
            }
            return iA;
        } catch (IOException e) {
            if (this.k && xl.a(e)) {
                d();
                return -1;
            }
            a(e);
            throw e;
        } catch (Throwable th) {
            a(th);
            throw th;
        }
    }

    @Override // com.yandex.mobile.ads.impl.wi
    public final Uri a() {
        return this.m;
    }

    @Override // com.yandex.mobile.ads.impl.wi
    public final Map<String, List<String>> b() {
        if (e()) {
            return this.d.b();
        }
        return Collections.emptyMap();
    }

    @Override // com.yandex.mobile.ads.impl.wi
    public final void c() throws IOException {
        this.l = null;
        this.m = null;
        this.n = 1;
        this.o = null;
        this.p = Collections.emptyMap();
        this.q = 0;
        this.s = 0L;
        this.r = null;
        if (this.f != null && this.x > 0) {
            this.a.a();
            this.x = 0L;
        }
        try {
            i();
        } catch (Throwable th) {
            a(th);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00da  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ee A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x0114  */
    /* JADX WARN: Code duplicated, block: B:57:0x0116  */
    /* JADX WARN: Code duplicated, block: B:65:0x0138  */
    /* JADX WARN: Code duplicated, block: B:67:0x0149  */
    /* JADX WARN: Code duplicated, block: B:71:0x0154  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:? A[RETURN, SYNTHETIC] */
    private void a(boolean z) throws IOException {
        xk xkVarA;
        long jMin;
        wi wiVar;
        wk wkVar;
        xk xkVar;
        wk wkVar2;
        wi wiVar2;
        long j;
        boolean z2;
        long jA;
        xp xpVar;
        if (this.w) {
            xkVarA = null;
        } else if (this.g) {
            try {
                xkVarA = this.a.a(this.r, this.s);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            xkVarA = this.a.b(this.r, this.s);
        }
        if (xkVarA == null) {
            wiVar2 = this.d;
            Uri uri = this.l;
            int i = this.n;
            byte[] bArr = this.o;
            long j2 = this.s;
            wkVar2 = new wk(uri, i, bArr, j2, j2, this.t, this.r, this.q, this.p);
        } else {
            if (xkVarA.d) {
                Uri uriFromFile = Uri.fromFile(xkVarA.e);
                long j3 = this.s - xkVarA.b;
                long jMin2 = xkVarA.c - j3;
                long j4 = this.t;
                if (j4 != -1) {
                    jMin2 = Math.min(jMin2, j4);
                }
                wkVar2 = new wk(uriFromFile, this.s, j3, jMin2, this.r, this.q);
                wiVar2 = this.b;
            } else {
                if (xkVarA.a()) {
                    jMin = this.t;
                } else {
                    jMin = xkVarA.c;
                    long j5 = this.t;
                    if (j5 != -1) {
                        jMin = Math.min(jMin, j5);
                    }
                }
                Uri uri2 = this.l;
                int i2 = this.n;
                byte[] bArr2 = this.o;
                long j6 = this.s;
                wk wkVar3 = new wk(uri2, i2, bArr2, j6, j6, jMin, this.r, this.q, this.p);
                wiVar = this.c;
                if (wiVar != null) {
                    xkVar = xkVarA;
                    wkVar = wkVar3;
                } else {
                    wiVar = this.d;
                    this.a.a(xkVarA);
                    wkVar = wkVar3;
                    xkVar = null;
                }
            }
            if (this.w && wiVar == this.d) {
                j = this.s + 102400;
            } else {
                j = Long.MAX_VALUE;
            }
            this.y = j;
            if (z) {
                xu.b(f());
                if (wiVar == this.d) {
                    return;
                }
                try {
                    i();
                } catch (Throwable th) {
                    if (xkVar.b()) {
                        this.a.a(xkVar);
                        throw th;
                    }
                    throw th;
                }
            }
            if (xkVar != null && xkVar.b()) {
                this.u = xkVar;
            }
            this.j = wiVar;
            if (wkVar.g == -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.k = z2;
            jA = wiVar.a(wkVar);
            xpVar = new xp();
            if (this.k && jA != -1) {
                this.t = jA;
                xp.a(xpVar, this.s + jA);
            }
            if (e()) {
                Uri uriA = this.j.a();
                this.m = uriA;
                xp.a(xpVar, this.l.equals(uriA) ^ true ? this.m : null);
            }
            if (h()) {
                this.a.a(this.r, xpVar);
            }
        }
        wiVar = wiVar2;
        xkVar = xkVarA;
        wkVar = wkVar2;
        if (this.w) {
            j = Long.MAX_VALUE;
        } else {
            j = Long.MAX_VALUE;
        }
        this.y = j;
        if (z) {
            xu.b(f());
            if (wiVar == this.d) {
                return;
            } else {
                i();
            }
        }
        if (xkVar != null) {
            this.u = xkVar;
        }
        this.j = wiVar;
        if (wkVar.g == -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.k = z2;
        jA = wiVar.a(wkVar);
        xpVar = new xp();
        if (this.k) {
            this.t = jA;
            xp.a(xpVar, this.s + jA);
        }
        if (e()) {
            Uri uriA2 = this.j.a();
            this.m = uriA2;
            xp.a(xpVar, this.l.equals(uriA2) ^ true ? this.m : null);
        }
        if (h()) {
            this.a.a(this.r, xpVar);
        }
    }

    private void d() throws IOException {
        this.t = 0L;
        if (h()) {
            xp xpVar = new xp();
            xp.a(xpVar, this.s);
            this.a.a(this.r, xpVar);
        }
    }

    private boolean e() {
        return !g();
    }

    private boolean f() {
        return this.j == this.d;
    }

    private boolean g() {
        return this.j == this.b;
    }

    private boolean h() {
        return this.j == this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void i() throws IOException {
        wi wiVar = this.j;
        if (wiVar == null) {
            return;
        }
        try {
            wiVar.c();
        } finally {
            this.j = null;
            this.k = false;
            xk xkVar = this.u;
            if (xkVar != null) {
                this.a.a(xkVar);
                this.u = null;
            }
        }
    }

    private void a(Throwable th) {
        if (g() || (th instanceof xb.a)) {
            this.v = true;
        }
    }
}
