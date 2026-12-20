package com.yandex.metrica.impl.ob;

import android.bluetooth.le.BluetoothLeScanner;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class _d implements InterfaceC1629ky<BluetoothLeScanner> {
    final /* synthetic */ C1341ae a;

    _d(C1341ae c1341ae) {
        this.a = c1341ae;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1629ky
    public void a(BluetoothLeScanner bluetoothLeScanner) {
        bluetoothLeScanner.stopScan(this.a.d);
    }
}
