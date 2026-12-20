package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfsx extends zzfym<zzfsx, zzfsw> implements zzfzv {
    private static final zzfsx zzf;
    private int zzb;
    private int zze;

    static {
        zzfsx zzfsxVar = new zzfsx();
        zzf = zzfsxVar;
        zzfym.zzay(zzfsx.class, zzfsxVar);
    }

    private zzfsx() {
    }

    public static zzfsx zzd() {
        return zzf;
    }

    public final zzfso zza() {
        zzfso zzfsoVarZza = zzfso.zza(this.zzb);
        return zzfsoVarZza == null ? zzfso.UNRECOGNIZED : zzfsoVarZza;
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u000b", new Object[]{"zzb", "zze"});
        }
        if (i2 == 3) {
            return new zzfsx();
        }
        zzfsv zzfsvVar = null;
        if (i2 == 4) {
            return new zzfsw(zzfsvVar);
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
