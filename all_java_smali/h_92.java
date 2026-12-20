package com.bytedance.sdk.a.b.a.e;

import com.bytedance.sdk.a.a.s;
import com.bytedance.sdk.a.a.t;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: Http2Reader.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class h implements Closeable {
    static final Logger a = Logger.getLogger(e.class.getName());
    final d.a b;
    private final com.bytedance.sdk.a.a.e c;
    private final a d;
    private final boolean e;

    /* JADX INFO: compiled from: Http2Reader.java */
    interface b {
        void a();

        void a(int i, int i2, int i3, boolean z);

        void a(int i, int i2, List<c> list) throws IOException;

        void a(int i, long j);

        void a(int i, com.bytedance.sdk.a.b.a.e.b bVar);

        void a(int i, com.bytedance.sdk.a.b.a.e.b bVar, com.bytedance.sdk.a.a.f fVar);

        void a(boolean z, int i, int i2);

        void a(boolean z, int i, int i2, List<c> list);

        void a(boolean z, int i, com.bytedance.sdk.a.a.e eVar, int i2) throws IOException;

        void a(boolean z, n nVar);
    }

    h(com.bytedance.sdk.a.a.e eVar, boolean z) {
        this.c = eVar;
        this.e = z;
        a aVar = new a(eVar);
        this.d = aVar;
        this.b = new d.a(4096, aVar);
    }

    public void a(b bVar) throws IOException {
        if (this.e) {
            if (!a(true, bVar)) {
                throw e.b("Required SETTINGS preface not received", new Object[0]);
            }
            return;
        }
        com.bytedance.sdk.a.a.f fVarC = this.c.c(e.a.g());
        if (a.isLoggable(Level.FINE)) {
            a.fine(com.bytedance.sdk.a.b.a.c.a("<< CONNECTION %s", fVarC.e()));
        }
        if (!e.a.equals(fVarC)) {
            throw e.b("Expected a connection header but was %s", fVarC.a());
        }
    }

    public boolean a(boolean z, b bVar) throws IOException {
        try {
            this.c.a(9L);
            int iA = a(this.c);
            if (iA < 0 || iA > 16384) {
                throw e.b("FRAME_SIZE_ERROR: %s", Integer.valueOf(iA));
            }
            byte bH = (byte) (this.c.h() & 255);
            if (z && bH != 4) {
                throw e.b("Expected a SETTINGS frame but was %s", Byte.valueOf(bH));
            }
            byte bH2 = (byte) (this.c.h() & 255);
            int iJ = this.c.j() & Integer.MAX_VALUE;
            if (a.isLoggable(Level.FINE)) {
                a.fine(e.a(true, iJ, iA, bH, bH2));
            }
            switch (bH) {
                case 0:
                    b(bVar, iA, bH2, iJ);
                    return true;
                case 1:
                    a(bVar, iA, bH2, iJ);
                    return true;
                case 2:
                    c(bVar, iA, bH2, iJ);
                    return true;
                case 3:
                    d(bVar, iA, bH2, iJ);
                    return true;
                case 4:
                    e(bVar, iA, bH2, iJ);
                    return true;
                case 5:
                    f(bVar, iA, bH2, iJ);
                    return true;
                case 6:
                    g(bVar, iA, bH2, iJ);
                    return true;
                case 7:
                    h(bVar, iA, bH2, iJ);
                    return true;
                case 8:
                    i(bVar, iA, bH2, iJ);
                    return true;
                default:
                    this.c.h(iA);
                    return true;
            }
        } catch (IOException unused) {
            return false;
        }
    }

    private void a(b bVar, int i, byte b2, int i2) throws IOException {
        if (i2 == 0) {
            throw e.b("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
        }
        boolean z = (b2 & 1) != 0;
        short sH = (b2 & 8) != 0 ? (short) (this.c.h() & 255) : (short) 0;
        if ((b2 & 32) != 0) {
            a(bVar, i2);
            i -= 5;
        }
        bVar.a(z, i2, -1, a(a(i, b2, sH), sH, b2, i2));
    }

    private List<c> a(int i, short s, byte b2, int i2) throws IOException {
        a aVar = this.d;
        aVar.d = i;
        aVar.a = i;
        this.d.e = s;
        this.d.b = b2;
        this.d.c = i2;
        this.b.a();
        return this.b.b();
    }

    private void b(b bVar, int i, byte b2, int i2) throws IOException {
        if (i2 == 0) {
            throw e.b("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
        }
        boolean z = (b2 & 1) != 0;
        if ((b2 & 32) != 0) {
            throw e.b("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
        }
        short sH = (b2 & 8) != 0 ? (short) (this.c.h() & 255) : (short) 0;
        bVar.a(z, i2, this.c, a(i, b2, sH));
        this.c.h(sH);
    }

    private void c(b bVar, int i, byte b2, int i2) throws IOException {
        if (i != 5) {
            throw e.b("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i));
        }
        if (i2 == 0) {
            throw e.b("TYPE_PRIORITY streamId == 0", new Object[0]);
        }
        a(bVar, i2);
    }

    private void a(b bVar, int i) throws IOException {
        int iJ = this.c.j();
        bVar.a(i, iJ & Integer.MAX_VALUE, (this.c.h() & 255) + 1, (Integer.MIN_VALUE & iJ) != 0);
    }

    private void d(b bVar, int i, byte b2, int i2) throws IOException {
        if (i != 4) {
            throw e.b("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i));
        }
        if (i2 == 0) {
            throw e.b("TYPE_RST_STREAM streamId == 0", new Object[0]);
        }
        int iJ = this.c.j();
        com.bytedance.sdk.a.b.a.e.b bVarA = com.bytedance.sdk.a.b.a.e.b.a(iJ);
        if (bVarA == null) {
            throw e.b("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(iJ));
        }
        bVar.a(i2, bVarA);
    }

    private void e(b bVar, int i, byte b2, int i2) throws IOException {
        if (i2 != 0) {
            throw e.b("TYPE_SETTINGS streamId != 0", new Object[0]);
        }
        if ((b2 & 1) != 0) {
            if (i != 0) {
                throw e.b("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
            }
            bVar.a();
            return;
        }
        if (i % 6 != 0) {
            throw e.b("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i));
        }
        n nVar = new n();
        for (int i3 = 0; i3 < i; i3 += 6) {
            short sI = this.c.i();
            int iJ = this.c.j();
            if (sI == 2) {
                if (iJ != 0 && iJ != 1) {
                    throw e.b("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                }
            } else if (sI == 3) {
                sI = 4;
            } else if (sI == 4) {
                sI = 7;
                if (iJ < 0) {
                    throw e.b("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                }
            } else if (sI == 5 && (iJ < 16384 || iJ > 16777215)) {
                throw e.b("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(iJ));
            }
            nVar.a(sI, iJ);
        }
        bVar.a(false, nVar);
    }

    private void f(b bVar, int i, byte b2, int i2) throws IOException {
        if (i2 == 0) {
            throw e.b("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
        }
        short sH = (b2 & 8) != 0 ? (short) (this.c.h() & 255) : (short) 0;
        bVar.a(i2, this.c.j() & Integer.MAX_VALUE, a(a(i - 4, b2, sH), sH, b2, i2));
    }

    private void g(b bVar, int i, byte b2, int i2) throws IOException {
        if (i != 8) {
            throw e.b("TYPE_PING length != 8: %s", Integer.valueOf(i));
        }
        if (i2 != 0) {
            throw e.b("TYPE_PING streamId != 0", new Object[0]);
        }
        bVar.a((b2 & 1) != 0, this.c.j(), this.c.j());
    }

    private void h(b bVar, int i, byte b2, int i2) throws IOException {
        if (i < 8) {
            throw e.b("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i));
        }
        if (i2 != 0) {
            throw e.b("TYPE_GOAWAY streamId != 0", new Object[0]);
        }
        int iJ = this.c.j();
        int iJ2 = this.c.j();
        int i3 = i - 8;
        com.bytedance.sdk.a.b.a.e.b bVarA = com.bytedance.sdk.a.b.a.e.b.a(iJ2);
        if (bVarA == null) {
            throw e.b("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(iJ2));
        }
        com.bytedance.sdk.a.a.f fVarC = com.bytedance.sdk.a.a.f.b;
        if (i3 > 0) {
            fVarC = this.c.c(i3);
        }
        bVar.a(iJ, bVarA, fVarC);
    }

    private void i(b bVar, int i, byte b2, int i2) throws IOException {
        if (i != 4) {
            throw e.b("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i));
        }
        long j = ((long) this.c.j()) & 2147483647L;
        if (j == 0) {
            throw e.b("windowSizeIncrement was 0", Long.valueOf(j));
        }
        bVar.a(i2, j);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.c.close();
    }

    /* JADX INFO: compiled from: Http2Reader.java */
    static final class a implements s {
        int a;
        byte b;
        int c;
        int d;
        short e;
        private final com.bytedance.sdk.a.a.e f;

        @Override // com.bytedance.sdk.a.a.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        a(com.bytedance.sdk.a.a.e eVar) {
            this.f = eVar;
        }

        @Override // com.bytedance.sdk.a.a.s
        public long a(com.bytedance.sdk.a.a.c cVar, long j) throws IOException {
            while (true) {
                int i = this.d;
                if (i == 0) {
                    this.f.h(this.e);
                    this.e = (short) 0;
                    if ((this.b & 4) != 0) {
                        return -1L;
                    }
                    b();
                } else {
                    long jA = this.f.a(cVar, Math.min(j, i));
                    if (jA == -1) {
                        return -1L;
                    }
                    this.d = (int) (((long) this.d) - jA);
                    return jA;
                }
            }
        }

        @Override // com.bytedance.sdk.a.a.s
        public t a() {
            return this.f.a();
        }

        private void b() throws IOException {
            int i = this.c;
            int iA = h.a(this.f);
            this.d = iA;
            this.a = iA;
            byte bH = (byte) (this.f.h() & 255);
            this.b = (byte) (this.f.h() & 255);
            if (h.a.isLoggable(Level.FINE)) {
                h.a.fine(e.a(true, this.c, this.a, bH, this.b));
            }
            int iJ = this.f.j() & Integer.MAX_VALUE;
            this.c = iJ;
            if (bH != 9) {
                throw e.b("%s != TYPE_CONTINUATION", Byte.valueOf(bH));
            }
            if (iJ != i) {
                throw e.b("TYPE_CONTINUATION streamId changed", new Object[0]);
            }
        }
    }

    static int a(com.bytedance.sdk.a.a.e eVar) throws IOException {
        return (eVar.h() & 255) | ((eVar.h() & 255) << 16) | ((eVar.h() & 255) << 8);
    }

    static int a(int i, byte b2, short s) throws IOException {
        if ((b2 & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return (short) (i - s);
        }
        throw e.b("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i));
    }
}
