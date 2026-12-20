package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzbfn implements zzbhp {
    final /* synthetic */ zzbfo zza;

    zzbfn(zzbfo zzbfoVar) {
        this.zza = zzbfoVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbhp
    public final Boolean zza(String str, boolean z) {
        return Boolean.valueOf(this.zza.zze.getBoolean(str, z));
    }

    @Override // com.google.android.gms.internal.ads.zzbhp
    public final Long zzb(String str, long j) {
        try {
            return Long.valueOf(this.zza.zze.getLong(str, j));
        } catch (ClassCastException unused) {
            return Long.valueOf(this.zza.zze.getInt(str, (int) j));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbhp
    public final Double zzc(String str, double d) {
        return Double.valueOf(this.zza.zze.getFloat(str, (float) d));
    }

    @Override // com.google.android.gms.internal.ads.zzbhp
    public final String zzd(String str, String str2) {
        return this.zza.zze.getString(str, str2);
    }
}
