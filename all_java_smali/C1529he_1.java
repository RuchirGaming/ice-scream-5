package com.yandex.metrica.impl.ob;

import android.bluetooth.le.ScanResult;
import android.text.TextUtils;
import android.util.LruCache;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.he, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1529he {
    private final C1422de a;
    private final LruCache<String, Long> b;
    private final InterfaceC1468ey c;
    private final long d;

    public C1529he(long j) {
        this(j, new C1422de(), new C1441dy());
    }

    private boolean b(ScanResult scanResult, Integer num) {
        try {
            if (a(scanResult)) {
                a().reportEvent("beacon_scan_result", this.a.a(scanResult, num).toString());
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public void a(int i) {
        try {
            C1490ft.a().reportEvent("beacon_scan_error", this.a.a(i).toString());
        } catch (Throwable unused) {
        }
    }

    C1529he(long j, C1422de c1422de, InterfaceC1468ey interfaceC1468ey) {
        this.d = j;
        this.a = c1422de;
        this.c = interfaceC1468ey;
        this.b = new LruCache<>(1000);
    }

    public void a(List<ScanResult> list) {
        boolean z;
        Iterator<ScanResult> it = list.iterator();
        loop0: while (true) {
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                } else {
                    z = b(it.next(), null) || z;
                }
            }
        }
        if (z) {
            a().sendEventsBuffer();
        }
    }

    public void a(ScanResult scanResult, Integer num) {
        if (b(scanResult, num)) {
            a().sendEventsBuffer();
        }
    }

    private com.yandex.metrica.j a() {
        return C1490ft.a();
    }

    private boolean a(ScanResult scanResult) {
        boolean z = false;
        if (scanResult.getDevice() != null) {
            String address = scanResult.getDevice().getAddress();
            long jA = this.c.a();
            if (!TextUtils.isEmpty(address)) {
                Long l = this.b.get(address);
                z = l == null || jA - l.longValue() > this.d;
                if (z) {
                    this.b.put(address, Long.valueOf(jA));
                }
            }
        }
        return z;
    }
}
