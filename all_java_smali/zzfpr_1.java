package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfpr extends zzfym<zzfpr, zzfpq> implements zzfzv {
    private static final zzfpr zzf;
    private int zzb;
    private zzfpu zze;

    static {
        zzfpr zzfprVar = new zzfpr();
        zzf = zzfprVar;
        zzfym.zzay(zzfpr.class, zzfprVar);
    }

    private zzfpr() {
    }

    public static zzfpr zzd(zzfxj zzfxjVar, zzfxy zzfxyVar) throws zzfyy {
        return (zzfpr) zzfym.zzaI(zzf, zzfxjVar, zzfxyVar);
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
            return zzaz(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\t", new Object[]{"zzb", "zze"});
        }
        if (i2 == 3) {
            return new zzfpr();
        }
        zzfpp zzfppVar = null;
        if (i2 == 4) {
            return new zzfpq(zzfppVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }

    public final zzfpu zzc() {
        zzfpu zzfpuVar = this.zze;
        return zzfpuVar == null ? zzfpu.zzc() : zzfpuVar;
    }
}
