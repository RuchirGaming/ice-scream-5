package com.yandex.mobile.ads.nativeads;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class b implements com.yandex.mobile.ads.impl.ab.a {
    private final com.yandex.mobile.ads.impl.ab a;
    private final WeakReference<s> b;

    public b(s sVar) {
        this.b = new WeakReference<>(sVar);
        com.yandex.mobile.ads.impl.ab abVar = new com.yandex.mobile.ads.impl.ab(new Handler(Looper.getMainLooper()));
        this.a = abVar;
        abVar.a(this);
    }

    @Override // com.yandex.mobile.ads.impl.ab.a
    public final void a(int i, Bundle bundle) {
        s sVar = this.b.get();
        if (sVar != null) {
            switch (i) {
                case 6:
                    sVar.e();
                    break;
                case 7:
                    sVar.d();
                    break;
                case 8:
                    sVar.b();
                    break;
                case 9:
                    sVar.a();
                    break;
            }
        }
    }

    public final com.yandex.mobile.ads.impl.ab a() {
        return this.a;
    }
}
