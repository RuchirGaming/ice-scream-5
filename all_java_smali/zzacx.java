package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzacx implements Comparable<zzacx> {
    private final boolean zza;
    private final boolean zzb;

    public zzacx(zzjq zzjqVar, int i) {
        this.zza = 1 == (zzjqVar.zzd & 1);
        this.zzb = zzadf.zzd(i, false);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzacx zzacxVar) {
        return zzfgo.zzg().zzd(this.zzb, zzacxVar.zzb).zzd(this.zza, zzacxVar.zza).zze();
    }
}
