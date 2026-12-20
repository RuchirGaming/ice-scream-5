package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzawv extends zzfym<zzawv, zzawr> implements zzfzv {
    private static final zzawv zzi;
    private int zzb;
    private int zze;
    private zzayk zzf;
    private String zzg = "";
    private String zzh = "";

    static {
        zzawv zzawvVar = new zzawv();
        zzi = zzawvVar;
        zzfym.zzay(zzawv.class, zzawvVar);
    }

    private zzawv() {
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzi, "\u0001\u0004\u0000\u0001\u0005\b\u0004\u0000\u0000\u0000\u0005ဌ\u0000\u0006ဉ\u0001\u0007ဈ\u0002\bဈ\u0003", new Object[]{"zzb", "zze", zzawu.zzb(), "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new zzawv();
        }
        zzavn zzavnVar = null;
        if (i2 == 4) {
            return new zzawr(zzavnVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzi;
    }
}
