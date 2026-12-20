package com.bytedance.sdk.a.b.a.e;

import com.bytedance.sdk.a.a.r;
import com.bytedance.sdk.a.a.s;
import com.bytedance.sdk.a.b.aa;
import com.bytedance.sdk.a.b.ab;
import com.bytedance.sdk.a.b.t;
import com.bytedance.sdk.a.b.v;
import com.bytedance.sdk.a.b.w;
import com.bytedance.sdk.a.b.y;
import com.google.common.net.HttpHeaders;
import com.yodo1.nohttp.Headers;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Http2Codec.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class f implements com.bytedance.sdk.a.b.a.c.c {
    private static final com.bytedance.sdk.a.a.f b = com.bytedance.sdk.a.a.f.a("connection");
    private static final com.bytedance.sdk.a.a.f c = com.bytedance.sdk.a.a.f.a("host");
    private static final com.bytedance.sdk.a.a.f d = com.bytedance.sdk.a.a.f.a(Headers.HEAD_VALUE_CONNECTION_KEEP_ALIVE);
    private static final com.bytedance.sdk.a.a.f e = com.bytedance.sdk.a.a.f.a("proxy-connection");
    private static final com.bytedance.sdk.a.a.f f = com.bytedance.sdk.a.a.f.a("transfer-encoding");
    private static final com.bytedance.sdk.a.a.f g = com.bytedance.sdk.a.a.f.a("te");
    private static final com.bytedance.sdk.a.a.f h = com.bytedance.sdk.a.a.f.a("encoding");
    private static final com.bytedance.sdk.a.a.f i;
    private static final List<com.bytedance.sdk.a.a.f> j;
    private static final List<com.bytedance.sdk.a.a.f> k;
    final com.bytedance.sdk.a.b.a.b.g a;
    private final v l;
    private final t.a m;
    private final g n;
    private i o;

    static {
        com.bytedance.sdk.a.a.f fVarA = com.bytedance.sdk.a.a.f.a("upgrade");
        i = fVarA;
        j = com.bytedance.sdk.a.b.a.c.a(b, c, d, e, g, f, h, fVarA, c.c, c.d, c.e, c.f);
        k = com.bytedance.sdk.a.b.a.c.a(b, c, d, e, g, f, h, i);
    }

    public f(v vVar, t.a aVar, com.bytedance.sdk.a.b.a.b.g gVar, g gVar2) {
        this.l = vVar;
        this.m = aVar;
        this.a = gVar;
        this.n = gVar2;
    }

    @Override // com.bytedance.sdk.a.b.a.c.c
    public r a(y yVar, long j2) {
        return this.o.h();
    }

    @Override // com.bytedance.sdk.a.b.a.c.c
    public void a(y yVar) throws IOException {
        if (this.o != null) {
            return;
        }
        i iVarA = this.n.a(b(yVar), yVar.d() != null);
        this.o = iVarA;
        iVarA.e().a(this.m.c(), TimeUnit.MILLISECONDS);
        this.o.f().a(this.m.d(), TimeUnit.MILLISECONDS);
    }

    @Override // com.bytedance.sdk.a.b.a.c.c
    public void a() throws IOException {
        this.n.b();
    }

    @Override // com.bytedance.sdk.a.b.a.c.c
    public void b() throws IOException {
        this.o.h().close();
    }

    @Override // com.bytedance.sdk.a.b.a.c.c
    public aa.a a(boolean z) throws IOException {
        aa.a aVarA = a(this.o.d());
        if (z && com.bytedance.sdk.a.b.a.a.a.a(aVarA) == 100) {
            return null;
        }
        return aVarA;
    }

    public static List<c> b(y yVar) {
        com.bytedance.sdk.a.b.r rVarC = yVar.c();
        ArrayList arrayList = new ArrayList(rVarC.a() + 4);
        arrayList.add(new c(c.c, yVar.b()));
        arrayList.add(new c(c.d, com.bytedance.sdk.a.b.a.c.i.a(yVar.a())));
        String strA = yVar.a(HttpHeaders.HOST);
        if (strA != null) {
            arrayList.add(new c(c.f, strA));
        }
        arrayList.add(new c(c.e, yVar.a().b()));
        int iA = rVarC.a();
        for (int i2 = 0; i2 < iA; i2++) {
            com.bytedance.sdk.a.a.f fVarA = com.bytedance.sdk.a.a.f.a(rVarC.a(i2).toLowerCase(Locale.US));
            if (!j.contains(fVarA)) {
                arrayList.add(new c(fVarA, rVarC.b(i2)));
            }
        }
        return arrayList;
    }

    public static aa.a a(List<c> list) throws IOException {
        com.bytedance.sdk.a.b.r.a aVar = new com.bytedance.sdk.a.b.r.a();
        int size = list.size();
        com.bytedance.sdk.a.b.a.c.k kVarA = null;
        for (int i2 = 0; i2 < size; i2++) {
            c cVar = list.get(i2);
            if (cVar == null) {
                if (kVarA != null && kVarA.b == 100) {
                    aVar = new com.bytedance.sdk.a.b.r.a();
                    kVarA = null;
                }
            } else {
                com.bytedance.sdk.a.a.f fVar = cVar.g;
                String strA = cVar.h.a();
                if (fVar.equals(c.b)) {
                    kVarA = com.bytedance.sdk.a.b.a.c.k.a("HTTP/1.1 " + strA);
                } else if (!k.contains(fVar)) {
                    com.bytedance.sdk.a.b.a.a.a.a(aVar, fVar.a(), strA);
                }
            }
        }
        if (kVarA == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        return new aa.a().a(w.HTTP_2).a(kVarA.b).a(kVarA.c).a(aVar.a());
    }

    @Override // com.bytedance.sdk.a.b.a.c.c
    public ab a(aa aaVar) throws IOException {
        this.a.c.f(this.a.b);
        return new com.bytedance.sdk.a.b.a.c.h(aaVar.a("Content-Type"), com.bytedance.sdk.a.b.a.c.e.a(aaVar), com.bytedance.sdk.a.a.l.a(new a(this.o.g())));
    }

    /* JADX INFO: compiled from: Http2Codec.java */
    class a extends com.bytedance.sdk.a.a.h {
        boolean a;
        long b;

        a(s sVar) {
            super(sVar);
            this.a = false;
            this.b = 0L;
        }

        @Override // com.bytedance.sdk.a.a.h, com.bytedance.sdk.a.a.s
        public long a(com.bytedance.sdk.a.a.c cVar, long j) throws IOException {
            try {
                long jA = b().a(cVar, j);
                if (jA > 0) {
                    this.b += jA;
                }
                return jA;
            } catch (IOException e) {
                a(e);
                throw e;
            }
        }

        @Override // com.bytedance.sdk.a.a.h, com.bytedance.sdk.a.a.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            a(null);
        }

        private void a(IOException iOException) {
            if (this.a) {
                return;
            }
            this.a = true;
            f.this.a.a(false, (com.bytedance.sdk.a.b.a.c.c) f.this, this.b, iOException);
        }
    }
}
