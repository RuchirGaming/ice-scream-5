package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
abstract class zzrj {
    protected final zzqq zza;

    protected zzrj(zzqq zzqqVar) {
        this.zza = zzqqVar;
    }

    protected abstract boolean zza(zzahd zzahdVar) throws zzkr;

    protected abstract boolean zzb(zzahd zzahdVar, long j) throws zzkr;

    public final boolean zzf(zzahd zzahdVar, long j) throws zzkr {
        return zza(zzahdVar) && zzb(zzahdVar, j);
    }
}
