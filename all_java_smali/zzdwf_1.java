package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdwf implements zzexm {
    private final Map<zzexf, String> zza = new HashMap();
    private final Map<zzexf, String> zzb = new HashMap();
    private final zzexu zzc;

    public zzdwf(Set<zzdwe> set, zzexu zzexuVar) {
        this.zzc = zzexuVar;
        for (zzdwe zzdweVar : set) {
            this.zza.put(zzdweVar.zzb, zzdweVar.zza);
            this.zzb.put(zzdweVar.zzc, zzdweVar.zza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzexm
    public final void zzbO(zzexf zzexfVar, String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzexm
    public final void zzbP(zzexf zzexfVar, String str) {
        zzexu zzexuVar = this.zzc;
        String strValueOf = String.valueOf(str);
        zzexuVar.zzd(strValueOf.length() != 0 ? "task.".concat(strValueOf) : new String("task."));
        if (this.zza.containsKey(zzexfVar)) {
            zzexu zzexuVar2 = this.zzc;
            String strValueOf2 = String.valueOf(this.zza.get(zzexfVar));
            zzexuVar2.zzd(strValueOf2.length() != 0 ? "label.".concat(strValueOf2) : new String("label."));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzexm
    public final void zzbQ(zzexf zzexfVar, String str, Throwable th) {
        zzexu zzexuVar = this.zzc;
        String strValueOf = String.valueOf(str);
        zzexuVar.zze(strValueOf.length() != 0 ? "task.".concat(strValueOf) : new String("task."), "f.");
        if (this.zzb.containsKey(zzexfVar)) {
            zzexu zzexuVar2 = this.zzc;
            String strValueOf2 = String.valueOf(this.zzb.get(zzexfVar));
            zzexuVar2.zze(strValueOf2.length() != 0 ? "label.".concat(strValueOf2) : new String("label."), "f.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzexm
    public final void zzbR(zzexf zzexfVar, String str) {
        zzexu zzexuVar = this.zzc;
        String strValueOf = String.valueOf(str);
        zzexuVar.zze(strValueOf.length() != 0 ? "task.".concat(strValueOf) : new String("task."), "s.");
        if (this.zzb.containsKey(zzexfVar)) {
            zzexu zzexuVar2 = this.zzc;
            String strValueOf2 = String.valueOf(this.zzb.get(zzexfVar));
            zzexuVar2.zze(strValueOf2.length() != 0 ? "label.".concat(strValueOf2) : new String("label."), "s.");
        }
    }
}
