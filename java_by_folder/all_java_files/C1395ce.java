package com.yandex.metrica.impl.ob;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.le.ScanFilter;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ce, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1395ce {
    public List<ScanFilter> a(List<At.a> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<At.a> it = list.iterator();
        while (it.hasNext()) {
            ScanFilter scanFilterA = a(it.next());
            if (scanFilterA != null) {
                arrayList.add(scanFilterA);
            }
        }
        return arrayList;
    }

    private ScanFilter a(At.a aVar) {
        boolean z;
        boolean z2;
        boolean zA;
        ScanFilter.Builder builder = new ScanFilter.Builder();
        boolean z3 = false;
        if (TextUtils.isEmpty(aVar.b)) {
            z = true;
        } else {
            builder.setDeviceName(aVar.b);
            z = false;
        }
        if (!TextUtils.isEmpty(aVar.a) && BluetoothAdapter.checkBluetoothAddress(aVar.a.toUpperCase(Locale.US))) {
            builder.setDeviceAddress(aVar.a);
            z = false;
        }
        At.a.C0184a c0184a = aVar.c;
        if (c0184a != null) {
            zA = a(builder, c0184a);
            z2 = false;
        } else {
            z2 = z;
            zA = true;
        }
        At.a.b bVar = aVar.d;
        if (bVar != null) {
            zA = zA && a(builder, bVar);
            z2 = false;
        }
        At.a.c cVar = aVar.e;
        if (cVar != null) {
            builder.setServiceUuid(cVar.a, cVar.b);
        } else {
            z3 = z2;
        }
        if (!zA || z3) {
            return null;
        }
        return builder.build();
    }

    private boolean a(ScanFilter.Builder builder, At.a.C0184a c0184a) {
        if (c0184a.a < 0) {
            return false;
        }
        if ((c0184a.b == null && c0184a.c != null) || a(c0184a.b, c0184a.c)) {
            return false;
        }
        builder.setManufacturerData(c0184a.a, c0184a.b, c0184a.c);
        return true;
    }

    private boolean a(ScanFilter.Builder builder, At.a.b bVar) {
        if (bVar.a == null) {
            return false;
        }
        if ((bVar.b == null && bVar.c != null) || a(bVar.b, bVar.c)) {
            return false;
        }
        builder.setServiceData(bVar.a, bVar.b, bVar.c);
        return true;
    }

    private boolean a(byte[] bArr, byte[] bArr2) {
        return (bArr == null || bArr2 == null || bArr.length == bArr2.length) ? false : true;
    }
}
