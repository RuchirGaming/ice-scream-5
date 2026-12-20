package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzkm implements zzaat, zzov {
    final /* synthetic */ zzkq zza;
    private final zzko zzb;
    private zzaas zzc;
    private zzou zzd;

    public zzkm(zzkq zzkqVar, zzko zzkoVar) {
        this.zza = zzkqVar;
        this.zzc = zzkqVar.zze;
        this.zzd = zzkqVar.zzf;
        this.zzb = zzkoVar;
    }

    private final boolean zzf(int i, zzaaj zzaajVar) {
        zzaaj zzaajVarZzc = null;
        if (zzaajVar != null) {
            zzko zzkoVar = this.zzb;
            for (int i2 = 0; i2 < zzkoVar.zzc.size(); i2++) {
                if (zzkoVar.zzc.get(i2).zzd == zzaajVar.zzd) {
                    zzaajVarZzc = zzaajVar.zzc(Pair.create(zzkoVar.zzb, zzaajVar.zza));
                    break;
                }
            }
            if (zzaajVarZzc == null) {
                return false;
            }
        }
        int i3 = i + this.zzb.zzd;
        zzaas zzaasVar = this.zzc;
        if (zzaasVar.zza != i3 || !zzaht.zzc(zzaasVar.zzb, zzaajVarZzc)) {
            this.zzc = this.zza.zze.zza(i3, zzaajVarZzc, 0L);
        }
        zzou zzouVar = this.zzd;
        if (zzouVar.zza == i3 && zzaht.zzc(zzouVar.zzb, zzaajVarZzc)) {
            return true;
        }
        this.zzd = this.zza.zzf.zza(i3, zzaajVarZzc);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzaat
    public final void zza(int i, zzaaj zzaajVar, zzaaa zzaaaVar, zzaaf zzaafVar) {
        if (zzf(i, zzaajVar)) {
            this.zzc.zze(zzaaaVar, zzaafVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaat
    public final void zzbr(int i, zzaaj zzaajVar, zzaaa zzaaaVar, zzaaf zzaafVar, IOException iOException, boolean z) {
        if (zzf(i, zzaajVar)) {
            this.zzc.zzk(zzaaaVar, zzaafVar, iOException, z);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaat
    public final void zzbs(int i, zzaaj zzaajVar, zzaaa zzaaaVar, zzaaf zzaafVar) {
        if (zzf(i, zzaajVar)) {
            this.zzc.zzg(zzaaaVar, zzaafVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaat
    public final void zzbt(int i, zzaaj zzaajVar, zzaaa zzaaaVar, zzaaf zzaafVar) {
        if (zzf(i, zzaajVar)) {
            this.zzc.zzi(zzaaaVar, zzaafVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaat
    public final void zzbu(int i, zzaaj zzaajVar, zzaaf zzaafVar) {
        if (zzf(i, zzaajVar)) {
            this.zzc.zzm(zzaafVar);
        }
    }
}
