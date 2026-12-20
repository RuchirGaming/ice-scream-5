package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzaxq extends zzfym<zzaxq, zzaxp> implements zzfzv {
    private static final zzaxq zzg;
    private int zzb;
    private int zze;
    private zzayi zzf;

    static {
        zzaxq zzaxqVar = new zzaxq();
        zzg = zzaxqVar;
        zzfym.zzay(zzaxq.class, zzaxqVar);
    }

    private zzaxq() {
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဉ\u0001", new Object[]{"zzb", "zze", zzawy.zzc(), "zzf"});
        }
        if (i2 == 3) {
            return new zzaxq();
        }
        zzavn zzavnVar = null;
        if (i2 == 4) {
            return new zzaxp(zzavnVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }
}
