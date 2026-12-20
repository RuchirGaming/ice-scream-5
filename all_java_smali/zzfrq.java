package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfrq extends zzfym<zzfrq, zzfrp> implements zzfzv {
    private static final zzfrq zzb;

    static {
        zzfrq zzfrqVar = new zzfrq();
        zzb = zzfrqVar;
        zzfym.zzay(zzfrq.class, zzfrqVar);
    }

    private zzfrq() {
    }

    public static zzfrq zza(zzfxj zzfxjVar, zzfxy zzfxyVar) throws zzfyy {
        return (zzfrq) zzfym.zzaI(zzb, zzfxjVar, zzfxyVar);
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        zzfro zzfroVar = null;
        if (i2 == 2) {
            return zzaz(zzb, "\u0000\u0000", null);
        }
        if (i2 == 3) {
            return new zzfrq();
        }
        if (i2 == 4) {
            return new zzfrp(zzfroVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
