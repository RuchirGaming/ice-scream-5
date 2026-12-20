package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class zzadp {
    private zzado zza;
    private zzadx zzb;

    public abstract void zzi(Object obj);

    public abstract zzadq zzj(zzlh[] zzlhVarArr, zzach zzachVar, zzaaj zzaajVar, zzlq zzlqVar) throws zzid;

    public final void zzk(zzado zzadoVar, zzadx zzadxVar) {
        this.zza = zzadoVar;
        this.zzb = zzadxVar;
    }

    protected final void zzl() {
        zzado zzadoVar = this.zza;
        if (zzadoVar != null) {
            zzadoVar.zzk();
        }
    }

    protected final zzadx zzm() {
        zzadx zzadxVar = this.zzb;
        if (zzadxVar != null) {
            return zzadxVar;
        }
        throw null;
    }
}
