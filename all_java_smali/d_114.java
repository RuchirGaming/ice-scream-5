package com.fyber.inneractive.sdk.player.c.j.a;

import android.net.Uri;
import com.fyber.inneractive.sdk.player.c.j.t;
import java.io.IOException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class d implements com.fyber.inneractive.sdk.player.c.j.g {
    private final com.fyber.inneractive.sdk.player.c.j.a.a a;
    private final com.fyber.inneractive.sdk.player.c.j.g b;
    private final com.fyber.inneractive.sdk.player.c.j.g c;
    private final com.fyber.inneractive.sdk.player.c.j.g d;
    private final a e;
    private final boolean f;
    private final boolean g;
    private final boolean h;
    private com.fyber.inneractive.sdk.player.c.j.g i;
    private boolean j;
    private Uri k;
    private int l;
    private String m;
    private long n;
    private long o;
    private g p;
    private boolean q;
    private boolean r;
    private long s;

    public interface a {
    }

    public d(com.fyber.inneractive.sdk.player.c.j.a.a aVar, com.fyber.inneractive.sdk.player.c.j.g gVar, com.fyber.inneractive.sdk.player.c.j.g gVar2, com.fyber.inneractive.sdk.player.c.j.f fVar, int i, a aVar2) {
        this.a = aVar;
        this.b = gVar2;
        this.f = (i & 1) != 0;
        this.g = (i & 2) != 0;
        this.h = (i & 4) != 0;
        this.d = gVar;
        if (fVar != null) {
            this.c = new t(gVar, fVar);
        } else {
            this.c = null;
        }
        this.e = aVar2;
    }

    @Override // com.fyber.inneractive.sdk.player.c.j.g
    public final long a(com.fyber.inneractive.sdk.player.c.j.i iVar) throws IOException {
        try {
            this.k = iVar.a;
            this.l = iVar.g;
            this.m = iVar.f != null ? iVar.f : iVar.a.toString();
            this.n = iVar.d;
            this.r = (this.g && this.q) || (iVar.e == -1 && this.h);
            if (iVar.e != -1 || this.r) {
                this.o = iVar.e;
            } else {
                long jA = this.a.a(this.m);
                this.o = jA;
                if (jA != -1) {
                    long j = jA - iVar.d;
                    this.o = j;
                    if (j <= 0) {
                        throw new com.fyber.inneractive.sdk.player.c.j.h();
                    }
                }
            }
            a(true);
            return this.o;
        } catch (IOException e) {
            a(e);
            throw e;
        }
    }

    @Override // com.fyber.inneractive.sdk.player.c.j.g
    public final int a(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        if (this.o == 0) {
            return -1;
        }
        try {
            int iA = this.i.a(bArr, i, i2);
            if (iA >= 0) {
                if (this.i == this.b) {
                    this.s += (long) iA;
                }
                long j = iA;
                this.n += j;
                if (this.o != -1) {
                    this.o -= j;
                }
            } else {
                if (this.j) {
                    a(this.n);
                    this.o = 0L;
                }
                c();
                if ((this.o > 0 || this.o == -1) && a(false)) {
                    return a(bArr, i, i2);
                }
            }
            return iA;
        } catch (IOException e) {
            a(e);
            throw e;
        }
    }

    @Override // com.fyber.inneractive.sdk.player.c.j.g
    public final Uri a() {
        com.fyber.inneractive.sdk.player.c.j.g gVar = this.i;
        return gVar == this.d ? gVar.a() : this.k;
    }

    @Override // com.fyber.inneractive.sdk.player.c.j.g
    public final void b() throws IOException {
        this.k = null;
        if (this.e != null && this.s > 0) {
            this.a.a();
            this.s = 0L;
        }
        try {
            c();
        } catch (IOException e) {
            a(e);
            throw e;
        }
    }

    private boolean a(boolean z) throws IOException {
        g gVarA;
        long jMin;
        com.fyber.inneractive.sdk.player.c.j.i iVar;
        IOException iOException = null;
        if (this.r) {
            gVarA = null;
        } else if (this.f) {
            try {
                gVarA = this.a.a(this.m, this.n);
            } catch (InterruptedException unused) {
                throw new InterruptedIOException();
            }
        } else {
            gVarA = this.a.b(this.m, this.n);
        }
        boolean z2 = true;
        if (gVarA == null) {
            this.i = this.d;
            iVar = new com.fyber.inneractive.sdk.player.c.j.i(this.k, this.n, this.o, this.m, this.l);
        } else if (gVarA.d) {
            Uri uriFromFile = Uri.fromFile(gVarA.e);
            long j = this.n - gVarA.b;
            long jMin2 = gVarA.c - j;
            long j2 = this.o;
            if (j2 != -1) {
                jMin2 = Math.min(jMin2, j2);
            }
            com.fyber.inneractive.sdk.player.c.j.i iVar2 = new com.fyber.inneractive.sdk.player.c.j.i(uriFromFile, this.n, j, jMin2, this.m, this.l);
            this.i = this.b;
            iVar = iVar2;
        } else {
            if (gVarA.c == -1) {
                jMin = this.o;
            } else {
                jMin = gVarA.c;
                long j3 = this.o;
                if (j3 != -1) {
                    jMin = Math.min(jMin, j3);
                }
            }
            iVar = new com.fyber.inneractive.sdk.player.c.j.i(this.k, this.n, jMin, this.m, this.l);
            com.fyber.inneractive.sdk.player.c.j.g gVar = this.c;
            if (gVar != null) {
                this.i = gVar;
                this.p = gVarA;
            } else {
                this.i = this.d;
                this.a.a(gVarA);
            }
        }
        this.j = iVar.e == -1;
        long jA = 0;
        try {
            jA = this.i.a(iVar);
        } catch (IOException e) {
            if (!z && this.j) {
                Throwable cause = e;
                while (true) {
                    if (cause == null) {
                        iOException = e;
                        break;
                    }
                    if ((cause instanceof com.fyber.inneractive.sdk.player.c.j.h) && ((com.fyber.inneractive.sdk.player.c.j.h) cause).a == 0) {
                        break;
                    }
                    cause = cause.getCause();
                }
            } else {
                iOException = e;
                break;
            }
            if (iOException != null) {
                throw iOException;
            }
            z2 = false;
        }
        if (this.j && jA != -1) {
            this.o = jA;
            a(iVar.d + this.o);
        }
        return z2;
    }

    private void a(long j) throws IOException {
        if (this.i == this.c) {
            this.a.c(this.m, j);
        }
    }

    private void c() throws IOException {
        com.fyber.inneractive.sdk.player.c.j.g gVar = this.i;
        if (gVar == null) {
            return;
        }
        try {
            gVar.b();
            this.i = null;
            this.j = false;
        } finally {
            g gVar2 = this.p;
            if (gVar2 != null) {
                this.a.a(gVar2);
                this.p = null;
            }
        }
    }

    private void a(IOException iOException) {
        if (this.i == this.b || (iOException instanceof com.fyber.inneractive.sdk.player.c.j.a.a.C0111a)) {
            this.q = true;
        }
    }
}
