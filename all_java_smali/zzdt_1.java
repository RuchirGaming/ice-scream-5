package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdt extends zzfym<zzdt, zzds> implements zzfzv {
    private static final zzdt zzf;
    private int zzb;
    private String zze = "";

    static {
        zzdt zzdtVar = new zzdt();
        zzf = zzdtVar;
        zzfym.zzay(zzdt.class, zzdtVar);
    }

    private zzdt() {
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzf, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzb", "zze"});
        }
        if (i2 == 3) {
            return new zzdt();
        }
        zzcm zzcmVar = null;
        if (i2 == 4) {
            return new zzds(zzcmVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }
}
