package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzgcg extends zzfym<zzgcg, zzgcd> implements zzfzv {
    private static final zzgcg zzl;
    private int zzb;
    private zzgcf zze;
    private int zzi;
    private byte zzk = 2;
    private zzfyv<zzgby> zzf = zzaE();
    private zzfxj zzg = zzfxj.zzb;
    private zzfxj zzh = zzfxj.zzb;
    private zzfxj zzj = zzfxj.zzb;

    static {
        zzgcg zzgcgVar = new zzgcg();
        zzl = zzgcgVar;
        zzfym.zzay(zzgcg.class, zzgcgVar);
    }

    private zzgcg() {
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzk);
        }
        if (i2 == 2) {
            return zzaz(zzl, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0001\u0001ဉ\u0000\u0002Л\u0003ည\u0001\u0004ည\u0002\u0005င\u0003\u0006ည\u0004", new Object[]{"zzb", "zze", "zzf", zzgby.class, "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new zzgcg();
        }
        zzgbq zzgbqVar = null;
        if (i2 == 4) {
            return new zzgcd(zzgbqVar);
        }
        if (i2 == 5) {
            return zzl;
        }
        this.zzk = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
