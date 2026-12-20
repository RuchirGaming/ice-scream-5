package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzde extends zzfym<zzde, zzdd> implements zzfzv {
    private static final zzde zzj;
    private int zzb;
    private long zze;
    private int zzf;
    private boolean zzg;
    private zzfyr zzh = zzaB();
    private long zzi;

    static {
        zzde zzdeVar = new zzde();
        zzj = zzdeVar;
        zzfym.zzay(zzde.class, zzdeVar);
    }

    private zzde() {
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzj, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဂ\u0000\u0002င\u0001\u0003ဇ\u0002\u0004\u0016\u0005ဃ\u0003", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new zzde();
        }
        zzcm zzcmVar = null;
        if (i2 == 4) {
            return new zzdd(zzcmVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzj;
    }
}
