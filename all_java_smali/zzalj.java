package com.google.android.gms.internal.ads;

import android.media.MediaCodec;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzalj {
    private final MediaCodec.CryptoInfo zza;
    private final MediaCodec.CryptoInfo.Pattern zzb = new MediaCodec.CryptoInfo.Pattern(0, 0);

    static /* synthetic */ void zza(zzalj zzaljVar, int i, int i2) {
        zzaljVar.zzb.set(0, 0);
        zzaljVar.zza.setPattern(zzaljVar.zzb);
    }
}
