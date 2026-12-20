package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzawk extends zzfym<zzawk, zzawj> implements zzfzv {
    private static final zzawk zzh;
    private int zzb;
    private String zze = "";
    private zzfyv<zzawi> zzf = zzaE();
    private int zzg;

    static {
        zzawk zzawkVar = new zzawk();
        zzh = zzawkVar;
        zzfym.zzay(zzawk.class, zzawkVar);
    }

    private zzawk() {
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဌ\u0001", new Object[]{"zzb", "zze", "zzf", zzawi.class, "zzg", zzawy.zzc()});
        }
        if (i2 == 3) {
            return new zzawk();
        }
        zzavn zzavnVar = null;
        if (i2 == 4) {
            return new zzawj(zzavnVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzh;
    }
}
