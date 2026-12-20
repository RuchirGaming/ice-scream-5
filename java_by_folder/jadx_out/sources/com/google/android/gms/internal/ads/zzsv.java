package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzsv implements zzss {
    private final zzahd zza;
    private final int zzb;
    private final int zzc;
    private int zzd;
    private int zze;

    public zzsv(zzsp zzspVar) {
        zzahd zzahdVar = zzspVar.zza;
        this.zza = zzahdVar;
        zzahdVar.zzh(12);
        this.zzc = this.zza.zzB() & 255;
        this.zzb = this.zza.zzB();
    }

    @Override // com.google.android.gms.internal.ads.zzss
    public final int zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzss
    public final int zzb() {
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzss
    public final int zzc() {
        int i = this.zzc;
        if (i == 8) {
            return this.zza.zzn();
        }
        if (i == 16) {
            return this.zza.zzo();
        }
        int i2 = this.zzd;
        this.zzd = i2 + 1;
        if (i2 % 2 != 0) {
            return this.zze & 15;
        }
        int iZzn = this.zza.zzn();
        this.zze = iZzn;
        return (iZzn & PsExtractor.VIDEO_STREAM_MASK) >> 4;
    }
}
