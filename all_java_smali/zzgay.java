package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
abstract class zzgay<T, B> {
    zzgay() {
    }

    abstract boolean zza(zzgaf zzgafVar);

    abstract void zzb(B b, int i, long j);

    abstract void zzc(B b, int i, int i2);

    abstract void zzd(B b, int i, long j);

    abstract void zze(B b, int i, zzfxj zzfxjVar);

    abstract void zzf(B b, int i, T t);

    abstract B zzg();

    abstract T zzh(B b);

    abstract void zzi(Object obj, T t);

    abstract T zzj(Object obj);

    abstract B zzk(Object obj);

    abstract void zzl(Object obj, B b);

    abstract void zzm(Object obj);

    final boolean zzn(B b, zzgaf zzgafVar) throws IOException {
        int iZzc = zzgafVar.zzc();
        int i = iZzc >>> 3;
        int i2 = iZzc & 7;
        if (i2 == 0) {
            zzb(b, i, zzgafVar.zzh());
            return true;
        }
        if (i2 == 1) {
            zzd(b, i, zzgafVar.zzj());
            return true;
        }
        if (i2 == 2) {
            zze(b, i, zzgafVar.zzq());
            return true;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw zzfyy.zzi();
            }
            zzc(b, i, zzgafVar.zzk());
            return true;
        }
        B bZzg = zzg();
        int i3 = 4 | (i << 3);
        while (zzgafVar.zzb() != Integer.MAX_VALUE && zzn(bZzg, zzgafVar)) {
        }
        if (i3 != zzgafVar.zzc()) {
            throw zzfyy.zzh();
        }
        zzh(bZzg);
        zzf(b, i, bZzg);
        return true;
    }

    abstract T zzo(T t, T t2);

    abstract int zzp(T t);

    abstract int zzq(T t);

    abstract void zzr(T t, zzfxu zzfxuVar) throws IOException;
}
