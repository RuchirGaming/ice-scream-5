package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfqa extends zzfym<zzfqa, zzfpz> implements zzfzv {
    private static final zzfqa zzf;
    private zzfqg zzb;
    private zzfsu zze;

    static {
        zzfqa zzfqaVar = new zzfqa();
        zzf = zzfqaVar;
        zzfym.zzay(zzfqa.class, zzfqaVar);
    }

    private zzfqa() {
    }

    public static zzfqa zzd(zzfxj zzfxjVar, zzfxy zzfxyVar) throws zzfyy {
        return (zzfqa) zzfym.zzaI(zzf, zzfxjVar, zzfxyVar);
    }

    public final zzfqg zza() {
        zzfqg zzfqgVar = this.zzb;
        return zzfqgVar == null ? zzfqg.zze() : zzfqgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\t", new Object[]{"zzb", "zze"});
        }
        if (i2 == 3) {
            return new zzfqa();
        }
        zzfpy zzfpyVar = null;
        if (i2 == 4) {
            return new zzfpz(zzfpyVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }

    public final zzfsu zzc() {
        zzfsu zzfsuVar = this.zze;
        return zzfsuVar == null ? zzfsu.zze() : zzfsuVar;
    }
}
