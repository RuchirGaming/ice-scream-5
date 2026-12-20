package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
@Deprecated
public final class zzful extends zzfym<zzful, zzfuk> implements zzfzv {
    private static final zzful zzf;
    private String zzb = "";
    private zzfyv<zzftk> zze = zzaE();

    static {
        zzful zzfulVar = new zzful();
        zzf = zzfulVar;
        zzfym.zzay(zzful.class, zzfulVar);
    }

    private zzful() {
    }

    public static zzful zzc() {
        return zzf;
    }

    public final List<zzftk> zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"zzb", "zze", zzftk.class});
        }
        if (i2 == 3) {
            return new zzful();
        }
        zzfuj zzfujVar = null;
        if (i2 == 4) {
            return new zzfuk(zzfujVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }
}
