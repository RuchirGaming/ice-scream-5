package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfzq {
    private static final zzfzp zza;
    private static final zzfzp zzb;

    static {
        zzfzp zzfzpVar;
        try {
            zzfzpVar = (zzfzp) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            zzfzpVar = null;
        }
        zza = zzfzpVar;
        zzb = new zzfzp();
    }

    static zzfzp zza() {
        return zza;
    }

    static zzfzp zzb() {
        return zzb;
    }
}
