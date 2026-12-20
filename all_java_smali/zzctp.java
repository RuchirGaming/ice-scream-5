package com.google.android.gms.internal.ads;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class zzctp implements zzfko<Void> {
    final /* synthetic */ zzctq zza;

    zzctp(zzctq zzctqVar) {
        this.zza = zzctqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final void zza(Throwable th) {
        this.zza.zzf.zzo(false);
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final /* bridge */ /* synthetic */ void zzb(@NullableDecl Void r2) {
        this.zza.zzf.zzo(true);
    }
}
