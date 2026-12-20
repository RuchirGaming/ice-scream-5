package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdnu implements zzgdq<zzavg> {
    private final zzgeb<Context> zza;
    private final zzgeb<String> zzb;
    private final zzgeb<zzcct> zzc;
    private final zzgeb<zzavq> zzd;
    private final zzgeb<String> zze;

    public zzdnu(zzgeb<Context> zzgebVar, zzgeb<String> zzgebVar2, zzgeb<zzcct> zzgebVar3, zzgeb<zzavq> zzgebVar4, zzgeb<String> zzgebVar5) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
        this.zzd = zzgebVar4;
        this.zze = zzgebVar5;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        Context contextZza = ((zzcke) this.zza).zza();
        final String strZzb = ((zzdth) this.zzb).zzb();
        zzcct zzcctVarZza = ((zzckn) this.zzc).zza();
        final zzavq zzavqVarZzb = this.zzd.zzb();
        final String strZzb2 = this.zze.zzb();
        zzavg zzavgVar = new zzavg(new zzavm(contextZza));
        zzayj zzayjVarZza = zzayk.zza();
        zzayjVarZza.zza(zzcctVarZza.zzb);
        zzayjVarZza.zzb(zzcctVarZza.zzc);
        zzayjVarZza.zzc(true != zzcctVarZza.zzd ? 2 : 0);
        final zzayk zzaykVarZzah = zzayjVarZza.zzah();
        zzavgVar.zzc(new zzavf(zzavqVarZzb, strZzb, zzaykVarZzah, strZzb2) { // from class: com.google.android.gms.internal.ads.zzdnt
            private final zzavq zza;
            private final String zzb;
            private final zzayk zzc;
            private final String zzd;

            {
                this.zza = zzavqVarZzb;
                this.zzb = strZzb;
                this.zzc = zzaykVarZzah;
                this.zzd = strZzb2;
            }

            @Override // com.google.android.gms.internal.ads.zzavf
            public final void zza(zzawz zzawzVar) {
                zzavq zzavqVar = this.zza;
                String str = this.zzb;
                zzayk zzaykVar = this.zzc;
                String str2 = this.zzd;
                zzavr zzavrVarZzau = zzawzVar.zzg().zzau();
                zzavrVarZzau.zza(zzavqVar);
                zzawzVar.zzh(zzavrVarZzau);
                zzawp zzawpVarZzau = zzawzVar.zze().zzau();
                zzawpVarZzau.zza(str);
                zzawpVarZzau.zzb(zzaykVar);
                zzawzVar.zzf(zzawpVarZzau);
                zzawzVar.zzb(str2);
            }
        });
        return zzavgVar;
    }
}
