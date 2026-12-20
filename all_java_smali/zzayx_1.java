package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzayx extends zzfym<zzayx, zzayw> implements zzfzv {
    private static final zzayx zzj;
    private int zzb;
    private int zze = 1000;
    private zzayt zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        zzayx zzayxVar = new zzayx();
        zzj = zzayxVar;
        zzfym.zzay(zzayx.class, zzayxVar);
    }

    private zzayx() {
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzj, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဉ\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzb", "zze", zzawy.zzc(), "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new zzayx();
        }
        zzavn zzavnVar = null;
        if (i2 == 4) {
            return new zzayw(zzavnVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzj;
    }
}
