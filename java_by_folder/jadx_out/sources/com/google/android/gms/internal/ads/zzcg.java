package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcg extends zzfym<zzcg, zzcf> implements zzfzv {
    private static final zzcg zzf;
    private int zzb;
    private int zze = 2;

    static {
        zzcg zzcgVar = new zzcg();
        zzf = zzcgVar;
        zzfym.zzay(zzcg.class, zzcgVar);
    }

    private zzcg() {
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzf, "\u0001\u0001\u0000\u0001\u001b\u001b\u0001\u0000\u0000\u0000\u001bဌ\u0000", new Object[]{"zzb", "zze", zzcj.zzb()});
        }
        if (i2 == 3) {
            return new zzcg();
        }
        zzcc zzccVar = null;
        if (i2 == 4) {
            return new zzcf(zzccVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }
}
