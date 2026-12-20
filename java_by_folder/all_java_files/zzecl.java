package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzecl implements zzdez {
    private final Context zza;
    private final zzdmy zzb;
    private final zzetk zzc;
    private final zzcct zzd;
    private final zzess zze;
    private final zzfla<zzdmc> zzf;
    private final zzcib zzg;
    private final zzbls zzh;
    private final boolean zzi;

    /* synthetic */ zzecl(Context context, zzdmy zzdmyVar, zzetk zzetkVar, zzcct zzcctVar, zzess zzessVar, zzfla zzflaVar, zzcib zzcibVar, zzbls zzblsVar, boolean z, zzeci zzeciVar) {
        this.zza = context;
        this.zzb = zzdmyVar;
        this.zzc = zzetkVar;
        this.zzd = zzcctVar;
        this.zze = zzessVar;
        this.zzf = zzflaVar;
        this.zzg = zzcibVar;
        this.zzh = zzblsVar;
        this.zzi = z;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0087  */
    /* JADX WARN: Code duplicated, block: B:19:0x008f  */
    /* JADX WARN: Code duplicated, block: B:22:0x009d  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:26:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b3  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzdez
    public final void zza(boolean z, Context context) {
        zzcib zzcibVar;
        zzcib zzcibVar2;
        boolean zZzc;
        boolean zZzd;
        float fZze;
        zzdmc zzdmcVar = (zzdmc) zzfks.zzr(this.zzf);
        try {
            zzess zzessVar = this.zze;
            if (this.zzg.zzaA()) {
                if (((Boolean) zzbba.zzc().zzb(zzbfq.zzay)).booleanValue()) {
                    final zzcib zzcibVarZza = this.zzb.zza(this.zzc.zze, null, null);
                    zzbmf.zzb(zzcibVarZza, zzdmcVar.zzk());
                    final zzdnc zzdncVar = new zzdnc();
                    zzdncVar.zza(this.zza, (View) zzcibVarZza);
                    zzdmcVar.zzl().zzi(zzcibVarZza, true, this.zzi ? this.zzh : null);
                    zzcibVarZza.zzR().zzw(new zzcjn(zzdncVar, zzcibVarZza) { // from class: com.google.android.gms.internal.ads.zzecj
                        private final zzdnc zza;
                        private final zzcib zzb;

                        {
                            this.zza = zzdncVar;
                            this.zzb = zzcibVarZza;
                        }

                        @Override // com.google.android.gms.internal.ads.zzcjn
                        public final void zza(boolean z2) {
                            zzdnc zzdncVar2 = this.zza;
                            zzcib zzcibVar3 = this.zzb;
                            zzdncVar2.zzb();
                            zzcibVar3.zzL();
                            zzcibVar3.zzR().zzh();
                        }
                    });
                    zzcibVarZza.zzR().zzx(zzeck.zza(zzcibVarZza));
                    zzesx zzesxVar = zzessVar.zzr;
                    zzcibVarZza.zzat(zzesxVar.zzb, zzesxVar.zza, null);
                    zzcibVar = zzcibVarZza;
                } else {
                    zzcibVar2 = this.zzg;
                }
                zzcibVar.zzag(true);
                if (this.zzi) {
                    zZzc = this.zzh.zzc(false);
                } else {
                    zZzc = false;
                }
                com.google.android.gms.ads.internal.zzs.zzc();
                boolean zZzL = com.google.android.gms.ads.internal.util.zzr.zzL(this.zza);
                if (this.zzi) {
                    zZzd = this.zzh.zzd();
                } else {
                    zZzd = false;
                }
                if (this.zzi) {
                    fZze = this.zzh.zze();
                } else {
                    fZze = 0.0f;
                }
                zzess zzessVar2 = this.zze;
                com.google.android.gms.ads.internal.zzj zzjVar = new com.google.android.gms.ads.internal.zzj(zZzc, zZzL, zZzd, fZze, -1, z, zzessVar2.zzJ, zzessVar2.zzK);
                com.google.android.gms.ads.internal.zzs.zzb();
                zzdeo zzdeoVarZzj = zzdmcVar.zzj();
                zzess zzessVar3 = this.zze;
                int i = zzessVar3.zzL;
                zzcct zzcctVar = this.zzd;
                String str = zzessVar3.zzA;
                zzesx zzesxVar2 = zzessVar3.zzr;
                com.google.android.gms.ads.internal.overlay.zzm.zza(context, new AdOverlayInfoParcel((zzazi) null, zzdeoVarZzj, (com.google.android.gms.ads.internal.overlay.zzv) null, zzcibVar, i, zzcctVar, str, zzjVar, zzesxVar2.zzb, zzesxVar2.zza, this.zzc.zzf), true);
            }
            zzcibVar2 = this.zzg;
            zzcibVar = zzcibVar2;
            zzcibVar.zzag(true);
            if (this.zzi) {
                zZzc = this.zzh.zzc(false);
            } else {
                zZzc = false;
            }
            com.google.android.gms.ads.internal.zzs.zzc();
            boolean zZzL2 = com.google.android.gms.ads.internal.util.zzr.zzL(this.zza);
            if (this.zzi) {
                zZzd = this.zzh.zzd();
            } else {
                zZzd = false;
            }
            if (this.zzi) {
                fZze = this.zzh.zze();
            } else {
                fZze = 0.0f;
            }
            zzess zzessVar4 = this.zze;
            com.google.android.gms.ads.internal.zzj zzjVar2 = new com.google.android.gms.ads.internal.zzj(zZzc, zZzL2, zZzd, fZze, -1, z, zzessVar4.zzJ, zzessVar4.zzK);
            com.google.android.gms.ads.internal.zzs.zzb();
            zzdeo zzdeoVarZzj2 = zzdmcVar.zzj();
            zzess zzessVar5 = this.zze;
            int i2 = zzessVar5.zzL;
            zzcct zzcctVar2 = this.zzd;
            String str2 = zzessVar5.zzA;
            zzesx zzesxVar3 = zzessVar5.zzr;
            com.google.android.gms.ads.internal.overlay.zzm.zza(context, new AdOverlayInfoParcel((zzazi) null, zzdeoVarZzj2, (com.google.android.gms.ads.internal.overlay.zzv) null, zzcibVar, i2, zzcctVar2, str2, zzjVar2, zzesxVar3.zzb, zzesxVar3.zza, this.zzc.zzf), true);
        } catch (zzcim e) {
            zzccn.zzg("", e);
        }
    }
}
