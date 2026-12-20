package com.yandex.metrica.impl.ob;

import android.app.PendingIntent;
import android.bluetooth.le.BluetoothLeScanner;
import android.content.Context;
import android.content.Intent;
import com.yandex.metrica.ConfigurationServiceReceiver;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ae, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1341ae implements InterfaceC1368be {
    private final Ud a;
    private final C1475fe b;
    private final C1395ce c;
    private final PendingIntent d;

    public C1341ae(Context context) {
        this(new Ud(context), new C1475fe(), new C1395ce(), PendingIntent.getBroadcast(context.getApplicationContext(), 7695436, new Intent("com.yandex.metrica.configuration.service.PLC").setClass(context, ConfigurationServiceReceiver.class), 134217728));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1368be
    public synchronized void stop() {
        BluetoothLeScanner bluetoothLeScannerA = this.a.a();
        if (bluetoothLeScannerA != null) {
            C1818sd.a(new _d(this), bluetoothLeScannerA, "stopScan", "BluetoothLeScanner");
        }
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1368be
    public synchronized void a(At at) {
        BluetoothLeScanner bluetoothLeScannerA = this.a.a();
        if (bluetoothLeScannerA != null) {
            stop();
        }
    }

    public C1341ae(Ud ud, C1475fe c1475fe, C1395ce c1395ce, PendingIntent pendingIntent) {
        this.a = ud;
        this.b = c1475fe;
        this.c = c1395ce;
        this.d = pendingIntent;
    }
}
