package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfuo extends zzfym<zzfuo, zzfun> implements zzfzv {
    private static final zzfuo zzf;
    private int zzb;
    private zzfxj zze = zzfxj.zzb;

    static {
        zzfuo zzfuoVar = new zzfuo();
        zzf = zzfuoVar;
        zzfym.zzay(zzfuo.class, zzfuoVar);
    }

    private zzfuo() {
    }

    public static zzfuo zzd(zzfxj zzfxjVar, zzfxy zzfxyVar) throws zzfyy {
        return (zzfuo) zzfym.zzaI(zzf, zzfxjVar, zzfxyVar);
    }

    public static zzfun zze() {
        return zzf.zzas();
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
            return zzaz(zzf, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"zzb", "zze"});
        }
        if (i2 == 3) {
            return new zzfuo();
        }
        zzfum zzfumVar = null;
        if (i2 == 4) {
            return new zzfun(zzfumVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }

    public final zzfxj zzc() {
        return this.zze;
    }
}
