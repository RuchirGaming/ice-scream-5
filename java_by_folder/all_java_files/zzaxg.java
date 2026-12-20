package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzaxg extends zzfym<zzaxg, zzaxf> implements zzfzv {
    private static final zzaxg zzi;
    private int zzb;
    private zzaxc zze;
    private zzfyv<zzayg> zzf = zzaE();
    private int zzg;
    private zzayi zzh;

    static {
        zzaxg zzaxgVar = new zzaxg();
        zzi = zzaxgVar;
        zzfym.zzay(zzaxg.class, zzaxgVar);
    }

    private zzaxg() {
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b\u0003ဌ\u0001\u0004ဉ\u0002", new Object[]{"zzb", "zze", "zzf", zzayg.class, "zzg", zzawy.zzc(), "zzh"});
        }
        if (i2 == 3) {
            return new zzaxg();
        }
        zzavn zzavnVar = null;
        if (i2 == 4) {
            return new zzaxf(zzavnVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzi;
    }
}
