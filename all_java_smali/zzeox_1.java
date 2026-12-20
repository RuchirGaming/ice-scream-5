package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzeox implements zzeft<zzcqh> {
    final /* synthetic */ zzeoy zza;

    zzeox(zzeoy zzeoyVar) {
        this.zza = zzeoyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeft
    public final void zza() {
        synchronized (this.zza) {
            this.zza.zza = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzeft
    public final /* bridge */ /* synthetic */ void zzb(zzcqh zzcqhVar) {
        zzcqh zzcqhVar2 = zzcqhVar;
        synchronized (this.zza) {
            zzcqh zzcqhVar3 = this.zza.zza;
            if (zzcqhVar3 != null) {
                zzcqhVar3.zzR();
            }
            zzeoy zzeoyVar = this.zza;
            zzeoyVar.zza = zzcqhVar2;
            zzcqhVar2.zza(zzeoyVar);
            zzeoq zzeoqVar = this.zza.zzg;
            zzeoy zzeoyVar2 = this.zza;
            zzeoqVar.zzm(new zzcqi(zzcqhVar2, zzeoyVar2, zzeoyVar2.zzg));
            zzcqhVar2.zzQ();
        }
    }
}
