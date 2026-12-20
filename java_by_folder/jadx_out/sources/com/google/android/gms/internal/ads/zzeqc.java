package com.google.android.gms.internal.ads;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class zzeqc implements zzfei<zzduo, zzeqe> {
    final /* synthetic */ zzeqf zza;

    zzeqc(zzeqf zzeqfVar) {
        this.zza = zzeqfVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfei
    @NullableDecl
    public final /* bridge */ /* synthetic */ zzeqe apply(@NullableDecl zzduo zzduoVar) {
        zzccn.zzg("", zzduoVar);
        com.google.android.gms.ads.internal.util.zze.zza("Failed to get a cache key, reverting to legacy flow.");
        zzeqf zzeqfVar = this.zza;
        zzeqfVar.zze = new zzeqe(null, zzeqfVar.zze(), null);
        return this.zza.zze;
    }
}
