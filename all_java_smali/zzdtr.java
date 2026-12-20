package com.google.android.gms.internal.ads;

import java.util.regex.Matcher;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzdtr implements zzfko<zzete> {
    final /* synthetic */ zzdts zza;

    zzdtr(zzdts zzdtsVar) {
        this.zza = zzdtsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final void zza(Throwable th) {
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzer)).booleanValue()) {
            Matcher matcher = zzdts.zzf.matcher(th.getMessage());
            if (matcher.matches()) {
                this.zza.zze.zza(Integer.parseInt(matcher.group(1)));
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final /* bridge */ /* synthetic */ void zzb(zzete zzeteVar) {
        zzete zzeteVar2 = zzeteVar;
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzer)).booleanValue()) {
            this.zza.zze.zza(zzeteVar2.zzb.zzb.zze);
            this.zza.zze.zzc(zzeteVar2.zzb.zzb.zzf);
        }
    }
}
