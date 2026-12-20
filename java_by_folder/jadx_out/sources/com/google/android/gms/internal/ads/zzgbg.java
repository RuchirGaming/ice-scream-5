package com.google.android.gms.internal.ads;

import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzgbg extends zzgbh {
    zzgbg(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.ads.zzgbh
    public final void zza(Object obj, long j, byte b) {
        if (zzgbi.zzb) {
            zzgbi.zzG(obj, j, b);
        } else {
            zzgbi.zzH(obj, j, b);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgbh
    public final boolean zzb(Object obj, long j) {
        return zzgbi.zzb ? zzgbi.zzy(obj, j) : zzgbi.zzz(obj, j);
    }

    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.ads.zzgbi.zzA(java.lang.Object, long, boolean):void */
    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.ads.zzgbi.zzB(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 'z' boolean)' in method call: com.google.android.gms.internal.ads.zzgbi.zzA(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 'z' boolean)' in method call: com.google.android.gms.internal.ads.zzgbi.zzB(java.lang.Object, long, boolean):void */
    @Override // com.google.android.gms.internal.ads.zzgbh
    public final void zzc(Object obj, long j, boolean z) {
        if (zzgbi.zzb) {
            zzgbi.zzA(obj, j, z);
        } else {
            zzgbi.zzB(obj, j, z);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgbh
    public final float zzd(Object obj, long j) {
        return Float.intBitsToFloat(zzm(obj, j));
    }

    @Override // com.google.android.gms.internal.ads.zzgbh
    public final void zze(Object obj, long j, float f) {
        zzn(obj, j, Float.floatToIntBits(f));
    }

    @Override // com.google.android.gms.internal.ads.zzgbh
    public final double zzf(Object obj, long j) {
        return Double.longBitsToDouble(zzo(obj, j));
    }

    @Override // com.google.android.gms.internal.ads.zzgbh
    public final void zzg(Object obj, long j, double d) {
        zzp(obj, j, Double.doubleToLongBits(d));
    }

    @Override // com.google.android.gms.internal.ads.zzgbh
    public final byte zzh(long j) {
        return Memory.peekByte(j);
    }

    @Override // com.google.android.gms.internal.ads.zzgbh
    public final void zzi(long j, byte[] bArr, long j2, long j3) {
        Memory.peekByteArray(j, bArr, (int) j2, (int) j3);
    }
}
