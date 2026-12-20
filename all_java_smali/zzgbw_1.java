package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzgbw extends zzfym<zzgbw, zzgbv> implements zzfzv {
    private static final zzgbw zzf;
    private int zzb;
    private String zze = "";

    static {
        zzgbw zzgbwVar = new zzgbw();
        zzf = zzgbwVar;
        zzfym.zzay(zzgbw.class, zzgbwVar);
    }

    private zzgbw() {
    }

    public static zzgbv zza() {
        return zzf.zzas();
    }

    static /* synthetic */ void zzd(zzgbw zzgbwVar, String str) {
        zzgbwVar.zzb |= 1;
        zzgbwVar.zze = str;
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
            return new zzgbw();
        }
        zzgbq zzgbqVar = null;
        if (i2 == 4) {
            return new zzgbv(zzgbqVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }
}
