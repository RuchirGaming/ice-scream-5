package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzawo extends zzfym<zzawo, zzawn> implements zzfzv {
    private static final zzawo zzk;
    private int zzb;
    private int zze;
    private zzayi zzf;
    private zzayi zzg;
    private zzayi zzh;
    private zzfyv<zzayi> zzi = zzaE();
    private int zzj;

    static {
        zzawo zzawoVar = new zzawo();
        zzk = zzawoVar;
        zzfym.zzay(zzawo.class, zzawoVar);
    }

    private zzawo() {
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzk, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005\u001b\u0006င\u0004", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", zzayi.class, "zzj"});
        }
        if (i2 == 3) {
            return new zzawo();
        }
        zzavn zzavnVar = null;
        if (i2 == 4) {
            return new zzawn(zzavnVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzk;
    }
}
