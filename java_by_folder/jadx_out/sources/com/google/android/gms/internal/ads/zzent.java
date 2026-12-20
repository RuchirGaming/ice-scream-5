package com.google.android.gms.internal.ads;

import android.view.ViewGroup;
import android.widget.RelativeLayout;
import java.util.Collections;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzent implements zzeft<zzcpx> {
    final /* synthetic */ zzenu zza;

    zzent(zzenu zzenuVar) {
        this.zza = zzenuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeft
    public final void zza() {
        this.zza.zza = null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0063  */
    /* JADX WARN: Code duplicated, block: B:12:0x0066  */
    /* JADX WARN: Code duplicated, block: B:18:0x0079  */
    /* JADX WARN: Code duplicated, block: B:9:0x004b  */
    /* JADX WARN: Instruction removed from duplicated block: B:9:0x004b, please report this as an issue */
    @Override // com.google.android.gms.internal.ads.zzeft
    public final /* bridge */ /* synthetic */ void zzb(zzcpx zzcpxVar) {
        int i;
        zzcpx zzcpxVar2 = zzcpxVar;
        zzcpx zzcpxVar3 = this.zza.zza;
        if (zzcpxVar3 != null) {
            zzcpxVar3.zzR();
        }
        zzenu zzenuVar = this.zza;
        zzenuVar.zza = zzcpxVar2;
        zzenuVar.zzd.removeAllViews();
        this.zza.zzd.addView(zzcpxVar2.zzb(), com.google.android.gms.ads.internal.zzs.zze().zzj());
        if (zzcpxVar2.zzd()) {
            com.google.android.gms.ads.internal.overlay.zzq zzqVarZzT = zzenu.zzT(this.zza, zzcpxVar2);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(10);
            if (true != zzcpxVar2.zzf()) {
                i = 9;
            } else {
                i = 11;
            }
            layoutParams.addRule(i);
            zzqVarZzT.zza((zzcpxVar2.zzg() || zzcpxVar2.zze()) ? false : true);
            this.zza.zzd.addView(zzqVarZzT, layoutParams);
        } else {
            if (this.zza.zzi.zzc < ((Integer) zzbba.zzc().zzb(zzbfq.zzdv)).intValue()) {
                com.google.android.gms.ads.internal.overlay.zzq zzqVarZzT2 = zzenu.zzT(this.zza, zzcpxVar2);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams2.addRule(10);
                if (true != zzcpxVar2.zzf()) {
                    i = 9;
                } else {
                    i = 11;
                }
                layoutParams2.addRule(i);
                zzqVarZzT2.zza((zzcpxVar2.zzg() || zzcpxVar2.zze()) ? false : true);
                this.zza.zzd.addView(zzqVarZzT2, layoutParams2);
            }
        }
        zzcpxVar2.zzh(this.zza);
        ViewGroup viewGroup = this.zza.zzd;
        zzenu zzenuVar2 = this.zza;
        viewGroup.setMinimumHeight(zzeto.zzb(zzenuVar2.zzc, Collections.singletonList(zzenuVar2.zza.zza())).zzc);
        ViewGroup viewGroup2 = this.zza.zzd;
        zzenu zzenuVar3 = this.zza;
        viewGroup2.setMinimumWidth(zzeto.zzb(zzenuVar3.zzc, Collections.singletonList(zzenuVar3.zza.zza())).zzf);
        this.zza.zzh.zzm(new zzcqk(zzcpxVar2, this.zza));
        zzcpxVar2.zzQ();
    }
}
