package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzeuo implements zzgdq<Context> {
    private final zzeum zza;
    private final zzgeb<Context> zzb;

    public zzeuo(zzeum zzeumVar, zzgeb<Context> zzgebVar) {
        this.zza = zzeumVar;
        this.zzb = zzgebVar;
    }

    public final Context zza() {
        return ((zzcke) this.zzb).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return ((zzcke) this.zzb).zza();
    }
}
