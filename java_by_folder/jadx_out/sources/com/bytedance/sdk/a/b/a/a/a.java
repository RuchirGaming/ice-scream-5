package com.bytedance.sdk.a.b.a.a;

import com.bytedance.sdk.a.a.l;
import com.bytedance.sdk.a.a.r;
import com.bytedance.sdk.a.a.s;
import com.bytedance.sdk.a.b.a.c.f;
import com.bytedance.sdk.a.b.a.c.h;
import com.bytedance.sdk.a.b.aa;
import com.bytedance.sdk.a.b.ab;
import com.bytedance.sdk.a.b.t;
import com.bytedance.sdk.a.b.w;
import com.bytedance.sdk.a.b.y;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: CacheInterceptor.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class a implements t {
    final e a;

    public a(e eVar) {
        this.a = eVar;
    }

    @Override // com.bytedance.sdk.a.b.t
    public aa a(t.a aVar) throws IOException {
        e eVar = this.a;
        aa aaVarA = eVar != null ? eVar.a(aVar.a()) : null;
        c cVarA = new c.a(System.currentTimeMillis(), aVar.a(), aaVarA).a();
        y yVar = cVarA.a;
        aa aaVar = cVarA.b;
        e eVar2 = this.a;
        if (eVar2 != null) {
            eVar2.a(cVarA);
        }
        if (aaVarA != null && aaVar == null) {
            com.bytedance.sdk.a.b.a.c.a(aaVarA.h());
        }
        if (yVar == null && aaVar == null) {
            return new aa.a().a(aVar.a()).a(w.HTTP_1_1).a(504).a("Unsatisfiable Request (only-if-cached)").a(com.bytedance.sdk.a.b.a.c.c).a(-1L).b(System.currentTimeMillis()).a();
        }
        if (yVar == null) {
            return aaVar.i().b(a(aaVar)).a();
        }
        try {
            aa aaVarA2 = aVar.a(yVar);
            if (aaVarA2 == null && aaVarA != null) {
                com.bytedance.sdk.a.b.a.c.a(aaVarA.h());
            }
            if (aaVar != null) {
                if (aaVarA2.c() == 304) {
                    aa aaVarA3 = aaVar.i().a(a(aaVar.g(), aaVarA2.g())).a(aaVarA2.l()).b(aaVarA2.m()).b(a(aaVar)).a(a(aaVarA2)).a();
                    aaVarA2.h().close();
                    this.a.a();
                    this.a.a(aaVar, aaVarA3);
                    return aaVarA3;
                }
                com.bytedance.sdk.a.b.a.c.a(aaVar.h());
            }
            aa aaVarA4 = aaVarA2.i().b(a(aaVar)).a(a(aaVarA2)).a();
            if (this.a != null) {
                if (com.bytedance.sdk.a.b.a.c.e.b(aaVarA4) && c.a(aaVarA4, yVar)) {
                    return a(this.a.a(aaVarA4), aaVarA4);
                }
                if (f.a(yVar.b())) {
                    try {
                        this.a.b(yVar);
                    } catch (IOException unused) {
                    }
                }
            }
            return aaVarA4;
        } catch (Throwable th) {
            if (aaVarA != null) {
                com.bytedance.sdk.a.b.a.c.a(aaVarA.h());
            }
            throw th;
        }
    }

    private static aa a(aa aaVar) {
        return (aaVar == null || aaVar.h() == null) ? aaVar : aaVar.i().a((ab) null).a();
    }

    private aa a(final b bVar, aa aaVar) throws IOException {
        r rVarA;
        if (bVar == null || (rVarA = bVar.a()) == null) {
            return aaVar;
        }
        final com.bytedance.sdk.a.a.e eVarD = aaVar.h().d();
        final com.bytedance.sdk.a.a.d dVarA = l.a(rVarA);
        return aaVar.i().a(new h(aaVar.a("Content-Type"), aaVar.h().b(), l.a(new s() { // from class: com.bytedance.sdk.a.b.a.a.a.1
            boolean a;

            @Override // com.bytedance.sdk.a.a.s
            public long a(com.bytedance.sdk.a.a.c cVar, long j) throws IOException {
                try {
                    long jA = eVarD.a(cVar, j);
                    if (jA == -1) {
                        if (!this.a) {
                            this.a = true;
                            dVarA.close();
                        }
                        return -1L;
                    }
                    cVar.a(dVarA.c(), cVar.b() - jA, jA);
                    dVarA.u();
                    return jA;
                } catch (IOException e) {
                    if (!this.a) {
                        this.a = true;
                        bVar.b();
                    }
                    throw e;
                }
            }

            @Override // com.bytedance.sdk.a.a.s
            public com.bytedance.sdk.a.a.t a() {
                return eVarD.a();
            }

            @Override // com.bytedance.sdk.a.a.s, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                if (!this.a && !com.bytedance.sdk.a.b.a.c.a(this, 100, TimeUnit.MILLISECONDS)) {
                    this.a = true;
                    bVar.b();
                }
                eVarD.close();
            }
        }))).a();
    }

    private static com.bytedance.sdk.a.b.r a(com.bytedance.sdk.a.b.r rVar, com.bytedance.sdk.a.b.r rVar2) {
        com.bytedance.sdk.a.b.r.a aVar = new com.bytedance.sdk.a.b.r.a();
        int iA = rVar.a();
        for (int i = 0; i < iA; i++) {
            String strA = rVar.a(i);
            String strB = rVar.b(i);
            if ((!HttpHeaders.WARNING.equalsIgnoreCase(strA) || !strB.startsWith("1")) && (!a(strA) || rVar2.a(strA) == null)) {
                com.bytedance.sdk.a.b.a.a.a.a(aVar, strA, strB);
            }
        }
        int iA2 = rVar2.a();
        for (int i2 = 0; i2 < iA2; i2++) {
            String strA2 = rVar2.a(i2);
            if (!"Content-Length".equalsIgnoreCase(strA2) && a(strA2)) {
                com.bytedance.sdk.a.b.a.a.a.a(aVar, strA2, rVar2.b(i2));
            }
        }
        return aVar.a();
    }

    static boolean a(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || HttpHeaders.PROXY_AUTHENTICATE.equalsIgnoreCase(str) || HttpHeaders.PROXY_AUTHORIZATION.equalsIgnoreCase(str) || HttpHeaders.TE.equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || HttpHeaders.TRANSFER_ENCODING.equalsIgnoreCase(str) || HttpHeaders.UPGRADE.equalsIgnoreCase(str)) ? false : true;
    }
}
