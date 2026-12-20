package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzamu implements zzamr {
    private final zzarc zza;
    private final int zzb;
    private final int zzc;
    private int zzd;
    private int zze;

    public zzamu(zzamo zzamoVar) {
        zzarc zzarcVar = zzamoVar.zza;
        this.zza = zzarcVar;
        zzarcVar.zzi(12);
        this.zzc = this.zza.zzu() & 255;
        this.zzb = this.zza.zzu();
    }

    @Override // com.google.android.gms.internal.ads.zzamr
    public final int zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzamr
    public final int zzb() {
        int i = this.zzc;
        if (i == 8) {
            return this.zza.zzl();
        }
        if (i == 16) {
            return this.zza.zzm();
        }
        int i2 = this.zzd;
        this.zzd = i2 + 1;
        if (i2 % 2 != 0) {
            return this.zze & 15;
        }
        int iZzl = this.zza.zzl();
        this.zze = iZzl;
        return (iZzl & PsExtractor.VIDEO_STREAM_MASK) >> 4;
    }

    @Override // com.google.android.gms.internal.ads.zzamr
    public final boolean zzc() {
        return false;
    }
}
