package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzgcb extends zzfym<zzgcb, zzgca> implements zzfzv {
    private static final zzgcb zzh;
    private int zzb;
    private zzfxj zze = zzfxj.zzb;
    private zzfxj zzf = zzfxj.zzb;
    private zzfxj zzg = zzfxj.zzb;

    static {
        zzgcb zzgcbVar = new zzgcb();
        zzh = zzgcbVar;
        zzfym.zzay(zzgcb.class, zzgcbVar);
    }

    private zzgcb() {
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ည\u0000\u0002ည\u0001\u0003ည\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzgcb();
        }
        zzgbq zzgbqVar = null;
        if (i2 == 4) {
            return new zzgca(zzgbqVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzh;
    }
}
