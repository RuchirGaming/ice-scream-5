package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzbx extends zzfym<zzbx, zzbw> implements zzfzv {
    private static final zzbx zzg;
    private int zzb;
    private String zze = "";
    private String zzf = "";

    static {
        zzbx zzbxVar = new zzbx();
        zzg = zzbxVar;
        zzfym.zzay(zzbx.class, zzbxVar);
    }

    private zzbx() {
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzbx();
        }
        zzbu zzbuVar = null;
        if (i2 == 4) {
            return new zzbw(zzbuVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }
}
