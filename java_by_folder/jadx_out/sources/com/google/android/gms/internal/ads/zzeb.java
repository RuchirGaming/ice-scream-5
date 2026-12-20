package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Vector;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzeb {
    static boolean zza = false;
    private static MessageDigest zzc;
    private static final Object zzd = new Object();
    private static final Object zze = new Object();
    static final CountDownLatch zzb = new CountDownLatch(1);

    static void zza() {
        synchronized (zze) {
            if (!zza) {
                zza = true;
                new Thread(new zzea(null)).start();
            }
        }
    }

    static String zzb(zzdc zzdcVar, String str) throws GeneralSecurityException, UnsupportedEncodingException {
        byte[] bArrZzg;
        byte[] bArrZzao = zzdcVar.zzao();
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzbK)).booleanValue()) {
            Vector<byte[]> vectorZzc = zzc(bArrZzao, 255);
            if (vectorZzc == null || vectorZzc.size() == 0) {
                bArrZzg = zzg(zzd(zzcv.PSN_ENCODE_SIZE_FAIL).zzao(), str, true);
            } else {
                zzdu zzduVarZza = zzdv.zza();
                int size = vectorZzc.size();
                for (int i = 0; i < size; i++) {
                    zzduVarZza.zza(zzfxj.zzt(zzg(vectorZzc.get(i), str, false)));
                }
                zzduVarZza.zzb(zzfxj.zzt(zze(bArrZzao)));
                bArrZzg = zzduVarZza.zzah().zzao();
            }
        } else {
            if (zzfz.zza == null) {
                throw new GeneralSecurityException();
            }
            byte[] bArrZza = zzfz.zza.zza(bArrZzao, str != null ? str.getBytes() : new byte[0]);
            zzdu zzduVarZza2 = zzdv.zza();
            zzduVarZza2.zza(zzfxj.zzt(bArrZza));
            zzduVarZza2.zzc(zzdj.TINK_HYBRID);
            bArrZzg = zzduVarZza2.zzah().zzao();
        }
        return zzdx.zza(bArrZzg, true);
    }

    static Vector<byte[]> zzc(byte[] bArr, int i) {
        int length = bArr.length;
        if (length <= 0) {
            return null;
        }
        int i2 = (length + 254) / 255;
        Vector<byte[]> vector = new Vector<>();
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i3 * 255;
            try {
                int length2 = bArr.length;
                if (length2 - i4 > 255) {
                    length2 = i4 + 255;
                }
                vector.add(Arrays.copyOfRange(bArr, i4, length2));
            } catch (IndexOutOfBoundsException unused) {
                return null;
            }
        }
        return vector;
    }

    static zzdc zzd(zzcv zzcvVar) {
        zzcn zzcnVarZzj = zzdc.zzj();
        zzcnVarZzj.zzl(zzcvVar.zza());
        return zzcnVarZzj.zzah();
    }

    public static byte[] zze(byte[] bArr) throws NoSuchAlgorithmException {
        byte[] bArrDigest;
        synchronized (zzd) {
            zza();
            MessageDigest messageDigest = null;
            try {
                if (zzb.await(2L, TimeUnit.SECONDS) && zzc != null) {
                    messageDigest = zzc;
                }
            } catch (InterruptedException unused) {
            }
            if (messageDigest == null) {
                throw new NoSuchAlgorithmException("Cannot compute hash");
            }
            messageDigest.reset();
            messageDigest.update(bArr);
            bArrDigest = zzc.digest();
        }
        return bArrDigest;
    }

    private static byte[] zzg(byte[] bArr, String str, boolean z) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        byte[] bArrArray;
        int i = true != z ? 255 : 239;
        if (bArr.length > i) {
            bArr = zzd(zzcv.PSN_ENCODE_SIZE_FAIL).zzao();
        }
        int length = bArr.length;
        if (length < i) {
            byte[] bArr2 = new byte[i - length];
            new SecureRandom().nextBytes(bArr2);
            bArrArray = ByteBuffer.allocate(i + 1).put((byte) length).put(bArr).put(bArr2).array();
        } else {
            bArrArray = ByteBuffer.allocate(i + 1).put((byte) length).put(bArr).array();
        }
        if (z) {
            bArrArray = ByteBuffer.allocate(256).put(zze(bArrArray)).put(bArrArray).array();
        }
        byte[] bArr3 = new byte[256];
        zzed[] zzedVarArr = new zzeq().zzcG;
        int length2 = zzedVarArr.length;
        for (int i2 = 0; i2 < 12; i2++) {
            zzedVarArr[i2].zza(bArrArray, bArr3);
        }
        if (str != null && str.length() > 0) {
            if (str.length() > 32) {
                str = str.substring(0, 32);
            }
            new zzfwr(str.getBytes(C.UTF8_NAME)).zza(bArr3);
        }
        return bArr3;
    }
}
