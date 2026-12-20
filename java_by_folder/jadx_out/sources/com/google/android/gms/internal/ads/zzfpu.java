package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfpu extends zzfym<zzfpu, zzfpt> implements zzfzv {
    private static final zzfpu zze;
    private int zzb;

    static {
        zzfpu zzfpuVar = new zzfpu();
        zze = zzfpuVar;
        zzfym.zzay(zzfpu.class, zzfpuVar);
    }

    private zzfpu() {
    }

    public static zzfpu zzc() {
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
            return new zzfpu();
        }
        zzfps zzfpsVar = null;
        if (i2 == 4) {
            return new zzfpt(zzfpsVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zze;
    }
}
