package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzgaa {
    private static final zzfzz zza;
    private static final zzfzz zzb;

    static {
        zzfzz zzfzzVar;
        try {
            zzfzzVar = (zzfzz) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            zzfzzVar = null;
        }
        zza = zzfzzVar;
        zzb = new zzfzz();
    }

    static zzfzz zza() {
        return zza;
    }

    static zzfzz zzb() {
        return zzb;
    }
}
