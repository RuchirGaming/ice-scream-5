package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfzy<T> implements zzgak<T> {
    private final zzfzu zza;
    private final zzgay<?, ?> zzb;
    private final boolean zzc;
    private final zzfxz<?> zzd;

    private zzfzy(zzgay<?, ?> zzgayVar, zzfxz<?> zzfxzVar, zzfzu zzfzuVar) {
        this.zzb = zzgayVar;
        this.zzc = zzfxzVar.zza(zzfzuVar);
        this.zzd = zzfxzVar;
        this.zza = zzfzuVar;
    }

    static <T> zzfzy<T> zzg(zzgay<?, ?> zzgayVar, zzfxz<?> zzfxzVar, zzfzu zzfzuVar) {
        return new zzfzy<>(zzgayVar, zzfxzVar, zzfzuVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgak
    public final T zza() {
        return (T) this.zza.zzaM().zzak();
    }

    @Override // com.google.android.gms.internal.ads.zzgak
    public final boolean zzb(T t, T t2) {
        if (!this.zzb.zzj(t).equals(this.zzb.zzj(t2))) {
            return false;
        }
        if (!this.zzc) {
            return true;
        }
        this.zzd.zzb(t);
        this.zzd.zzb(t2);
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzgak
    public final int zzc(T t) {
        int iHashCode = this.zzb.zzj(t).hashCode();
        if (!this.zzc) {
            return iHashCode;
        }
        this.zzd.zzb(t);
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzgak
    public final void zzd(T t, T t2) {
        zzgam.zzF(this.zzb, t, t2);
        if (this.zzc) {
            zzgam.zzE(this.zzd, t, t2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgak
    public final int zze(T t) {
        zzgay<?, ?> zzgayVar = this.zzb;
        int iZzp = zzgayVar.zzp(zzgayVar.zzj(t));
        if (!this.zzc) {
            return iZzp;
        }
        this.zzd.zzb(t);
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzgak
    public final void zzf(T t, zzgaf zzgafVar, zzfxy zzfxyVar) throws IOException {
        boolean zZzd;
        zzgay<?, ?> zzgayVar = this.zzb;
        zzfxz<?> zzfxzVar = this.zzd;
        Object objZzk = zzgayVar.zzk(t);
        zzfyd<T> zzfydVarZzc = zzfxzVar.zzc(t);
        while (zzgafVar.zzb() != Integer.MAX_VALUE) {
            try {
                int iZzc = zzgafVar.zzc();
                if (iZzc != 11) {
                    if ((iZzc & 7) == 2) {
                        Object objZzf = zzfxzVar.zzf(zzfxyVar, this.zza, iZzc >>> 3);
                        if (objZzf != null) {
                            zzfxzVar.zzg(zzgafVar, objZzf, zzfxyVar, zzfydVarZzc);
                        } else {
                            zZzd = zzgayVar.zzn(objZzk, zzgafVar);
                        }
                    } else {
                        zZzd = zzgafVar.zzd();
                    }
                    if (!zZzd) {
                        zzgayVar.zzl(t, objZzk);
                        return;
                    }
                } else {
                    int iZzr = 0;
                    Object objZzf2 = null;
                    zzfxj zzfxjVarZzq = null;
                    while (zzgafVar.zzb() != Integer.MAX_VALUE) {
                        int iZzc2 = zzgafVar.zzc();
                        if (iZzc2 == 16) {
                            iZzr = zzgafVar.zzr();
                            objZzf2 = zzfxzVar.zzf(zzfxyVar, this.zza, iZzr);
                        } else if (iZzc2 == 26) {
                            if (objZzf2 != null) {
                                zzfxzVar.zzg(zzgafVar, objZzf2, zzfxyVar, zzfydVarZzc);
                            } else {
                                zzfxjVarZzq = zzgafVar.zzq();
                            }
                        } else if (!zzgafVar.zzd()) {
                            break;
                        }
                    }
                    if (zzgafVar.zzc() != 12) {
                        throw zzfyy.zzh();
                    }
                    if (zzfxjVarZzq != null) {
                        if (objZzf2 != null) {
                            zzfxzVar.zzh(zzfxjVarZzq, objZzf2, zzfxyVar, zzfydVarZzc);
                        } else {
                            zzgayVar.zze(objZzk, iZzr, zzfxjVarZzq);
                        }
                    }
                }
            } catch (Throwable th) {
                zzgayVar.zzl(t, objZzk);
                throw th;
            }
        }
        zzgayVar.zzl(t, objZzk);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzgak
    public final void zzi(T t, byte[] bArr, int i, int i2, zzfww zzfwwVar) throws IOException {
        zzfym zzfymVar = (zzfym) t;
        if (zzfymVar.zzc == zzgaz.zza()) {
            zzfymVar.zzc = zzgaz.zzb();
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzgak
    public final void zzj(T t) {
        this.zzb.zzm(t);
        this.zzd.zzd(t);
    }

    @Override // com.google.android.gms.internal.ads.zzgak
    public final boolean zzk(T t) {
        this.zzd.zzb(t);
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzgak
    public final void zzn(T t, zzfxu zzfxuVar) throws IOException {
        this.zzd.zzb(t);
        throw null;
    }
}
