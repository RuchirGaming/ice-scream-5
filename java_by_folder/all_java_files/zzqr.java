package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzqr {
    private final byte[] zza;
    private final int zzb;
    private int zzc;
    private int zzd;

    public zzqr(byte[] bArr) {
        this.zza = bArr;
        this.zzb = bArr.length;
    }

    public final boolean zza() {
        byte b = this.zza[this.zzc];
        int i = this.zzd;
        zzc(1);
        return 1 == (((b & 255) >> i) & 1);
    }

    public final int zzb(int i) {
        int i2 = this.zzc;
        int iMin = Math.min(i, 8 - this.zzd);
        int i3 = i2 + 1;
        int i4 = ((this.zza[i2] & 255) >> this.zzd) & (255 >> (8 - iMin));
        while (iMin < i) {
            i4 |= (this.zza[i3] & 255) << iMin;
            iMin += 8;
            i3++;
        }
        zzc(i);
        return ((-1) >>> (32 - i)) & i4;
    }

    public final void zzc(int i) {
        int i2;
        int i3 = i / 8;
        int i4 = this.zzc + i3;
        this.zzc = i4;
        int i5 = this.zzd + (i - (i3 * 8));
        this.zzd = i5;
        if (i5 > 7) {
            i4++;
            this.zzc = i4;
            i5 -= 8;
            this.zzd = i5;
        }
        boolean z = false;
        if (i4 >= 0 && (i4 < (i2 = this.zzb) || (i4 == i2 && i5 == 0))) {
            z = true;
        }
        zzafs.zzd(z);
    }

    public final int zzd() {
        return (this.zzc * 8) + this.zzd;
    }
}
