package com.bytedance.sdk.openadsdk.k;

import android.os.SystemClock;
import android.util.Log;
import com.bytedance.sdk.adnet.err.VAdError;
import com.ironsource.mediationsdk.config.VersionInfo;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: ProxyTask.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
class g extends com.bytedance.sdk.openadsdk.k.a {
    private final Socket m;
    private final c n;
    private final ExecutorService o;
    private final d p;
    private volatile com.bytedance.sdk.openadsdk.k.b q;
    private volatile boolean r;

    /* JADX INFO: compiled from: ProxyTask.java */
    public interface c {
        void a(g gVar);

        void b(g gVar);
    }

    private void a(boolean z, int i, int i2, int i3, int i4) {
    }

    g(a aVar) {
        super(aVar.a, aVar.b);
        this.r = true;
        this.o = aVar.c;
        this.m = aVar.d;
        this.n = aVar.e;
        this.p = d.c();
    }

    private b h() {
        try {
            this.i = i.a(this.m.getInputStream());
            OutputStream outputStream = this.m.getOutputStream();
            com.bytedance.sdk.openadsdk.k.a.a aVar = this.i.c.a == 1 ? e.a : e.b;
            if (aVar == null) {
                if (e.c) {
                    Log.e("TAG_PROXY_ProxyTask", "cache is null");
                }
                return null;
            }
            this.a = aVar;
            this.g = this.i.c.b;
            this.h = this.i.c.c;
            this.j = new l(this.i.c.g);
            this.f = this.i.b;
            if (e.c) {
                Log.i("TAG_PROXY_ProxyTask", "request from MediaPlayer:    " + this.i.toString());
            }
            return new b(outputStream, this.i.c.d);
        } catch (i.d e) {
            com.bytedance.sdk.openadsdk.k.g.d.a(this.m);
            if (e.c) {
                Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e));
            }
            a(this.a == null ? null : Boolean.valueOf(g()), this.g, e);
            return null;
        } catch (IOException e2) {
            com.bytedance.sdk.openadsdk.k.g.d.a(this.m);
            if (e.c) {
                Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e2));
            }
            a(this.a == null ? null : Boolean.valueOf(g()), this.g, e2);
            return null;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        com.bytedance.sdk.openadsdk.k.b.a aVarA;
        b bVarH = h();
        if (bVarH == null) {
            return;
        }
        c cVar = this.n;
        if (cVar != null) {
            cVar.a(this);
        }
        this.a.a(this.h);
        if (e.h != 0 && ((aVarA = this.b.a(this.h, this.i.c.a)) == null || this.a.c(this.h).length() < aVarA.c)) {
            this.p.a(g(), this.h);
        }
        try {
            a(bVarH);
        } catch (VAdError e) {
            e.printStackTrace();
        } catch (com.bytedance.sdk.openadsdk.k.c.a e2) {
            if (e.c) {
                Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e2));
            }
        } catch (Throwable th) {
            if (e.c) {
                Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(th));
            }
        }
        this.a.b(this.h);
        this.p.a(g(), null);
        a();
        com.bytedance.sdk.openadsdk.k.g.d.a(this.m);
        c cVar2 = this.n;
        if (cVar2 != null) {
            cVar2.b(this);
        }
    }

    private boolean a(b bVar) throws Throwable {
        while (this.j.a()) {
            e();
            l.a aVarB = this.j.b();
            try {
                a(bVar, aVarB);
                return true;
            } catch (com.bytedance.sdk.adnet.err.a e) {
                if (e.c) {
                    Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e));
                }
            } catch (com.bytedance.sdk.openadsdk.k.c.b e2) {
                if (e.c) {
                    Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e2));
                }
                return false;
            } catch (com.bytedance.sdk.openadsdk.k.c.c e3) {
                aVarB.a();
                a(Boolean.valueOf(g()), this.g, e3);
            } catch (com.bytedance.sdk.openadsdk.k.c.d e4) {
                if (e.c) {
                    Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e4));
                }
                return true;
            } catch (h.a e5) {
                if (e.c) {
                    Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e5));
                }
                this.r = false;
                a(Boolean.valueOf(g()), this.g, e5);
            } catch (IOException e6) {
                if (e6 instanceof SocketTimeoutException) {
                    aVarB.b();
                }
                if (b()) {
                    if (e.c) {
                        if ("Canceled".equalsIgnoreCase(e6.getMessage())) {
                            Log.w("TAG_PROXY_ProxyTask", "okhttp call canceled");
                        } else {
                            Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e6));
                        }
                    }
                } else {
                    a(Boolean.valueOf(g()), this.g, e6);
                }
            } catch (Exception e7) {
                if (e.c) {
                    Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e7));
                }
            }
        }
        return false;
    }

    private void a(b bVar, l.a aVar) throws Throwable {
        if (VersionInfo.GIT_BRANCH.equalsIgnoreCase(this.i.a.a)) {
            b(bVar, aVar);
        } else {
            c(bVar, aVar);
        }
    }

    private void b(b bVar, l.a aVar) throws IOException, VAdError, com.bytedance.sdk.openadsdk.k.c.d {
        byte[] bArrA = a(this.b.a(this.h, this.i.c.a), bVar, aVar);
        if (bArrA == null) {
            return;
        }
        bVar.a(bArrA, 0, bArrA.length);
    }

    private void c(b bVar, l.a aVar) throws Throwable {
        if (this.r) {
            File fileC = this.a.c(this.h);
            long length = fileC.length();
            com.bytedance.sdk.openadsdk.k.b.a aVarA = this.b.a(this.h, this.i.c.a);
            int iB = bVar.b();
            long j = length - ((long) iB);
            int i = (int) j;
            int i2 = aVarA == null ? -1 : aVarA.c;
            if (length > bVar.b()) {
                if (e.c) {
                    Log.i("TAG_PROXY_ProxyTask", "cache hit, remainSize: " + j);
                }
                a(true, i, i2, (int) length, iB);
                a(aVarA, fileC, bVar, aVar);
                return;
            }
            a(false, i, i2, (int) length, iB);
        } else {
            a(false, 0, 0, 0, bVar.b());
        }
        d(bVar, aVar);
    }

    private byte[] a(com.bytedance.sdk.openadsdk.k.b.a aVar, b bVar, l.a aVar2) throws IOException, VAdError {
        if (aVar != null) {
            if (e.c) {
                Log.i("TAG_PROXY_ProxyTask", "get header from db");
            }
            return com.bytedance.sdk.openadsdk.k.g.d.a(aVar, bVar.b()).getBytes(com.bytedance.sdk.openadsdk.k.g.d.a);
        }
        com.bytedance.sdk.openadsdk.k.e.a aVarA = a(aVar2, 0, -1, VersionInfo.GIT_BRANCH);
        if (aVarA == null) {
            return null;
        }
        try {
            String strA = com.bytedance.sdk.openadsdk.k.g.d.a(aVarA, false, false);
            if (strA != null) {
                throw new com.bytedance.sdk.openadsdk.k.c.c(strA + ", rawKey: " + this.g + ", url: " + aVar2);
            }
            com.bytedance.sdk.openadsdk.k.b.a aVarA2 = com.bytedance.sdk.openadsdk.k.g.d.a(aVarA, this.b, this.h, this.i.c.a);
            if (e.c) {
                Log.w("TAG_PROXY_ProxyTask", "get header from network");
            }
            byte[] bytes = com.bytedance.sdk.openadsdk.k.g.d.a(aVarA2, bVar.b()).getBytes(com.bytedance.sdk.openadsdk.k.g.d.a);
            com.bytedance.sdk.openadsdk.k.g.d.a(aVarA.d());
            return bytes;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.k.g.d.a(aVarA.d());
            throw th;
        }
    }

    private void a(com.bytedance.sdk.openadsdk.k.b.a aVar, File file, b bVar, l.a aVar2) throws Throwable {
        Future<?> futureSubmit;
        com.bytedance.sdk.openadsdk.k.b bVar2;
        if (!bVar.a()) {
            byte[] bArrA = a(aVar, bVar, aVar2);
            e();
            if (bArrA == null) {
                return;
            } else {
                bVar.a(bArrA, 0, bArrA.length);
            }
        }
        h hVar = null;
        if (aVar == null && (aVar = this.b.a(this.h, this.i.c.a)) == null) {
            if (e.c) {
                Log.e("TAG_PROXY_ProxyTask", "failed to get video header info from db");
            }
            a((com.bytedance.sdk.openadsdk.k.b.a) null, bVar, aVar2);
            aVar = this.b.a(this.h, this.i.c.a);
            if (aVar == null) {
                throw new com.bytedance.sdk.openadsdk.k.c.c("failed to get header, rawKey: " + this.g + ", url: " + aVar2);
            }
        }
        if (file.length() >= aVar.c || !((bVar2 = this.q) == null || bVar2.b() || bVar2.d())) {
            futureSubmit = null;
        } else {
            com.bytedance.sdk.openadsdk.k.b bVarA = new com.bytedance.sdk.openadsdk.k.b.a().a(this.a).a(this.b).a(this.g).b(this.h).a(new l(aVar2.a)).a(this.f).a(this.i).a(new com.bytedance.sdk.openadsdk.k.b.InterfaceC0071b() { // from class: com.bytedance.sdk.openadsdk.k.g.1
                @Override // com.bytedance.sdk.openadsdk.k.b.InterfaceC0071b
                public void a(com.bytedance.sdk.openadsdk.k.b bVar3) {
                    g.this.c.addAndGet(bVar3.c.get());
                    g.this.d.addAndGet(bVar3.d.get());
                    synchronized (bVar3.m) {
                        bVar3.m.notifyAll();
                    }
                    if (bVar3.d()) {
                        g.this.p.a(g.this.g(), null);
                    }
                }
            }).a();
            this.q = bVarA;
            futureSubmit = this.o.submit(bVarA);
            if (e.c) {
                Log.e("TAG_PROXY_ProxyTask", "fire download in process cache task");
            }
        }
        byte[] bArr = new byte[8192];
        try {
            h hVar2 = new h(file, "r");
            try {
                hVar2.a(bVar.b());
                int iMin = this.i.c.e > 0 ? Math.min(aVar.c, this.i.c.e) : aVar.c;
                while (bVar.b() < iMin) {
                    e();
                    int iA = hVar2.a(bArr);
                    if (iA <= 0) {
                        com.bytedance.sdk.openadsdk.k.b bVar3 = this.q;
                        if (bVar3 != null) {
                            com.bytedance.sdk.openadsdk.k.c.b bVarI = bVar3.i();
                            if (bVarI != null) {
                                throw bVarI;
                            }
                            h.a aVarH = bVar3.h();
                            if (aVarH != null) {
                                throw aVarH;
                            }
                        }
                        if (bVar3 != null && !bVar3.b() && !bVar3.d()) {
                            e();
                            synchronized (bVar3.m) {
                                try {
                                    bVar3.m.wait(1000L);
                                } catch (InterruptedException e) {
                                    e.printStackTrace();
                                }
                            }
                        }
                        if (e.c) {
                            Log.e("TAG_PROXY_ProxyTask", "download task has finished!!!");
                        }
                        throw new com.bytedance.sdk.openadsdk.k.c.c("illegal state download task has finished, rawKey: " + this.g + ", url: " + aVar2);
                    }
                    bVar.b(bArr, 0, iA);
                    e();
                }
                if (e.c) {
                    Log.i("TAG_PROXY_ProxyTask", "read cache file complete: " + bVar.b() + ", " + iMin);
                }
                c();
                hVar2.a();
                if (futureSubmit != null) {
                    try {
                        futureSubmit.get();
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                hVar = hVar2;
                if (hVar != null) {
                    hVar.a();
                }
                if (futureSubmit != null) {
                    try {
                        futureSubmit.get();
                    } catch (Throwable th3) {
                        th3.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [com.bytedance.sdk.openadsdk.k.h] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.bytedance.sdk.openadsdk.k.h] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    private void d(b bVar, l.a aVar) throws Throwable {
        h hVar;
        i();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int iB = bVar.b();
        com.bytedance.sdk.openadsdk.k.e.a aVarA = a(aVar, iB, this.i.c.e, "GET");
        if (aVarA == null) {
            return;
        }
        ?? r5 = 0;
        r5 = 0;
        int i = 0;
        try {
            String strA = com.bytedance.sdk.openadsdk.k.g.d.a(aVarA, false, true);
            if (strA != null) {
                throw new com.bytedance.sdk.openadsdk.k.c.c(strA + ", rawKey: " + this.g + ", url: " + aVar);
            }
            com.bytedance.sdk.openadsdk.k.b.a aVarA2 = this.b.a(this.h, f());
            int iA = com.bytedance.sdk.openadsdk.k.g.d.a(aVarA);
            if (aVarA2 != null && aVarA2.c != iA) {
                if (e.c) {
                    Log.e("TAG_PROXY_ProxyTask", "Content-Length not match, old: " + aVarA2.c + ", " + iA + ", key: " + this.h);
                }
                throw new com.bytedance.sdk.openadsdk.k.c.b("Content-Length not match, old length: " + aVarA2.c + ", new length: " + iA + ", rawKey: " + this.g + ", currentUrl: " + aVar + ", previousInfo: " + aVarA2.e);
            }
            if (!bVar.a()) {
                String strA2 = com.bytedance.sdk.openadsdk.k.g.d.a(aVarA, iB);
                e();
                byte[] bytes = strA2.getBytes(com.bytedance.sdk.openadsdk.k.g.d.a);
                bVar.a(bytes, 0, bytes.length);
            }
            e();
            File fileD = this.a.d(this.h);
            ?? r2 = this.r;
            try {
                if (r2 != 0 && fileD != null && fileD.length() >= bVar.b()) {
                    com.bytedance.sdk.openadsdk.k.g.d.a(aVarA, this.b, this.h, this.i.c.a);
                    try {
                        h hVar2 = new h(fileD, "rwd");
                        try {
                            hVar2.a(bVar.b());
                            hVar = hVar2;
                        } catch (h.a e) {
                            e = e;
                            e.printStackTrace();
                            hVar = null;
                        }
                    } catch (h.a e2) {
                        e = e2;
                    }
                    r2 = hVar;
                    if (e.c) {
                        Log.i("TAG_PROXY_ProxyTask", "can write to cache file in network task, cache file size: " + fileD.length() + ", from: " + bVar.b());
                        r2 = hVar;
                    }
                } else {
                    if (e.c) {
                        Log.w("TAG_PROXY_ProxyTask", "can't write to cache file in network task, cache file size: " + fileD.length() + ", from: " + bVar.b());
                    }
                    r2 = 0;
                }
                com.bytedance.sdk.openadsdk.k.b.a aVarA3 = this.b.a(this.h, f());
                int i2 = aVarA3 == null ? 0 : aVarA3.c;
                byte[] bArr = new byte[8192];
                InputStream inputStreamD = aVarA.d();
                int i3 = 0;
                ?? r3 = r2;
                while (true) {
                    try {
                        int i4 = inputStreamD.read(bArr);
                        if (i4 < 0) {
                            break;
                        }
                        e();
                        if (i4 > 0) {
                            bVar.b(bArr, 0, i4);
                            i3 += i4;
                            r3 = r3;
                            if (r3 != 0) {
                                try {
                                    r3.a(bArr, 0, i4);
                                    r3 = r3;
                                } catch (Throwable th) {
                                    r3.a();
                                    try {
                                        if (e.c) {
                                            Log.e("TAG_PROXY_ProxyTask", "append to cache file error in network task!!! " + Log.getStackTraceString(th));
                                        }
                                        r3 = 0;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                }
                            }
                            a(i2, bVar.b());
                        }
                        e();
                        r3 = r3;
                    } catch (Throwable th3) {
                        th = th3;
                        r5 = r3;
                    }
                    th = th3;
                    r5 = r3;
                    i = i3;
                    com.bytedance.sdk.openadsdk.k.g.d.a(aVarA.d());
                    if (r5 != 0) {
                        r5.a();
                    }
                    this.c.addAndGet(i);
                    this.d.addAndGet(SystemClock.elapsedRealtime() - jElapsedRealtime);
                    throw th;
                }
                if (e.c) {
                    Log.i("TAG_PROXY_ProxyTask", "read from net complete!");
                }
                c();
                com.bytedance.sdk.openadsdk.k.g.d.a(aVarA.d());
                if (r3 != 0) {
                    r3.a();
                }
                this.c.addAndGet(i3);
                this.d.addAndGet(SystemClock.elapsedRealtime() - jElapsedRealtime);
            } catch (Throwable th4) {
                th = th4;
                r5 = r2;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.k.a
    public void a() {
        super.a();
        i();
    }

    private void i() {
        com.bytedance.sdk.openadsdk.k.b bVar = this.q;
        this.q = null;
        if (bVar != null) {
            bVar.a();
        }
    }

    /* JADX INFO: compiled from: ProxyTask.java */
    private static class b {
        private final OutputStream a;
        private int b;
        private boolean c;

        b(OutputStream outputStream, int i) {
            this.a = outputStream;
            this.b = i;
        }

        boolean a() {
            return this.c;
        }

        void a(byte[] bArr, int i, int i2) throws com.bytedance.sdk.openadsdk.k.c.d {
            if (this.c) {
                return;
            }
            try {
                this.a.write(bArr, i, i2);
                this.c = true;
            } catch (IOException e) {
                throw new com.bytedance.sdk.openadsdk.k.c.d(e);
            }
        }

        void b(byte[] bArr, int i, int i2) throws com.bytedance.sdk.openadsdk.k.c.d {
            try {
                this.a.write(bArr, i, i2);
                this.b += i2;
            } catch (IOException e) {
                throw new com.bytedance.sdk.openadsdk.k.c.d(e);
            }
        }

        int b() {
            return this.b;
        }
    }

    /* JADX INFO: compiled from: ProxyTask.java */
    static final class a {
        com.bytedance.sdk.openadsdk.k.a.a a;
        com.bytedance.sdk.openadsdk.k.b.c b;
        ExecutorService c;
        Socket d;
        c e;

        a() {
        }

        a a(com.bytedance.sdk.openadsdk.k.b.c cVar) {
            if (cVar == null) {
                throw new IllegalArgumentException("db == null");
            }
            this.b = cVar;
            return this;
        }

        a a(ExecutorService executorService) {
            if (executorService == null) {
                throw new IllegalArgumentException("executor == null");
            }
            this.c = executorService;
            return this;
        }

        a a(Socket socket) {
            if (socket == null) {
                throw new IllegalArgumentException("socket == null");
            }
            this.d = socket;
            return this;
        }

        a a(c cVar) {
            this.e = cVar;
            return this;
        }

        g a() {
            if (this.b == null || this.c == null || this.d == null) {
                throw new IllegalArgumentException();
            }
            return new g(this);
        }
    }
}
