package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.audio.OpusUtil;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.util.MimeTypes;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzlx {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = {1, 2, 3, 6};
    private static final int[] zzc = {OpusUtil.SAMPLE_RATE, 44100, 32000};
    private static final int[] zzd = {24000, 22050, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND};
    private static final int[] zze = {2, 1, 2, 3, 3, 4, 4, 5};
    private static final int[] zzf = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, PsExtractor.AUDIO_STREAM, 224, 256, 320, 384, 448, 512, 576, 640};
    private static final int[] zzg = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    public static zzjq zza(zzahd zzahdVar, String str, String str2, zzor zzorVar) {
        int i = zzc[(zzahdVar.zzn() & PsExtractor.AUDIO_STREAM) >> 6];
        int iZzn = zzahdVar.zzn();
        int i2 = zze[(iZzn & 56) >> 3];
        if ((iZzn & 4) != 0) {
            i2++;
        }
        zzjp zzjpVar = new zzjp();
        zzjpVar.zza(str);
        zzjpVar.zzj(MimeTypes.AUDIO_AC3);
        zzjpVar.zzw(i2);
        zzjpVar.zzx(i);
        zzjpVar.zzm(zzorVar);
        zzjpVar.zzd(str2);
        return zzjpVar.zzD();
    }

    public static zzjq zzb(zzahd zzahdVar, String str, String str2, zzor zzorVar) {
        zzahdVar.zzk(2);
        int i = zzc[(zzahdVar.zzn() & PsExtractor.AUDIO_STREAM) >> 6];
        int iZzn = zzahdVar.zzn();
        int i2 = zze[(iZzn & 14) >> 1];
        if ((iZzn & 1) != 0) {
            i2++;
        }
        if (((zzahdVar.zzn() & 30) >> 1) > 0 && (2 & zzahdVar.zzn()) != 0) {
            i2 += 2;
        }
        String str3 = (zzahdVar.zzd() <= 0 || (zzahdVar.zzn() & 1) == 0) ? MimeTypes.AUDIO_E_AC3 : MimeTypes.AUDIO_E_AC3_JOC;
        zzjp zzjpVar = new zzjp();
        zzjpVar.zza(str);
        zzjpVar.zzj(str3);
        zzjpVar.zzw(i2);
        zzjpVar.zzx(i);
        zzjpVar.zzm(zzorVar);
        zzjpVar.zzd(str2);
        return zzjpVar.zzD();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0179  */
    public static zzlw zzc(zzahc zzahcVar) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int iZzh;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int iZzc = zzahcVar.zzc();
        zzahcVar.zzf(40);
        int iZzh2 = zzahcVar.zzh(5);
        zzahcVar.zzd(iZzc);
        int i11 = -1;
        if (iZzh2 > 10) {
            zzahcVar.zzf(16);
            int iZzh3 = zzahcVar.zzh(2);
            if (iZzh3 == 0) {
                i11 = 0;
            } else if (iZzh3 == 1) {
                i11 = 1;
            } else if (iZzh3 == 2) {
                i11 = 2;
            }
            zzahcVar.zzf(3);
            int iZzh4 = zzahcVar.zzh(11) + 1;
            int i12 = iZzh4 + iZzh4;
            int iZzh5 = zzahcVar.zzh(2);
            if (iZzh5 == 3) {
                i7 = zzd[zzahcVar.zzh(2)];
                iZzh = 3;
                i6 = 6;
            } else {
                iZzh = zzahcVar.zzh(2);
                i6 = zzb[iZzh];
                i7 = zzc[iZzh5];
            }
            int i13 = i6 * 256;
            int iZzh6 = zzahcVar.zzh(3);
            boolean zZzg = zzahcVar.zzg();
            int i14 = zze[iZzh6] + (zZzg ? 1 : 0);
            zzahcVar.zzf(10);
            if (zzahcVar.zzg()) {
                zzahcVar.zzf(8);
            }
            if (iZzh6 == 0) {
                zzahcVar.zzf(5);
                if (zzahcVar.zzg()) {
                    zzahcVar.zzf(8);
                }
                i8 = 0;
                iZzh6 = 0;
            } else {
                i8 = iZzh6;
            }
            if (i11 == 1) {
                if (zzahcVar.zzg()) {
                    zzahcVar.zzf(16);
                }
                i9 = 1;
            } else {
                i9 = i11;
            }
            if (zzahcVar.zzg()) {
                if (i8 > 2) {
                    zzahcVar.zzf(2);
                }
                if ((i8 & 1) != 0 && i8 > 2) {
                    zzahcVar.zzf(6);
                }
                if ((i8 & 4) != 0) {
                    zzahcVar.zzf(6);
                }
                if (zZzg && zzahcVar.zzg()) {
                    zzahcVar.zzf(5);
                }
                if (i9 == 0) {
                    if (zzahcVar.zzg()) {
                        zzahcVar.zzf(6);
                    }
                    if (i8 == 0 && zzahcVar.zzg()) {
                        zzahcVar.zzf(6);
                    }
                    if (zzahcVar.zzg()) {
                        zzahcVar.zzf(6);
                    }
                    int iZzh7 = zzahcVar.zzh(2);
                    if (iZzh7 == 1) {
                        zzahcVar.zzf(5);
                    } else if (iZzh7 == 2) {
                        zzahcVar.zzf(12);
                    } else if (iZzh7 == 3) {
                        int iZzh8 = zzahcVar.zzh(5);
                        if (zzahcVar.zzg()) {
                            zzahcVar.zzf(5);
                            if (zzahcVar.zzg()) {
                                zzahcVar.zzf(4);
                            }
                            if (zzahcVar.zzg()) {
                                zzahcVar.zzf(4);
                            }
                            if (zzahcVar.zzg()) {
                                zzahcVar.zzf(4);
                            }
                            if (zzahcVar.zzg()) {
                                zzahcVar.zzf(4);
                            }
                            if (zzahcVar.zzg()) {
                                zzahcVar.zzf(4);
                            }
                            if (zzahcVar.zzg()) {
                                zzahcVar.zzf(4);
                            }
                            if (zzahcVar.zzg()) {
                                zzahcVar.zzf(4);
                            }
                            if (zzahcVar.zzg()) {
                                if (zzahcVar.zzg()) {
                                    zzahcVar.zzf(4);
                                }
                                if (zzahcVar.zzg()) {
                                    zzahcVar.zzf(4);
                                }
                            }
                        }
                        if (zzahcVar.zzg()) {
                            zzahcVar.zzf(5);
                            if (zzahcVar.zzg()) {
                                zzahcVar.zzf(7);
                                if (zzahcVar.zzg()) {
                                    zzahcVar.zzf(8);
                                }
                            }
                        }
                        zzahcVar.zzf((iZzh8 + 2) * 8);
                        zzahcVar.zzj();
                    }
                    if (i8 < 2) {
                        if (zzahcVar.zzg()) {
                            zzahcVar.zzf(14);
                        }
                        if (iZzh6 == 0 && zzahcVar.zzg()) {
                            zzahcVar.zzf(14);
                        }
                    }
                    if (!zzahcVar.zzg()) {
                        i9 = 0;
                    } else if (iZzh == 0) {
                        zzahcVar.zzf(5);
                        i9 = 0;
                        iZzh = 0;
                    } else {
                        for (int i15 = 0; i15 < i6; i15++) {
                            if (zzahcVar.zzg()) {
                                zzahcVar.zzf(5);
                            }
                        }
                        i9 = 0;
                    }
                }
            }
            if (zzahcVar.zzg()) {
                zzahcVar.zzf(5);
                if (i8 == 2) {
                    zzahcVar.zzf(4);
                    i8 = 2;
                }
                if (i8 >= 6) {
                    zzahcVar.zzf(2);
                }
                if (zzahcVar.zzg()) {
                    i10 = 8;
                    zzahcVar.zzf(8);
                } else {
                    i10 = 8;
                }
                if (i8 == 0 && zzahcVar.zzg()) {
                    zzahcVar.zzf(i10);
                }
                if (iZzh5 < 3) {
                    zzahcVar.zze();
                }
            }
            if (i9 == 0 && iZzh != 3) {
                zzahcVar.zze();
            }
            if (i9 == 2 && (iZzh == 3 || zzahcVar.zzg())) {
                zzahcVar.zzf(6);
            }
            str = (zzahcVar.zzg() && zzahcVar.zzh(6) == 1 && zzahcVar.zzh(8) == 1) ? MimeTypes.AUDIO_E_AC3_JOC : MimeTypes.AUDIO_E_AC3;
            i4 = i11;
            i = i12;
            i5 = i13;
            i2 = i7;
            i3 = i14;
        } else {
            zzahcVar.zzf(32);
            int iZzh9 = zzahcVar.zzh(2);
            String str2 = iZzh9 == 3 ? null : MimeTypes.AUDIO_AC3;
            int iZze = zze(iZzh9, zzahcVar.zzh(6));
            zzahcVar.zzf(8);
            int iZzh10 = zzahcVar.zzh(3);
            if ((iZzh10 & 1) != 0 && iZzh10 != 1) {
                zzahcVar.zzf(2);
            }
            if ((iZzh10 & 4) != 0) {
                zzahcVar.zzf(2);
            }
            if (iZzh10 == 2) {
                zzahcVar.zzf(2);
            }
            str = str2;
            i = iZze;
            i2 = iZzh9 < 3 ? zzc[iZzh9] : -1;
            i3 = zze[iZzh10] + (zzahcVar.zzg() ? 1 : 0);
            i4 = -1;
            i5 = 1536;
        }
        return new zzlw(str, i4, i3, i2, i, i5, null);
    }

    public static int zzd(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) <= 10) {
            byte b = bArr[4];
            return zze((b & 192) >> 6, b & 63);
        }
        int i = ((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1;
        return i + i;
    }

    private static int zze(int i, int i2) {
        int i3 = i2 / 2;
        if (i < 0 || i >= 3 || i2 < 0 || i3 >= 19) {
            return -1;
        }
        int i4 = zzc[i];
        if (i4 == 44100) {
            int i5 = zzg[i3] + (i2 & 1);
            return i5 + i5;
        }
        int i6 = zzf[i3];
        return i4 == 32000 ? i6 * 6 : i6 * 4;
    }
}
