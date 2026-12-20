package com.yandex.metrica.impl.ob;

import android.bluetooth.le.BluetoothLeScanner;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Xd implements InterfaceC1629ky<BluetoothLeScanner> {
    final /* synthetic */ Yd a;

    Xd(Yd yd) {
        this.a = yd;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1629ky
    public void a(BluetoothLeScanner bluetoothLeScanner) {
        bluetoothLeScanner.stopScan(this.a.e);
    }
}
