package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.net.TrafficStats;
import android.os.Handler;
import android.os.Looper;
import com.yandex.metrica.MetricaService;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class RunnableC1990yt implements Runnable, InterfaceC1678mt {
    private final ServiceConnection a;
    private final Handler b;
    private HashMap<String, InterfaceC1624kt> c;
    private final Context d;
    private boolean e;
    private ServerSocket f;
    private final C1570it g;
    private Pt h;
    private Ky i;
    private long j;
    private long k;
    private final InterfaceC1468ey l;
    private final C1415cy m;
    private final Ja n;
    private final C1893va.c o;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yt$a */
    public static class a {
        public RunnableC1990yt a(Context context) {
            return new RunnableC1990yt(context);
        }
    }

    public RunnableC1990yt(Context context) {
        this(context, Ba.g().f(), Ba.g().p().b(), new C1441dy(), new C1415cy(), C1490ft.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        a();
        Ky kyA = Ba.g().p().a(this);
        this.i = kyA;
        kyA.start();
        this.j = this.l.a();
    }

    private void h() {
        C1742pe.a().a(this, Be.class, C1871ue.a(new C1886ut(this)).a(new C1860tt(this)).a());
        C1742pe.a().a(this, C1949xe.class, C1871ue.a(new C1912vt(this)).a());
        C1742pe.a().a(this, C1897ve.class, C1871ue.a(new C1938wt(this)).a());
        C1742pe.a().a(this, C1923we.class, C1871ue.a(new C1964xt(this)).a());
        C1742pe.a().a(this, C2001ze.class, C1871ue.a(new C1705nt(this)).a());
    }

    @Override // java.lang.Runnable
    public void run() {
        ServerSocket serverSocket;
        this.f = b();
        if (C1818sd.a(26)) {
            TrafficStats.setThreadStatsTag(40230);
        }
        if (this.f != null) {
            while (this.e) {
                synchronized (this) {
                    serverSocket = this.f;
                }
                if (serverSocket != null) {
                    Socket socketAccept = null;
                    try {
                        socketAccept = serverSocket.accept();
                        if (C1818sd.a(26)) {
                            TrafficStats.tagSocket(socketAccept);
                        }
                        a(socketAccept);
                        if (socketAccept != null) {
                            try {
                                socketAccept.close();
                            } catch (IOException unused) {
                            }
                        }
                    } catch (Throwable unused2) {
                        if (socketAccept != null) {
                        }
                    }
                }
            }
        }
    }

    ServerSocket b() {
        Iterator<Integer> it = this.h.c.iterator();
        ServerSocket serverSocketB = null;
        Integer num = null;
        while (serverSocketB == null && it.hasNext()) {
            try {
                Integer next = it.next();
                if (next != null) {
                    try {
                        serverSocketB = b(next.intValue());
                    } catch (SocketException unused) {
                        num = next;
                        a("port_already_in_use", num.intValue());
                    } catch (IOException unused2) {
                    }
                }
                num = next;
            } catch (SocketException unused3) {
            } catch (IOException unused4) {
            }
        }
        return serverSocketB;
    }

    public void c() {
        this.b.removeMessages(100);
        this.k = 0L;
    }

    public void d() {
        if (this.e) {
            c();
            Handler handler = this.b;
            handler.sendMessageDelayed(handler.obtainMessage(100), TimeUnit.SECONDS.toMillis(this.h.a));
            this.k = this.l.a();
        }
    }

    public synchronized void e() {
        Pt pt;
        if (!this.e && (pt = this.h) != null && this.o.a(pt.e)) {
            this.e = true;
        }
    }

    public synchronized void f() {
        try {
            this.e = false;
            if (this.i != null) {
                this.i.a();
                this.i = null;
            }
            if (this.f != null) {
                this.f.close();
                this.f = null;
            }
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(C1590jm c1590jm) {
        C1563im c1563im;
        if (!c1590jm.a() || (c1563im = c1590jm.a) == null) {
            return null;
        }
        return c1563im.b;
    }

    private Map<String, Object> c(int i) {
        HashMap map = new HashMap();
        map.put("port", String.valueOf(i));
        return map;
    }

    RunnableC1990yt(Context context, C1893va c1893va, Gy gy, InterfaceC1468ey interfaceC1468ey, C1415cy c1415cy, Ja ja) {
        this.a = new ServiceConnectionC1731ot(this);
        this.b = new HandlerC1757pt(this, Looper.getMainLooper());
        this.c = new C1808rt(this);
        this.g = new C1570it();
        this.d = context;
        this.l = interfaceC1468ey;
        this.m = c1415cy;
        this.n = ja;
        this.o = c1893va.a(new RunnableC1834st(this), gy);
        h();
    }

    void a(Pt pt) {
        this.h = pt;
        if (pt != null) {
            this.o.a(pt.d);
        }
    }

    ServerSocket b(int i) throws IOException {
        return new ServerSocket(i);
    }

    private String b(String str) {
        return "socket_" + str;
    }

    private Map<String, Object> d(int i) {
        Map<String, Object> mapC = c(i);
        mapC.put("idle_interval", Double.valueOf(a(this.j)));
        mapC.put("background_interval", Double.valueOf(a(this.k)));
        return mapC;
    }

    void a() {
        Intent intent = new Intent(this.d, (Class<?>) MetricaService.class);
        intent.setAction("com.yandex.metrica.ACTION_BIND_TO_LOCAL_SERVER");
        try {
            if (this.d.bindService(intent, this.a, 1)) {
                return;
            }
            this.n.reportEvent("socket_bind_has_failed");
        } catch (Throwable unused) {
            this.n.reportEvent("socket_bind_has_thrown_exception");
        }
    }

    private double a(long j) {
        return j != 0 ? this.m.c(j, TimeUnit.MILLISECONDS) : 0L;
    }

    private void a(Socket socket) {
        new C1651lt(socket, this, this.c).a();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1678mt
    public void a(String str, String str2) {
        HashMap map = new HashMap();
        map.put("uri", str2);
        this.n.reportEvent("socket_" + str, map);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1678mt
    public void a(String str) {
        this.n.reportEvent(b(str));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1678mt
    public void a(String str, Throwable th) {
        this.n.reportError(b(str), th);
    }

    public void a(String str, int i) {
        this.n.reportEvent(b(str), c(i));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1678mt
    public void a(int i) {
        this.n.reportEvent(b("sync_succeed"), d(i));
    }
}
