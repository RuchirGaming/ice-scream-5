package com.yandex.metrica.impl.ob;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Cd implements B {
    private static volatile Cd a;
    private static final Object b = new Object();
    private final Context c;
    private final WifiManager d;
    private C1726oo e;
    private C1881uo f;
    private C1415cy g;
    private volatile BroadcastReceiver h;
    private volatile boolean i;
    private final B.a<List<Ub>> j;
    private C1411cu k;
    private final InterfaceC1752po l;
    private final InterfaceC1752po m;
    private final Dd n;

    private Cd(Context context) {
        this(context, (WifiManager) context.getApplicationContext().getSystemService("wifi"), new C1881uo());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean f() {
        return l() && this.k.q.v;
    }

    private synchronized boolean g() {
        return l() && this.k.q.t;
    }

    private synchronized boolean h() {
        return l() && this.k.q.u;
    }

    private synchronized boolean i() {
        return l() && this.k.q.s;
    }

    private WifiInfo j() {
        return (WifiInfo) C1818sd.a(new C1922wd(this), this.d, "getting connection info", "WifiManager");
    }

    private List<ScanResult> k() {
        return (List) C1818sd.a(new C1896vd(this), this.d, "getting scan results", "WifiManager");
    }

    private synchronized boolean l() {
        return this.k != null;
    }

    private boolean m() {
        if (this.e.i(this.c)) {
            return ((Boolean) C1818sd.a(new C1948xd(this), this.d, "getting wifi enabled state", "WifiManager", false)).booleanValue();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<C1870ud> n() {
        WifiInfo wifiInfoJ = null;
        List<ScanResult> listK = (i() && this.l.a(this.c)) ? k() : null;
        if (g() && this.e.i(this.c)) {
            wifiInfoJ = j();
        }
        return a(listK, wifiInfoJ);
    }

    public synchronized List<C1870ud> e() {
        if (m()) {
            return n();
        }
        return Collections.emptyList();
    }

    private Long b(ScanResult scanResult) {
        return Long.valueOf(this.g.b(scanResult.timestamp, TimeUnit.MICROSECONDS));
    }

    public static synchronized void d() {
        if (a != null) {
            a.a();
        }
    }

    public int c(Context context) {
        return ((Integer) C1818sd.a(new C2000zd(this, context), this.d, "getting access point state", "WifiManager", -1)).intValue();
    }

    private Cd(Context context, WifiManager wifiManager, C1881uo c1881uo) {
        this(context, wifiManager, c1881uo, new C1726oo(c1881uo.a()));
    }

    public static Cd a(Context context) {
        if (a == null) {
            synchronized (b) {
                if (a == null) {
                    a = new Cd(context.getApplicationContext());
                }
            }
        }
        return a;
    }

    private String b(String str) {
        return str.replace("\"", "");
    }

    public List<Ub> b() {
        if (this.j.c() || this.j.b()) {
            ArrayList arrayList = new ArrayList();
            a(arrayList);
            this.j.a(arrayList);
        }
        return this.j.a();
    }

    public Dd c() {
        return this.n;
    }

    private Cd(Context context, WifiManager wifiManager, C1881uo c1881uo, C1726oo c1726oo) {
        this(context, wifiManager, c1881uo, new C1415cy(), c1726oo, new C1661mc(), new Dd(), new B.a(B.a.a.e));
    }

    Cd(Context context, WifiManager wifiManager, C1881uo c1881uo, C1415cy c1415cy, C1726oo c1726oo, C1661mc c1661mc, Dd dd, B.a<List<Ub>> aVar) {
        this.i = false;
        this.c = context;
        this.d = wifiManager;
        this.f = c1881uo;
        this.e = c1726oo;
        this.l = c1661mc.d(c1726oo);
        this.m = c1661mc.e(c1726oo);
        this.g = c1415cy;
        this.n = dd;
        this.j = aVar;
    }

    public void a(C1411cu c1411cu) {
        this.k = c1411cu;
        this.f.a(c1411cu);
        this.e.a(this.f.a());
        Bt bt = c1411cu.Q;
        if (bt != null) {
            this.n.b(bt);
            this.j.a(c1411cu.Q.d);
        }
    }

    public String b(Context context) {
        return (String) C1818sd.a(new C1974yd(this, context), this.d, "getting wifi access point name", "WifiManager");
    }

    private String a(String str) {
        if (str == null) {
            return null;
        }
        return str.toUpperCase(Locale.US).replace(":", "");
    }

    private List<C1870ud> a(List<ScanResult> list, WifiInfo wifiInfo) {
        String bssid = wifiInfo == null ? null : wifiInfo.getBSSID();
        ArrayList arrayList = new ArrayList((list == null ? 0 : list.size()) + (wifiInfo != null ? 1 : 0));
        if (!C1818sd.b(list)) {
            for (ScanResult scanResult : list) {
                if (scanResult != null && !"02:00:00:00:00:00".equals(scanResult.BSSID)) {
                    arrayList.add(a(bssid, scanResult));
                }
            }
        } else if (wifiInfo != null) {
            String strA = a(bssid);
            String ssid = wifiInfo.getSSID();
            arrayList.add(new C1870ud(strA, ssid != null ? b(ssid) : null, true, wifiInfo.getRssi(), 0L));
        }
        return Collections.unmodifiableList(arrayList);
    }

    private C1870ud a(String str, ScanResult scanResult) {
        boolean z;
        String str2;
        String strA = null;
        boolean zEquals = false;
        try {
            String str3 = scanResult.BSSID;
            if (str3 != null) {
                zEquals = str3.equals(str);
                strA = a(str3);
                str2 = strA;
                z = zEquals;
            } else {
                str2 = null;
                z = false;
            }
        } catch (NoSuchFieldError unused) {
        }
        return new C1870ud(str2, scanResult.SSID, z, scanResult.level, a(scanResult));
    }

    private Long a(ScanResult scanResult) {
        if (Build.VERSION.SDK_INT >= 17) {
            return b(scanResult);
        }
        return null;
    }

    private void a(List<Ub> list) {
        if (h()) {
            StringBuilder sb = new StringBuilder();
            try {
                for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                    byte[] hardwareAddress = networkInterface.getHardwareAddress();
                    if (hardwareAddress != null) {
                        for (byte b2 : hardwareAddress) {
                            sb.append(String.format(Locale.US, "%02X:", Byte.valueOf(b2)));
                        }
                        if (sb.length() > 0) {
                            sb.deleteCharAt(sb.length() - 1);
                            list.add(new Ub(networkInterface.getName(), sb.toString()));
                            sb.setLength(0);
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void a(boolean z) {
        this.f.a(z);
        this.e.a(this.f.a());
    }

    public synchronized boolean a(CountDownLatch countDownLatch, T<List<C1870ud>> t) {
        if (!this.m.a(this.c)) {
            return false;
        }
        if (this.h == null) {
            this.h = new Ad(this, t, countDownLatch);
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.wifi.SCAN_RESULTS");
        this.c.registerReceiver(this.h, intentFilter);
        this.i = true;
        return Cx.c((Boolean) C1818sd.a(new Bd(this), this.d, "wifi manager", "starting scan"));
    }

    synchronized void a() {
        if (this.i) {
            this.c.unregisterReceiver(this.h);
            this.i = false;
        }
    }
}
