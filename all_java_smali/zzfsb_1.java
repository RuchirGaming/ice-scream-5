package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfsb extends zzfym<zzfsb, zzfsa> implements zzfzv {
    private static final zzfsb zzg;
    private zzfsk zzb;
    private zzfrv zze;
    private int zzf;

    static {
        zzfsb zzfsbVar = new zzfsb();
        zzg = zzfsbVar;
        zzfym.zzay(zzfsb.class, zzfsbVar);
    }

    private zzfsb() {
    }

    public static zzfsb zze() {
        return zzg;
    }

    public final zzfsk zza() {
        zzfsk zzfskVar = this.zzb;
        return zzfskVar == null ? zzfsk.zze() : zzfskVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzg, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002\t\u0003\f", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzfsb();
        }
        zzfrz zzfrzVar = null;
        if (i2 == 4) {
            return new zzfsa(zzfrzVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }

    public final zzfrv zzc() {
        zzfrv zzfrvVar = this.zze;
        return zzfrvVar == null ? zzfrv.zzc() : zzfrvVar;
    }

    public final zzfrs zzd() {
        zzfrs zzfrsVarZza = zzfrs.zza(this.zzf);
        return zzfrsVarZza == null ? zzfrs.UNRECOGNIZED : zzfrsVarZza;
    }
}
