package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class zzgdi {
    public static zzgdi zzb(Class cls) {
        return System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik") ? new zzgdd(cls.getSimpleName()) : new zzgdf(cls.getSimpleName());
    }

    public abstract void zza(String str);
}
