package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzcxp;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdyd<AdapterT, ListenerT extends zzcxp> {
    public final String zza;
    public final AdapterT zzb;
    public final ListenerT zzc;

    public zzdyd(AdapterT adaptert, ListenerT listenert, String str) {
        this.zzb = adaptert;
        this.zzc = listenert;
        this.zza = str;
    }
}
