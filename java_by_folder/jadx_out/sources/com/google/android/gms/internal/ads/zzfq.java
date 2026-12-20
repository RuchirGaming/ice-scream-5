package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfq extends zzdw<Integer, Object> {
    public Long zza;
    public Boolean zzb;
    public Boolean zzc;

    public zzfq() {
    }

    @Override // com.google.android.gms.internal.ads.zzdw
    protected final HashMap<Integer, Object> zza() {
        HashMap<Integer, Object> map = new HashMap<>();
        map.put(0, this.zza);
        map.put(1, this.zzb);
        map.put(2, this.zzc);
        return map;
    }

    public zzfq(String str) {
        HashMap mapZzb = zzb(str);
        if (mapZzb != null) {
            this.zza = (Long) mapZzb.get(0);
            this.zzb = (Boolean) mapZzb.get(1);
            this.zzc = (Boolean) mapZzb.get(2);
        }
    }
}
