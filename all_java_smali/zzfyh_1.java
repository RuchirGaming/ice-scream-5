package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfyh implements zzfzs {
    private static final zzfyh zza = new zzfyh();

    private zzfyh() {
    }

    public static zzfyh zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzfzs
    public final boolean zzb(Class<?> cls) {
        return zzfym.class.isAssignableFrom(cls);
    }

    @Override // com.google.android.gms.internal.ads.zzfzs
    public final zzfzr zzc(Class<?> cls) {
        if (!zzfym.class.isAssignableFrom(cls)) {
            String strValueOf = String.valueOf(cls.getName());
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "Unsupported message type: ".concat(strValueOf) : new String("Unsupported message type: "));
        }
        try {
            return (zzfzr) zzfym.zzax(cls.asSubclass(zzfym.class)).zzb(3, null, null);
        } catch (Exception e) {
            String strValueOf2 = String.valueOf(cls.getName());
            throw new RuntimeException(strValueOf2.length() != 0 ? "Unable to get message info for ".concat(strValueOf2) : new String("Unable to get message info for "), e);
        }
    }
}
