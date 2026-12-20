package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfua extends zzfym<zzfua, zzftz> implements zzfzv {
    private static final zzfua zze;
    private String zzb = "";

    static {
        zzfua zzfuaVar = new zzfua();
        zze = zzfuaVar;
        zzfym.zzay(zzfua.class, zzfuaVar);
    }

    private zzfua() {
    }

    public static zzfua zzc(zzfxj zzfxjVar, zzfxy zzfxyVar) throws zzfyy {
        return (zzfua) zzfym.zzaI(zze, zzfxjVar, zzfxyVar);
    }

    public static zzfua zzd() {
        return zze;
    }

    public final String zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzfym
    protected final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzaz(zze, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"zzb"});
        }
        if (i2 == 3) {
            return new zzfua();
        }
        zzfty zzftyVar = null;
        if (i2 == 4) {
            return new zzftz(zzftyVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zze;
    }
}
