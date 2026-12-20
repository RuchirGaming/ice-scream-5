package com.applovin.impl.sdk;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.os.Build;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.Utils;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class n {
    private static final AtomicBoolean a = new AtomicBoolean();
    private static final Lock b = new ReentrantLock();
    private static Runnable c;
    private static Thread d;
    private final k g;
    private final Map<Integer, Thread> e = new HashMap();
    private final Object f = new Object();
    private com.applovin.impl.sdk.utils.d i = null;
    private final Map<Integer, String> j = new HashMap();
    private final Map<Integer, String> k = new HashMap();
    private final Runnable h = new Runnable() { // from class: com.applovin.impl.sdk.n.1
        @Override // java.lang.Runnable
        public void run() {
            n.this.i = null;
            n.this.b();
        }
    };

    public n(k kVar) {
        this.g = kVar;
    }

    private static Thread a(String str) {
        Thread thread = new Thread(c, str);
        thread.setDaemon(true);
        return thread;
    }

    public static void a() {
        if (a.compareAndSet(false, true)) {
            b.lock();
            c = new Runnable() { // from class: com.applovin.impl.sdk.n.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        n.b.lockInterruptibly();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            };
            Thread threadA = a("ALDEBUG-" + AppLovinSdk.VERSION);
            d = threadA;
            threadA.start();
        }
    }

    private String c(Object obj) {
        if (obj instanceof com.applovin.impl.mediation.a.a) {
            return ((com.applovin.impl.mediation.a.a) obj).L();
        }
        return null;
    }

    private String d(Object obj) {
        if (!(obj instanceof com.applovin.impl.sdk.a.g)) {
            return null;
        }
        com.applovin.impl.sdk.a.g gVar = (com.applovin.impl.sdk.a.g) obj;
        if (Utils.isBML(gVar.getSize())) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("AL/");
        sb.append(gVar.getAdIdNumber());
        if (gVar instanceof com.applovin.impl.a.a) {
            sb.append("/VAST");
            sb.append(((com.applovin.impl.a.a) gVar).i().a());
        }
        if (StringUtils.isValidString(gVar.r())) {
            sb.append("/DSP");
            sb.append(gVar.r());
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x005e  */
    private void d() {
        Context contextJ = this.g.J();
        StringBuilder sb = new StringBuilder("ALDEBUG-");
        sb.append(Build.VERSION.RELEASE);
        Point pointA = com.applovin.impl.sdk.utils.f.a(contextJ);
        int iPxToDp = AppLovinSdkUtils.pxToDp(contextJ, pointA.x);
        int iPxToDp2 = AppLovinSdkUtils.pxToDp(contextJ, pointA.y);
        sb.append("-");
        sb.append(iPxToDp);
        sb.append("x");
        sb.append(iPxToDp2);
        int i = Integer.parseInt(String.valueOf(this.g.T().b().get("adnsd")));
        sb.append("-");
        sb.append(i);
        int i2 = iPxToDp * iPxToDp2;
        int i3 = 1;
        if (i2 >= 691200) {
            if (i > 160) {
                i3 = 0;
            }
        } else if (i2 >= 307200) {
            if (i > 240) {
                i3 = 0;
            }
        } else if (i2 >= 150400) {
            if (i > 360) {
                i3 = 0;
            }
        } else if (i2 < 136320) {
            i3 = -1;
        } else if (i > 360) {
            i3 = 0;
        }
        sb.append("-");
        sb.append(i3);
        try {
            PackageInfo packageInfo = contextJ.getPackageManager().getPackageInfo("com.google.android.webview", 0);
            sb.append("-");
            sb.append(packageInfo.versionName);
        } catch (PackageManager.NameNotFoundException unused) {
        }
        ActivityManager activityManager = (ActivityManager) contextJ.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        if (activityManager != null) {
            activityManager.getMemoryInfo(memoryInfo);
            sb.append("-");
            sb.append(memoryInfo.availMem / 1000000);
            sb.append("MB");
            sb.append("/");
            sb.append(memoryInfo.totalMem / 1000000);
            sb.append("MB");
            sb.append("(");
            sb.append(memoryInfo.lowMemory);
            sb.append(")");
        }
        Map<String, Object> mapB = this.g.T().b();
        if (mapB.containsKey("gms_mb")) {
            sb.append("-GMS-");
            sb.append(mapB.get("gms_mb"));
            sb.append("MB");
        }
        Iterator<Integer> it = this.j.keySet().iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            sb.append("-");
            sb.append(this.j.get(Integer.valueOf(iIntValue)));
        }
        Iterator<Integer> it2 = this.k.keySet().iterator();
        while (it2.hasNext()) {
            int iIntValue2 = it2.next().intValue();
            sb.append("-");
            sb.append(this.k.get(Integer.valueOf(iIntValue2)));
        }
        String string = sb.toString();
        Thread thread = d;
        if (thread != null) {
            thread.setName(string);
            return;
        }
        Thread threadA = a(string);
        d = threadA;
        threadA.start();
    }

    private String e(Object obj) {
        if (obj instanceof com.applovin.impl.mediation.a.a) {
            com.applovin.impl.mediation.a.a aVar = (com.applovin.impl.mediation.a.a) obj;
            StringBuilder sb = new StringBuilder("MAX-");
            sb.append(AppLovinSdk.VERSION);
            sb.append("-");
            sb.append(aVar.getFormat().getLabel());
            sb.append("-");
            sb.append(aVar.L());
            if (StringUtils.isValidString(aVar.getCreativeId())) {
                sb.append("-");
                sb.append(aVar.getCreativeId());
            }
            return sb.toString();
        }
        if (!(obj instanceof com.applovin.impl.sdk.a.g)) {
            return null;
        }
        com.applovin.impl.sdk.a.g gVar = (com.applovin.impl.sdk.a.g) obj;
        String label = gVar.getAdZone().b() != null ? gVar.getAdZone().b().getLabel() : "NULL";
        StringBuilder sb2 = new StringBuilder("AL-");
        sb2.append(AppLovinSdk.VERSION);
        sb2.append("-");
        sb2.append(label);
        sb2.append("-");
        sb2.append(gVar.getAdIdNumber());
        if (gVar instanceof com.applovin.impl.a.a) {
            sb2.append("-VAST-");
            sb2.append(((com.applovin.impl.a.a) gVar).i().a());
        }
        if (StringUtils.isValidString(gVar.r())) {
            sb2.append("-DSP-");
            sb2.append(gVar.r());
        }
        return sb2.toString();
    }

    public void a(Object obj) {
        if (!((Boolean) this.g.a(com.applovin.impl.sdk.c.b.dS)).booleanValue() || obj == null) {
            return;
        }
        Integer numValueOf = Integer.valueOf(System.identityHashCode(obj));
        synchronized (this.f) {
            if (!this.e.containsKey(numValueOf)) {
                String strE = e(obj);
                if (strE == null) {
                    return;
                }
                String strC = c(obj);
                if (StringUtils.isValidString(strC)) {
                    this.j.put(numValueOf, strC);
                }
                String strD = d(obj);
                if (StringUtils.isValidString(strD)) {
                    this.k.put(numValueOf, strD);
                }
                this.g.z().b("AppLovinSdk", "Creating ad debug thread with name: " + strE);
                Thread threadA = a(strE);
                threadA.start();
                this.e.put(numValueOf, threadA);
            }
        }
    }

    public void b() {
        if (!((Boolean) this.g.a(com.applovin.impl.sdk.c.b.dS)).booleanValue() || this.g.e()) {
            return;
        }
        long jLongValue = ((Long) this.g.a(com.applovin.impl.sdk.c.b.dU)).longValue();
        if (jLongValue <= 0 || this.i != null) {
            return;
        }
        d();
        this.i = com.applovin.impl.sdk.utils.d.a(jLongValue, this.g, this.h);
    }

    public void b(Object obj) {
        if (!((Boolean) this.g.a(com.applovin.impl.sdk.c.b.dS)).booleanValue() || obj == null) {
            return;
        }
        Integer numValueOf = Integer.valueOf(System.identityHashCode(obj));
        synchronized (this.f) {
            Thread thread = this.e.get(numValueOf);
            if (thread != null) {
                this.g.z().b("AppLovinSdk", "Destroying ad debug thread with name: " + thread.getName());
                thread.interrupt();
                this.e.remove(numValueOf);
                this.j.remove(numValueOf);
                this.k.remove(numValueOf);
            }
        }
    }
}
