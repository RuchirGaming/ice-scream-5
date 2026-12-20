package com.yandex.metrica.impl.ob;

import android.bluetooth.le.ScanResult;
import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Xh extends Yh {
    private final Gy b;
    private C1556ie c;
    private Ht d;

    public Xh(Context context, Gy gy) {
        this(context, gy, new C1556ie(), new Ht());
    }

    private void b(Vh vh) {
        if (vh != null) {
            vh.a();
        }
    }

    @Override // com.yandex.metrica.impl.ob.Yh
    public void a(Bundle bundle, Vh vh) {
        if (bundle == null || bundle.isEmpty()) {
            b(vh);
            return;
        }
        int i = bundle.getInt("android.bluetooth.le.extra.ERROR_CODE", Integer.MIN_VALUE);
        int i2 = bundle.getInt("android.bluetooth.le.extra.CALLBACK_TYPE", Integer.MIN_VALUE);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("android.bluetooth.le.extra.LIST_SCAN_RESULT");
        At at = this.d.a(a()).L;
        if (at == null) {
            b(vh);
            return;
        }
        C1529he c1529heA = this.c.a(at.c);
        if (i > 0) {
            a(c1529heA, i);
        } else if (!C1818sd.b(parcelableArrayList)) {
            if (parcelableArrayList.size() == 1) {
                a(c1529heA, parcelableArrayList.get(0), i2);
            } else {
                a(c1529heA, parcelableArrayList);
            }
        }
        a(vh);
    }

    public Xh(Context context, Gy gy, C1556ie c1556ie, Ht ht) {
        super(context);
        this.b = gy;
        this.c = c1556ie;
        this.d = ht;
    }

    private void a(C1529he c1529he, List<ScanResult> list) {
        c1529he.a(list);
    }

    private void a(C1529he c1529he, ScanResult scanResult, int i) {
        c1529he.a(scanResult, i > 0 ? Integer.valueOf(i) : null);
    }

    private void a(C1529he c1529he, int i) {
        c1529he.a(i);
    }

    private void a(Vh vh) {
        if (vh != null) {
            this.b.a(new Wh(this, vh), TimeUnit.SECONDS.toMillis(5L));
        }
    }
}
