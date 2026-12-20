package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzeil implements zzgdq<zzeik> {
    private final zzgeb<Context> zza;
    private final zzgeb<zzflb> zzb;

    public zzeil(zzgeb<Context> zzgebVar, zzgeb<zzflb> zzgebVar2) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
    }

    public static zzeik zza(Context context, zzflb zzflbVar) {
        return new zzeik(context, zzflbVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        Context contextZza = ((zzeuo) this.zza).zza();
        zzflb zzflbVar = zzccz.zza;
        zzgdw.zzb(zzflbVar);
        return new zzeik(contextZza, zzflbVar);
    }
}
