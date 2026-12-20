package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzaxo extends zzfym<zzaxo, zzaxh> implements zzfzv {
    private static final zzaxo zzg;
    private int zzb;
    private int zze;
    private int zzf;

    static {
        zzaxo zzaxoVar = new zzaxo();
        zzg = zzaxoVar;
        zzfym.zzay(zzaxo.class, zzaxoVar);
    }

    private zzaxo() {
    }

    public static zzaxh zzf() {
        return zzg.zzas();
    }

    public static zzaxo zzg() {
        return zzg;
    }

    static /* synthetic */ void zzi(zzaxo zzaxoVar, zzaxn zzaxnVar) {
        zzaxoVar.zze = zzaxnVar.zza();
        zzaxoVar.zzb |= 1;
    }

    static /* synthetic */ void zzj(zzaxo zzaxoVar, zzaxk zzaxkVar) {
        zzaxoVar.zzf = zzaxkVar.zza();
        zzaxoVar.zzb |= 2;
    }

    public final boolean zza() {
        return (this.zzb & 1) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001", new Object[]{"zzb", "zze", zzaxn.zzc(), "zzf", zzaxk.zzc()});
        }
        if (i2 == 3) {
            return new zzaxo();
        }
        zzavn zzavnVar = null;
        if (i2 == 4) {
            return new zzaxh(zzavnVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }

    public final zzaxn zzc() {
        zzaxn zzaxnVarZzb = zzaxn.zzb(this.zze);
        return zzaxnVarZzb == null ? zzaxn.NETWORKTYPE_UNSPECIFIED : zzaxnVarZzb;
    }

    public final boolean zzd() {
        return (this.zzb & 2) != 0;
    }

    public final zzaxk zze() {
        zzaxk zzaxkVarZzb = zzaxk.zzb(this.zzf);
        return zzaxkVarZzb == null ? zzaxk.CELLULAR_NETWORK_TYPE_UNSPECIFIED : zzaxkVarZzb;
    }
}
