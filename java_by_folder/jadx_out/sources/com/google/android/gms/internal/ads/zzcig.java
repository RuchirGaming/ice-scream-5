package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzcig implements zzfko<Map<String, String>> {
    final /* synthetic */ List zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ Uri zzc;
    final /* synthetic */ zzcii zzd;

    zzcig(zzcii zzciiVar, List list, String str, Uri uri) {
        this.zzd = zzciiVar;
        this.zza = list;
        this.zzb = str;
        this.zzc = uri;
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final void zza(Throwable th) {
        String strValueOf = String.valueOf(this.zzc);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 33);
        sb.append("Failed to parse gmsg params for: ");
        sb.append(strValueOf);
        com.google.android.gms.ads.internal.util.zze.zzi(sb.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final /* bridge */ /* synthetic */ void zzb(Map<String, String> map) {
        this.zzd.zzR(map, this.zza, this.zzb);
    }
}
