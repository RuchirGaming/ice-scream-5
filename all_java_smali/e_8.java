package com.yandex.mobile.ads.core.identifiers.ad.gms.service;

import android.os.IBinder;
import android.os.IInterface;
import com.yandex.mobile.ads.impl.im;
import com.yandex.mobile.ads.impl.in;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class e {
    private final in a = new in();
    private final b b = new b();

    e() {
    }

    static im a(c cVar) {
        a gmsServiceAdvertisingInfoReader;
        try {
            IBinder iBinderA = cVar.a();
            if (iBinderA == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinderA.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
            if (iInterfaceQueryLocalInterface instanceof a) {
                gmsServiceAdvertisingInfoReader = (a) iInterfaceQueryLocalInterface;
            } else {
                gmsServiceAdvertisingInfoReader = new GmsServiceAdvertisingInfoReader(iBinderA);
            }
            return in.a(gmsServiceAdvertisingInfoReader.readAdvertisingId(), gmsServiceAdvertisingInfoReader.readAdTrackingLimited());
        } catch (InterruptedException unused) {
            return null;
        }
    }
}
