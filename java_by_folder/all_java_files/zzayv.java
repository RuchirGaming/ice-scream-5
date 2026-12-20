package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzayv extends zzfym<zzayv, zzayu> implements zzfzv {
    private static final zzayv zzi;
    private int zzb;
    private zzayk zze;
    private int zzf = 1000;
    private zzayt zzg;
    private zzayi zzh;

    static {
        zzayv zzayvVar = new zzayv();
        zzi = zzayvVar;
        zzfym.zzay(zzayv.class, zzayvVar);
    }

    private zzayv() {
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဌ\u0001\u0003ဉ\u0002\u0004ဉ\u0003", new Object[]{"zzb", "zze", "zzf", zzawy.zzc(), "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new zzayv();
        }
        zzavn zzavnVar = null;
        if (i2 == 4) {
            return new zzayu(zzavnVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzi;
    }
}
