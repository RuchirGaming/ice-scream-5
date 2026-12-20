package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.exifinterface.media.ExifInterface;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzgi extends zzhg {
    private static final zzhh<String> zzi = new zzhh<>();
    private final Context zzj;

    public zzgi(zzfy zzfyVar, String str, String str2, zzcn zzcnVar, int i, int i2, Context context) {
        super(zzfyVar, "yPgicEGzwf3pLaq/3P+u7LLtd+dkw8DYS9ofUgpVqMp2QWe7dGdxtv2HaEVDUnS9", "u860xWUndVipWEY9XVs+6Wwt96gWjvwTExZKaE1+WsQ=", zzcnVar, i, 29);
        this.zzj = context;
    }

    @Override // com.google.android.gms.internal.ads.zzhg
    protected final void zza() throws IllegalAccessException, InvocationTargetException {
        this.zze.zzp(ExifInterface.LONGITUDE_EAST);
        AtomicReference<String> atomicReferenceZza = zzi.zza(this.zzj.getPackageName());
        if (atomicReferenceZza.get() == null) {
            synchronized (atomicReferenceZza) {
                if (atomicReferenceZza.get() == null) {
                    atomicReferenceZza.set((String) this.zzf.invoke(null, this.zzj));
                }
            }
        }
        String str = atomicReferenceZza.get();
        synchronized (this.zze) {
            this.zze.zzp(zzdx.zza(str.getBytes(), true));
        }
    }
}
