package com.bytedance.sdk.a.b.a.b;

import com.bytedance.sdk.a.b.a.e.o;
import com.bytedance.sdk.a.b.ac;
import com.bytedance.sdk.a.b.j;
import com.bytedance.sdk.a.b.p;
import com.bytedance.sdk.a.b.t;
import com.bytedance.sdk.a.b.v;
import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.List;

/* JADX INFO: compiled from: StreamAllocation.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class g {
    static final /* synthetic */ boolean d = !g.class.desiredAssertionStatus();
    public final com.bytedance.sdk.a.b.a a;
    public final com.bytedance.sdk.a.b.e b;
    public final p c;
    private f.a e;
    private ac f;
    private final j g;
    private final Object h;
    private final f i;
    private int j;
    private c k;
    private boolean l;
    private boolean m;
    private boolean n;
    private com.bytedance.sdk.a.b.a.c.c o;

    public g(j jVar, com.bytedance.sdk.a.b.a aVar, com.bytedance.sdk.a.b.e eVar, p pVar, Object obj) {
        this.g = jVar;
        this.a = aVar;
        this.b = eVar;
        this.c = pVar;
        this.i = new f(aVar, g(), eVar, pVar);
        this.h = obj;
    }

    public com.bytedance.sdk.a.b.a.c.c a(v vVar, t.a aVar, boolean z) {
        try {
            com.bytedance.sdk.a.b.a.c.c cVarA = a(aVar.b(), aVar.c(), aVar.d(), vVar.r(), z).a(vVar, aVar, this);
            synchronized (this.g) {
                this.o = cVarA;
            }
            return cVarA;
        } catch (IOException e) {
            throw new e(e);
        }
    }

    private c a(int i, int i2, int i3, boolean z, boolean z2) throws Throwable {
        while (true) {
            c cVarA = a(i, i2, i3, z);
            synchronized (this.g) {
                if (cVarA.b == 0) {
                    return cVarA;
                }
                if (cVarA.a(z2)) {
                    return cVarA;
                }
                d();
            }
        }
    }

    private c a(int i, int i2, int i3, boolean z) throws Throwable {
        Socket socketF;
        Socket socketA;
        c cVar;
        c cVar2;
        ac acVarB;
        boolean z2;
        boolean z3;
        f.a aVar;
        synchronized (this.g) {
            if (this.m) {
                throw new IllegalStateException("released");
            }
            if (this.o != null) {
                throw new IllegalStateException("codec != null");
            }
            if (this.n) {
                throw new IOException("Canceled");
            }
            c cVar3 = this.k;
            socketF = f();
            socketA = null;
            if (this.k != null) {
                cVar2 = this.k;
                cVar = null;
            } else {
                cVar = cVar3;
                cVar2 = null;
            }
            if (!this.l) {
                cVar = null;
            }
            if (cVar2 == null) {
                com.bytedance.sdk.a.b.a.a.a.a(this.g, this.a, this, null);
                if (this.k != null) {
                    cVar2 = this.k;
                    acVarB = null;
                    z2 = true;
                } else {
                    acVarB = this.f;
                }
            } else {
                acVarB = null;
            }
            z2 = false;
        }
        com.bytedance.sdk.a.b.a.c.a(socketF);
        if (cVar != null) {
            this.c.b(this.b, cVar);
        }
        if (z2) {
            this.c.a(this.b, cVar2);
        }
        if (cVar2 != null) {
            return cVar2;
        }
        if (acVarB != null || ((aVar = this.e) != null && aVar.a())) {
            z3 = false;
        } else {
            this.e = this.i.b();
            z3 = true;
        }
        synchronized (this.g) {
            if (this.n) {
                throw new IOException("Canceled");
            }
            if (z3) {
                List<ac> listC = this.e.c();
                int size = listC.size();
                for (int i4 = 0; i4 < size; i4++) {
                    ac acVar = listC.get(i4);
                    com.bytedance.sdk.a.b.a.a.a.a(this.g, this.a, this, acVar);
                    if (this.k != null) {
                        cVar2 = this.k;
                        this.f = acVar;
                        z2 = true;
                        break;
                    }
                }
            }
            if (!z2) {
                if (acVarB == null) {
                    acVarB = this.e.b();
                }
                this.f = acVarB;
                this.j = 0;
                cVar2 = new c(this.g, acVarB);
                a(cVar2, false);
            }
        }
        if (z2) {
            this.c.a(this.b, cVar2);
            return cVar2;
        }
        cVar2.a(i, i2, i3, z, this.b, this.c);
        g().b(cVar2.a());
        synchronized (this.g) {
            this.l = true;
            com.bytedance.sdk.a.b.a.a.a.b(this.g, cVar2);
            if (cVar2.d()) {
                socketA = com.bytedance.sdk.a.b.a.a.a.a(this.g, this.a, this);
                cVar2 = this.k;
            }
        }
        com.bytedance.sdk.a.b.a.c.a(socketA);
        this.c.a(this.b, cVar2);
        return cVar2;
    }

    private Socket f() {
        if (!d && !Thread.holdsLock(this.g)) {
            throw new AssertionError();
        }
        c cVar = this.k;
        if (cVar == null || !cVar.a) {
            return null;
        }
        return a(false, false, true);
    }

    public void a(boolean z, com.bytedance.sdk.a.b.a.c.c cVar, long j, IOException iOException) {
        c cVar2;
        Socket socketA;
        boolean z2;
        this.c.b(this.b, j);
        synchronized (this.g) {
            if (cVar != null) {
                if (cVar == this.o) {
                    if (!z) {
                        this.k.b++;
                    }
                    cVar2 = this.k;
                    socketA = a(z, false, true);
                    if (this.k != null) {
                        cVar2 = null;
                    }
                    z2 = this.m;
                }
            }
            throw new IllegalStateException("expected " + this.o + " but was " + cVar);
        }
        com.bytedance.sdk.a.b.a.c.a(socketA);
        if (cVar2 != null) {
            this.c.b(this.b, cVar2);
        }
        if (iOException != null) {
            this.c.a(this.b, iOException);
        } else if (z2) {
            this.c.g(this.b);
        }
    }

    public com.bytedance.sdk.a.b.a.c.c a() {
        com.bytedance.sdk.a.b.a.c.c cVar;
        synchronized (this.g) {
            cVar = this.o;
        }
        return cVar;
    }

    private d g() {
        return com.bytedance.sdk.a.b.a.a.a.a(this.g);
    }

    public synchronized c b() {
        return this.k;
    }

    public void c() {
        c cVar;
        Socket socketA;
        synchronized (this.g) {
            cVar = this.k;
            socketA = a(false, true, false);
            if (this.k != null) {
                cVar = null;
            }
        }
        com.bytedance.sdk.a.b.a.c.a(socketA);
        if (cVar != null) {
            this.c.b(this.b, cVar);
        }
    }

    public void d() {
        c cVar;
        Socket socketA;
        synchronized (this.g) {
            cVar = this.k;
            socketA = a(true, false, false);
            if (this.k != null) {
                cVar = null;
            }
        }
        com.bytedance.sdk.a.b.a.c.a(socketA);
        if (cVar != null) {
            this.c.b(this.b, cVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005d  */
    private Socket a(boolean z, boolean z2, boolean z3) {
        Socket socketB;
        if (!d && !Thread.holdsLock(this.g)) {
            throw new AssertionError();
        }
        if (z3) {
            this.o = null;
        }
        if (z2) {
            this.m = true;
        }
        c cVar = this.k;
        if (cVar == null) {
            return null;
        }
        if (z) {
            cVar.a = true;
        }
        if (this.o != null) {
            return null;
        }
        if (!this.m && !this.k.a) {
            return null;
        }
        b(this.k);
        if (this.k.d.isEmpty()) {
            this.k.e = System.nanoTime();
            if (com.bytedance.sdk.a.b.a.a.a.a(this.g, this.k)) {
                socketB = this.k.b();
            } else {
                socketB = null;
            }
        } else {
            socketB = null;
        }
        this.k = null;
        return socketB;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004b  */
    public void a(IOException iOException) {
        c cVar;
        boolean z;
        Socket socketA;
        synchronized (this.g) {
            cVar = null;
            if (iOException instanceof o) {
                o oVar = (o) iOException;
                if (oVar.a == com.bytedance.sdk.a.b.a.e.b.REFUSED_STREAM) {
                    this.j++;
                }
                if (oVar.a != com.bytedance.sdk.a.b.a.e.b.REFUSED_STREAM || this.j > 1) {
                    this.f = null;
                    z = true;
                } else {
                    z = false;
                }
            } else if (this.k == null || (this.k.d() && !(iOException instanceof com.bytedance.sdk.a.b.a.e.a))) {
                z = false;
            } else {
                if (this.k.b == 0) {
                    if (this.f != null && iOException != null) {
                        this.i.a(this.f, iOException);
                    }
                    this.f = null;
                }
                z = true;
            }
            c cVar2 = this.k;
            socketA = a(z, false, true);
            if (this.k == null && this.l) {
                cVar = cVar2;
            }
        }
        com.bytedance.sdk.a.b.a.c.a(socketA);
        if (cVar != null) {
            this.c.b(this.b, cVar);
        }
    }

    public void a(c cVar, boolean z) {
        if (!d && !Thread.holdsLock(this.g)) {
            throw new AssertionError();
        }
        if (this.k != null) {
            throw new IllegalStateException();
        }
        this.k = cVar;
        this.l = z;
        cVar.d.add(new a(this, this.h));
    }

    private void b(c cVar) {
        int size = cVar.d.size();
        for (int i = 0; i < size; i++) {
            if (cVar.d.get(i).get() == this) {
                cVar.d.remove(i);
                return;
            }
        }
        throw new IllegalStateException();
    }

    public Socket a(c cVar) {
        if (!d && !Thread.holdsLock(this.g)) {
            throw new AssertionError();
        }
        if (this.o != null || this.k.d.size() != 1) {
            throw new IllegalStateException();
        }
        Reference<g> reference = this.k.d.get(0);
        Socket socketA = a(true, false, false);
        this.k = cVar;
        cVar.d.add(reference);
        return socketA;
    }

    public boolean e() {
        f.a aVar;
        return this.f != null || ((aVar = this.e) != null && aVar.a()) || this.i.a();
    }

    public String toString() {
        c cVarB = b();
        return cVarB != null ? cVarB.toString() : this.a.toString();
    }

    /* JADX INFO: compiled from: StreamAllocation.java */
    public static final class a extends WeakReference<g> {
        public final Object a;

        a(g gVar, Object obj) {
            super(gVar);
            this.a = obj;
        }
    }
}
