package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzayt extends zzfym<zzayt, zzayp> implements zzfzv {
    private static final zzayt zzf;
    private int zzb;
    private int zze;

    static {
        zzayt zzaytVar = new zzayt();
        zzf = zzaytVar;
        zzfym.zzay(zzayt.class, zzaytVar);
    }

    private zzayt() {
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzf, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဌ\u0000", new Object[]{"zzb", "zze", zzays.zzb()});
        }
        if (i2 == 3) {
            return new zzayt();
        }
        zzavn zzavnVar = null;
        if (i2 == 4) {
            return new zzayp(zzavnVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }
}
