package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzazf extends zzfym<zzazf, zzaze> implements zzfzv {
    private static final zzazf zzg;
    private int zzb;
    private int zze = 1000;
    private zzayt zzf;

    static {
        zzazf zzazfVar = new zzazf();
        zzg = zzazfVar;
        zzfym.zzay(zzazf.class, zzazfVar);
    }

    private zzazf() {
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဉ\u0001", new Object[]{"zzb", "zze", zzawy.zzc(), "zzf"});
        }
        if (i2 == 3) {
            return new zzazf();
        }
        zzavn zzavnVar = null;
        if (i2 == 4) {
            return new zzaze(zzavnVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }
}
