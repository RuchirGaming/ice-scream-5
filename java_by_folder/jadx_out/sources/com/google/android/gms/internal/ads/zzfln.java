package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfln extends zzfkz<zzfla> {
    final /* synthetic */ zzflp zza;
    private final zzfjy zzb;

    zzfln(zzflp zzflpVar, zzfjy zzfjyVar) {
        this.zza = zzflpVar;
        if (zzfjyVar == null) {
            throw null;
        }
        this.zzb = zzfjyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfkz
    final /* bridge */ /* synthetic */ zzfla zza() throws Exception {
        zzfla zzflaVarZza = this.zzb.zza();
        zzfes.zzd(zzflaVarZza, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", this.zzb);
        return zzflaVarZza;
    }

    @Override // com.google.android.gms.internal.ads.zzfkz
    final String zzc() {
        return this.zzb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzfkz
    final boolean zzd() {
        return this.zza.isDone();
    }

    @Override // com.google.android.gms.internal.ads.zzfkz
    final /* bridge */ /* synthetic */ void zzf(zzfla zzflaVar, Throwable th) {
        zzfla zzflaVar2 = zzflaVar;
        if (th == null) {
            this.zza.zzj(zzflaVar2);
        } else {
            this.zza.zzi(th);
        }
    }
}
