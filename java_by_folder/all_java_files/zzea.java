package com.google.android.gms.internal.ads;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzea implements Runnable {
    private zzea() {
    }

    /* synthetic */ zzea(zzdz zzdzVar) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        CountDownLatch countDownLatch;
        try {
            MessageDigest unused = zzeb.zzc = MessageDigest.getInstance("MD5");
            countDownLatch = zzeb.zzb;
        } catch (NoSuchAlgorithmException unused2) {
            countDownLatch = zzeb.zzb;
        } catch (Throwable th) {
            zzeb.zzb.countDown();
            throw th;
        }
        countDownLatch.countDown();
    }
}
