package com.google.android.gms.internal.ads;

import android.util.Log;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzagv {
    public static final byte[] zza = {0, 0, 0, 1};
    public static final float[] zzb = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    private static final Object zzc = new Object();
    private static int[] zzd = new int[10];

    public static int zza(byte[] bArr, int i) {
        int i2;
        synchronized (zzc) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i) {
                while (true) {
                    if (i3 >= i - 2) {
                        i3 = i;
                        break;
                    }
                    try {
                        if (bArr[i3] == 0 && bArr[i3 + 1] == 0 && bArr[i3 + 2] == 3) {
                            break;
                        }
                        i3++;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i3 < i) {
                    if (zzd.length <= i4) {
                        int[] iArr = zzd;
                        int length = zzd.length;
                        zzd = Arrays.copyOf(iArr, length + length);
                    }
                    zzd[i4] = i3;
                    i3 += 3;
                    i4++;
                }
            }
            i2 = i - i4;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < i4; i7++) {
                int i8 = zzd[i7] - i5;
                System.arraycopy(bArr, i5, bArr, i6, i8);
                int i9 = i6 + i8;
                int i10 = i9 + 1;
                bArr[i9] = 0;
                i6 = i10 + 1;
                bArr[i10] = 0;
                i5 += i8 + 3;
            }
            System.arraycopy(bArr, i5, bArr, i6, i2 - i6);
        }
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:26:0x005e  */
    /* JADX WARN: Code duplicated, block: B:29:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0071  */
    /* JADX WARN: Code duplicated, block: B:31:0x0074  */
    /* JADX WARN: Code duplicated, block: B:34:0x0079  */
    /* JADX WARN: Code duplicated, block: B:36:0x007f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0082  */
    /* JADX WARN: Code duplicated, block: B:39:0x0085  */
    /* JADX WARN: Code duplicated, block: B:42:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0090  */
    /* JADX WARN: Code duplicated, block: B:45:0x009e  */
    /* JADX WARN: Code duplicated, block: B:61:0x0103  */
    /* JADX WARN: Code duplicated, block: B:64:0x0113  */
    /* JADX WARN: Code duplicated, block: B:67:0x0126 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x0128  */
    /* JADX WARN: Code duplicated, block: B:69:0x012a  */
    /* JADX WARN: Code duplicated, block: B:71:0x012d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0189  */
    /* JADX WARN: Code duplicated, block: B:93:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x00a0 A[SYNTHETIC] */
    public static zzagu zzb(byte[] bArr, int i, int i2) {
        int iZzf;
        int i3;
        boolean zZzd;
        int i4;
        int i5;
        int i6;
        int i7;
        int iZzg;
        int i8;
        int iZzf2;
        boolean z;
        boolean zZzd2;
        int i9;
        int i10;
        int i11;
        float f;
        int i12;
        zzahe zzaheVar = new zzahe(bArr, i, i2);
        zzaheVar.zzc(8);
        int iZze = zzaheVar.zze(8);
        int iZze2 = zzaheVar.zze(8);
        int iZze3 = zzaheVar.zze(8);
        int iZzf3 = zzaheVar.zzf();
        int i13 = 1;
        if (iZze == 100 || iZze == 110 || iZze == 122 || iZze == 244 || iZze == 44 || iZze == 83 || iZze == 86 || iZze == 118 || iZze == 128) {
            iZzf = zzaheVar.zzf();
            if (iZzf == 3) {
                zZzd = zzaheVar.zzd();
                i3 = 3;
            } else {
                i3 = iZzf;
                zZzd = false;
            }
            zzaheVar.zzf();
            zzaheVar.zzf();
            zzaheVar.zzb();
            if (zzaheVar.zzd()) {
                if (i3 != 3) {
                    i4 = 8;
                } else {
                    i4 = 12;
                }
                for (i5 = 0; i5 < i4; i5++) {
                    if (!zzaheVar.zzd()) {
                        if (i5 < 6) {
                            i6 = 16;
                        } else {
                            i6 = 64;
                        }
                        iZzg = 8;
                        i8 = 8;
                        for (i7 = 0; i7 < i6; i7++) {
                            if (iZzg != 0) {
                                iZzg = ((i8 + zzaheVar.zzg()) + 256) % 256;
                            }
                            if (iZzg != 0) {
                                i8 = iZzg;
                            }
                        }
                    }
                }
            }
        } else if (iZze == 138) {
            iZze = TsExtractor.TS_STREAM_TYPE_DTS;
            iZzf = zzaheVar.zzf();
            if (iZzf == 3) {
                zZzd = zzaheVar.zzd();
                i3 = 3;
            } else {
                i3 = iZzf;
                zZzd = false;
            }
            zzaheVar.zzf();
            zzaheVar.zzf();
            zzaheVar.zzb();
            if (zzaheVar.zzd()) {
                if (i3 != 3) {
                    i4 = 8;
                } else {
                    i4 = 12;
                }
                while (i5 < i4) {
                    if (!zzaheVar.zzd()) {
                        if (i5 < 6) {
                            i6 = 16;
                        } else {
                            i6 = 64;
                        }
                        iZzg = 8;
                        i8 = 8;
                        while (i7 < i6) {
                            if (iZzg != 0) {
                                iZzg = ((i8 + zzaheVar.zzg()) + 256) % 256;
                            }
                            if (iZzg != 0) {
                                i8 = iZzg;
                            }
                        }
                    }
                }
            }
        } else {
            iZzf = 1;
            zZzd = false;
        }
        int iZzf4 = zzaheVar.zzf() + 4;
        int iZzf5 = zzaheVar.zzf();
        if (iZzf5 != 0) {
            if (iZzf5 == 1) {
                boolean zZzd3 = zzaheVar.zzd();
                zzaheVar.zzg();
                zzaheVar.zzg();
                long jZzf = zzaheVar.zzf();
                iZze = iZze;
                for (int i14 = 0; i14 < jZzf; i14++) {
                    zzaheVar.zzf();
                }
                z = zZzd3;
                iZzf5 = 1;
                iZzf2 = 0;
            } else {
                iZzf2 = 0;
            }
            zzaheVar.zzf();
            zzaheVar.zzb();
            int iZzf6 = zzaheVar.zzf() + 1;
            int iZzf7 = zzaheVar.zzf();
            zZzd2 = zzaheVar.zzd();
            i9 = 2 - (zZzd2 ? 1 : 0);
            int i15 = (iZzf7 + 1) * i9;
            if (!zZzd2) {
                zzaheVar.zzb();
            }
            zzaheVar.zzb();
            i10 = iZzf6 * 16;
            i11 = i15 * 16;
            if (zzaheVar.zzd()) {
                int iZzf8 = zzaheVar.zzf();
                int iZzf9 = zzaheVar.zzf();
                int iZzf10 = zzaheVar.zzf();
                int iZzf11 = zzaheVar.zzf();
                if (iZzf != 0) {
                    if (iZzf == 3) {
                        i12 = 1;
                    } else {
                        i12 = 2;
                    }
                    i9 *= iZzf == 1 ? 2 : 1;
                    i13 = i12;
                }
                i10 -= (iZzf8 + iZzf9) * i13;
                i11 -= (iZzf10 + iZzf11) * i9;
            }
            int i16 = i11;
            if (zzaheVar.zzd() || !zzaheVar.zzd()) {
                f = 1.0f;
            } else {
                int iZze4 = zzaheVar.zze(8);
                if (iZze4 == 255) {
                    int iZze5 = zzaheVar.zze(16);
                    int iZze6 = zzaheVar.zze(16);
                    if (iZze5 == 0 || iZze6 == 0) {
                        f = 1.0f;
                    } else {
                        f = iZze5 / iZze6;
                    }
                } else if (iZze4 < 17) {
                    f = zzb[iZze4];
                } else {
                    StringBuilder sb = new StringBuilder(46);
                    sb.append("Unexpected aspect_ratio_idc value: ");
                    sb.append(iZze4);
                    Log.w("NalUnitUtil", sb.toString());
                    f = 1.0f;
                }
            }
            return new zzagu(iZze, iZze2, iZze3, iZzf3, i10, i16, f, zZzd, zZzd2, iZzf4, iZzf5, iZzf2, z);
        }
        iZzf2 = zzaheVar.zzf() + 4;
        z = false;
        zzaheVar.zzf();
        zzaheVar.zzb();
        int iZzf12 = zzaheVar.zzf() + 1;
        int iZzf13 = zzaheVar.zzf();
        zZzd2 = zzaheVar.zzd();
        i9 = 2 - (zZzd2 ? 1 : 0);
        int i17 = (iZzf13 + 1) * i9;
        if (!zZzd2) {
            zzaheVar.zzb();
        }
        zzaheVar.zzb();
        i10 = iZzf12 * 16;
        i11 = i17 * 16;
        if (zzaheVar.zzd()) {
            int iZzf14 = zzaheVar.zzf();
            int iZzf15 = zzaheVar.zzf();
            int iZzf16 = zzaheVar.zzf();
            int iZzf17 = zzaheVar.zzf();
            if (iZzf != 0) {
                if (iZzf == 3) {
                    i12 = 1;
                } else {
                    i12 = 2;
                }
                i9 *= iZzf == 1 ? 2 : 1;
                i13 = i12;
            }
            i10 -= (iZzf14 + iZzf15) * i13;
            i11 -= (iZzf16 + iZzf17) * i9;
        }
        int i18 = i11;
        if (zzaheVar.zzd()) {
            f = 1.0f;
        } else {
            f = 1.0f;
        }
        return new zzagu(iZze, iZze2, iZze3, iZzf3, i10, i18, f, zZzd, zZzd2, iZzf4, iZzf5, iZzf2, z);
    }

    public static zzagt zzc(byte[] bArr, int i, int i2) {
        zzahe zzaheVar = new zzahe(bArr, 3, i2);
        zzaheVar.zzc(8);
        int iZzf = zzaheVar.zzf();
        int iZzf2 = zzaheVar.zzf();
        zzaheVar.zzb();
        return new zzagt(iZzf, iZzf2, zzaheVar.zzd());
    }

    public static int zzd(byte[] bArr, int i, int i2, boolean[] zArr) {
        int i3 = i2 - i;
        zzafs.zzd(i3 >= 0);
        if (i3 == 0) {
            return i2;
        }
        if (zArr[0]) {
            zze(zArr);
            return i - 3;
        }
        if (i3 > 1 && zArr[1] && bArr[i] == 1) {
            zze(zArr);
            return i - 2;
        }
        if (i3 > 2 && zArr[2] && bArr[i] == 0 && bArr[i + 1] == 1) {
            zze(zArr);
            return i - 1;
        }
        int i4 = i2 - 1;
        int i5 = i + 2;
        while (i5 < i4) {
            byte b = bArr[i5];
            if ((b & 254) == 0) {
                int i6 = i5 - 2;
                if (bArr[i6] == 0 && bArr[i5 - 1] == 0 && b == 1) {
                    zze(zArr);
                    return i6;
                }
                i5 = i6;
            }
            i5 += 3;
        }
        zArr[0] = i3 <= 2 ? !(i3 != 2 ? !(zArr[1] && bArr[i4] == 1) : !(zArr[2] && bArr[i2 + (-2)] == 0 && bArr[i4] == 1)) : bArr[i2 + (-3)] == 0 && bArr[i2 + (-2)] == 0 && bArr[i4] == 1;
        zArr[1] = i3 <= 1 ? zArr[2] && bArr[i4] == 0 : bArr[i2 + (-2)] == 0 && bArr[i4] == 0;
        zArr[2] = bArr[i4] == 0;
        return i2;
    }

    public static void zze(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }
}
