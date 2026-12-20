package com.inmobi.media;

/* JADX INFO: compiled from: SessionManager.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ic {
    private static final String g = ic.class.getSimpleName();
    long a;
    long b;
    long c;
    long d;
    long e;
    long f;

    /* JADX INFO: compiled from: SessionManager.java */
    static class a {
        static final ic a = new ic(0);
    }

    /* synthetic */ ic(byte b) {
        this();
    }

    public static ic a() {
        return a.a;
    }

    private ic() {
        this.a = 0L;
        this.b = 0L;
        this.c = 0L;
        this.d = 0L;
        this.e = 0L;
        this.f = 0L;
    }

    static void b() {
        id.a();
        if (id.e().sessionEnabled) {
            ho.a().c = System.currentTimeMillis();
        }
    }

    public final void a(long j) {
        int iA = hi.a();
        if (iA == 0) {
            f(j);
        } else {
            if (iA != 1) {
                return;
            }
            d(j);
        }
    }

    public final void b(long j) {
        int iA = hi.a();
        if (iA == 0) {
            g(j);
        } else {
            if (iA != 1) {
                return;
            }
            e(j);
        }
    }

    private void d(long j) {
        this.a += j;
    }

    private void e(long j) {
        this.b += j;
    }

    private void f(long j) {
        this.c += j;
    }

    private void g(long j) {
        this.d += j;
    }

    public final void c(long j) {
        this.e += j;
    }
}
