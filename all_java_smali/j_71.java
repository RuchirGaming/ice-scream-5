package com.bytedance.sdk.a.b.a.c;

import com.bytedance.sdk.a.b.aa;
import com.bytedance.sdk.a.b.ab;
import com.bytedance.sdk.a.b.ac;
import com.bytedance.sdk.a.b.p;
import com.bytedance.sdk.a.b.s;
import com.bytedance.sdk.a.b.t;
import com.bytedance.sdk.a.b.v;
import com.bytedance.sdk.a.b.y;
import com.bytedance.sdk.a.b.z;
import com.google.common.net.HttpHeaders;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.HttpRetryException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: RetryAndFollowUpInterceptor.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class j implements t {
    private final v a;
    private final boolean b;
    private com.bytedance.sdk.a.b.a.b.g c;
    private Object d;
    private volatile boolean e;

    public j(v vVar, boolean z) {
        this.a = vVar;
        this.b = z;
    }

    public boolean a() {
        return this.e;
    }

    public void a(Object obj) {
        this.d = obj;
    }

    @Override // com.bytedance.sdk.a.b.t
    public aa a(t.a aVar) throws IOException {
        y yVarA = aVar.a();
        g gVar = (g) aVar;
        com.bytedance.sdk.a.b.e eVarH = gVar.h();
        p pVarI = gVar.i();
        this.c = new com.bytedance.sdk.a.b.a.b.g(this.a.o(), a(yVarA.a()), eVarH, pVarI, this.d);
        aa aaVar = null;
        int i = 0;
        while (!this.e) {
            try {
                try {
                    try {
                        aa aaVarA = gVar.a(yVarA, this.c, null, null);
                        if (aaVar != null) {
                            aaVarA = aaVarA.i().c(aaVar.i().a((ab) null).a()).a();
                        }
                        y yVarA2 = a(aaVarA);
                        if (yVarA2 == null) {
                            if (!this.b) {
                                this.c.c();
                            }
                            return aaVarA;
                        }
                        com.bytedance.sdk.a.b.a.c.a(aaVarA.h());
                        int i2 = i + 1;
                        if (i2 > 20) {
                            this.c.c();
                            throw new ProtocolException("Too many follow-up requests: " + i2);
                        }
                        if (yVarA2.d() instanceof l) {
                            this.c.c();
                            throw new HttpRetryException("Cannot retry streamed HTTP body", aaVarA.c());
                        }
                        if (!a(aaVarA, yVarA2.a())) {
                            this.c.c();
                            this.c = new com.bytedance.sdk.a.b.a.b.g(this.a.o(), a(yVarA2.a()), eVarH, pVarI, this.d);
                        } else if (this.c.a() != null) {
                            throw new IllegalStateException("Closing the body of " + aaVarA + " didn't close its backing stream. Bad interceptor?");
                        }
                        aaVar = aaVarA;
                        yVarA = yVarA2;
                        i = i2;
                    } catch (IOException e) {
                        if (!a(e, !(e instanceof com.bytedance.sdk.a.b.a.e.a), yVarA)) {
                            throw e;
                        }
                    }
                } catch (com.bytedance.sdk.a.b.a.b.e e2) {
                    if (!a(e2.a(), false, yVarA)) {
                        throw e2.a();
                    }
                }
            } catch (Throwable th) {
                this.c.a((IOException) null);
                this.c.c();
                throw th;
            }
        }
        this.c.c();
        throw new IOException("Canceled");
    }

    private com.bytedance.sdk.a.b.a a(s sVar) {
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifierK;
        com.bytedance.sdk.a.b.g gVarL;
        if (sVar.c()) {
            SSLSocketFactory sSLSocketFactoryJ = this.a.j();
            hostnameVerifierK = this.a.k();
            sSLSocketFactory = sSLSocketFactoryJ;
            gVarL = this.a.l();
        } else {
            sSLSocketFactory = null;
            hostnameVerifierK = null;
            gVarL = null;
        }
        return new com.bytedance.sdk.a.b.a(sVar.f(), sVar.g(), this.a.h(), this.a.i(), sSLSocketFactory, hostnameVerifierK, gVarL, this.a.n(), this.a.d(), this.a.t(), this.a.u(), this.a.e());
    }

    private boolean a(IOException iOException, boolean z, y yVar) {
        this.c.a(iOException);
        if (this.a.r()) {
            return !(z && (yVar.d() instanceof l)) && a(iOException, z) && this.c.e();
        }
        return false;
    }

    private boolean a(IOException iOException, boolean z) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        if (iOException instanceof InterruptedIOException) {
            return (iOException instanceof SocketTimeoutException) && !z;
        }
        return (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    private y a(aa aaVar) throws IOException {
        String strA;
        s sVarC;
        Proxy proxyD;
        if (aaVar == null) {
            throw new IllegalStateException();
        }
        com.bytedance.sdk.a.b.a.b.c cVarB = this.c.b();
        ac acVarA = cVarB != null ? cVarB.a() : null;
        int iC = aaVar.c();
        String strB = aaVar.a().b();
        if (iC == 307 || iC == 308) {
            if (!strB.equals("GET") && !strB.equals(VersionInfo.GIT_BRANCH)) {
                return null;
            }
        } else {
            if (iC == 401) {
                return this.a.m().a(acVarA, aaVar);
            }
            if (iC == 407) {
                if (acVarA != null) {
                    proxyD = acVarA.b();
                } else {
                    proxyD = this.a.d();
                }
                if (proxyD.type() != Proxy.Type.HTTP) {
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                return this.a.n().a(acVarA, aaVar);
            }
            if (iC == 408) {
                if (!this.a.r() || (aaVar.a().d() instanceof l)) {
                    return null;
                }
                if (aaVar.j() == null || aaVar.j().c() != 408) {
                    return aaVar.a();
                }
                return null;
            }
            switch (iC) {
                case 300:
                case 301:
                case IronSourceConstants.OFFERWALL_AVAILABLE /* 302 */:
                case 303:
                    break;
                default:
                    return null;
            }
        }
        if (!this.a.q() || (strA = aaVar.a("Location")) == null || (sVarC = aaVar.a().a().c(strA)) == null) {
            return null;
        }
        if (!sVarC.b().equals(aaVar.a().a().b()) && !this.a.p()) {
            return null;
        }
        y.a aVarE = aaVar.a().e();
        if (f.c(strB)) {
            boolean zD = f.d(strB);
            if (f.e(strB)) {
                aVarE.a("GET", (z) null);
            } else {
                aVarE.a(strB, zD ? aaVar.a().d() : null);
            }
            if (!zD) {
                aVarE.b(HttpHeaders.TRANSFER_ENCODING);
                aVarE.b("Content-Length");
                aVarE.b("Content-Type");
            }
        }
        if (!a(aaVar, sVarC)) {
            aVarE.b(HttpHeaders.AUTHORIZATION);
        }
        return aVarE.a(sVarC).d();
    }

    private boolean a(aa aaVar, s sVar) {
        s sVarA = aaVar.a().a();
        return sVarA.f().equals(sVar.f()) && sVarA.g() == sVar.g() && sVarA.b().equals(sVar.b());
    }
}
