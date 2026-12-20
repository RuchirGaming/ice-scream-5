package com.fyber.inneractive.sdk.player.a;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.a.s;
import com.fyber.inneractive.sdk.h.o;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.ag;
import com.fyber.inneractive.sdk.util.ah;
import com.google.common.net.HttpHeaders;
import com.tapjoy.TJAdUnitConstants;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class g implements ah {
    com.fyber.inneractive.sdk.player.a.c b;
    com.fyber.inneractive.sdk.player.a.c.d c;
    com.fyber.inneractive.sdk.player.a.b d;
    final String e;
    com.fyber.inneractive.sdk.player.a.a f;
    e g;
    b h;
    Handler i;
    String k;
    public d o;
    final s p;
    String a = "MediaDownloader-" + hashCode();
    final Object j = new Object();
    private volatile boolean r = false;
    boolean l = false;
    boolean m = false;
    boolean n = false;
    private String s = null;
    private HandlerThread q = new HandlerThread(String.format("MediaDownloader-%s-A", d()));

    public interface d {
        void a(File file);

        boolean b(File file);
    }

    public interface e {
        void a(com.fyber.inneractive.sdk.player.a.a aVar, Exception exc);
    }

    private g(com.fyber.inneractive.sdk.player.a.c cVar, String str, com.fyber.inneractive.sdk.player.a.b bVar, int i, s sVar) {
        this.b = cVar;
        this.e = str;
        this.k = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(this.e).toLowerCase(Locale.US));
        this.d = bVar;
        this.p = sVar;
        this.h = new b(String.format("MediaDownloader-%s-A", d()), i);
    }

    static g a(com.fyber.inneractive.sdk.player.a.c cVar, String str, int i, s sVar, e eVar) {
        com.fyber.inneractive.sdk.player.a.b iVar;
        boolean zA = IAConfigManager.c().a.a("validateHasVideoTracks", false);
        com.fyber.inneractive.sdk.config.a.a.f fVar = sVar == null ? null : (com.fyber.inneractive.sdk.config.a.a.f) sVar.a(com.fyber.inneractive.sdk.config.a.a.f.class);
        if (fVar != null) {
            int[] iArr = AnonymousClass6.a;
            com.fyber.inneractive.sdk.config.a.a.f.b bVar = com.fyber.inneractive.sdk.config.a.a.f.b.LEGACY;
            String strA = fVar.a("v_type", com.fyber.inneractive.sdk.config.a.a.f.b.LEGACY.d);
            for (com.fyber.inneractive.sdk.config.a.a.f.b bVar2 : com.fyber.inneractive.sdk.config.a.a.f.b.values()) {
                if (TextUtils.equals(bVar2.d, strA.toLowerCase(Locale.US))) {
                    bVar = bVar2;
                    break;
                }
            }
            int i2 = iArr[bVar.ordinal()];
            if (i2 == 1) {
                iVar = new j();
            } else if (i2 == 2) {
                iVar = new h();
            } else {
                iVar = new i(zA);
            }
        } else {
            iVar = new i(zA);
        }
        g gVar = new g(cVar, str, iVar, i, sVar);
        gVar.g = eVar;
        return gVar;
    }

    /* JADX INFO: renamed from: com.fyber.inneractive.sdk.player.a.g$6, reason: invalid class name */
    static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[com.fyber.inneractive.sdk.config.a.a.f.b.values().length];
            a = iArr;
            try {
                iArr[com.fyber.inneractive.sdk.config.a.a.f.b.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[com.fyber.inneractive.sdk.config.a.a.f.b.EXTRACTOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[com.fyber.inneractive.sdk.config.a.a.f.b.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public final void a() {
        this.n = true;
        HandlerThread handlerThread = this.q;
        if (handlerThread != null) {
            handlerThread.start();
            ag agVar = new ag(this.q.getLooper(), this);
            this.i = agVar;
            agVar.post(new Runnable() { // from class: com.fyber.inneractive.sdk.player.a.g.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        g.this.c = g.this.b.a(g.this.d());
                        if (g.this.c == null) {
                            com.fyber.inneractive.sdk.player.a.c.a aVarC = g.this.b.c(g.this.d());
                            if (aVarC == null) {
                                g.this.l = true;
                            }
                            if (aVarC != null) {
                                IAlog.a("%s | start | got an editor for %s", g.this.a, g.this.d());
                                aVarC.b();
                            }
                        }
                    } catch (IOException e2) {
                        IAlog.a(String.format("%s | Exception raised starting a new caching process for %s", g.this.a, g.this.d()), e2, new Object[0]);
                        o.a("Exception raised starting a new caching process", e2.getMessage(), null, null);
                    }
                    if (g.this.c != null || g.this.l) {
                        g.a(g.this, true);
                    } else if (g.this.h != null) {
                        g.this.h.start();
                    }
                }
            });
        }
    }

    final void b() {
        com.fyber.inneractive.sdk.util.m.a().post(new Runnable() { // from class: com.fyber.inneractive.sdk.player.a.g.3
            @Override // java.lang.Runnable
            public final void run() {
                if (g.this.g != null) {
                    g.this.g.a(g.this.f, null);
                }
            }
        });
    }

    private void a(final Exception exc) {
        com.fyber.inneractive.sdk.util.m.a().post(new Runnable() { // from class: com.fyber.inneractive.sdk.player.a.g.4
            @Override // java.lang.Runnable
            public final void run() {
                if (g.this.g != null) {
                    g.this.g.a(g.this.f, exc);
                }
            }
        });
    }

    final void a(boolean z) {
        b bVar = this.h;
        if (bVar != null) {
            bVar.a.compareAndSet(false, true);
            this.h = null;
        }
        HandlerThread handlerThread = this.q;
        if (handlerThread != null) {
            handlerThread.quit();
        }
        this.i = null;
        if (z) {
            try {
                this.b.d(d());
            } catch (IOException e2) {
                IAlog.a("failed to remove cache key", e2, new Object[0]);
            }
        }
    }

    private class b extends Thread {
        AtomicBoolean a;
        private InputStream c;
        private boolean d;
        private boolean e;
        private long f;
        private long g;
        private com.fyber.inneractive.sdk.player.a.c.a h;
        private int i;
        private int j;
        private int k;
        private int l;

        b(String str, int i) {
            super(str);
            this.a = new AtomicBoolean(false);
            this.d = false;
            this.e = false;
            this.f = -1L;
            this.g = 0L;
            this.i = i;
            this.j = g.this.p != null ? ((com.fyber.inneractive.sdk.config.a.a.f) g.this.p.a(com.fyber.inneractive.sdk.config.a.a.f.class)).a("dl_retries", 10) : 10;
            this.k = g.this.p != null ? ((com.fyber.inneractive.sdk.config.a.a.f) g.this.p.a(com.fyber.inneractive.sdk.config.a.a.f.class)).a("dl_retry_delay", TJAdUnitConstants.DEFAULT_VOLUME_CHECK_INTERVAL) : TJAdUnitConstants.DEFAULT_VOLUME_CHECK_INTERVAL;
            this.l = g.this.p != null ? ((com.fyber.inneractive.sdk.config.a.a.f) g.this.p.a(com.fyber.inneractive.sdk.config.a.a.f.class)).a("second_checkpoint", 25) : 25;
        }

        /* JADX WARN: Code duplicated, block: B:102:0x01c6 A[DONT_GENERATE, EXC_TOP_SPLITTER, PHI: r15
          0x01c6: PHI (r15v2 java.net.HttpURLConnection) = (r15v1 java.net.HttpURLConnection), (r15v5 java.net.HttpURLConnection) binds: [B:78:0x020f, B:59:0x01c4] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:76:0x01fd A[Catch: all -> 0x0212, TRY_LEAVE, TryCatch #1 {all -> 0x0212, blocks: (B:72:0x01dc, B:73:0x01f2, B:74:0x01f7, B:76:0x01fd), top: B:93:0x01dc }] */
        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            OutputStream outputStreamA;
            HttpURLConnection httpURLConnectionA;
            IAlog.a("%s | Starting a fresh download for %s", g.this.a, g.this.d());
            ByteBuffer byteBufferB = com.fyber.inneractive.sdk.util.c.a().b();
            try {
                URL url = new URL(g.this.e);
                IAlog.a("%s | opening an editor for %s", g.this.a, g.this.d());
                com.fyber.inneractive.sdk.player.a.c.a aVarC = g.this.b.c(g.this.d());
                this.h = aVarC;
                outputStreamA = aVarC.a();
                try {
                    int i = this.j - 1;
                    httpURLConnectionA = null;
                    while (i > 0) {
                        try {
                            try {
                                if (!this.a.compareAndSet(false, false)) {
                                    break;
                                }
                                if (httpURLConnectionA != null) {
                                    try {
                                        httpURLConnectionA.disconnect();
                                    } catch (Throwable unused) {
                                    }
                                }
                                int i2 = i - 1;
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                try {
                                    httpURLConnectionA = a(outputStreamA, url, byteBufferB, this.f, this.i);
                                } catch (c e) {
                                    throw e;
                                } catch (Throwable unused2) {
                                }
                                m.a(this.c);
                                IAlog.a("%s Downloaded %d out of %d for key %s", g.this.a, Long.valueOf(this.f), Long.valueOf(this.g), g.this.d());
                                if (this.f >= this.g) {
                                    i = 0;
                                } else {
                                    if (System.currentTimeMillis() - jCurrentTimeMillis < this.k) {
                                        Thread.sleep(((long) this.k) - (System.currentTimeMillis() - jCurrentTimeMillis));
                                    }
                                    i = i2;
                                }
                            } catch (Throwable th) {
                                th = th;
                                IAlog.a("%s | mDownloadRunnable exception raised during download", th, g.this.a);
                                o.a("mDownloadRunnable exception raised during download", th.getMessage(), null, null);
                                this.h.b();
                                if (g.this.i != null) {
                                    g.this.i.sendMessage(g.this.i.obtainMessage(1, th));
                                }
                            }
                            IAlog.a("%s | mDownloadRunnable exception raised during download", th, g.this.a);
                            o.a("mDownloadRunnable exception raised during download", th.getMessage(), null, null);
                            try {
                                this.h.b();
                            } catch (Exception unused3) {
                            }
                            if (g.this.i != null) {
                                g.this.i.sendMessage(g.this.i.obtainMessage(1, th));
                            }
                        } finally {
                            m.a(outputStreamA);
                            if (httpURLConnectionA != null) {
                                try {
                                    httpURLConnectionA.disconnect();
                                } catch (Throwable unused4) {
                                }
                            }
                            com.fyber.inneractive.sdk.util.c.a().a(byteBufferB);
                        }
                        th = th;
                    }
                    synchronized (g.this.j) {
                        if (this.g > this.f || this.a.compareAndSet(true, true)) {
                            this.h.b();
                            g.this.b.d(g.this.d());
                            IAlog.a("%s | aborting cache - %s", g.this.a, g.this.d());
                        } else {
                            IAlog.a("%s | committing to cache - %s", g.this.a, g.this.d());
                            m.a(outputStreamA);
                            if (g.this.f != null) {
                                synchronized (g.this.f.e) {
                                    com.fyber.inneractive.sdk.player.a.c.a aVar = this.h;
                                    if (aVar.c) {
                                        com.fyber.inneractive.sdk.player.a.c.this.a(aVar, false);
                                        com.fyber.inneractive.sdk.player.a.c.this.d(aVar.a.a);
                                    } else {
                                        com.fyber.inneractive.sdk.player.a.c.this.a(aVar, true);
                                    }
                                    aVar.d = true;
                                    g.this.b.c();
                                    g.this.f.a = g.this.b.b(g.this.d());
                                }
                                g.this.f.c = false;
                            } else {
                                g.this.f = com.fyber.inneractive.sdk.player.a.a.a(g.this.d(), g.this.e, g.this.b.b(g.this.d()), true, g.this.k);
                            }
                        }
                    }
                    g.this.n = false;
                    if (httpURLConnectionA != null) {
                        httpURLConnectionA.disconnect();
                    }
                    if (this.a.compareAndSet(false, false) && g.this.i != null && this.f >= this.g) {
                        g.this.i.sendEmptyMessage(2);
                    }
                    m.a(outputStreamA);
                    if (httpURLConnectionA != null) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    httpURLConnectionA = null;
                }
            } catch (Throwable th3) {
                th = th3;
                outputStreamA = null;
                httpURLConnectionA = null;
            }
        }

        /* JADX WARN: Code duplicated, block: B:49:0x013e  */
        /* JADX WARN: Code duplicated, block: B:52:0x015d  */
        /* JADX WARN: Code duplicated, block: B:82:0x01ef A[EDGE_INSN: B:82:0x01ef->B:78:0x01ef BREAK  A[LOOP:0: B:47:0x0135->B:77:0x01ec], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:83:0x0146 A[SYNTHETIC] */
        private HttpURLConnection a(OutputStream outputStream, URL url, ByteBuffer byteBuffer, long j, int i) throws a, IOException {
            OutputStream outputStreamA;
            int i2;
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            if (j > 0) {
                httpURLConnection.addRequestProperty(HttpHeaders.RANGE, String.format("bytes=%d-", Long.valueOf(j)));
            }
            if (g.this.p != null) {
                Integer numC = ((com.fyber.inneractive.sdk.config.a.a.f) g.this.p.a(com.fyber.inneractive.sdk.config.a.a.f.class)).c("url_conn_connection_timeout");
                Integer numC2 = ((com.fyber.inneractive.sdk.config.a.a.f) g.this.p.a(com.fyber.inneractive.sdk.config.a.a.f.class)).c("url_conn_read_timeout");
                if (numC != null) {
                    httpURLConnection.setConnectTimeout(numC.intValue());
                }
                if (numC2 != null) {
                    httpURLConnection.setReadTimeout(numC2.intValue());
                }
            }
            httpURLConnection.connect();
            int responseCode = httpURLConnection.getResponseCode();
            IAlog.a("%s http response code for %s is %d", g.this.a, g.this.d(), Integer.valueOf(responseCode));
            if (responseCode != 200 && responseCode != 206 && j > 0) {
                httpURLConnection.disconnect();
                throw new a("HTTP status code != 200");
            }
            long contentLength = httpURLConnection.getContentLength();
            if (contentLength > 36700160) {
                throw new c(String.format("File size to big for cache (max=%s current=%s)", NumberFormat.getInstance().format(36700160L), NumberFormat.getInstance().format(contentLength)));
            }
            if (j <= 0) {
                this.g = contentLength;
            }
            this.c = httpURLConnection.getInputStream();
            long j2 = 716800;
            long j3 = contentLength <= 0 ? 716800L : contentLength / ((long) (100 / i));
            if (contentLength > 0) {
                int i3 = i + this.l;
                if (i3 > 100) {
                    i3 = i;
                }
                j2 = contentLength / ((long) (100 / i3));
            }
            com.fyber.inneractive.sdk.util.c.a();
            byte[] bArrB = com.fyber.inneractive.sdk.util.c.b(byteBuffer);
            if (this.g <= 0 || this.f != -1) {
                if (j > 0 && responseCode == 200) {
                    this.f = 0L;
                    IAlog.a("%s | Server rejected Range header for %s | restarting", g.this.a, g.this.d());
                    m.a(outputStream);
                    this.h.b();
                    g.this.b.d(g.this.d());
                    com.fyber.inneractive.sdk.player.a.c.a aVarC = g.this.b.c(g.this.d());
                    outputStreamA = aVarC.a();
                    this.h = aVarC;
                }
                while (true) {
                    i2 = this.c.read(bArrB);
                    if (i2 == -1) {
                        break;
                    }
                    if (this.a.compareAndSet(true, true)) {
                        IAlog.a("%s | aborting download for cache %s", g.this.a, g.this.d());
                        break;
                    }
                    outputStreamA.write(bArrB, 0, i2);
                    long j4 = this.f + ((long) i2);
                    this.f = j4;
                    if ((this.d && j4 >= j3) || (!this.e && this.f >= j2)) {
                        this.d = true;
                        if (this.f >= j2) {
                            this.e = true;
                        }
                        if (g.this.f == null) {
                            g gVar = g.this;
                            String strD = gVar.d();
                            String str = g.this.e;
                            com.fyber.inneractive.sdk.player.a.c cVar = g.this.b;
                            String strD2 = g.this.d();
                            cVar.b();
                            com.fyber.inneractive.sdk.player.a.c.e(strD2);
                            com.fyber.inneractive.sdk.player.a.c.b bVar = cVar.b.get(strD2);
                            gVar.f = com.fyber.inneractive.sdk.player.a.a.a(strD, str, bVar == null ? null : bVar.b(0), true, g.this.k);
                            j = 0;
                            if (this.g > 0) {
                                g.this.f.f.put("http.file.length", String.valueOf(this.g));
                            }
                        } else {
                            j = 0;
                        }
                        if (g.this.i != null) {
                            outputStreamA.flush();
                            g.this.i.sendEmptyMessage(4);
                        }
                    }
                }
                return httpURLConnection;
            }
            this.f = 0L;
            outputStreamA = outputStream;
            while (true) {
                i2 = this.c.read(bArrB);
                if (i2 == -1) {
                    break;
                    break;
                }
                if (this.a.compareAndSet(true, true)) {
                    IAlog.a("%s | aborting download for cache %s", g.this.a, g.this.d());
                    break;
                }
                outputStreamA.write(bArrB, 0, i2);
                long j5 = this.f + ((long) i2);
                this.f = j5;
                long j6 = this.d ? 0L : 0L;
            }
            return httpURLConnection;
        }
    }

    public final String d() {
        if (this.s == null) {
            this.s = a(this.e);
        }
        return this.s;
    }

    private static String a(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b2 : bArrDigest) {
                stringBuffer.append(Integer.toHexString((b2 & 255) | 256).substring(1));
            }
            return stringBuffer.toString();
        } catch (NullPointerException unused) {
            return "";
        } catch (NoSuchAlgorithmException unused2) {
            return b(str);
        }
    }

    private static String b(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b2 : bArrDigest) {
                stringBuffer.append(Integer.toHexString((b2 & 255) | 256).substring(1));
            }
            return stringBuffer.toString();
        } catch (NoSuchAlgorithmException unused) {
            return str.replaceAll("\\W+", "");
        }
    }

    @Override // com.fyber.inneractive.sdk.util.ah
    public final void a(Message message) {
        if (message.what == 4 && !this.f.h) {
            synchronized (this.j) {
                IAlog.a("%s | reading from cache 1 - %s", this.a, d());
                int iA = this.d.a(this.f);
                if (iA == com.fyber.inneractive.sdk.player.a.b.a.c) {
                    a(new a("Failed cache validation"));
                    a(true);
                } else if (iA == com.fyber.inneractive.sdk.player.a.b.a.b) {
                    this.r = true;
                } else {
                    this.f.h = true;
                    a(this.f);
                    this.f.a(this.d.a());
                    b();
                }
            }
            return;
        }
        if (message.what == 1) {
            if (message.obj instanceof Exception) {
                a((Exception) message.obj);
            } else {
                a(new a("download failed"));
            }
            a(false);
            return;
        }
        if (message.what == 2) {
            if (this.r) {
                synchronized (this.j) {
                    IAlog.a("%s | reading from cache 2 - %s", this.a, d());
                    if (this.d.a(this.f) == com.fyber.inneractive.sdk.player.a.b.a.c) {
                        a(new a("Failed cache validation after downloading complete file"));
                        a(true);
                    } else {
                        a(this.f);
                        this.f.a(this.d.a());
                        b();
                    }
                }
            } else {
                com.fyber.inneractive.sdk.util.m.a().post(new Runnable() { // from class: com.fyber.inneractive.sdk.player.a.g.5
                    @Override // java.lang.Runnable
                    public final void run() {
                        g.this.a(false);
                    }
                });
            }
            IAlog.a("%s | Download success for cache key %s", this.a, d());
        }
    }

    final void a(com.fyber.inneractive.sdk.player.a.a aVar) {
        d dVar;
        if (aVar == null || (dVar = this.o) == null || dVar.b(aVar.a())) {
            return;
        }
        this.o.a(aVar.a());
    }

    private static class a extends Exception {
        public a() {
        }

        public a(String str) {
            super(str);
        }
    }

    public static class c extends a {
        public c() {
        }

        public c(String str) {
            super(str);
        }
    }

    public final void c() {
        a(this.n);
    }

    static /* synthetic */ void a(g gVar, boolean z) {
        Runnable runnable = new Runnable() { // from class: com.fyber.inneractive.sdk.player.a.g.2
            @Override // java.lang.Runnable
            public final void run() {
                boolean z2;
                try {
                    if (g.this.c == null) {
                        g.this.c = g.this.b.a(g.this.d());
                    }
                    if (g.this.c == null) {
                        com.fyber.inneractive.sdk.player.a.c.a aVarC = g.this.b.c(g.this.d());
                        z2 = aVarC == null;
                        if (aVarC != null) {
                            try {
                                aVarC.b();
                                if (g.this.c == null && g.this.h != null) {
                                    g.this.h.start();
                                    return;
                                }
                            } catch (IOException e2) {
                                e = e2;
                                IAlog.a(String.format("%s | Exception raised waiting on availbility for %s", g.this.a, g.this.d()), e, new Object[0]);
                            }
                        }
                    } else {
                        z2 = false;
                    }
                } catch (IOException e3) {
                    e = e3;
                    z2 = false;
                }
                if (z2) {
                    g.a(g.this, false);
                    return;
                }
                g.this.m = true;
                g.this.n = false;
                g gVar2 = g.this;
                gVar2.f = com.fyber.inneractive.sdk.player.a.a.a(gVar2.d(), g.this.e, g.this.b.b(g.this.d()), false, g.this.k);
                synchronized (g.this.f.e) {
                    if (g.this.f.b()) {
                        g.this.d.a(g.this.f);
                        g.this.f.a(g.this.d.a());
                        g.this.a(g.this.f);
                        g.this.b();
                    } else {
                        g.a(g.this, false);
                    }
                }
            }
        };
        Handler handler = gVar.i;
        if (handler != null) {
            if (z) {
                handler.postAtFrontOfQueue(runnable);
            } else {
                handler.postDelayed(runnable, 4L);
            }
        }
    }
}
