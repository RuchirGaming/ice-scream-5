package com.google.android.gms.internal.ads;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class zzeqd implements zzfei<zzbxf, zzeqe> {
    final /* synthetic */ zzeqf zza;

    zzeqd(zzeqf zzeqfVar) {
        this.zza = zzeqfVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfei
    @NullableDecl
    public final /* bridge */ /* synthetic */ zzeqe apply(@NullableDecl zzbxf zzbxfVar) {
        zzbxf zzbxfVar2 = zzbxfVar;
        this.zza.zze = new zzeqe(zzbxfVar2, new zzevh(zzbxfVar2.zzj), null);
        return this.zza.zze;
    }
}
