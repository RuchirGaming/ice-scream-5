package com.inmobi.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: WifiScanner.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ij {
    private static List<ih> f;
    private static final String a = ij.class.getSimpleName();
    private static Context b = null;
    private static Handler c = null;
    private static boolean d = false;
    private static final IntentFilter e = new IntentFilter("android.net.wifi.SCAN_RESULTS");
    private static Runnable g = new Runnable() { // from class: com.inmobi.media.ij.1
        @Override // java.lang.Runnable
        public final void run() {
            ij.e();
        }
    };
    private static final BroadcastReceiver h = new BroadcastReceiver() { // from class: com.inmobi.media.ij.2
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            WifiManager wifiManager = (WifiManager) ij.b.getSystemService("wifi");
            ij.e();
            List<ScanResult> scanResults = wifiManager.getScanResults();
            id.a();
            int i = id.e().w.wf;
            boolean zA = ii.a(i);
            boolean zA2 = ii.a(i, 1);
            ArrayList arrayList = new ArrayList();
            if (scanResults != null) {
                for (ScanResult scanResult : scanResults) {
                    if (!ii.a(zA, scanResult.SSID)) {
                        ih ihVar = null;
                        if (scanResult != null) {
                            ih ihVar2 = new ih();
                            ihVar2.a = ii.a(scanResult.BSSID);
                            ihVar2.b = zA2 ? null : scanResult.SSID;
                            ihVar2.c = scanResult.level;
                            ihVar = ihVar2;
                        }
                        arrayList.add(ihVar);
                    }
                }
            }
            List unused = ij.f = arrayList;
        }
    };

    public static void a() {
        b = gu.c();
        a(Looper.myLooper());
    }

    public static List<ih> b() {
        return f;
    }

    private static synchronized void a(Looper looper) {
        if (c != null) {
            return;
        }
        Context contextC = gu.c();
        if (contextC == null) {
            return;
        }
        WifiManager wifiManager = (WifiManager) contextC.getSystemService("wifi");
        if (wifiManager != null && wifiManager.isWifiEnabled()) {
            Handler handler = new Handler(looper);
            c = handler;
            handler.postDelayed(g, 10000L);
            if (!d) {
                d = true;
                b.registerReceiver(h, e, null, c);
            }
            wifiManager.startScan();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void e() {
        if (c == null) {
            return;
        }
        c.removeCallbacks(g);
        if (d) {
            d = false;
            try {
                b.unregisterReceiver(h);
            } catch (IllegalArgumentException unused) {
            }
        }
        c = null;
        b = null;
    }
}
