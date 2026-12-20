package com.yandex.metrica.impl.ob;

import android.bluetooth.le.BluetoothLeScanner;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Zd implements InterfaceC1683my<BluetoothLeScanner, Integer> {
    final /* synthetic */ At a;
    final /* synthetic */ C1341ae b;

    Zd(C1341ae c1341ae, At at) {
        this.b = c1341ae;
        this.a = at;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1683my
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer apply(BluetoothLeScanner bluetoothLeScanner) throws Exception {
        return Integer.valueOf(bluetoothLeScanner.startScan(this.b.c.a(this.a.b), this.b.b.a(this.a.a), this.b.d));
    }
}
