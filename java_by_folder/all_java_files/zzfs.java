package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfs implements zzfde {
    private final zzfbd zza;
    private final zzfbu zzb;
    private final zzgf zzc;
    private final zzfr zzd;

    zzfs(zzfbd zzfbdVar, zzfbu zzfbuVar, zzgf zzgfVar, zzfr zzfrVar) {
        this.zza = zzfbdVar;
        this.zzb = zzfbuVar;
        this.zzc = zzgfVar;
        this.zzd = zzfrVar;
    }

    private final Map<String, Object> zze() {
        HashMap map = new HashMap();
        zzdc zzdcVarZzc = this.zzb.zzc();
        map.put("v", this.zza.zza());
        map.put("gms", Boolean.valueOf(this.zza.zzc()));
        map.put("int", zzdcVarZzc.zzc());
        map.put("up", Boolean.valueOf(this.zzd.zza()));
        map.put("t", new Throwable());
        return map;
    }

    final void zza(View view) {
        this.zzc.zza(view);
    }

    @Override // com.google.android.gms.internal.ads.zzfde
    public final Map<String, Object> zzb() {
        Map<String, Object> mapZze = zze();
        zzdc zzdcVarZzb = this.zzb.zzb();
        mapZze.put("gai", Boolean.valueOf(this.zza.zzb()));
        mapZze.put("did", zzdcVarZzb.zzd());
        mapZze.put("dst", Integer.valueOf(zzdcVarZzb.zze().zza()));
        mapZze.put("doo", Boolean.valueOf(zzdcVarZzb.zzf()));
        return mapZze;
    }

    @Override // com.google.android.gms.internal.ads.zzfde
    public final Map<String, Object> zzc() {
        return zze();
    }

    @Override // com.google.android.gms.internal.ads.zzfde
    public final Map<String, Object> zzd() {
        Map<String, Object> mapZze = zze();
        mapZze.put("lts", Long.valueOf(this.zzc.zzc()));
        return mapZze;
    }
}
