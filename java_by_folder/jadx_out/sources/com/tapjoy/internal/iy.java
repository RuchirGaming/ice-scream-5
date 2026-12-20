package com.tapjoy.internal;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class iy implements iu {
    public final it a = new it();
    public final jd b;
    boolean c;

    iy(jd jdVar) {
        if (jdVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        this.b = jdVar;
    }

    @Override // com.tapjoy.internal.jd
    public final void a(it itVar, long j) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.a(itVar, j);
        b();
    }

    @Override // com.tapjoy.internal.iu
    public final iu b(iw iwVar) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.b(iwVar);
        return b();
    }

    @Override // com.tapjoy.internal.iu
    public final iu b(String str) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.b(str);
        return b();
    }

    @Override // com.tapjoy.internal.iu
    public final iu e(int i) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.e(i);
        return b();
    }

    @Override // com.tapjoy.internal.iu
    public final iu d(int i) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.d(i);
        return b();
    }

    @Override // com.tapjoy.internal.iu
    public final iu f(long j) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.f(j);
        return b();
    }

    private iu b() {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        long jC = this.a.c();
        if (jC > 0) {
            this.b.a(this.a, jC);
        }
        return this;
    }

    @Override // com.tapjoy.internal.iu
    public final iu a() {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        long j = this.a.b;
        if (j > 0) {
            this.b.a(this.a, j);
        }
        return this;
    }

    @Override // com.tapjoy.internal.jd, java.io.Flushable
    public final void flush() {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        if (this.a.b > 0) {
            jd jdVar = this.b;
            it itVar = this.a;
            jdVar.a(itVar, itVar.b);
        }
        this.b.flush();
    }

    @Override // com.tapjoy.internal.jd, java.io.Closeable, java.lang.AutoCloseable, com.tapjoy.internal.je
    public final void close() throws Throwable {
        if (this.c) {
            return;
        }
        Throwable th = null;
        try {
            if (this.a.b > 0) {
                this.b.a(this.a, this.a.b);
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.b.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.c = true;
        if (th != null) {
            jg.a(th);
        }
    }

    public final String toString() {
        return "buffer(" + this.b + ")";
    }
}
