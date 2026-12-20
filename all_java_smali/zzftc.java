package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzftc extends zzfym<zzftc, zzfsz> implements zzfzv {
    private static final zzftc zzg;
    private String zzb = "";
    private zzfxj zze = zzfxj.zzb;
    private int zzf;

    static {
        zzftc zzftcVar = new zzftc();
        zzg = zzftcVar;
        zzfym.zzay(zzftc.class, zzftcVar);
    }

    private zzftc() {
    }

    public static zzfsz zze() {
        return zzg.zzas();
    }

    public static zzftc zzf() {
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
            return new zzftc();
        }
        zzfsy zzfsyVar = null;
        if (i2 == 4) {
            return new zzfsz(zzfsyVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }

    public final zzfxj zzc() {
        return this.zze;
    }

    public final zzftb zzd() {
        zzftb zzftbVarZzb = zzftb.zzb(this.zzf);
        return zzftbVarZzb == null ? zzftb.UNRECOGNIZED : zzftbVarZzb;
    }
}
