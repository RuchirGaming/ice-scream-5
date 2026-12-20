package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfur extends zzfym<zzfur, zzfuq> implements zzfzv {
    private static final zzfur zze;
    private int zzb;

    static {
        zzfur zzfurVar = new zzfur();
        zze = zzfurVar;
        zzfym.zzay(zzfur.class, zzfurVar);
    }

    private zzfur() {
    }

    public static zzfur zza(zzfxj zzfxjVar, zzfxy zzfxyVar) throws zzfyy {
        return (zzfur) zzfym.zzaI(zze, zzfxjVar, zzfxyVar);
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zze, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"zzb"});
        }
        if (i2 == 3) {
            return new zzfur();
        }
        zzfup zzfupVar = null;
        if (i2 == 4) {
            return new zzfuq(zzfupVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zze;
    }
}
