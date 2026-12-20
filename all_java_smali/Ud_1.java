package com.yandex.metrica.impl.ob;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.BluetoothLeScanner;
import android.content.Context;
import com.ironsource.network.ConnectivityService;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Ud {
    private final Context a;

    public Ud(Context context) {
        this.a = context;
    }

    public BluetoothLeScanner a() {
        BluetoothAdapter bluetoothAdapter;
        BluetoothManager bluetoothManager = (BluetoothManager) this.a.getSystemService(ConnectivityService.NETWORK_TYPE_BLUETOOTH);
        if (bluetoothManager == null || (bluetoothAdapter = (BluetoothAdapter) C1818sd.a(new Sd(this), bluetoothManager, "getting adapter", "BluetoothManager")) == null || !bluetoothAdapter.isEnabled()) {
            return null;
        }
        return (BluetoothLeScanner) C1818sd.a(new Td(this), bluetoothAdapter, "Get bluetooth LE scanner", "BluetoothAdapter");
    }
}
