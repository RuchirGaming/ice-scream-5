package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfth extends zzfym<zzfth, zzftg> implements zzfzv {
    private static final zzfth zzg;
    private String zzb = "";
    private zzfxj zze = zzfxj.zzb;
    private int zzf;

    static {
        zzfth zzfthVar = new zzfth();
        zzg = zzfthVar;
        zzfym.zzay(zzfth.class, zzfthVar);
    }

    private zzfth() {
    }

    public static zzfth zzd() {
        return zzg;
    }

    public final String zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzg, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzfth();
        }
        zzftf zzftfVar = null;
        if (i2 == 4) {
            return new zzftg(zzftfVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }

    public final zzfxj zzc() {
        return this.zze;
    }
}
