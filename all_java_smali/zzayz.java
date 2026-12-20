package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzayz extends zzfym<zzayz, zzayy> implements zzfzv {
    private static final zzayz zzh;
    private int zzb;
    private int zze = 1000;
    private zzayt zzf;
    private zzayi zzg;

    static {
        zzayz zzayzVar = new zzayz();
        zzh = zzayzVar;
        zzfym.zzay(zzayz.class, zzayzVar);
    }

    private zzayz() {
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zze", zzawy.zzc(), "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzayz();
        }
        zzavn zzavnVar = null;
        if (i2 == 4) {
            return new zzayy(zzavnVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzh;
    }
}
