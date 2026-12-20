package com.google.android.gms.internal.ads;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzgaz {
    private static final zzgaz zza = new zzgaz(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzgaz() {
        this(0, new int[8], new Object[8], true);
    }

    private zzgaz(int i, int[] iArr, Object[] objArr, boolean z) {
        this.zze = -1;
        this.zzb = i;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z;
    }

    public static zzgaz zza() {
        return zza;
    }

    static zzgaz zzb() {
        return new zzgaz(0, new int[8], new Object[8], true);
    }

    static zzgaz zzc(zzgaz zzgazVar, zzgaz zzgazVar2) {
        int i = zzgazVar.zzb + zzgazVar2.zzb;
        int[] iArrCopyOf = Arrays.copyOf(zzgazVar.zzc, i);
        System.arraycopy(zzgazVar2.zzc, 0, iArrCopyOf, zzgazVar.zzb, zzgazVar2.zzb);
        Object[] objArrCopyOf = Arrays.copyOf(zzgazVar.zzd, i);
        System.arraycopy(zzgazVar2.zzd, 0, objArrCopyOf, zzgazVar.zzb, zzgazVar2.zzb);
        return new zzgaz(i, iArrCopyOf, objArrCopyOf, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzgaz)) {
            return false;
        }
        zzgaz zzgazVar = (zzgaz) obj;
        int i = this.zzb;
        if (i == zzgazVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzgazVar.zzc;
            for (int i2 = 0; i2 < i; i2++) {
                if (iArr[i2] == iArr2[i2]) {
                }
            }
            Object[] objArr = this.zzd;
            Object[] objArr2 = zzgazVar.zzd;
            int i3 = this.zzb;
            for (int i4 = 0; i4 < i3; i4++) {
                if (objArr[i4].equals(objArr2[i4])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i = this.zzb;
        int i2 = (i + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
        int[] iArr = this.zzc;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = (i2 + i3) * 31;
        Object[] objArr = this.zzd;
        int i6 = this.zzb;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }

    public final void zzd() {
        this.zzf = false;
    }

    public final int zze() {
        int i = this.zze;
        if (i != -1) {
            return i;
        }
        int iZzw = 0;
        for (int i2 = 0; i2 < this.zzb; i2++) {
            int i3 = this.zzc[i2];
            zzfxj zzfxjVar = (zzfxj) this.zzd[i2];
            int iZzw2 = zzfxt.zzw(8);
            int iZzc = zzfxjVar.zzc();
            iZzw += iZzw2 + iZzw2 + zzfxt.zzw(16) + zzfxt.zzw(i3 >>> 3) + zzfxt.zzw(24) + zzfxt.zzw(iZzc) + iZzc;
        }
        this.zze = iZzw;
        return iZzw;
    }

    public final int zzf() {
        int iZzw;
        int iZzx;
        int iZzw2;
        int i = this.zze;
        if (i != -1) {
            return i;
        }
        int iZzw3 = 0;
        for (int i2 = 0; i2 < this.zzb; i2++) {
            int i3 = this.zzc[i2];
            int i4 = i3 >>> 3;
            int i5 = i3 & 7;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 == 2) {
                        zzfxj zzfxjVar = (zzfxj) this.zzd[i2];
                        int iZzw4 = zzfxt.zzw(i4 << 3);
                        int iZzc = zzfxjVar.zzc();
                        iZzw3 += iZzw4 + zzfxt.zzw(iZzc) + iZzc;
                    } else if (i5 == 3) {
                        int iZzu = zzfxt.zzu(i4);
                        iZzw = iZzu + iZzu;
                        iZzx = ((zzgaz) this.zzd[i2]).zzf();
                    } else {
                        if (i5 != 5) {
                            throw new IllegalStateException(zzfyy.zzi());
                        }
                        ((Integer) this.zzd[i2]).intValue();
                        iZzw2 = zzfxt.zzw(i4 << 3) + 4;
                    }
                } else {
                    ((Long) this.zzd[i2]).longValue();
                    iZzw2 = zzfxt.zzw(i4 << 3) + 8;
                }
                iZzw3 += iZzw2;
            } else {
                long jLongValue = ((Long) this.zzd[i2]).longValue();
                iZzw = zzfxt.zzw(i4 << 3);
                iZzx = zzfxt.zzx(jLongValue);
            }
            iZzw2 = iZzw + iZzx;
            iZzw3 += iZzw2;
        }
        this.zze = iZzw3;
        return iZzw3;
    }

    final void zzg(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.zzb; i2++) {
            zzfzw.zzb(sb, i, String.valueOf(this.zzc[i2] >>> 3), this.zzd[i2]);
        }
    }

    final void zzh(int i, Object obj) {
        if (!this.zzf) {
            throw new UnsupportedOperationException();
        }
        int i2 = this.zzb;
        int[] iArr = this.zzc;
        if (i2 == iArr.length) {
            int i3 = i2 + (i2 < 4 ? 8 : i2 >> 1);
            this.zzc = Arrays.copyOf(iArr, i3);
            this.zzd = Arrays.copyOf(this.zzd, i3);
        }
        int[] iArr2 = this.zzc;
        int i4 = this.zzb;
        iArr2[i4] = i;
        this.zzd[i4] = obj;
        this.zzb = i4 + 1;
    }

    public final void zzi(zzfxu zzfxuVar) throws IOException {
        if (this.zzb != 0) {
            for (int i = 0; i < this.zzb; i++) {
                int i2 = this.zzc[i];
                Object obj = this.zzd[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                if (i4 == 0) {
                    zzfxuVar.zzc(i3, ((Long) obj).longValue());
                } else if (i4 == 1) {
                    zzfxuVar.zzj(i3, ((Long) obj).longValue());
                } else if (i4 == 2) {
                    zzfxuVar.zzn(i3, (zzfxj) obj);
                } else if (i4 == 3) {
                    zzfxuVar.zzt(i3);
                    ((zzgaz) obj).zzi(zzfxuVar);
                    zzfxuVar.zzu(i3);
                } else {
                    if (i4 != 5) {
                        throw new RuntimeException(zzfyy.zzi());
                    }
                    zzfxuVar.zzk(i3, ((Integer) obj).intValue());
                }
            }
        }
    }
}
