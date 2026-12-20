package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfqg extends zzfym<zzfqg, zzfqf> implements zzfzv {
    private static final zzfqg zzf;
    private zzfqj zzb;
    private int zze;

    static {
        zzfqg zzfqgVar = new zzfqg();
        zzf = zzfqgVar;
        zzfym.zzay(zzfqg.class, zzfqgVar);
    }

    private zzfqg() {
    }

    public static zzfqg zzd(zzfxj zzfxjVar, zzfxy zzfxyVar) throws zzfyy {
        return (zzfqg) zzfym.zzaI(zzf, zzfxjVar, zzfxyVar);
    }

    public static zzfqg zze() {
        return zzf;
    }

    public final zzfqj zza() {
        zzfqj zzfqjVar = this.zzb;
        return zzfqjVar == null ? zzfqj.zzc() : zzfqjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\u000b", new Object[]{"zzb", "zze"});
        }
        if (i2 == 3) {
            return new zzfqg();
        }
        zzfqe zzfqeVar = null;
        if (i2 == 4) {
            return new zzfqf(zzfqeVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }

    public final int zzc() {
        return this.zze;
    }
}
