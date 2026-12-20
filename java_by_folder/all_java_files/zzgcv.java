package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzgcv extends zzfym<zzgcv, zzgcu> implements zzfzv {
    private static final zzgcv zzh;
    private int zzb;
    private String zze = "";
    private long zzf;
    private boolean zzg;

    static {
        zzgcv zzgcvVar = new zzgcv();
        zzh = zzgcvVar;
        zzfym.zzay(zzgcv.class, zzgcvVar);
    }

    private zzgcv() {
    }

    public static zzgcu zza() {
        return zzh.zzas();
    }

    static /* synthetic */ void zzd(zzgcv zzgcvVar, String str) {
        zzgcvVar.zzb |= 1;
        zzgcvVar.zze = str;
    }

    static /* synthetic */ void zze(zzgcv zzgcvVar, long j) {
        zzgcvVar.zzb |= 2;
        zzgcvVar.zzf = j;
    }

    static /* synthetic */ void zzf(zzgcv zzgcvVar, boolean z) {
        zzgcvVar.zzb |= 4;
        zzgcvVar.zzg = z;
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဇ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzgcv();
        }
        zzgbq zzgbqVar = null;
        if (i2 == 4) {
            return new zzgcu(zzgbqVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzh;
    }
}
