package com.yandex.mobile.ads.core.identifiers.ad.huawei;

import android.content.Context;
import android.content.Intent;
import com.yandex.mobile.ads.impl.im;
import com.yandex.mobile.ads.impl.ir;
import com.yandex.mobile.ads.impl.kn;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class a implements ir {
    private final Context a;
    private final kn b = new kn();
    private final c c = new c();
    private final d d = new d();

    public a(Context context) {
        this.a = context.getApplicationContext();
    }

    private im a(Intent intent) {
        im imVarA = null;
        try {
            b bVar = new b();
            if (!this.a.bindService(intent, bVar, 1)) {
                return null;
            }
            imVarA = c.a(bVar);
            this.a.unbindService(bVar);
            return imVarA;
        } catch (Throwable unused) {
            return imVarA;
        }
    }

    @Override // com.yandex.mobile.ads.impl.ir
    public final im a() {
        Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
        intent.setPackage("com.huawei.hwid");
        if (kn.a(this.a, intent) != null) {
            return a(intent);
        }
        return null;
    }
}
