package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfre extends zzfym<zzfre, zzfrd> implements zzfzv {
    private static final zzfre zzf;
    private int zzb;
    private int zze;

    static {
        zzfre zzfreVar = new zzfre();
        zzf = zzfreVar;
        zzfym.zzay(zzfre.class, zzfreVar);
    }

    private zzfre() {
    }

    public static zzfre zzc(zzfxj zzfxjVar, zzfxy zzfxyVar) throws zzfyy {
        return (zzfre) zzfym.zzaI(zzf, zzfxjVar, zzfxyVar);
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
            return zzaz(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"zze", "zzb"});
        }
        if (i2 == 3) {
            return new zzfre();
        }
        zzfrc zzfrcVar = null;
        if (i2 == 4) {
            return new zzfrd(zzfrcVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }
}
