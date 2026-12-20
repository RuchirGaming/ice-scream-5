package com.bytedance.sdk.openadsdk.k;

import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import com.ironsource.sdk.constants.Constants;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ProxyServer.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class f {
    private static volatile f e;
    private volatile ServerSocket a;
    private volatile int b;
    private volatile com.bytedance.sdk.openadsdk.k.b.c f;
    private volatile com.bytedance.sdk.openadsdk.k.a.c g;
    private volatile com.bytedance.sdk.openadsdk.k.a.b h;
    private volatile c k;
    private volatile c l;
    private final AtomicInteger c = new AtomicInteger(0);
    private final ExecutorService d = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactory() { // from class: com.bytedance.sdk.openadsdk.k.f.1
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("video-proxyserver-" + thread.getId());
            return thread;
        }
    });
    private final SparseArray<Set<g>> i = new SparseArray<>(2);
    private final g.c j = new g.c() { // from class: com.bytedance.sdk.openadsdk.k.f.2
        @Override // com.bytedance.sdk.openadsdk.k.g.c
        public void a(g gVar) {
            synchronized (f.this.i) {
                Set set = (Set) f.this.i.get(gVar.f());
                if (set != null) {
                    set.add(gVar);
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.k.g.c
        public void b(g gVar) {
            if (e.c) {
                Log.d("TAG_PROXY_ProxyServer", "afterExecute, ProxyTask: " + gVar);
            }
            int iF = gVar.f();
            synchronized (f.this.i) {
                Set set = (Set) f.this.i.get(iF);
                if (set != null) {
                    set.remove(gVar);
                }
            }
        }
    };
    private final Runnable m = new Runnable() { // from class: com.bytedance.sdk.openadsdk.k.f.3
        /* JADX WARN: Code duplicated, block: B:33:0x00e7  */
        @Override // java.lang.Runnable
        public void run() {
            try {
                int i = 0;
                f.this.a = new ServerSocket(0, 50, InetAddress.getByName("127.0.0.1"));
                f fVar = f.this;
                fVar.b = fVar.a.getLocalPort();
                if (f.this.b == -1) {
                    f.b("socket not bound", "");
                    f.this.e();
                    return;
                }
                j.a("127.0.0.1", f.this.b);
                if (f.this.g() && f.this.c.compareAndSet(0, 1)) {
                    if (e.c) {
                        Log.i("TAG_PROXY_ProxyServer", "proxy server start!");
                    }
                    while (f.this.c.get() == 1) {
                        try {
                            try {
                                Socket socketAccept = f.this.a.accept();
                                com.bytedance.sdk.openadsdk.k.b.c cVar = f.this.f;
                                if (cVar != null) {
                                    f.this.d.execute(new g.a().a(cVar).a(f.this.d).a(socketAccept).a(f.this.j).a());
                                } else {
                                    com.bytedance.sdk.openadsdk.k.g.d.a(socketAccept);
                                }
                            } catch (IOException e2) {
                                e2.printStackTrace();
                                f.b("accept error", Log.getStackTraceString(e2));
                                i++;
                                if (i > 3) {
                                    if (e.c) {
                                        Log.i("TAG_PROXY_ProxyServer", "proxy server closed!");
                                    }
                                    f.this.e();
                                }
                            }
                        } catch (Throwable th) {
                            String stackTraceString = Log.getStackTraceString(th);
                            Log.e("TAG_PROXY_ProxyServer", "proxy server crashed!  " + stackTraceString);
                            f.b("error", stackTraceString);
                        }
                    }
                    if (e.c) {
                        Log.i("TAG_PROXY_ProxyServer", "proxy server closed!");
                    }
                    f.this.e();
                }
            } catch (IOException e3) {
                if (e.c) {
                    Log.e("TAG_PROXY_ProxyServer", "create ServerSocket error!  " + Log.getStackTraceString(e3));
                }
                f.b("create ServerSocket error", Log.getStackTraceString(e3));
                f.this.e();
            }
        }
    };
    private final AtomicBoolean n = new AtomicBoolean();

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str, String str2) {
    }

    boolean a(int i, String str) {
        if (str == null) {
            return false;
        }
        synchronized (this.i) {
            Set<g> set = this.i.get(i);
            if (set != null) {
                for (g gVar : set) {
                    if (gVar != null && str.equals(gVar.h)) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public static f a() {
        if (e == null) {
            synchronized (f.class) {
                if (e == null) {
                    e = new f();
                }
            }
        }
        return e;
    }

    private f() {
        this.i.put(0, new HashSet());
        this.i.put(1, new HashSet());
    }

    c b() {
        return this.k;
    }

    c c() {
        return this.l;
    }

    void a(com.bytedance.sdk.openadsdk.k.b.c cVar) {
        this.f = cVar;
    }

    void a(com.bytedance.sdk.openadsdk.k.a.c cVar) {
        this.g = cVar;
    }

    public String a(boolean z, boolean z2, String str, String... strArr) {
        if (strArr == null || strArr.length == 0) {
            b("url", "url is empty");
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            b(Constants.ParametersKeys.KEY, "key is empty");
            return strArr[0];
        }
        if (this.f == null) {
            b("db", "VideoProxyDB is null");
            return strArr[0];
        }
        if ((z ? this.h : this.g) == null) {
            b("cache", "Cache is null");
            return strArr[0];
        }
        int i = this.c.get();
        if (i != 1) {
            b("state", "ProxyServer is not running, " + i);
            return strArr[0];
        }
        List<String> listA = com.bytedance.sdk.openadsdk.k.g.d.a(strArr);
        if (listA == null) {
            b("url", "url not start with http/https");
            return strArr[0];
        }
        String strA = i.a(str, z2 ? str : com.bytedance.sdk.openadsdk.k.g.b.a(str), listA);
        if (strA == null) {
            b("url", "combine proxy url error");
            return strArr[0];
        }
        if (z) {
            return "http://127.0.0.1:" + this.b + "?f=1" + Constants.RequestParameters.AMPERSAND + strA;
        }
        return "http://127.0.0.1:" + this.b + "?" + strA;
    }

    public void d() {
        if (this.n.compareAndSet(false, true)) {
            new Thread(this.m).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (this.c.compareAndSet(1, 2) || this.c.compareAndSet(0, 2)) {
            com.bytedance.sdk.openadsdk.k.g.d.a(this.a);
            this.d.shutdownNow();
            f();
        }
    }

    private void f() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.i) {
            int size = this.i.size();
            for (int i = 0; i < size; i++) {
                Set<g> set = this.i.get(this.i.keyAt(i));
                if (set != null) {
                    arrayList.addAll(set);
                    set.clear();
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((g) it.next()).a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g() {
        Future futureSubmit = this.d.submit(new a("127.0.0.1", this.b));
        h();
        try {
            if (!((Boolean) futureSubmit.get()).booleanValue()) {
                Log.e("TAG_PROXY_ProxyServer", "Ping error");
                b("ping error", "");
                e();
                return false;
            }
            if (!e.c) {
                return true;
            }
            Log.i("TAG_PROXY_ProxyServer", "Ping OK!");
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            b("ping error", Log.getStackTraceString(th));
            e();
            return false;
        }
    }

    /* JADX INFO: compiled from: ProxyServer.java */
    private static final class a implements Callable<Boolean> {
        private final String a;
        private final int b;

        a(String str, int i) {
            this.a = str;
            this.b = i;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() {
            Socket socket;
            Throwable th;
            try {
                socket = new Socket(this.a, this.b);
                try {
                    socket.setSoTimeout(2000);
                    OutputStream outputStream = socket.getOutputStream();
                    outputStream.write("Ping\n".getBytes(com.bytedance.sdk.openadsdk.k.g.d.a));
                    outputStream.flush();
                    if ("OK".equals(new BufferedReader(new InputStreamReader(socket.getInputStream())).readLine())) {
                        com.bytedance.sdk.openadsdk.k.g.d.a(socket);
                        return true;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        th.printStackTrace();
                        f.b("ping error", Log.getStackTraceString(th));
                    } finally {
                        com.bytedance.sdk.openadsdk.k.g.d.a(socket);
                    }
                }
            } catch (Throwable th3) {
                socket = null;
                th = th3;
            }
            return false;
        }
    }

    private void h() {
        Socket socketAccept = null;
        try {
            try {
                socketAccept = this.a.accept();
                socketAccept.setSoTimeout(2000);
                if ("Ping".equals(new BufferedReader(new InputStreamReader(socketAccept.getInputStream())).readLine())) {
                    OutputStream outputStream = socketAccept.getOutputStream();
                    outputStream.write("OK\n".getBytes(com.bytedance.sdk.openadsdk.k.g.d.a));
                    outputStream.flush();
                }
            } catch (IOException e2) {
                e2.printStackTrace();
                b("ping error", Log.getStackTraceString(e2));
            }
        } finally {
            com.bytedance.sdk.openadsdk.k.g.d.a(socketAccept);
        }
    }
}
