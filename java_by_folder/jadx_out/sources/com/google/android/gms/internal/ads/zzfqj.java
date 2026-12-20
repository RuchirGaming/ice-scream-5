package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfqj extends zzfym<zzfqj, zzfqi> implements zzfzv {
    private static final zzfqj zze;
    private int zzb;

    static {
        zzfqj zzfqjVar = new zzfqj();
        zze = zzfqjVar;
        zzfym.zzay(zzfqj.class, zzfqjVar);
    }

    private zzfqj() {
    }

    public static zzfqj zzc() {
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
            return new zzfqj();
        }
        zzfqh zzfqhVar = null;
        if (i2 == 4) {
            return new zzfqi(zzfqhVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zze;
    }
}
