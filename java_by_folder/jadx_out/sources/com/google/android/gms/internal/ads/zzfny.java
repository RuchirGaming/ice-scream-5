package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfny implements zzflu {
    private static final byte[] zza = new byte[0];
    private final zzfth zzb;
    private final zzflu zzc;

    public zzfny(zzfth zzfthVar, zzflu zzfluVar) {
        this.zzb = zzfthVar;
        this.zzc = zzfluVar;
    }

    @Override // com.google.android.gms.internal.ads.zzflu
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArrZzao = zzfmx.zzh(this.zzb).zzao();
        byte[] bArrZza = this.zzc.zza(bArrZzao, zza);
        byte[] bArrZza2 = ((zzflu) zzfmx.zzj(this.zzb.zza(), bArrZzao, zzflu.class)).zza(bArr, bArr2);
        int length = bArrZza.length;
        return ByteBuffer.allocate(length + 4 + bArrZza2.length).putInt(length).put(bArrZza).put(bArrZza2).array();
    }
}
