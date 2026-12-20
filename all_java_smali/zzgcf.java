package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzgcf extends zzfym<zzgcf, zzgce> implements zzfzv {
    private static final zzgcf zzh;
    private int zzb;
    private int zze;
    private zzfxj zzf = zzfxj.zzb;
    private zzfxj zzg = zzfxj.zzb;

    static {
        zzgcf zzgcfVar = new zzgcf();
        zzh = zzgcfVar;
        zzfym.zzay(zzgcf.class, zzgcfVar);
    }

    private zzgcf() {
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002ည\u0001\u0003ည\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzgcf();
        }
        zzgbq zzgbqVar = null;
        if (i2 == 4) {
            return new zzgce(zzgbqVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzh;
    }
}
