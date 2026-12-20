package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzzo implements zzabx {
    public final zzabx zza;
    final /* synthetic */ zzzp zzb;
    private boolean zzc;

    public zzzo(zzzp zzzpVar, zzabx zzabxVar) {
        this.zzb = zzzpVar;
        this.zza = zzabxVar;
    }

    public final void zza() {
        this.zzc = false;
    }

    @Override // com.google.android.gms.internal.ads.zzabx
    public final boolean zzb() {
        return !this.zzb.zzo() && this.zza.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzabx
    public final void zzc() throws IOException {
        this.zza.zzc();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0036  */
    @Override // com.google.android.gms.internal.ads.zzabx
    public final int zzd(zzjr zzjrVar, zzol zzolVar, int i) {
        if (this.zzb.zzo()) {
            return -3;
        }
        if (this.zzc) {
            zzolVar.zzf(4);
            return -4;
        }
        int iZzd = this.zza.zzd(zzjrVar, zzolVar, i);
        if (iZzd != -5) {
            zzzp zzzpVar = this.zzb;
            long j = zzzpVar.zzb;
            if (j == Long.MIN_VALUE || ((iZzd != -4 || zzolVar.zzd < j) && !(iZzd == -3 && zzzpVar.zzg() == Long.MIN_VALUE && !zzolVar.zzc))) {
                return iZzd;
            }
            zzolVar.zza();
            zzolVar.zzf(4);
            this.zzc = true;
            return -4;
        }
        zzjq zzjqVar = zzjrVar.zza;
        if (zzjqVar == null) {
            throw null;
        }
        int i2 = zzjqVar.zzB;
        if (i2 != 0) {
            int i3 = this.zzb.zzb == Long.MIN_VALUE ? zzjqVar.zzC : 0;
            zzjp zzjpVarZza = zzjqVar.zza();
            zzjpVarZza.zzz(i2);
            zzjpVarZza.zzA(i3);
            zzjrVar.zza = zzjpVarZza.zzD();
        } else if (zzjqVar.zzC != 0) {
            i2 = 0;
            if (this.zzb.zzb == Long.MIN_VALUE) {
            }
            zzjp zzjpVarZza2 = zzjqVar.zza();
            zzjpVarZza2.zzz(i2);
            zzjpVarZza2.zzA(i3);
            zzjrVar.zza = zzjpVarZza2.zzD();
        }
        return -5;
    }

    @Override // com.google.android.gms.internal.ads.zzabx
    public final int zze(long j) {
        if (this.zzb.zzo()) {
            return -3;
        }
        return this.zza.zze(j);
    }
}
