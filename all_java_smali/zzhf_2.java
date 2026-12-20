package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzhf {
    protected static final String zza = zzhf.class.getSimpleName();
    private final zzfy zzb;
    private final String zzc;
    private final String zzd;
    private final Class<?>[] zzf;
    private volatile Method zze = null;
    private final CountDownLatch zzg = new CountDownLatch(1);

    public zzhf(zzfy zzfyVar, String str, String str2, Class<?>... clsArr) {
        this.zzb = zzfyVar;
        this.zzc = str;
        this.zzd = str2;
        this.zzf = clsArr;
        zzfyVar.zzd().submit(new zzhe(this));
    }

    static /* synthetic */ void zzb(zzhf zzhfVar) {
        CountDownLatch countDownLatch;
        try {
            try {
                Class clsLoadClass = zzhfVar.zzb.zze().loadClass(zzhfVar.zzc(zzhfVar.zzb.zzg(), zzhfVar.zzc));
                if (clsLoadClass == null) {
                    countDownLatch = zzhfVar.zzg;
                } else {
                    zzhfVar.zze = clsLoadClass.getMethod(zzhfVar.zzc(zzhfVar.zzb.zzg(), zzhfVar.zzd), zzhfVar.zzf);
                    countDownLatch = zzhfVar.zze == null ? zzhfVar.zzg : zzhfVar.zzg;
                }
            } catch (zzfd | UnsupportedEncodingException | ClassNotFoundException | NoSuchMethodException unused) {
            }
        } catch (NullPointerException unused2) {
            countDownLatch = zzhfVar.zzg;
        } catch (Throwable th) {
            zzhfVar.zzg.countDown();
            throw th;
        }
        countDownLatch.countDown();
    }

    private final String zzc(byte[] bArr, String str) throws zzfd, UnsupportedEncodingException {
        return new String(this.zzb.zzf().zzb(bArr, str), C.UTF8_NAME);
    }

    public final Method zza() {
        if (this.zze != null) {
            return this.zze;
        }
        try {
            if (this.zzg.await(2L, TimeUnit.SECONDS)) {
                return this.zze;
            }
            return null;
        } catch (InterruptedException unused) {
            return null;
        }
    }
}
