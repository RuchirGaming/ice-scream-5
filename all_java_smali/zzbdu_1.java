package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.initialization.InitializationStatus;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final /* synthetic */ class zzbdu implements InitializationStatus {
    private final zzbdy zza;

    zzbdu(zzbdy zzbdyVar) {
        this.zza = zzbdyVar;
    }

    @Override // com.google.android.gms.ads.initialization.InitializationStatus
    public final Map getAdapterStatusMap() {
        zzbdy zzbdyVar = this.zza;
        HashMap map = new HashMap();
        map.put("com.google.android.gms.ads.MobileAds", new zzbdv(zzbdyVar));
        return map;
    }
}
