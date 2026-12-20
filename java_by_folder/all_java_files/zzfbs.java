package com.google.android.gms.internal.ads;

import androidx.exifinterface.media.ExifInterface;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfbs implements zzfbt {
    private static final zzdc zza;

    static {
        zzcn zzcnVarZzj = zzdc.zzj();
        zzcnVarZzj.zzo(ExifInterface.LONGITUDE_EAST);
        zza = zzcnVarZzj.zzah();
    }

    zzfbs() {
    }

    @Override // com.google.android.gms.internal.ads.zzfbt
    public final zzdc zza() {
        return zza;
    }
}
