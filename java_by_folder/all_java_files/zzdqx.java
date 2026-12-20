package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdqx implements zzdql {
    private final long zza;
    private final zzefm zzb;

    zzdqx(long j, Context context, zzdqq zzdqqVar, zzcjz zzcjzVar, String str) {
        this.zza = j;
        zzeqz zzeqzVarZzq = zzcjzVar.zzq();
        zzeqzVarZzq.zzd(context);
        zzeqzVarZzq.zzb(new zzazx());
        zzeqzVarZzq.zzc(str);
        zzefm zzefmVarZza = zzeqzVarZzq.zza().zza();
        this.zzb = zzefmVarZza;
        zzefmVarZza.zzh(new zzdqw(this, zzdqqVar));
    }

    @Override // com.google.android.gms.internal.ads.zzdql
    public final void zza(zzazs zzazsVar) {
        this.zzb.zze(zzazsVar);
    }

    @Override // com.google.android.gms.internal.ads.zzdql
    public final void zzb() {
        this.zzb.zzQ(ObjectWrapper.wrap(null));
    }

    @Override // com.google.android.gms.internal.ads.zzdql
    public final void zzc() {
        this.zzb.zzc();
    }
}
