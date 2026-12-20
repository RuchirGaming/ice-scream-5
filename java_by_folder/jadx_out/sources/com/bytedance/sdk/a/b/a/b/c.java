package com.bytedance.sdk.a.b.a.b;

import com.bytedance.sdk.a.a.l;
import com.bytedance.sdk.a.b.aa;
import com.bytedance.sdk.a.b.ac;
import com.bytedance.sdk.a.b.i;
import com.bytedance.sdk.a.b.j;
import com.bytedance.sdk.a.b.k;
import com.bytedance.sdk.a.b.p;
import com.bytedance.sdk.a.b.q;
import com.bytedance.sdk.a.b.s;
import com.bytedance.sdk.a.b.t;
import com.bytedance.sdk.a.b.v;
import com.bytedance.sdk.a.b.w;
import com.bytedance.sdk.a.b.y;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: RealConnection.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class c extends com.bytedance.sdk.a.b.a.e.g.b implements i {
    public boolean a;
    public int b;
    public int c = 1;
    public final List<Reference<g>> d = new ArrayList();
    public long e = Long.MAX_VALUE;
    private final j g;
    private final ac h;
    private Socket i;
    private Socket j;
    private q k;
    private w l;
    private com.bytedance.sdk.a.b.a.e.g m;
    private com.bytedance.sdk.a.a.e n;
    private com.bytedance.sdk.a.a.d o;

    public c(j jVar, ac acVar) {
        this.g = jVar;
        this.h = acVar;
    }

    public void a(int i, int i2, int i3, boolean z, com.bytedance.sdk.a.b.e eVar, p pVar) throws Throwable {
        if (this.l != null) {
            throw new IllegalStateException("already connected");
        }
        List<k> listF = this.h.a().f();
        b bVar = new b(listF);
        if (this.h.a().i() == null) {
            if (!listF.contains(k.c)) {
                throw new e(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String strF = this.h.a().a().f();
            if (!com.bytedance.sdk.a.b.a.g.e.b().b(strF)) {
                throw new e(new UnknownServiceException("CLEARTEXT communication to " + strF + " not permitted by network security policy"));
            }
        }
        e eVar2 = null;
        while (true) {
            try {
                if (this.h.d()) {
                    a(i, i2, i3, eVar, pVar);
                    if (this.i == null) {
                        break;
                    }
                } else {
                    try {
                        a(i, i2, eVar, pVar);
                    } catch (IOException e) {
                        e = e;
                        com.bytedance.sdk.a.b.a.c.a(this.j);
                        com.bytedance.sdk.a.b.a.c.a(this.i);
                        this.j = null;
                        this.i = null;
                        this.n = null;
                        this.o = null;
                        this.k = null;
                        this.l = null;
                        this.m = null;
                        pVar.a(eVar, this.h.c(), this.h.b(), null, e);
                        if (eVar2 == null) {
                            eVar2 = new e(e);
                        } else {
                            eVar2.a(e);
                        }
                        if (z) {
                            if (!bVar.a(e)) {
                                throw eVar2;
                            }
                        } else {
                            throw eVar2;
                        }
                    }
                }
                a(bVar, eVar, pVar);
                pVar.a(eVar, this.h.c(), this.h.b(), this.l);
                break;
            } catch (IOException e2) {
                e = e2;
            }
        }
        if (this.h.d() && this.i == null) {
            throw new e(new ProtocolException("Too many tunnel connections attempted: 21"));
        }
        if (this.m != null) {
            synchronized (this.g) {
                this.c = this.m.a();
            }
        }
    }

    private void a(int i, int i2, int i3, com.bytedance.sdk.a.b.e eVar, p pVar) throws IOException {
        y yVarE = e();
        s sVarA = yVarE.a();
        for (int i4 = 0; i4 < 21; i4++) {
            a(i, i2, eVar, pVar);
            yVarE = a(i2, i3, yVarE, sVarA);
            if (yVarE == null) {
                return;
            }
            com.bytedance.sdk.a.b.a.c.a(this.i);
            this.i = null;
            this.o = null;
            this.n = null;
            pVar.a(eVar, this.h.c(), this.h.b(), null);
        }
    }

    private void a(int i, int i2, com.bytedance.sdk.a.b.e eVar, p pVar) throws IOException {
        Proxy proxyB = this.h.b();
        this.i = (proxyB.type() == Proxy.Type.DIRECT || proxyB.type() == Proxy.Type.HTTP) ? this.h.a().c().createSocket() : new Socket(proxyB);
        pVar.a(eVar, this.h.c(), proxyB);
        this.i.setSoTimeout(i2);
        try {
            com.bytedance.sdk.a.b.a.g.e.b().a(this.i, this.h.c(), i);
            try {
                this.n = l.a(l.b(this.i));
                this.o = l.a(l.a(this.i));
            } catch (NullPointerException e) {
                if ("throw with null exception".equals(e.getMessage())) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.h.c());
            connectException.initCause(e2);
            throw connectException;
        }
    }

    private void a(b bVar, com.bytedance.sdk.a.b.e eVar, p pVar) throws Throwable {
        if (this.h.a().i() == null) {
            this.l = w.HTTP_1_1;
            this.j = this.i;
            return;
        }
        pVar.b(eVar);
        a(bVar);
        pVar.a(eVar, this.k);
        if (this.l == w.HTTP_2) {
            this.j.setSoTimeout(0);
            com.bytedance.sdk.a.b.a.e.g gVarA = new com.bytedance.sdk.a.b.a.e.g.a(true).a(this.j, this.h.a().a().f(), this.n, this.o).a(this).a();
            this.m = gVarA;
            gVarA.c();
        }
    }

    private void a(b bVar) throws Throwable {
        com.bytedance.sdk.a.b.a aVarA = this.h.a();
        SSLSocket sSLSocket = null;
        try {
            try {
                SSLSocket sSLSocket2 = (SSLSocket) aVarA.i().createSocket(this.i, aVarA.a().f(), aVarA.a().g(), true);
                try {
                    k kVarA = bVar.a(sSLSocket2);
                    if (kVarA.d()) {
                        com.bytedance.sdk.a.b.a.g.e.b().a(sSLSocket2, aVarA.a().f(), aVarA.e());
                    }
                    sSLSocket2.startHandshake();
                    q qVarA = q.a(sSLSocket2.getSession());
                    if (!aVarA.j().verify(aVarA.a().f(), sSLSocket2.getSession())) {
                        X509Certificate x509Certificate = (X509Certificate) qVarA.b().get(0);
                        throw new SSLPeerUnverifiedException("Hostname " + aVarA.a().f() + " not verified:\n    certificate: " + com.bytedance.sdk.a.b.g.a((Certificate) x509Certificate) + "\n    DN: " + x509Certificate.getSubjectDN().getName() + "\n    subjectAltNames: " + com.bytedance.sdk.a.b.a.i.e.a(x509Certificate));
                    }
                    aVarA.k().a(aVarA.a().f(), qVarA.b());
                    String strA = kVarA.d() ? com.bytedance.sdk.a.b.a.g.e.b().a(sSLSocket2) : null;
                    this.j = sSLSocket2;
                    this.n = l.a(l.b(sSLSocket2));
                    this.o = l.a(l.a(this.j));
                    this.k = qVarA;
                    this.l = strA != null ? w.a(strA) : w.HTTP_1_1;
                    if (sSLSocket2 != null) {
                        com.bytedance.sdk.a.b.a.g.e.b().b(sSLSocket2);
                    }
                } catch (AssertionError e) {
                    e = e;
                    if (!com.bytedance.sdk.a.b.a.c.a(e)) {
                        throw e;
                    }
                    throw new IOException(e);
                } catch (Throwable th) {
                    th = th;
                    sSLSocket = sSLSocket2;
                    if (sSLSocket != null) {
                        com.bytedance.sdk.a.b.a.g.e.b().b(sSLSocket);
                    }
                    com.bytedance.sdk.a.b.a.c.a((Socket) sSLSocket);
                    throw th;
                }
            } catch (AssertionError e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private y a(int i, int i2, y yVar, s sVar) throws IOException {
        String str = "CONNECT " + com.bytedance.sdk.a.b.a.c.a(sVar, true) + " HTTP/1.1";
        while (true) {
            com.bytedance.sdk.a.b.a.d.a aVar = new com.bytedance.sdk.a.b.a.d.a(null, null, this.n, this.o);
            this.n.a().a(i, TimeUnit.MILLISECONDS);
            this.o.a().a(i2, TimeUnit.MILLISECONDS);
            aVar.a(yVar.c(), str);
            aVar.b();
            aa aaVarA = aVar.a(false).a(yVar).a();
            long jA = com.bytedance.sdk.a.b.a.c.e.a(aaVarA);
            if (jA == -1) {
                jA = 0;
            }
            com.bytedance.sdk.a.a.s sVarB = aVar.b(jA);
            com.bytedance.sdk.a.b.a.c.b(sVarB, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
            sVarB.close();
            int iC = aaVarA.c();
            if (iC == 200) {
                if (this.n.c().e() && this.o.c().e()) {
                    return null;
                }
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
            if (iC == 407) {
                y yVarA = this.h.a().d().a(this.h, aaVarA);
                if (yVarA == null) {
                    throw new IOException("Failed to authenticate with proxy");
                }
                if ("close".equalsIgnoreCase(aaVarA.a("Connection"))) {
                    return yVarA;
                }
                yVar = yVarA;
            } else {
                throw new IOException("Unexpected response code for CONNECT: " + aaVarA.c());
            }
        }
    }

    private y e() {
        return new y.a().a(this.h.a().a()).a(HttpHeaders.HOST, com.bytedance.sdk.a.b.a.c.a(this.h.a().a(), true)).a("Proxy-Connection", "Keep-Alive").a("User-Agent", com.bytedance.sdk.a.b.a.d.a()).d();
    }

    public boolean a(com.bytedance.sdk.a.b.a aVar, ac acVar) {
        if (this.d.size() >= this.c || this.a || !com.bytedance.sdk.a.b.a.a.a.a(this.h.a(), aVar)) {
            return false;
        }
        if (aVar.a().f().equals(a().a().a().f())) {
            return true;
        }
        if (this.m == null || acVar == null || acVar.b().type() != Proxy.Type.DIRECT || this.h.b().type() != Proxy.Type.DIRECT || !this.h.c().equals(acVar.c()) || acVar.a().j() != com.bytedance.sdk.a.b.a.i.e.a || !a(aVar.a())) {
            return false;
        }
        try {
            aVar.k().a(aVar.a().f(), c().b());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    public boolean a(s sVar) {
        if (sVar.g() != this.h.a().a().g()) {
            return false;
        }
        if (sVar.f().equals(this.h.a().a().f())) {
            return true;
        }
        return this.k != null && com.bytedance.sdk.a.b.a.i.e.a.a(sVar.f(), (X509Certificate) this.k.b().get(0));
    }

    public com.bytedance.sdk.a.b.a.c.c a(v vVar, t.a aVar, g gVar) throws SocketException {
        com.bytedance.sdk.a.b.a.e.g gVar2 = this.m;
        if (gVar2 != null) {
            return new com.bytedance.sdk.a.b.a.e.f(vVar, aVar, gVar, gVar2);
        }
        this.j.setSoTimeout(aVar.c());
        this.n.a().a(aVar.c(), TimeUnit.MILLISECONDS);
        this.o.a().a(aVar.d(), TimeUnit.MILLISECONDS);
        return new com.bytedance.sdk.a.b.a.d.a(vVar, gVar, this.n, this.o);
    }

    @Override // com.bytedance.sdk.a.b.i
    public ac a() {
        return this.h;
    }

    public Socket b() {
        return this.j;
    }

    public boolean a(boolean z) {
        if (this.j.isClosed() || this.j.isInputShutdown() || this.j.isOutputShutdown()) {
            return false;
        }
        com.bytedance.sdk.a.b.a.e.g gVar = this.m;
        if (gVar != null) {
            return !gVar.d();
        }
        if (z) {
            try {
                int soTimeout = this.j.getSoTimeout();
                try {
                    this.j.setSoTimeout(1);
                    if (this.n.e()) {
                        this.j.setSoTimeout(soTimeout);
                        return false;
                    }
                    this.j.setSoTimeout(soTimeout);
                    return true;
                } catch (Throwable th) {
                    this.j.setSoTimeout(soTimeout);
                    throw th;
                }
            } catch (SocketTimeoutException unused) {
            } catch (IOException unused2) {
                return false;
            }
        }
        return true;
    }

    @Override // com.bytedance.sdk.a.b.a.e.g.b
    public void a(com.bytedance.sdk.a.b.a.e.i iVar) throws IOException {
        iVar.a(com.bytedance.sdk.a.b.a.e.b.REFUSED_STREAM);
    }

    @Override // com.bytedance.sdk.a.b.a.e.g.b
    public void a(com.bytedance.sdk.a.b.a.e.g gVar) {
        synchronized (this.g) {
            this.c = gVar.a();
        }
    }

    public q c() {
        return this.k;
    }

    public boolean d() {
        return this.m != null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Connection{");
        sb.append(this.h.a().a().f());
        sb.append(":");
        sb.append(this.h.a().a().g());
        sb.append(", proxy=");
        sb.append(this.h.b());
        sb.append(" hostAddress=");
        sb.append(this.h.c());
        sb.append(" cipherSuite=");
        q qVar = this.k;
        sb.append(qVar != null ? qVar.a() : "none");
        sb.append(" protocol=");
        sb.append(this.l);
        sb.append('}');
        return sb.toString();
    }
}
