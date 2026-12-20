package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzclr implements zzepg {
    final /* synthetic */ zzcmk zza;
    private Context zzb;
    private String zzc;
    private zzazx zzd;

    /* synthetic */ zzclr(zzcmk zzcmkVar, zzckz zzckzVar) {
        this.zza = zzcmkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzepg
    public final zzeph zza() {
        zzgdw.zzc(this.zzb, Context.class);
        zzgdw.zzc(this.zzc, String.class);
        zzgdw.zzc(this.zzd, zzazx.class);
        return new zzcls(this.zza, this.zzb, this.zzc, this.zzd, null);
    }

    @Override // com.google.android.gms.internal.ads.zzepg
    public final /* bridge */ /* synthetic */ zzepg zzb(zzazx zzazxVar) {
        if (zzazxVar == null) {
            throw null;
        }
        this.zzd = zzazxVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzepg
    public final /* bridge */ /* synthetic */ zzepg zzc(String str) {
        if (str == null) {
            throw null;
        }
        this.zzc = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzepg
    public final /* bridge */ /* synthetic */ zzepg zzd(Context context) {
        if (context == null) {
            throw null;
        }
        this.zzb = context;
        return this;
    }
}
