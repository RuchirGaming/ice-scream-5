package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdr extends zzfym<zzdr, zzdq> implements zzfzv {
    private static final zzdr zzh;
    private int zzb;
    private long zze;
    private String zzf = "";
    private zzfxj zzg = zzfxj.zzb;

    static {
        zzdr zzdrVar = new zzdr();
        zzh = zzdrVar;
        zzfym.zzay(zzdr.class, zzdrVar);
    }

    private zzdr() {
    }

    public static zzdr zzd() {
        return zzh;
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
            return zzaz(zzh, "\u0001\u0003\u0000\u0001\u0001\u0004\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0003ဈ\u0001\u0004ည\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzdr();
        }
        zzcm zzcmVar = null;
        if (i2 == 4) {
            return new zzdq(zzcmVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzh;
    }

    public final long zzc() {
        return this.zze;
    }
}
