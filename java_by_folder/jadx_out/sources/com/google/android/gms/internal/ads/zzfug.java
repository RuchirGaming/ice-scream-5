package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfug extends zzfym<zzfug, zzfuf> implements zzfzv {
    private static final zzfug zzf;
    private String zzb = "";
    private zzfth zze;

    static {
        zzfug zzfugVar = new zzfug();
        zzf = zzfugVar;
        zzfym.zzay(zzfug.class, zzfugVar);
    }

    private zzfug() {
    }

    public static zzfug zze(zzfxj zzfxjVar, zzfxy zzfxyVar) throws zzfyy {
        return (zzfug) zzfym.zzaI(zzf, zzfxjVar, zzfxyVar);
    }

    public static zzfug zzf() {
        return zzf;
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
            return zzaz(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\t", new Object[]{"zzb", "zze"});
        }
        if (i2 == 3) {
            return new zzfug();
        }
        zzfue zzfueVar = null;
        if (i2 == 4) {
            return new zzfuf(zzfueVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }

    public final boolean zzc() {
        return this.zze != null;
    }

    public final zzfth zzd() {
        zzfth zzfthVar = this.zze;
        return zzfthVar == null ? zzfth.zzd() : zzfthVar;
    }
}
