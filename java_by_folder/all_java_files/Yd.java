package com.yandex.metrica.impl.ob;

import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Yd implements InterfaceC1368be {
    private static final long a = new C1702nq.a().d;
    private final Ud b;
    private final C1475fe c;
    private final C1395ce d;
    private ScanCallback e;
    private long f;

    public Yd(Context context) {
        this(new Ud(context), new C1475fe(), new C1395ce(), new C1502ge(a));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1368be
    public synchronized void stop() {
        BluetoothLeScanner bluetoothLeScannerA = this.b.a();
        if (bluetoothLeScannerA != null) {
            C1818sd.a(new Xd(this), bluetoothLeScannerA, "stopScan", "BluetoothLeScanner");
        }
    }

    public Yd(Ud ud, C1475fe c1475fe, C1395ce c1395ce, ScanCallback scanCallback) {
        this.f = a;
        this.b = ud;
        this.c = c1475fe;
        this.d = c1395ce;
        this.e = scanCallback;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1368be
    public synchronized void a(At at) {
        BluetoothLeScanner bluetoothLeScannerA = this.b.a();
        if (bluetoothLeScannerA != null) {
            stop();
            long j = at.c;
            if (this.f != j) {
                this.f = j;
                this.e = new C1502ge(this.f);
            }
            C1818sd.a(new Wd(this, at), bluetoothLeScannerA, "startScan", "BluetoothLeScanner");
        }
    }
}
