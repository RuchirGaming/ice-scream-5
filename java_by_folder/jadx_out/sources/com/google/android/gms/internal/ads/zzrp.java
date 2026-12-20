package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzrp implements zzqm {
    final /* synthetic */ zzqm zza;
    final /* synthetic */ zzrq zzb;

    zzrp(zzrq zzrqVar, zzqm zzqmVar) {
        this.zzb = zzrqVar;
        this.zza = zzqmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzqm
    public final boolean zza() {
        return this.zza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzqm
    public final zzqk zzb(long j) {
        zzqk zzqkVarZzb = this.zza.zzb(j);
        zzqn zzqnVar = zzqkVarZzb.zza;
        zzqn zzqnVar2 = new zzqn(zzqnVar.zzb, zzqnVar.zzc + this.zzb.zzb);
        zzqn zzqnVar3 = zzqkVarZzb.zzb;
        return new zzqk(zzqnVar2, new zzqn(zzqnVar3.zzb, zzqnVar3.zzc + this.zzb.zzb));
    }

    @Override // com.google.android.gms.internal.ads.zzqm
    public final long zzc() {
        return this.zza.zzc();
    }
}
