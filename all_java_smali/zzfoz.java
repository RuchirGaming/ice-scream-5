package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfoz implements zzfvg {
    private final String zza;
    private final int zzb;
    private zzfqv zzc;
    private zzfpx zzd;
    private int zze;
    private zzfrh zzf;

    zzfoz(zzfth zzfthVar) throws GeneralSecurityException {
        String strZza = zzfthVar.zza();
        this.zza = strZza;
        if (strZza.equals(zzfmz.zzb)) {
            try {
                zzfqy zzfqyVarZzc = zzfqy.zzc(zzfthVar.zzc(), zzfxy.zza());
                this.zzc = (zzfqv) zzfmx.zzh(zzfthVar);
                this.zzb = zzfqyVarZzc.zza();
                return;
            } catch (zzfyy e) {
                throw new GeneralSecurityException("invalid KeyFormat protobuf, expected AesGcmKeyFormat", e);
            }
        }
        if (this.zza.equals(zzfmz.zza)) {
            try {
                zzfqa zzfqaVarZzd = zzfqa.zzd(zzfthVar.zzc(), zzfxy.zza());
                this.zzd = (zzfpx) zzfmx.zzh(zzfthVar);
                this.zze = zzfqaVarZzd.zza().zzc();
                this.zzb = this.zze + zzfqaVarZzd.zzc().zzc();
                return;
            } catch (zzfyy e2) {
                throw new GeneralSecurityException("invalid KeyFormat protobuf, expected AesCtrHmacAeadKeyFormat", e2);
            }
        }
        if (!this.zza.equals(zzfok.zza)) {
            String strValueOf = String.valueOf(this.zza);
            throw new GeneralSecurityException(strValueOf.length() != 0 ? "unsupported AEAD DEM key type: ".concat(strValueOf) : new String("unsupported AEAD DEM key type: "));
        }
        try {
            zzfrk zzfrkVarZzc = zzfrk.zzc(zzfthVar.zzc(), zzfxy.zza());
            this.zzf = (zzfrh) zzfmx.zzh(zzfthVar);
            this.zzb = zzfrkVarZzc.zza();
        } catch (zzfyy e3) {
            throw new GeneralSecurityException("invalid KeyFormat protobuf, expected AesCtrHmacAeadKeyFormat", e3);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfvg
    public final int zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzfvg
    public final zzfpa zzb(byte[] bArr) throws GeneralSecurityException {
        if (bArr.length != this.zzb) {
            throw new GeneralSecurityException("Symmetric key has incorrect length");
        }
        if (this.zza.equals(zzfmz.zzb)) {
            zzfqu zzfquVarZze = zzfqv.zze();
            zzfquVarZze.zzai(this.zzc);
            zzfquVarZze.zzb(zzfxj.zzs(bArr, 0, this.zzb));
            return new zzfpa((zzflu) zzfmx.zzi(this.zza, zzfquVarZze.zzah(), zzflu.class));
        }
        if (!this.zza.equals(zzfmz.zza)) {
            if (!this.zza.equals(zzfok.zza)) {
                throw new GeneralSecurityException("unknown DEM key type");
            }
            zzfrg zzfrgVarZze = zzfrh.zze();
            zzfrgVarZze.zzai(this.zzf);
            zzfrgVarZze.zzb(zzfxj.zzs(bArr, 0, this.zzb));
            return new zzfpa((zzflx) zzfmx.zzi(this.zza, zzfrgVarZze.zzah(), zzflx.class));
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, this.zze);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, this.zze, this.zzb);
        zzfqc zzfqcVarZzf = zzfqd.zzf();
        zzfqcVarZzf.zzai(this.zzd.zzc());
        zzfqcVarZzf.zzc(zzfxj.zzt(bArrCopyOfRange));
        zzfqd zzfqdVarZzah = zzfqcVarZzf.zzah();
        zzfsq zzfsqVarZzf = zzfsr.zzf();
        zzfsqVarZzf.zzai(this.zzd.zzd());
        zzfsqVarZzf.zzc(zzfxj.zzt(bArrCopyOfRange2));
        zzfsr zzfsrVarZzah = zzfsqVarZzf.zzah();
        zzfpw zzfpwVarZzf = zzfpx.zzf();
        zzfpwVarZzf.zza(this.zzd.zza());
        zzfpwVarZzf.zzb(zzfqdVarZzah);
        zzfpwVarZzf.zzc(zzfsrVarZzah);
        return new zzfpa((zzflu) zzfmx.zzi(this.zza, zzfpwVarZzf.zzah(), zzflu.class));
    }
}
