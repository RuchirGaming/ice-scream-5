package com.google.android.gms.internal.ads;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class zzcto implements zzfko<zzbxf> {
    final /* synthetic */ zzctq zza;

    zzcto(zzctq zzctqVar) {
        this.zza = zzctqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final void zza(Throwable th) {
        this.zza.zzf.zzn(false);
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final /* bridge */ /* synthetic */ void zzb(@NullableDecl zzbxf zzbxfVar) {
        this.zza.zzf.zzn(true);
    }
}
