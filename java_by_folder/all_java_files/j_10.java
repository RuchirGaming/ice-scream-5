package com.bytedance.sdk.a.b.a.e;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: Http2Writer.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class j implements Closeable {
    private static final Logger b = Logger.getLogger(e.class.getName());
    final d.b a;
    private final com.bytedance.sdk.a.a.d c;
    private final boolean d;
    private final com.bytedance.sdk.a.a.c e;
    private int f;
    private boolean g;

    j(com.bytedance.sdk.a.a.d dVar, boolean z) {
        this.c = dVar;
        this.d = z;
        com.bytedance.sdk.a.a.c cVar = new com.bytedance.sdk.a.a.c();
        this.e = cVar;
        this.a = new d.b(cVar);
        this.f = 16384;
    }

    public synchronized void a() throws IOException {
        if (this.g) {
            throw new IOException("closed");
        }
        if (this.d) {
            if (b.isLoggable(Level.FINE)) {
                b.fine(com.bytedance.sdk.a.b.a.c.a(">> CONNECTION %s", e.a.e()));
            }
            this.c.c(e.a.h());
            this.c.flush();
        }
    }

    public synchronized void a(n nVar) throws IOException {
        if (this.g) {
            throw new IOException("closed");
        }
        this.f = nVar.d(this.f);
        if (nVar.c() != -1) {
            this.a.a(nVar.c());
        }
        a(0, 0, (byte) 4, (byte) 1);
        this.c.flush();
    }

    public synchronized void a(int i, int i2, List<c> list) throws IOException {
        if (this.g) {
            throw new IOException("closed");
        }
        this.a.a(list);
        long jB = this.e.b();
        int iMin = (int) Math.min(this.f - 4, jB);
        long j = iMin;
        a(i, iMin + 4, (byte) 5, jB == j ? (byte) 4 : (byte) 0);
        this.c.g(i2 & Integer.MAX_VALUE);
        this.c.a_(this.e, j);
        if (jB > j) {
            b(i, jB - j);
        }
    }

    public synchronized void b() throws IOException {
        if (this.g) {
            throw new IOException("closed");
        }
        this.c.flush();
    }

    public synchronized void a(boolean z, int i, int i2, List<c> list) throws IOException {
        if (this.g) {
            throw new IOException("closed");
        }
        a(z, i, list);
    }

    public synchronized void a(int i, b bVar) throws IOException {
        if (this.g) {
            throw new IOException("closed");
        }
        if (bVar.g == -1) {
            throw new IllegalArgumentException();
        }
        a(i, 4, (byte) 3, (byte) 0);
        this.c.g(bVar.g);
        this.c.flush();
    }

    public int c() {
        return this.f;
    }

    public synchronized void a(boolean z, int i, com.bytedance.sdk.a.a.c cVar, int i2) throws IOException {
        if (this.g) {
            throw new IOException("closed");
        }
        a(i, z ? (byte) 1 : (byte) 0, cVar, i2);
    }

    void a(int i, byte b2, com.bytedance.sdk.a.a.c cVar, int i2) throws IOException {
        a(i, i2, (byte) 0, b2);
        if (i2 > 0) {
            this.c.a_(cVar, i2);
        }
    }

    public synchronized void b(n nVar) throws IOException {
        int i;
        if (this.g) {
            throw new IOException("closed");
        }
        int i2 = 0;
        a(0, nVar.b() * 6, (byte) 4, (byte) 0);
        while (i2 < 10) {
            if (nVar.a(i2)) {
                if (i2 == 4) {
                    i = 3;
                } else {
                    i = i2 == 7 ? 4 : i2;
                }
                this.c.h(i);
                this.c.g(nVar.b(i2));
            }
            i2++;
        }
        this.c.flush();
    }

    public synchronized void a(boolean z, int i, int i2) throws IOException {
        if (this.g) {
            throw new IOException("closed");
        }
        a(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
        this.c.g(i);
        this.c.g(i2);
        this.c.flush();
    }

    public synchronized void a(int i, b bVar, byte[] bArr) throws IOException {
        if (this.g) {
            throw new IOException("closed");
        }
        if (bVar.g == -1) {
            throw e.a("errorCode.httpCode == -1", new Object[0]);
        }
        a(0, bArr.length + 8, (byte) 7, (byte) 0);
        this.c.g(i);
        this.c.g(bVar.g);
        if (bArr.length > 0) {
            this.c.c(bArr);
        }
        this.c.flush();
    }

    public synchronized void a(int i, long j) throws IOException {
        if (this.g) {
            throw new IOException("closed");
        }
        if (j == 0 || j > 2147483647L) {
            throw e.a("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j));
        }
        a(i, 4, (byte) 8, (byte) 0);
        this.c.g((int) j);
        this.c.flush();
    }

    public void a(int i, int i2, byte b2, byte b3) throws IOException {
        if (b.isLoggable(Level.FINE)) {
            b.fine(e.a(false, i, i2, b2, b3));
        }
        int i3 = this.f;
        if (i2 > i3) {
            throw e.a("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i3), Integer.valueOf(i2));
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            throw e.a("reserved bit set: %s", Integer.valueOf(i));
        }
        a(this.c, i2);
        this.c.i(b2 & 255);
        this.c.i(b3 & 255);
        this.c.g(i & Integer.MAX_VALUE);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.g = true;
        this.c.close();
    }

    private static void a(com.bytedance.sdk.a.a.d dVar, int i) throws IOException {
        dVar.i((i >>> 16) & 255);
        dVar.i((i >>> 8) & 255);
        dVar.i(i & 255);
    }

    private void b(int i, long j) throws IOException {
        while (j > 0) {
            int iMin = (int) Math.min(this.f, j);
            long j2 = iMin;
            j -= j2;
            a(i, iMin, (byte) 9, j == 0 ? (byte) 4 : (byte) 0);
            this.c.a_(this.e, j2);
        }
    }

    void a(boolean z, int i, List<c> list) throws IOException {
        if (this.g) {
            throw new IOException("closed");
        }
        this.a.a(list);
        long jB = this.e.b();
        int iMin = (int) Math.min(this.f, jB);
        long j = iMin;
        byte b2 = jB == j ? (byte) 4 : (byte) 0;
        if (z) {
            b2 = (byte) (b2 | 1);
        }
        a(i, iMin, (byte) 1, b2);
        this.c.a_(this.e, j);
        if (jB > j) {
            b(i, jB - j);
        }
    }
}
