package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzekd implements zzeld<zzeke> {
    private final String zza;
    private final String zzb;

    zzekd(String str, String str2) {
        this.zza = str;
        this.zzb = str2;
    }

    @Override // com.google.android.gms.internal.ads.zzeld
    public final zzfla<zzeke> zza() {
        return zzfks.zza(new zzeke(this.zza, this.zzb));
    }
}
