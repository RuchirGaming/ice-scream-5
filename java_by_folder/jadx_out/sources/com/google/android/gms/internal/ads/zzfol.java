package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfol implements zzflx {
    private final zzfmo<zzflx> zza;

    public zzfol(zzfmo<zzflx> zzfmoVar) {
        this.zza = zzfmoVar;
    }

    @Override // com.google.android.gms.internal.ads.zzflx
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        return zzfvb.zza(this.zza.zza().zzd(), this.zza.zza().zza().zza(bArr, bArr2));
    }
}
