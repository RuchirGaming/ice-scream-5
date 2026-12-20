package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.interfaces.ECPublicKey;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfvi implements zzflz {
    private static final byte[] zza = new byte[0];
    private final zzfvl zzb;
    private final String zzc;
    private final byte[] zzd;
    private final zzfvg zze;
    private final int zzf;

    public zzfvi(ECPublicKey eCPublicKey, byte[] bArr, String str, int i, zzfvg zzfvgVar) throws GeneralSecurityException {
        zzfvm.zza(eCPublicKey.getW(), eCPublicKey.getParams().getCurve());
        this.zzb = new zzfvl(eCPublicKey);
        this.zzd = bArr;
        this.zzc = str;
        this.zzf = i;
        this.zze = zzfvgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzflz
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        zzfvk zzfvkVarZza = this.zzb.zza(this.zzc, this.zzd, bArr2, this.zze.zza(), this.zzf);
        byte[] bArrZza = this.zze.zzb(zzfvkVarZza.zzb()).zza(bArr, zza);
        byte[] bArrZza2 = zzfvkVarZza.zza();
        return ByteBuffer.allocate(bArrZza2.length + bArrZza.length).put(bArrZza2).put(bArrZza).array();
    }
}
