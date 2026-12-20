package com.inmobi.media;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.webkit.URLUtil;
import com.squareup.picasso.Callback;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: AssetStore.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class au implements fb.c {
    private static final String b = au.class.getSimpleName();
    private static final Object m = new Object();
    public ExecutorService a;
    private as c;
    private ez.a d;
    private ez.i e;
    private ExecutorService f;
    private a g;
    private HandlerThread h;
    private AtomicBoolean i;
    private AtomicBoolean j;
    private ConcurrentHashMap<String, aj> k;
    private hf.c l;
    private List<ak> n;
    private final at o;

    /* JADX INFO: compiled from: AssetStore.java */
    static class b {
        static final au a = new au(0);
    }

    /* synthetic */ au(byte b2) {
        this();
    }

    private au() {
        this.i = new AtomicBoolean(false);
        this.j = new AtomicBoolean(false);
        this.n = new ArrayList();
        this.o = new at() { // from class: com.inmobi.media.au.1
            @Override // com.inmobi.media.at
            public final void a(gi giVar, String str, aj ajVar) {
                String unused = au.b;
                aj ajVarA = new aj.a().a(ajVar.d, str, giVar, au.this.d.maxRetries, au.this.d.timeToLive).a();
                as unused2 = au.this.c;
                as.b(ajVarA);
                ajVarA.k = ajVar.k;
                ajVarA.a = ajVar.a;
                au.this.a(ajVarA, (byte) 0);
                try {
                    au.c(au.this);
                } catch (Exception e) {
                    String unused3 = au.b;
                    fq.a().a(new gq(e));
                }
            }

            @Override // com.inmobi.media.at
            public final void a(aj ajVar) {
                String unused = au.b;
                au.this.c(ajVar.d);
                if (ajVar.c <= 0) {
                    String unused2 = au.b;
                    au.this.a(ajVar, ajVar.l);
                    as unused3 = au.this.c;
                    as.c(ajVar);
                } else {
                    String unused4 = au.b;
                    ajVar.f = System.currentTimeMillis();
                    as unused5 = au.this.c;
                    as.b(ajVar);
                    if (!hb.a()) {
                        au.this.a(ajVar, ajVar.l);
                    }
                }
                try {
                    au.c(au.this);
                } catch (Exception e) {
                    String unused6 = au.b;
                    fq.a().a(new gq(e));
                }
            }
        };
        ez ezVar = (ez) fb.a("ads", gu.f(), this);
        this.d = ezVar.assetCache;
        this.e = ezVar.vastVideo;
        this.c = as.a();
        this.a = Executors.newCachedThreadPool(new gz(b + "-AP"));
        this.f = Executors.newFixedThreadPool(1, new gz(b + "-AD"));
        HandlerThread handlerThread = new HandlerThread("assetFetcher");
        this.h = handlerThread;
        handlerThread.start();
        this.g = new a(this.h.getLooper(), this);
        this.l = new hf.c() { // from class: com.inmobi.media.au.2
            @Override // com.inmobi.media.hf.c
            public final void a(boolean z) {
                if (!z) {
                    au.this.i();
                } else {
                    au.c(au.this);
                }
            }
        };
        this.k = new ConcurrentHashMap<>(2, 0.9f, 2);
    }

    public static au a() {
        return b.a;
    }

    @Override // com.inmobi.media.fb.c
    public final void a(fa faVar) {
        ez ezVar = (ez) faVar;
        this.d = ezVar.assetCache;
        this.e = ezVar.vastVideo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(String str) {
        boolean z;
        for (int i = 0; i < this.n.size(); i++) {
            ak akVar = this.n.get(i);
            Set<bb> set = akVar.b;
            Set<String> set2 = akVar.c;
            Iterator<bb> it = set.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (it.next().b.equals(str)) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
            if (z && !set2.contains(str)) {
                akVar.c.add(str);
                akVar.d++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void b(String str) {
        boolean z;
        for (int i = 0; i < this.n.size(); i++) {
            ak akVar = this.n.get(i);
            Iterator<bb> it = akVar.b.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (it.next().b.equals(str)) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
            if (z) {
                akVar.e++;
            }
        }
    }

    private synchronized void a(aj ajVar) {
        boolean z;
        for (int i = 0; i < this.n.size(); i++) {
            ak akVar = this.n.get(i);
            Iterator<bb> it = akVar.b.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (it.next().b.equals(ajVar.d)) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
            if (z && !akVar.a.contains(ajVar)) {
                akVar.a.add(ajVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(ak akVar) {
        if (!this.n.contains(akVar)) {
            this.n.add(akVar);
        }
    }

    private synchronized void a(List<ak> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            this.n.remove(list.get(i));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:27:0x00a9 A[Catch: Exception -> 0x0167, IOException -> 0x0170, ProtocolException -> 0x0179, MalformedURLException -> 0x0182, FileNotFoundException -> 0x018c, SocketTimeoutException -> 0x0196, TryCatch #2 {Exception -> 0x0167, blocks: (B:14:0x0051, B:16:0x0078, B:18:0x0080, B:20:0x0084, B:26:0x009e, B:23:0x0098, B:27:0x00a9, B:31:0x00b9, B:32:0x00c4, B:34:0x00d3, B:35:0x00d6, B:36:0x00ea, B:38:0x00f0, B:40:0x00f7, B:48:0x0118, B:47:0x010c, B:49:0x0128, B:50:0x012c), top: B:63:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00c4 A[Catch: Exception -> 0x0167, IOException -> 0x0170, ProtocolException -> 0x0179, MalformedURLException -> 0x0182, FileNotFoundException -> 0x018c, SocketTimeoutException -> 0x0196, TryCatch #2 {Exception -> 0x0167, blocks: (B:14:0x0051, B:16:0x0078, B:18:0x0080, B:20:0x0084, B:26:0x009e, B:23:0x0098, B:27:0x00a9, B:31:0x00b9, B:32:0x00c4, B:34:0x00d3, B:35:0x00d6, B:36:0x00ea, B:38:0x00f0, B:40:0x00f7, B:48:0x0118, B:47:0x010c, B:49:0x0128, B:50:0x012c), top: B:63:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00d3 A[Catch: Exception -> 0x0167, IOException -> 0x0170, ProtocolException -> 0x0179, MalformedURLException -> 0x0182, FileNotFoundException -> 0x018c, SocketTimeoutException -> 0x0196, TryCatch #2 {Exception -> 0x0167, blocks: (B:14:0x0051, B:16:0x0078, B:18:0x0080, B:20:0x0084, B:26:0x009e, B:23:0x0098, B:27:0x00a9, B:31:0x00b9, B:32:0x00c4, B:34:0x00d3, B:35:0x00d6, B:36:0x00ea, B:38:0x00f0, B:40:0x00f7, B:48:0x0118, B:47:0x010c, B:49:0x0128, B:50:0x012c), top: B:63:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00f0 A[Catch: Exception -> 0x0167, IOException -> 0x0170, ProtocolException -> 0x0179, MalformedURLException -> 0x0182, FileNotFoundException -> 0x018c, SocketTimeoutException -> 0x0196, TryCatch #2 {Exception -> 0x0167, blocks: (B:14:0x0051, B:16:0x0078, B:18:0x0080, B:20:0x0084, B:26:0x009e, B:23:0x0098, B:27:0x00a9, B:31:0x00b9, B:32:0x00c4, B:34:0x00d3, B:35:0x00d6, B:36:0x00ea, B:38:0x00f0, B:40:0x00f7, B:48:0x0118, B:47:0x010c, B:49:0x0128, B:50:0x012c), top: B:63:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0101 A[Catch: Exception -> 0x010b, IOException -> 0x0170, ProtocolException -> 0x0179, MalformedURLException -> 0x0182, FileNotFoundException -> 0x018c, SocketTimeoutException -> 0x0196, TryCatch #0 {Exception -> 0x010b, blocks: (B:41:0x00fb, B:43:0x0101, B:44:0x0104), top: B:61:0x00fb }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0128 A[Catch: Exception -> 0x0167, IOException -> 0x0170, ProtocolException -> 0x0179, MalformedURLException -> 0x0182, FileNotFoundException -> 0x018c, SocketTimeoutException -> 0x0196, LOOP:1: B:36:0x00ea->B:49:0x0128, LOOP_END, TryCatch #2 {Exception -> 0x0167, blocks: (B:14:0x0051, B:16:0x0078, B:18:0x0080, B:20:0x0084, B:26:0x009e, B:23:0x0098, B:27:0x00a9, B:31:0x00b9, B:32:0x00c4, B:34:0x00d3, B:35:0x00d6, B:36:0x00ea, B:38:0x00f0, B:40:0x00f7, B:48:0x0118, B:47:0x010c, B:49:0x0128, B:50:0x012c), top: B:63:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x012c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00f7 A[SYNTHETIC] */
    public boolean a(aj ajVar, at atVar) {
        long contentLength;
        File fileA;
        InputStream inputStream;
        BufferedOutputStream bufferedOutputStream;
        byte[] bArr;
        long j;
        int i;
        boolean z;
        if (this.k.putIfAbsent(ajVar.d, ajVar) != null) {
            return false;
        }
        al alVar = new al(atVar);
        long j2 = this.e.vastMaxAssetSize;
        List<String> list = this.e.allowedContentType;
        if (hb.a()) {
            if (!ajVar.d.equals("") && URLUtil.isValidUrl(ajVar.d)) {
                String[] strArr = (String[]) list.toArray(new String[list.size()]);
                try {
                    try {
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(ajVar.d).openConnection();
                        httpURLConnection.setRequestMethod("GET");
                        httpURLConnection.setConnectTimeout(60000);
                        httpURLConnection.setReadTimeout(60000);
                        if (httpURLConnection.getResponseCode() < 400) {
                            String contentType = httpURLConnection.getContentType();
                            int length = strArr.length;
                            int i2 = 0;
                            while (true) {
                                if (i2 >= length) {
                                    z = false;
                                    break;
                                }
                                String str = strArr[i2];
                                if (contentType != null && str.toLowerCase(Locale.ENGLISH).equals(contentType.toLowerCase(Locale.ENGLISH))) {
                                    z = true;
                                    break;
                                }
                                i2++;
                            }
                            if (z) {
                                contentLength = httpURLConnection.getContentLength();
                                if (contentLength >= 0 || contentLength <= j2) {
                                    httpURLConnection.connect();
                                    fileA = gu.a(ajVar.d);
                                    if (fileA.exists()) {
                                        fileA.delete();
                                    }
                                    inputStream = httpURLConnection.getInputStream();
                                    bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(fileA));
                                    bArr = new byte[1024];
                                    j = 0;
                                    while (true) {
                                        i = inputStream.read(bArr);
                                        if (i <= 0) {
                                            bufferedOutputStream.flush();
                                            httpURLConnection.disconnect();
                                            hb.a(bufferedOutputStream);
                                            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                                            al.a(jElapsedRealtime, j, jElapsedRealtime2);
                                            gi giVar = new gi();
                                            giVar.c = httpURLConnection.getHeaderFields();
                                            ajVar.k = al.a(ajVar, fileA, jElapsedRealtime, jElapsedRealtime2);
                                            ajVar.a = jElapsedRealtime2 - jElapsedRealtime;
                                            alVar.a.a(giVar, fileA.getAbsolutePath(), ajVar);
                                            break;
                                        }
                                        j += (long) i;
                                        if (j <= j2) {
                                            bufferedOutputStream.write(bArr, 0, i);
                                        } else {
                                            ajVar.l = (byte) 4;
                                            ajVar.c = 0;
                                            try {
                                                if (fileA.exists()) {
                                                    fileA.delete();
                                                }
                                                httpURLConnection.disconnect();
                                                hb.a(bufferedOutputStream);
                                            } catch (Exception e) {
                                                fq.a().a(new gq(e));
                                            }
                                            al.a(jElapsedRealtime, j, SystemClock.elapsedRealtime());
                                            alVar.a.a(ajVar);
                                            break;
                                        }
                                    }
                                } else {
                                    ajVar.l = (byte) 4;
                                    ajVar.c = 0;
                                    alVar.a.a(ajVar);
                                }
                            } else {
                                ajVar.l = (byte) 3;
                                ajVar.c = 0;
                                alVar.a.a(ajVar);
                            }
                        } else {
                            contentLength = httpURLConnection.getContentLength();
                            if (contentLength >= 0) {
                                httpURLConnection.connect();
                                fileA = gu.a(ajVar.d);
                                if (fileA.exists()) {
                                    fileA.delete();
                                }
                                inputStream = httpURLConnection.getInputStream();
                                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(fileA));
                                bArr = new byte[1024];
                                j = 0;
                                while (true) {
                                    i = inputStream.read(bArr);
                                    if (i <= 0) {
                                        bufferedOutputStream.flush();
                                        httpURLConnection.disconnect();
                                        hb.a(bufferedOutputStream);
                                        long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                                        al.a(jElapsedRealtime, j, jElapsedRealtime3);
                                        gi giVar2 = new gi();
                                        giVar2.c = httpURLConnection.getHeaderFields();
                                        ajVar.k = al.a(ajVar, fileA, jElapsedRealtime, jElapsedRealtime3);
                                        ajVar.a = jElapsedRealtime3 - jElapsedRealtime;
                                        alVar.a.a(giVar2, fileA.getAbsolutePath(), ajVar);
                                        break;
                                    }
                                    j += (long) i;
                                    if (j <= j2) {
                                        bufferedOutputStream.write(bArr, 0, i);
                                    } else {
                                        ajVar.l = (byte) 4;
                                        ajVar.c = 0;
                                        if (fileA.exists()) {
                                            fileA.delete();
                                        }
                                        httpURLConnection.disconnect();
                                        hb.a(bufferedOutputStream);
                                        al.a(jElapsedRealtime, j, SystemClock.elapsedRealtime());
                                        alVar.a.a(ajVar);
                                        break;
                                    }
                                }
                            } else {
                                httpURLConnection.connect();
                                fileA = gu.a(ajVar.d);
                                if (fileA.exists()) {
                                    fileA.delete();
                                }
                                inputStream = httpURLConnection.getInputStream();
                                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(fileA));
                                bArr = new byte[1024];
                                j = 0;
                                while (true) {
                                    i = inputStream.read(bArr);
                                    if (i <= 0) {
                                        bufferedOutputStream.flush();
                                        httpURLConnection.disconnect();
                                        hb.a(bufferedOutputStream);
                                        long jElapsedRealtime4 = SystemClock.elapsedRealtime();
                                        al.a(jElapsedRealtime, j, jElapsedRealtime4);
                                        gi giVar3 = new gi();
                                        giVar3.c = httpURLConnection.getHeaderFields();
                                        ajVar.k = al.a(ajVar, fileA, jElapsedRealtime, jElapsedRealtime4);
                                        ajVar.a = jElapsedRealtime4 - jElapsedRealtime;
                                        alVar.a.a(giVar3, fileA.getAbsolutePath(), ajVar);
                                        break;
                                    }
                                    j += (long) i;
                                    if (j <= j2) {
                                        bufferedOutputStream.write(bArr, 0, i);
                                    } else {
                                        ajVar.l = (byte) 4;
                                        ajVar.c = 0;
                                        if (fileA.exists()) {
                                            fileA.delete();
                                        }
                                        httpURLConnection.disconnect();
                                        hb.a(bufferedOutputStream);
                                        al.a(jElapsedRealtime, j, SystemClock.elapsedRealtime());
                                        alVar.a.a(ajVar);
                                        break;
                                    }
                                }
                            }
                        }
                    } catch (Exception unused) {
                        ajVar.l = (byte) 0;
                        alVar.a.a(ajVar);
                    }
                } catch (FileNotFoundException unused2) {
                    ajVar.l = (byte) 2;
                    alVar.a.a(ajVar);
                } catch (MalformedURLException unused3) {
                    ajVar.l = (byte) 1;
                    alVar.a.a(ajVar);
                } catch (ProtocolException unused4) {
                    ajVar.l = (byte) 5;
                    alVar.a.a(ajVar);
                } catch (SocketTimeoutException unused5) {
                    ajVar.l = (byte) 2;
                    alVar.a.a(ajVar);
                } catch (IOException unused6) {
                    ajVar.l = (byte) 5;
                    alVar.a.a(ajVar);
                }
            } else {
                ajVar.l = (byte) 1;
                alVar.a.a(ajVar);
                return true;
            }
        } else {
            ajVar.l = (byte) 5;
            alVar.a.a(ajVar);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        this.k.remove(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(aj ajVar, byte b2) {
        a(ajVar);
        c(ajVar.d);
        if (b2 == 0) {
            a(ajVar.d);
            f();
        } else {
            b(ajVar.d);
            a(b2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void f() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.n.size(); i++) {
            ak akVar = this.n.get(i);
            if (akVar.d == akVar.b.size()) {
                try {
                    av avVarA = akVar.a();
                    if (avVarA != null) {
                        avVarA.a(akVar);
                    }
                    arrayList.add(akVar);
                } catch (Exception e) {
                    fq.a().a(new gq(e));
                }
            }
        }
        a(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(byte b2) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.n.size(); i++) {
            ak akVar = this.n.get(i);
            if (akVar.e > 0) {
                try {
                    av avVarA = akVar.a();
                    if (avVarA != null) {
                        avVarA.a(akVar, b2);
                    }
                    arrayList.add(akVar);
                } catch (Exception e) {
                    fq.a().a(new gq(e));
                }
            }
        }
        a(arrayList);
    }

    public final void b() {
        this.j.set(false);
        if (!hb.a()) {
            g();
            h();
            return;
        }
        synchronized (m) {
            if (this.i.compareAndSet(false, true)) {
                if (this.h == null) {
                    HandlerThread handlerThread = new HandlerThread("assetFetcher");
                    this.h = handlerThread;
                    handlerThread.start();
                }
                if (this.g == null) {
                    this.g = new a(this.h.getLooper(), this);
                }
                if (as.c().isEmpty()) {
                    i();
                } else {
                    g();
                    h();
                    this.g.sendEmptyMessage(1);
                }
            }
        }
    }

    public final void c() {
        this.j.set(true);
        i();
    }

    public final void d() {
        File[] fileArrListFiles;
        boolean z;
        aj ajVarB;
        synchronized (m) {
            List<aj> listD = as.d();
            if (listD.isEmpty()) {
                return;
            }
            Iterator<aj> it = listD.iterator();
            while (true) {
                boolean z2 = true;
                if (!it.hasNext()) {
                    break;
                }
                aj next = it.next();
                if (System.currentTimeMillis() <= next.h) {
                    z2 = false;
                }
                if (z2) {
                    b(next);
                }
            }
            while (true) {
                long length = 0;
                Iterator<aj> it2 = as.d().iterator();
                while (it2.hasNext()) {
                    length += new File(it2.next().e).length();
                }
                if (length <= this.d.maxCacheSize || (ajVarB = as.b()) == null) {
                    break;
                } else {
                    b(ajVarB);
                }
            }
            File fileB = gu.b(gu.c());
            if (fileB.exists() && (fileArrListFiles = fileB.listFiles()) != null) {
                for (File file : fileArrListFiles) {
                    Iterator<aj> it3 = listD.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (file.getAbsolutePath().equals(it3.next().e)) {
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                    if (!z) {
                        file.getAbsolutePath();
                        file.delete();
                    }
                }
            }
        }
    }

    private static void b(aj ajVar) {
        as.c(ajVar);
        File file = new File(ajVar.e);
        if (file.exists()) {
            file.delete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(aj ajVar) {
        File file = new File(ajVar.e);
        long jMin = Math.min(System.currentTimeMillis() + (ajVar.h - ajVar.f), System.currentTimeMillis() + (this.d.timeToLive * 1000));
        aj.a aVar = new aj.a();
        String str = ajVar.d;
        String str2 = ajVar.e;
        int i = this.d.maxRetries;
        long j = ajVar.i;
        aVar.c = str;
        aVar.d = str2;
        aVar.b = i;
        aVar.g = jMin;
        aVar.h = j;
        aj ajVarA = aVar.a();
        ajVarA.f = System.currentTimeMillis();
        as.b(ajVarA);
        ajVarA.k = al.a(ajVar, file, ajVar.f, ajVar.f);
        ajVarA.j = true;
        a(ajVarA, (byte) 0);
    }

    /* JADX INFO: compiled from: AssetStore.java */
    class c implements InvocationHandler {
        private CountDownLatch b;
        private String c;
        private long d;
        private String e;

        c(CountDownLatch countDownLatch, String str, long j, String str2) {
            this.b = countDownLatch;
            this.c = str;
            this.d = j;
            this.e = str2;
        }

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) {
            String unused = au.b;
            if (method == null) {
                return null;
            }
            if (!"onSuccess".equalsIgnoreCase(method.getName())) {
                if (!"onError".equalsIgnoreCase(method.getName())) {
                    return null;
                }
                au.this.b(this.c);
                this.b.countDown();
                return null;
            }
            HashMap map = new HashMap();
            map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - this.d));
            map.put("size", 0);
            map.put("assetType", "image");
            map.put("networkType", hi.b());
            map.put("adType", this.e);
            gr.a().a("AssetDownloaded", map);
            au.this.a(this.c);
            this.b.countDown();
            return null;
        }
    }

    private void g() {
        hf.a();
        hf.a(this.l, "android.net.conn.CONNECTIVITY_CHANGE");
        if (Build.VERSION.SDK_INT >= 23) {
            hf.a();
            hf.b(this.l);
        }
    }

    private void h() {
        hf.a().a("android.net.conn.CONNECTIVITY_CHANGE", this.l);
        if (Build.VERSION.SDK_INT >= 23) {
            hf.a().a(this.l);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        synchronized (m) {
            this.i.set(false);
            this.k.clear();
            if (this.h != null) {
                this.h.getLooper().quit();
                this.h.interrupt();
                this.h = null;
                this.g = null;
            }
        }
    }

    /* JADX INFO: compiled from: AssetStore.java */
    static final class a extends Handler {
        private WeakReference<au> a;
        private final at b;

        a(Looper looper, au auVar) {
            super(looper);
            this.a = new WeakReference<>(auVar);
            this.b = new at() { // from class: com.inmobi.media.au.a.1
                @Override // com.inmobi.media.at
                public final void a(gi giVar, String str, aj ajVar) {
                    au auVar2 = (au) a.this.a.get();
                    if (auVar2 != null) {
                        String unused = au.b;
                        aj ajVarA = new aj.a().a(ajVar.d, str, giVar, auVar2.d.maxRetries, auVar2.d.timeToLive).a();
                        as unused2 = auVar2.c;
                        as.b(ajVarA);
                        ajVarA.k = ajVar.k;
                        ajVarA.a = ajVar.a;
                        auVar2.a(ajVarA, (byte) 0);
                        a.this.a();
                        return;
                    }
                    String unused3 = au.b;
                }

                @Override // com.inmobi.media.at
                public final void a(aj ajVar) {
                    au auVar2 = (au) a.this.a.get();
                    if (auVar2 != null) {
                        String unused = au.b;
                        auVar2.c(ajVar.d);
                        if (ajVar.c <= 0) {
                            auVar2.a(ajVar, ajVar.l);
                            a.this.a(ajVar);
                            return;
                        }
                        ajVar.c--;
                        ajVar.f = System.currentTimeMillis();
                        as unused2 = auVar2.c;
                        as.b(ajVar);
                        a.this.b();
                        return;
                    }
                    String unused3 = au.b;
                }
            };
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) throws Throwable {
            try {
                au auVar = this.a.get();
                int i = message.what;
                if (i == 1) {
                    if (auVar != null) {
                        ez.a aVar = auVar.d;
                        if (aVar == null) {
                            aVar = ((ez) fb.a("ads", gu.f(), null)).assetCache;
                        }
                        as unused = auVar.c;
                        List<aj> listC = as.c();
                        if (listC.size() <= 0) {
                            String unused2 = au.b;
                            auVar.i();
                            return;
                        }
                        String unused3 = au.b;
                        aj ajVar = listC.get(0);
                        for (aj ajVar2 : listC) {
                            if (!au.b(auVar, ajVar)) {
                                ajVar = ajVar2;
                                break;
                            }
                        }
                        Message messageObtain = Message.obtain();
                        messageObtain.what = 1;
                        long jCurrentTimeMillis = System.currentTimeMillis() - ajVar.f;
                        try {
                            if (jCurrentTimeMillis < aVar.retryInterval * 1000) {
                                sendMessageDelayed(messageObtain, ((long) (aVar.retryInterval * 1000)) - jCurrentTimeMillis);
                                return;
                            }
                            if (!au.b(auVar, ajVar)) {
                                String unused4 = au.b;
                                Message messageObtain2 = Message.obtain();
                                messageObtain2.what = 2;
                                messageObtain2.obj = ajVar.d;
                                sendMessage(messageObtain2);
                                return;
                            }
                            sendMessageDelayed(messageObtain, aVar.retryInterval * 1000);
                            return;
                        } catch (Exception unused5) {
                            String unused6 = au.b;
                            return;
                        }
                    }
                    return;
                }
                if (i != 2) {
                    if (i == 3) {
                        b();
                        return;
                    }
                    if (i != 4) {
                        return;
                    }
                    if (auVar != null) {
                        aj ajVar3 = (aj) message.obj;
                        as unused7 = auVar.c;
                        as.c(ajVar3);
                    }
                    b();
                    return;
                }
                if (auVar != null) {
                    String str = (String) message.obj;
                    as unused8 = auVar.c;
                    aj ajVarB = as.b(str);
                    if (ajVarB == null) {
                        b();
                        return;
                    }
                    if (ajVarB.a()) {
                        String unused9 = au.b;
                        a();
                        auVar.a(ajVarB, (byte) 0);
                        return;
                    }
                    ez.a unused10 = auVar.d;
                    if (ajVarB.c != 0) {
                        if (!hb.a()) {
                            auVar.a(ajVarB, ajVarB.l);
                            auVar.i();
                            return;
                        } else if (auVar.a(ajVarB, this.b)) {
                            String unused11 = au.b;
                            String unused12 = au.b;
                            return;
                        } else {
                            String unused13 = au.b;
                            b();
                            return;
                        }
                    }
                    ajVarB.l = (byte) 6;
                    auVar.a(ajVarB, ajVarB.l);
                    a(ajVarB);
                }
            } catch (Exception e) {
                String unused14 = au.b;
                fq.a().a(new gq(e));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(aj ajVar) {
            try {
                Message messageObtain = Message.obtain();
                messageObtain.what = 4;
                messageObtain.obj = ajVar;
                sendMessage(messageObtain);
            } catch (Exception unused) {
                String unused2 = au.b;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            try {
                sendEmptyMessage(3);
            } catch (Exception unused) {
                String unused2 = au.b;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b() {
            try {
                sendEmptyMessage(1);
            } catch (Exception unused) {
                String unused2 = au.b;
            }
        }
    }

    static /* synthetic */ void c(au auVar) {
        if (auVar.j.get()) {
            return;
        }
        auVar.b();
    }

    static /* synthetic */ void b(au auVar, final String str) throws Throwable {
        aj ajVarA = as.a(str);
        if (ajVarA != null && ajVarA.a()) {
            auVar.c(ajVarA);
            return;
        }
        aj ajVarA2 = new aj.a().a(str, auVar.d.maxRetries, auVar.d.timeToLive).a();
        if (as.a(str) == null) {
            auVar.c.a(ajVarA2);
        }
        auVar.f.execute(new Runnable() { // from class: com.inmobi.media.au.5
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                as unused = au.this.c;
                aj ajVarA3 = as.a(str);
                if (ajVarA3 != null) {
                    if (ajVarA3.a()) {
                        au.this.c(ajVarA3);
                        return;
                    }
                    au auVar2 = au.this;
                    if (auVar2.a(ajVarA3, auVar2.o)) {
                        String unused2 = au.b;
                    } else {
                        String unused3 = au.b;
                    }
                }
            }
        });
    }

    static /* synthetic */ void a(au auVar, List list, String str) {
        CountDownLatch countDownLatch = new CountDownLatch(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            try {
                cp.a(gu.c()).load(str2).fetch((Callback) cp.a(auVar.new c(countDownLatch, str2, SystemClock.elapsedRealtime(), str)));
            } catch (Exception unused) {
                countDownLatch.countDown();
            }
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException unused2) {
        }
    }

    static /* synthetic */ boolean b(au auVar, aj ajVar) {
        return auVar.k.containsKey(ajVar.d);
    }
}
