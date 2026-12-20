package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdpq implements zzexm {
    private final zzdpj zzb;
    private final Clock zzc;
    private final Map<zzexf, Long> zza = new HashMap();
    private final Map<zzexf, zzdpp> zzd = new HashMap();

    public zzdpq(zzdpj zzdpjVar, Set<zzdpp> set, Clock clock) {
        this.zzb = zzdpjVar;
        for (zzdpp zzdppVar : set) {
            this.zzd.put(zzdppVar.zzc, zzdppVar);
        }
        this.zzc = clock;
    }

    private final void zze(zzexf zzexfVar, boolean z) {
        zzexf zzexfVar2 = this.zzd.get(zzexfVar).zzb;
        String str = true != z ? "f." : "s.";
        if (this.zza.containsKey(zzexfVar2)) {
            long jElapsedRealtime = this.zzc.elapsedRealtime() - this.zza.get(zzexfVar2).longValue();
            Map<String, String> mapZzc = this.zzb.zzc();
            String str2 = this.zzd.get(zzexfVar).zza;
            String strConcat = str2.length() != 0 ? "label.".concat(str2) : new String("label.");
            String strValueOf = String.valueOf(Long.toString(jElapsedRealtime));
            mapZzc.put(strConcat, strValueOf.length() != 0 ? str.concat(strValueOf) : new String(str));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzexm
    public final void zzbO(zzexf zzexfVar, String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzexm
    public final void zzbP(zzexf zzexfVar, String str) {
        this.zza.put(zzexfVar, Long.valueOf(this.zzc.elapsedRealtime()));
    }

    @Override // com.google.android.gms.internal.ads.zzexm
    public final void zzbQ(zzexf zzexfVar, String str, Throwable th) {
        if (this.zza.containsKey(zzexfVar)) {
            long jElapsedRealtime = this.zzc.elapsedRealtime() - this.zza.get(zzexfVar).longValue();
            Map<String, String> mapZzc = this.zzb.zzc();
            String strValueOf = String.valueOf(str);
            String strConcat = strValueOf.length() != 0 ? "task.".concat(strValueOf) : new String("task.");
            String strValueOf2 = String.valueOf(Long.toString(jElapsedRealtime));
            mapZzc.put(strConcat, strValueOf2.length() != 0 ? "f.".concat(strValueOf2) : new String("f."));
        }
        if (this.zzd.containsKey(zzexfVar)) {
            zze(zzexfVar, false);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzexm
    public final void zzbR(zzexf zzexfVar, String str) {
        if (this.zza.containsKey(zzexfVar)) {
            long jElapsedRealtime = this.zzc.elapsedRealtime() - this.zza.get(zzexfVar).longValue();
            Map<String, String> mapZzc = this.zzb.zzc();
            String strValueOf = String.valueOf(str);
            String strConcat = strValueOf.length() != 0 ? "task.".concat(strValueOf) : new String("task.");
            String strValueOf2 = String.valueOf(Long.toString(jElapsedRealtime));
            mapZzc.put(strConcat, strValueOf2.length() != 0 ? "s.".concat(strValueOf2) : new String("s."));
        }
        if (this.zzd.containsKey(zzexfVar)) {
            zze(zzexfVar, true);
        }
    }
}
