package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class zzapz {
    private zzapy zza;

    public abstract zzaqa zzd(zzajz[] zzajzVarArr, zzapl zzaplVar) throws zzajf;

    public abstract void zze(Object obj);

    public final void zzf(zzapy zzapyVar) {
        this.zza = zzapyVar;
    }

    protected final void zzg() {
        zzapy zzapyVar = this.zza;
        if (zzapyVar != null) {
            zzapyVar.zzk();
        }
    }
}
