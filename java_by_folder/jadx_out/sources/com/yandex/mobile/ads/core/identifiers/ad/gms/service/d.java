package com.yandex.mobile.ads.core.identifiers.ad.gms.service;

import android.content.Context;
import android.content.Intent;
import com.yandex.mobile.ads.impl.im;
import com.yandex.mobile.ads.impl.kn;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class d {
    private final Context a;
    private final kn b = new kn();
    private final e c = new e();
    private final f d = new f();

    public d(Context context) {
        this.a = context.getApplicationContext();
    }

    private im a(Intent intent) {
        im imVarA = null;
        try {
            c cVar = new c();
            if (!this.a.bindService(intent, cVar, 1)) {
                return null;
            }
            imVarA = e.a(cVar);
            this.a.unbindService(cVar);
            return imVarA;
        } catch (Throwable unused) {
            return imVarA;
        }
    }

    public final im a() {
        Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
        intent.setPackage("com.google.android.gms");
        if (kn.a(this.a, intent) != null) {
            return a(intent);
        }
        return null;
    }
}
