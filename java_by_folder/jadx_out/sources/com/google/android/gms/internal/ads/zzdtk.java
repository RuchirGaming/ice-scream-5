package com.google.android.gms.internal.ads;

import java.util.UUID;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdtk implements zzgdq<String> {
    public static zzdtk zza() {
        return zzdtj.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        com.google.android.gms.ads.internal.zzs.zzc();
        String string = UUID.randomUUID().toString();
        zzgdw.zzb(string);
        return string;
    }
}
