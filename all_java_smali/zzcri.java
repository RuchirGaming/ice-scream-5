package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcri implements zzgdq<zzdcx<zzdak>> {
    private final zzcqv zza;
    private final zzgeb<zzcyt> zzb;

    public zzcri(zzcqv zzcqvVar, zzgeb<zzcyt> zzgebVar) {
        this.zza = zzcqvVar;
        this.zzb = zzgebVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        final zzcyt zzcytVarZza = ((zzcsi) this.zzb).zza();
        return new zzdcx(new zzdak(zzcytVarZza) { // from class: com.google.android.gms.internal.ads.zzcqu
            private final zzcyt zza;

            {
                this.zza = zzcytVarZza;
            }

            @Override // com.google.android.gms.internal.ads.zzdak
            public final void zza() {
                this.zza.zzc();
            }
        }, zzccz.zzf);
    }
}
