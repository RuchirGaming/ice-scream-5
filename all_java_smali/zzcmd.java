package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzcmd implements zzesl {
    final /* synthetic */ zzcmk zza;
    private Context zzb;
    private String zzc;

    /* synthetic */ zzcmd(zzcmk zzcmkVar, zzckz zzckzVar) {
        this.zza = zzcmkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzesl
    public final zzesm zza() {
        zzgdw.zzc(this.zzb, Context.class);
        return new zzcme(this.zza, this.zzb, this.zzc, null);
    }

    @Override // com.google.android.gms.internal.ads.zzesl
    public final /* bridge */ /* synthetic */ zzesl zzb(String str) {
        this.zzc = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzesl
    public final /* bridge */ /* synthetic */ zzesl zzc(Context context) {
        if (context == null) {
            throw null;
        }
        this.zzb = context;
        return this;
    }
}
