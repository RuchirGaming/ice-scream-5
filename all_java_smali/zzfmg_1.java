package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfmg {
    private final zzftp zza;

    private zzfmg(zzftp zzftpVar) {
        this.zza = zzftpVar;
    }

    static final zzfmg zza(zzftp zzftpVar) throws GeneralSecurityException {
        if (zzftpVar == null || zzftpVar.zzd() <= 0) {
            throw new GeneralSecurityException("empty keyset");
        }
        return new zzfmg(zzftpVar);
    }

    public final String toString() {
        return zzfmy.zza(this.zza).toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <P> P zzb(Class<P> cls) throws GeneralSecurityException {
        Class<?> clsZzm = zzfmx.zzm(cls);
        if (clsZzm == null) {
            String strValueOf = String.valueOf(cls.getName());
            throw new GeneralSecurityException(strValueOf.length() != 0 ? "No wrapper found for ".concat(strValueOf) : new String("No wrapper found for "));
        }
        zzfmy.zzb(this.zza);
        zzfmo zzfmoVarZzb = zzfmo.zzb(clsZzm);
        for (zzfto zzftoVar : this.zza.zzc()) {
            if (zzftoVar.zzd() == zzfte.ENABLED) {
                zzfmm zzfmmVarZzd = zzfmoVarZzb.zzd(zzfmx.zzk(zzftoVar.zzc(), clsZzm), zzftoVar);
                if (zzftoVar.zze() == this.zza.zza()) {
                    zzfmoVarZzb.zzc(zzfmmVarZzd);
                }
            }
        }
        return (P) zzfmx.zzl(zzfmoVarZzb, cls);
    }
}
