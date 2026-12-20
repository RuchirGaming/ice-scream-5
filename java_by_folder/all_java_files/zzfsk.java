package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfsk extends zzfym<zzfsk, zzfsj> implements zzfzv {
    private static final zzfsk zzg;
    private int zzb;
    private int zze;
    private zzfxj zzf = zzfxj.zzb;

    static {
        zzfsk zzfskVar = new zzfsk();
        zzg = zzfskVar;
        zzfym.zzay(zzfsk.class, zzfskVar);
    }

    private zzfsk() {
    }

    public static zzfsk zze() {
        return zzg;
    }

    public final zzfsm zza() {
        zzfsm zzfsmVarZza = zzfsm.zza(this.zzb);
        return zzfsmVarZza == null ? zzfsm.UNRECOGNIZED : zzfsmVarZza;
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzg, "\u0000\u0003\u0000\u0000\u0001\u000b\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u000b\n", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzfsk();
        }
        zzfsi zzfsiVar = null;
        if (i2 == 4) {
            return new zzfsj(zzfsiVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }

    public final zzfso zzc() {
        zzfso zzfsoVarZza = zzfso.zza(this.zze);
        return zzfsoVarZza == null ? zzfso.UNRECOGNIZED : zzfsoVarZza;
    }

    public final zzfxj zzd() {
        return this.zzf;
    }
}
