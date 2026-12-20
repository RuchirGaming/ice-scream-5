package com.google.android.gms.ads.internal.util;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzbj implements com.google.android.gms.internal.ads.zzag {
    final /* synthetic */ String zza;
    final /* synthetic */ zzbm zzb;

    zzbj(zzbp zzbpVar, String str, zzbm zzbmVar) {
        this.zza = str;
        this.zzb = zzbmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzag
    public final void zza(com.google.android.gms.internal.ads.zzal zzalVar) {
        String str = this.zza;
        String string = zzalVar.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 21 + String.valueOf(string).length());
        sb.append("Failed to load URL: ");
        sb.append(str);
        sb.append("\n");
        sb.append(string);
        zze.zzi(sb.toString());
        this.zzb.zza((Object) null);
    }
}
