package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.identifier.AdvertisingIdClient;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final /* synthetic */ class zzelq implements zzfei {
    static final zzfei zza = new zzelq();

    private zzelq() {
    }

    @Override // com.google.android.gms.internal.ads.zzfei
    public final Object apply(Object obj) {
        AdvertisingIdClient.Info info = (AdvertisingIdClient.Info) obj;
        info.getClass();
        return new zzelt(info, null);
    }
}
