package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfqs extends zzfym<zzfqs, zzfqr> implements zzfzv {
    private static final zzfqs zze;
    private int zzb;

    static {
        zzfqs zzfqsVar = new zzfqs();
        zze = zzfqsVar;
        zzfym.zzay(zzfqs.class, zzfqsVar);
    }

    private zzfqs() {
    }

    public static zzfqs zzc() {
        return zze;
    }

    public final int zza() {
        return this.zzb;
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
            return new zzfqs();
        }
        zzfqq zzfqqVar = null;
        if (i2 == 4) {
            return new zzfqr(zzfqqVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zze;
    }
}
