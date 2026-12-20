package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzce extends zzfym<zzce, zzcd> implements zzfzv {
    private static final zzce zzg;
    private int zzb;
    private zzcg zze;
    private zzcl zzf;

    static {
        zzce zzceVar = new zzce();
        zzg = zzceVar;
        zzfym.zzay(zzce.class, zzceVar);
    }

    private zzce() {
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzce();
        }
        zzcc zzccVar = null;
        if (i2 == 4) {
            return new zzcd(zzccVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }
}
