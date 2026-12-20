package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzcok implements zzfko<String> {
    final /* synthetic */ zzcom zza;

    zzcok(zzcom zzcomVar) {
        this.zza = zzcomVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final void zza(Throwable th) {
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final /* bridge */ /* synthetic */ void zzb(String str) {
        String str2 = str;
        zzetu zzetuVar = this.zza.zzh;
        List<String> listZzb = this.zza.zzg.zzb(this.zza.zze, this.zza.zzf, false, "", str2, this.zza.zzf.zzc);
        com.google.android.gms.ads.internal.zzs.zzc();
        zzetuVar.zzb(listZzb, true == com.google.android.gms.ads.internal.util.zzr.zzI(this.zza.zza) ? 2 : 1);
    }
}
