package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfrn extends zzfym<zzfrn, zzfrm> implements zzfzv {
    private static final zzfrn zzf;
    private int zzb;
    private zzfxj zze = zzfxj.zzb;

    static {
        zzfrn zzfrnVar = new zzfrn();
        zzf = zzfrnVar;
        zzfym.zzay(zzfrn.class, zzfrnVar);
    }

    private zzfrn() {
    }

    public static zzfrn zzd(zzfxj zzfxjVar, zzfxy zzfxyVar) throws zzfyy {
        return (zzfrn) zzfym.zzaI(zzf, zzfxjVar, zzfxyVar);
    }

    public static zzfrm zze() {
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
            return zzaz(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\n", new Object[]{"zzb", "zze"});
        }
        if (i2 == 3) {
            return new zzfrn();
        }
        zzfrl zzfrlVar = null;
        if (i2 == 4) {
            return new zzfrm(zzfrlVar);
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
