package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzayg extends zzfym<zzayg, zzayf> implements zzfzv {
    private static final zzayg zzh;
    private int zzb;
    private String zze = "";
    private int zzf;
    private zzayi zzg;

    static {
        zzayg zzaygVar = new zzayg();
        zzh = zzaygVar;
        zzfym.zzay(zzayg.class, zzaygVar);
    }

    private zzayg() {
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဌ\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zze", "zzf", zzawy.zzc(), "zzg"});
        }
        if (i2 == 3) {
            return new zzayg();
        }
        zzavn zzavnVar = null;
        if (i2 == 4) {
            return new zzayf(zzavnVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzh;
    }
}
