package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzazb extends zzfym<zzazb, zzaza> implements zzfzv {
    private static final zzazb zzk;
    private int zzb;
    private int zze = 1000;
    private zzayt zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private long zzj;

    static {
        zzazb zzazbVar = new zzazb();
        zzk = zzazbVar;
        zzfym.zzay(zzazb.class, zzazbVar);
    }

    private zzazb() {
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzk, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဉ\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004\u0006ဃ\u0005", new Object[]{"zzb", "zze", zzawy.zzc(), "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new zzazb();
        }
        zzavn zzavnVar = null;
        if (i2 == 4) {
            return new zzaza(zzavnVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzk;
    }
}
