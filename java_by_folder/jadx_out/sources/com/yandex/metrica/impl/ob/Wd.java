package com.yandex.metrica.impl.ob;

import android.bluetooth.le.BluetoothLeScanner;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Wd implements InterfaceC1629ky<BluetoothLeScanner> {
    final /* synthetic */ At a;
    final /* synthetic */ Yd b;

    Wd(Yd yd, At at) {
        this.b = yd;
        this.a = at;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1629ky
    public void a(BluetoothLeScanner bluetoothLeScanner) {
        bluetoothLeScanner.startScan(this.b.d.a(this.a.b), this.b.c.a(this.a.a), this.b.e);
    }
}
