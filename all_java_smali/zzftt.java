package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzftt extends zzfym<zzftt, zzfts> implements zzfzv {
    private static final zzftt zzh;
    private String zzb = "";
    private int zze;
    private int zzf;
    private int zzg;

    static {
        zzftt zzfttVar = new zzftt();
        zzh = zzfttVar;
        zzfym.zzay(zzftt.class, zzfttVar);
    }

    private zzftt() {
    }

    public static zzfts zza() {
        return zzh.zzas();
    }

    static /* synthetic */ void zzd(zzftt zzfttVar, String str) {
        str.getClass();
        zzfttVar.zzb = str;
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzh, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzftt();
        }
        zzftq zzftqVar = null;
        if (i2 == 4) {
            return new zzfts(zzftqVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzh;
    }
}
