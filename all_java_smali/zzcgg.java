package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzcgg extends zzbl {
    static final zzcgg zzb = new zzcgg();

    zzcgg() {
    }

    @Override // com.google.android.gms.internal.ads.zzbl
    public final zzbp zza(String str, byte[] bArr, String str2) {
        if ("moov".equals(str)) {
            return new zzbr();
        }
        return "mvhd".equals(str) ? new zzbs() : new zzbt(str);
    }
}
