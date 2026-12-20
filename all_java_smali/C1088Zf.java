package com.facebook.ads.redexgen.X;

import android.bluetooth.BluetoothDevice;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1088Zf implements InterfaceC03766k {
    public final /* synthetic */ C1086Zd A00;

    public C1088Zf(C1086Zd c1086Zd) {
        this.A00 = c1086Zd;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() throws Exception {
        if (this.A00.A00 == null) {
            return this.A00.A07(EnumC03876v.A06);
        }
        ArrayList arrayList = new ArrayList();
        for (BluetoothDevice bluetoothDevice : this.A00.A00.getBondedDevices()) {
            arrayList.add(new C1087Ze(bluetoothDevice));
        }
        return this.A00.A0D(arrayList);
    }
}
