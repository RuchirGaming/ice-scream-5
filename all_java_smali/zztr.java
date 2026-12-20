package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zztr implements zzqm {
    final /* synthetic */ zzts zza;

    /* synthetic */ zztr(zzts zztsVar, zztq zztqVar) {
        this.zza = zztsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzqm
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzqm
    public final zzqk zzb(long j) {
        zzqn zzqnVar = new zzqn(j, zzaht.zzz((-30000) + this.zza.zzb + ((this.zza.zzd.zzi(j) * (this.zza.zzc - this.zza.zzb)) / this.zza.zzf), this.zza.zzb, this.zza.zzc - 1));
        return new zzqk(zzqnVar, zzqnVar);
    }

    @Override // com.google.android.gms.internal.ads.zzqm
    public final long zzc() {
        return this.zza.zzd.zzh(this.zza.zzf);
    }
}
