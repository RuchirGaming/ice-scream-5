package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfqv extends zzfym<zzfqv, zzfqu> implements zzfzv {
    private static final zzfqv zzf;
    private int zzb;
    private zzfxj zze = zzfxj.zzb;

    static {
        zzfqv zzfqvVar = new zzfqv();
        zzf = zzfqvVar;
        zzfym.zzay(zzfqv.class, zzfqvVar);
    }

    private zzfqv() {
    }

    public static zzfqv zzd(zzfxj zzfxjVar, zzfxy zzfxyVar) throws zzfyy {
        return (zzfqv) zzfym.zzaI(zzf, zzfxjVar, zzfxyVar);
    }

    public static zzfqu zze() {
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
            return new zzfqv();
        }
        zzfqt zzfqtVar = null;
        if (i2 == 4) {
            return new zzfqu(zzfqtVar);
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
