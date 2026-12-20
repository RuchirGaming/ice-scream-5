package com.google.android.gms.internal.ads;

import android.util.Log;
import android.util.Pair;
import androidx.core.internal.view.SupportMenu;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzamw {
    private static final int zza = zzarj.zzl("vide");
    private static final int zzb = zzarj.zzl("soun");
    private static final int zzc = zzarj.zzl("text");
    private static final int zzd = zzarj.zzl("sbtl");
    private static final int zze = zzarj.zzl("subt");
    private static final int zzf = zzarj.zzl("clcp");
    private static final int zzg = zzarj.zzl(C.CENC_TYPE_cenc);
    private static final int zzh = zzarj.zzl("meta");

    /* JADX WARN: Code duplicated, block: B:57:0x00d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00db  */
    /* JADX WARN: Code duplicated, block: B:61:0x00de  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f2  */
    public static zzanh zza(zzamn zzamnVar, zzamo zzamoVar, long j, zzalq zzalqVar, boolean z) throws zzajw {
        int i;
        long jZzp;
        int i2;
        zzanh zzanhVar;
        Pair pairCreate;
        zzamo zzamoVarZzc;
        zzams zzamsVar;
        int i3;
        String str;
        int i4;
        Pair pair;
        int i5;
        int i6;
        int i7;
        zzarc zzarcVar;
        int i8;
        int i9;
        int i10;
        boolean z2;
        byte[] bArrCopyOfRange;
        int iZzm;
        int iRound;
        int iZzu;
        int i11;
        String str2;
        int i12;
        int i13;
        zzarc zzarcVar2;
        int i14;
        int i15;
        String str3;
        zzams zzamsVar2;
        int iZzg;
        String str4;
        int i16;
        int i17;
        String str5;
        List listSingletonList;
        zzamn zzamnVarZzd = zzamnVar.zzd(zzamp.zzH);
        zzarc zzarcVar3 = zzamnVarZzd.zzc(zzamp.zzV).zza;
        zzarcVar3.zzi(16);
        int iZzr = zzarcVar3.zzr();
        int i18 = -1;
        if (iZzr == zzb) {
            i = 1;
        } else if (iZzr == zza) {
            i = 2;
        } else if (iZzr == zzc || iZzr == zzd || iZzr == zze || iZzr == zzf) {
            i = 3;
        } else {
            i = iZzr == zzh ? 4 : -1;
        }
        if (i == -1) {
            return null;
        }
        zzarc zzarcVar4 = zzamnVar.zzc(zzamp.zzR).zza;
        zzarcVar4.zzi(8);
        int iZze = zzamp.zze(zzarcVar4.zzr());
        zzarcVar4.zzj(iZze == 0 ? 8 : 16);
        int iZzr2 = zzarcVar4.zzr();
        zzarcVar4.zzj(4);
        int iZzg2 = zzarcVar4.zzg();
        int i19 = iZze == 0 ? 4 : 8;
        int i20 = 0;
        while (true) {
            if (i20 >= i19) {
                zzarcVar4.zzj(i19);
            } else {
                if (zzarcVar4.zza[iZzg2 + i20] != -1) {
                    jZzp = iZze == 0 ? zzarcVar4.zzp() : zzarcVar4.zzv();
                    if (jZzp != 0) {
                        break;
                    }
                    break;
                }
                i20++;
            }
            jZzp = -9223372036854775807L;
            break;
        }
        zzarcVar4.zzj(16);
        int iZzr3 = zzarcVar4.zzr();
        int iZzr4 = zzarcVar4.zzr();
        zzarcVar4.zzj(4);
        int iZzr5 = zzarcVar4.zzr();
        int iZzr6 = zzarcVar4.zzr();
        int i21 = 65536;
        if (iZzr3 != 0) {
            if (iZzr3 == 0) {
                i21 = iZzr5;
            } else if (iZzr4 == -65536) {
                if (iZzr5 == 65536) {
                    i21 = iZzr5;
                } else if (iZzr6 == 0) {
                    i2 = 270;
                }
                iZzr3 = 0;
                iZzr4 = SupportMenu.CATEGORY_MASK;
            } else {
                i21 = iZzr5;
                iZzr3 = 0;
            }
            if (iZzr3 != -65536 && iZzr4 == 0 && i21 == 0 && iZzr6 == -65536) {
                i2 = 180;
            } else {
                i2 = 0;
            }
        } else {
            if (iZzr4 != 65536) {
                iZzr3 = 0;
            } else if (iZzr5 != -65536) {
                iZzr3 = 0;
                iZzr4 = 65536;
            } else if (iZzr6 == 0) {
                i2 = 90;
            } else {
                iZzr3 = 0;
                iZzr4 = 65536;
                iZzr5 = SupportMenu.CATEGORY_MASK;
            }
            if (iZzr3 == 0) {
                i21 = iZzr5;
            } else if (iZzr4 == -65536) {
                if (iZzr5 == 65536) {
                    i21 = iZzr5;
                } else if (iZzr6 == 0) {
                    i2 = 270;
                }
                iZzr3 = 0;
                iZzr4 = SupportMenu.CATEGORY_MASK;
            } else {
                i21 = iZzr5;
                iZzr3 = 0;
            }
            if (iZzr3 != -65536) {
                i2 = 0;
            } else {
                i2 = 0;
            }
        }
        zzamv zzamvVar = new zzamv(iZzr2, jZzp, i2);
        long j2 = j == C.TIME_UNSET ? zzamvVar.zzb : j;
        zzarc zzarcVar5 = zzamoVar.zza;
        zzarcVar5.zzi(8);
        zzarcVar5.zzj(zzamp.zze(zzarcVar5.zzr()) == 0 ? 8 : 16);
        long jZzp2 = zzarcVar5.zzp();
        long jZzj = j2 == C.TIME_UNSET ? -9223372036854775807L : zzarj.zzj(j2, 1000000L, jZzp2);
        zzamn zzamnVarZzd2 = zzamnVarZzd.zzd(zzamp.zzI).zzd(zzamp.zzJ);
        zzarc zzarcVar6 = zzamnVarZzd.zzc(zzamp.zzU).zza;
        zzarcVar6.zzi(8);
        int iZze2 = zzamp.zze(zzarcVar6.zzr());
        zzarcVar6.zzj(iZze2 == 0 ? 8 : 16);
        long jZzp3 = zzarcVar6.zzp();
        zzarcVar6.zzj(iZze2 == 0 ? 4 : 8);
        int iZzm2 = zzarcVar6.zzm();
        StringBuilder sb = new StringBuilder(3);
        sb.append((char) (((iZzm2 >> 10) & 31) + 96));
        sb.append((char) (((iZzm2 >> 5) & 31) + 96));
        sb.append((char) ((iZzm2 & 31) + 96));
        Pair pairCreate2 = Pair.create(Long.valueOf(jZzp3), sb.toString());
        zzarc zzarcVar7 = zzamnVarZzd2.zzc(zzamp.zzW).zza;
        int i22 = zzamvVar.zza;
        int i23 = zzamvVar.zzc;
        String str6 = (String) pairCreate2.second;
        zzarcVar7.zzi(12);
        int iZzr7 = zzarcVar7.zzr();
        zzams zzamsVar3 = new zzams(iZzr7);
        int i24 = 0;
        while (i24 < iZzr7) {
            int iZzg3 = zzarcVar7.zzg();
            int iZzr8 = zzarcVar7.zzr();
            zzaqu.zzb(iZzr8 > 0, "childAtomSize should be positive");
            int iZzr9 = zzarcVar7.zzr();
            if (iZzr9 == zzamp.zze || iZzr9 == zzamp.zzf || iZzr9 == zzamp.zzac || iZzr9 == zzamp.zzan || iZzr9 == zzamp.zzg || iZzr9 == zzamp.zzh || iZzr9 == zzamp.zzi || iZzr9 == zzamp.zzaM || iZzr9 == zzamp.zzaN) {
                int i25 = i24;
                zzamsVar = zzamsVar3;
                i3 = iZzr7;
                str = str6;
                zzarc zzarcVar8 = zzarcVar7;
                i4 = i;
                pair = pairCreate2;
                zzamvVar = zzamvVar;
                zzarcVar8.zzi(iZzg3 + 16);
                zzarcVar8.zzj(16);
                int iZzm3 = zzarcVar8.zzm();
                int iZzm4 = zzarcVar8.zzm();
                zzarcVar8.zzj(50);
                int iZzg4 = zzarcVar8.zzg();
                if (iZzr9 == zzamp.zzac) {
                    i5 = i25;
                    i6 = iZzr8;
                    iZzr9 = zze(zzarcVar8, iZzg3, i6, zzamsVar, i5);
                    zzarcVar8.zzi(iZzg4);
                } else {
                    i5 = i25;
                    i6 = iZzr8;
                }
                String str7 = null;
                boolean z3 = false;
                List<byte[]> listSingletonList2 = null;
                float fZzu = 1.0f;
                byte[] bArr = null;
                int i26 = -1;
                while (iZzg4 - iZzg3 < i6) {
                    zzarcVar8.zzi(iZzg4);
                    int iZzg5 = zzarcVar8.zzg();
                    int iZzr10 = zzarcVar8.zzr();
                    if (iZzr10 == 0) {
                        if (zzarcVar8.zzg() - iZzg3 == i6) {
                            break;
                        }
                        iZzr10 = 0;
                    }
                    zzaqu.zzb(iZzr10 > 0, "childAtomSize should be positive");
                    int iZzr11 = zzarcVar8.zzr();
                    int i27 = i6;
                    if (iZzr11 == zzamp.zzK) {
                        zzaqu.zzd(str7 == null);
                        zzarcVar8.zzi(iZzg5 + 8);
                        zzark zzarkVarZza = zzark.zza(zzarcVar8);
                        listSingletonList2 = zzarkVarZza.zza;
                        zzamsVar.zzc = zzarkVarZza.zzb;
                        if (!z3) {
                            fZzu = zzarkVarZza.zzc;
                        }
                        str7 = MimeTypes.VIDEO_H264;
                    } else if (iZzr11 == zzamp.zzL) {
                        zzaqu.zzd(str7 == null);
                        zzarcVar8.zzi(iZzg5 + 8);
                        zzarq zzarqVarZza = zzarq.zza(zzarcVar8);
                        listSingletonList2 = zzarqVarZza.zza;
                        zzamsVar.zzc = zzarqVarZza.zzb;
                        str7 = MimeTypes.VIDEO_H265;
                    } else if (iZzr11 == zzamp.zzaO) {
                        zzaqu.zzd(str7 == null);
                        str7 = iZzr9 == zzamp.zzaM ? MimeTypes.VIDEO_VP8 : MimeTypes.VIDEO_VP9;
                    } else {
                        if (iZzr11 == zzamp.zzj) {
                            zzaqu.zzd(str7 == null);
                            str7 = MimeTypes.VIDEO_H263;
                        } else if (iZzr11 == zzamp.zzM) {
                            zzaqu.zzd(str7 == null);
                            Pair<String, byte[]> pairZzd = zzd(zzarcVar8, iZzg5);
                            String str8 = (String) pairZzd.first;
                            listSingletonList2 = Collections.singletonList((byte[]) pairZzd.second);
                            i10 = iZzr9;
                            str7 = str8;
                        } else if (iZzr11 == zzamp.zzal) {
                            zzarcVar8.zzi(iZzg5 + 8);
                            fZzu = zzarcVar8.zzu() / zzarcVar8.zzu();
                            i10 = iZzr9;
                            z3 = true;
                        } else if (iZzr11 == zzamp.zzaK) {
                            int i28 = iZzg5 + 8;
                            while (true) {
                                if (i28 - iZzg5 >= iZzr10) {
                                    i10 = iZzr9;
                                    z2 = z3;
                                    bArrCopyOfRange = null;
                                    break;
                                }
                                zzarcVar8.zzi(i28);
                                int iZzr12 = zzarcVar8.zzr();
                                i10 = iZzr9;
                                z2 = z3;
                                if (zzarcVar8.zzr() == zzamp.zzaL) {
                                    bArrCopyOfRange = Arrays.copyOfRange(zzarcVar8.zza, i28, iZzr12 + i28);
                                    break;
                                }
                                i28 += iZzr12;
                                z3 = z2;
                                iZzr9 = i10;
                            }
                            z3 = z2;
                            bArr = bArrCopyOfRange;
                        } else {
                            i10 = iZzr9;
                            boolean z4 = z3;
                            if (iZzr11 == zzamp.zzaJ) {
                                int iZzl = zzarcVar8.zzl();
                                zzarcVar8.zzj(3);
                                if (iZzl == 0) {
                                    int iZzl2 = zzarcVar8.zzl();
                                    if (iZzl2 == 0) {
                                        z3 = z4;
                                        i26 = 0;
                                    } else if (iZzl2 == 1) {
                                        z3 = z4;
                                        i26 = 1;
                                    } else if (iZzl2 == 2) {
                                        z3 = z4;
                                        i26 = 2;
                                    } else if (iZzl2 == 3) {
                                        z3 = z4;
                                        i26 = 3;
                                    }
                                }
                            }
                            z3 = z4;
                        }
                        iZzg4 += iZzr10;
                        iZzr9 = i10;
                        i6 = i27;
                    }
                    i10 = iZzr9;
                    iZzg4 += iZzr10;
                    iZzr9 = i10;
                    i6 = i27;
                }
                int i29 = i6;
                if (str7 != null) {
                    i9 = i29;
                    i7 = i5;
                    zzarcVar = zzarcVar8;
                    i8 = iZzg3;
                    zzamsVar.zzb = zzajt.zza(Integer.toString(i22), str7, null, -1, -1, iZzm3, iZzm4, -1.0f, listSingletonList2, i23, fZzu, bArr, i26, null, zzalqVar);
                } else {
                    i7 = i5;
                    zzarcVar = zzarcVar8;
                    i8 = iZzg3;
                    i9 = i29;
                }
                zzarc zzarcVar9 = zzarcVar;
                zzarcVar9.zzi(i8 + i9);
                i24 = i7 + 1;
                zzamsVar3 = zzamsVar;
                zzarcVar7 = zzarcVar9;
                zzamvVar = zzamvVar;
                iZzr7 = i3;
                i = i4;
                str6 = str;
                pairCreate2 = pair;
                i18 = -1;
            } else {
                if (iZzr9 == zzamp.zzl || iZzr9 == zzamp.zzad || iZzr9 == zzamp.zzq || iZzr9 == zzamp.zzs || iZzr9 == zzamp.zzu || iZzr9 == zzamp.zzx || iZzr9 == zzamp.zzv || iZzr9 == zzamp.zzw || iZzr9 == zzamp.zzaA || iZzr9 == zzamp.zzaB || iZzr9 == zzamp.zzo || iZzr9 == zzamp.zzp || iZzr9 == zzamp.zzm || iZzr9 == zzamp.zzaQ) {
                    int i30 = i24;
                    zzams zzamsVar4 = zzamsVar3;
                    i3 = iZzr7;
                    String str9 = str6;
                    zzarc zzarcVar10 = zzarcVar7;
                    i4 = i;
                    Pair pair2 = pairCreate2;
                    int i31 = iZzr8;
                    int i32 = iZzg3;
                    zzarc zzarcVar11 = zzarcVar10;
                    zzarcVar11.zzi(i32 + 16);
                    if (z) {
                        iZzm = zzarcVar11.zzm();
                        zzarcVar11.zzj(6);
                    } else {
                        zzarcVar11.zzj(8);
                        iZzm = 0;
                    }
                    if (iZzm == 0 || iZzm == 1) {
                        int iZzm5 = zzarcVar11.zzm();
                        zzarcVar11.zzj(6);
                        int iZzt = zzarcVar11.zzt();
                        if (iZzm == 1) {
                            zzarcVar11.zzj(16);
                        }
                        iRound = iZzt;
                        iZzu = iZzm5;
                    } else if (iZzm == 2) {
                        zzarcVar11.zzj(16);
                        iRound = (int) Math.round(Double.longBitsToDouble(zzarcVar11.zzs()));
                        iZzu = zzarcVar11.zzu();
                        zzarcVar11.zzj(20);
                    } else {
                        pair = pair2;
                        zzarcVar = zzarcVar11;
                        i8 = i32;
                        zzamsVar = zzamsVar4;
                        i9 = i31;
                        i7 = i30;
                        str = str9;
                    }
                    int iZzg6 = zzarcVar11.zzg();
                    if (iZzr9 == zzamp.zzad) {
                        i11 = i30;
                        iZzr9 = zze(zzarcVar11, i32, i31, zzamsVar4, i11);
                        zzarcVar11.zzi(iZzg6);
                    } else {
                        i11 = i30;
                    }
                    if (iZzr9 == zzamp.zzq) {
                        str2 = MimeTypes.AUDIO_AC3;
                    } else if (iZzr9 == zzamp.zzs) {
                        str2 = MimeTypes.AUDIO_E_AC3;
                    } else if (iZzr9 == zzamp.zzu) {
                        str2 = MimeTypes.AUDIO_DTS;
                    } else if (iZzr9 == zzamp.zzv || iZzr9 == zzamp.zzw) {
                        str2 = MimeTypes.AUDIO_DTS_HD;
                    } else if (iZzr9 == zzamp.zzx) {
                        str2 = MimeTypes.AUDIO_DTS_EXPRESS;
                    } else if (iZzr9 == zzamp.zzaA) {
                        str2 = MimeTypes.AUDIO_AMR_NB;
                    } else if (iZzr9 == zzamp.zzaB) {
                        str2 = MimeTypes.AUDIO_AMR_WB;
                    } else if (iZzr9 == zzamp.zzo || iZzr9 == zzamp.zzp) {
                        str2 = MimeTypes.AUDIO_RAW;
                    } else if (iZzr9 == zzamp.zzm) {
                        str2 = MimeTypes.AUDIO_MPEG;
                    } else {
                        str2 = iZzr9 == zzamp.zzaQ ? MimeTypes.AUDIO_ALAC : null;
                    }
                    String str10 = str2;
                    int iIntValue = iZzu;
                    int i33 = iRound;
                    byte[] bArr2 = null;
                    while (iZzg6 - i32 < i31) {
                        zzarcVar11.zzi(iZzg6);
                        int iZzr13 = zzarcVar11.zzr();
                        zzaqu.zzb(iZzr13 > 0, "childAtomSize should be positive");
                        int iZzr14 = zzarcVar11.zzr();
                        if (iZzr14 == zzamp.zzM || (z && iZzr14 == zzamp.zzn)) {
                            i12 = iZzr13;
                            i13 = i11;
                            String str11 = str10;
                            zzarcVar2 = zzarcVar11;
                            i14 = i32;
                            i15 = i31;
                            str3 = str9;
                            zzamsVar2 = zzamsVar4;
                            if (iZzr14 != zzamp.zzM) {
                                iZzg = zzarcVar2.zzg();
                                while (true) {
                                    if (iZzg - iZzg6 >= i12) {
                                        iZzg = -1;
                                        break;
                                    }
                                    zzarcVar2.zzi(iZzg);
                                    int iZzr15 = zzarcVar2.zzr();
                                    zzaqu.zzb(iZzr15 > 0, "childAtomSize should be positive");
                                    if (zzarcVar2.zzr() == zzamp.zzM) {
                                        break;
                                    }
                                    iZzg += iZzr15;
                                }
                            } else {
                                iZzg = iZzg6;
                            }
                            if (iZzg != -1) {
                                Pair<String, byte[]> pairZzd2 = zzd(zzarcVar2, iZzg);
                                String str12 = (String) pairZzd2.first;
                                bArr2 = (byte[]) pairZzd2.second;
                                if (MimeTypes.AUDIO_AAC.equals(str12)) {
                                    Pair<Integer, Integer> pairZza = zzaqv.zza(bArr2);
                                    int iIntValue2 = ((Integer) pairZza.first).intValue();
                                    iIntValue = ((Integer) pairZza.second).intValue();
                                    str10 = str12;
                                    i33 = iIntValue2;
                                } else {
                                    str10 = str12;
                                }
                            } else {
                                str10 = str11;
                            }
                        } else {
                            if (iZzr14 == zzamp.zzr) {
                                zzarcVar11.zzi(iZzg6 + 8);
                                str4 = str9;
                                zzamsVar4.zzb = zzakf.zza(zzarcVar11, Integer.toString(i22), str4, zzalqVar);
                            } else {
                                str4 = str9;
                                if (iZzr14 == zzamp.zzt) {
                                    zzarcVar11.zzi(iZzg6 + 8);
                                    zzamsVar4.zzb = zzakf.zzb(zzarcVar11, Integer.toString(i22), str4, zzalqVar);
                                } else {
                                    if (iZzr14 == zzamp.zzy) {
                                        str3 = str4;
                                        i16 = iZzr13;
                                        i13 = i11;
                                        str5 = str10;
                                        i17 = iZzg6;
                                        zzarcVar2 = zzarcVar11;
                                        i14 = i32;
                                        i15 = i31;
                                        zzamsVar2 = zzamsVar4;
                                        zzamsVar2.zzb = zzajt.zzb(Integer.toString(i22), str10, null, -1, -1, iIntValue, i33, null, zzalqVar, 0, str3);
                                    } else {
                                        str3 = str4;
                                        i16 = iZzr13;
                                        i17 = iZzg6;
                                        i13 = i11;
                                        str5 = str10;
                                        zzarcVar2 = zzarcVar11;
                                        i14 = i32;
                                        i15 = i31;
                                        zzamsVar2 = zzamsVar4;
                                        if (iZzr14 == zzamp.zzaQ) {
                                            i12 = i16;
                                            byte[] bArr3 = new byte[i12];
                                            iZzg6 = i17;
                                            zzarcVar2.zzi(iZzg6);
                                            zzarcVar2.zzk(bArr3, 0, i12);
                                            bArr2 = bArr3;
                                        }
                                    }
                                    i12 = i16;
                                    iZzg6 = i17;
                                }
                                str10 = str5;
                            }
                            str3 = str4;
                            i12 = iZzr13;
                            i13 = i11;
                            str5 = str10;
                            zzarcVar2 = zzarcVar11;
                            i14 = i32;
                            i15 = i31;
                            zzamsVar2 = zzamsVar4;
                            str10 = str5;
                        }
                        iZzg6 += i12;
                        zzamsVar4 = zzamsVar2;
                        zzarcVar11 = zzarcVar2;
                        i31 = i15;
                        str9 = str3;
                        i11 = i13;
                        i32 = i14;
                        zzalqVar = zzalqVar;
                    }
                    int i34 = i11;
                    String str13 = str10;
                    zzarc zzarcVar12 = zzarcVar11;
                    int i35 = i32;
                    i9 = i31;
                    str = str9;
                    zzams zzamsVar5 = zzamsVar4;
                    if (zzamsVar5.zzb != null || str13 == null) {
                        pair = pair2;
                        zzamsVar = zzamsVar5;
                        zzamvVar = zzamvVar;
                        zzarcVar = zzarcVar12;
                        i7 = i34;
                        i8 = i35;
                    } else {
                        int i36 = true != MimeTypes.AUDIO_RAW.equals(str13) ? -1 : 2;
                        pair = pair2;
                        zzamsVar = zzamsVar5;
                        zzamvVar = zzamvVar;
                        zzamsVar.zzb = zzajt.zzc(Integer.toString(i22), str13, null, -1, -1, iIntValue, i33, i36, -1, -1, bArr2 == null ? null : Collections.singletonList(bArr2), zzalqVar, 0, str, null);
                        i7 = i34;
                        i8 = i35;
                        zzarcVar = zzarcVar12;
                    }
                } else if (iZzr9 == zzamp.zzam || iZzr9 == zzamp.zzaw || iZzr9 == zzamp.zzax || iZzr9 == zzamp.zzay || iZzr9 == zzamp.zzaz) {
                    zzarcVar7.zzi(iZzg3 + 16);
                    int i37 = zzamp.zzam;
                    String str14 = MimeTypes.APPLICATION_TTML;
                    long j3 = Long.MAX_VALUE;
                    if (iZzr9 == i37) {
                        listSingletonList = null;
                    } else if (iZzr9 == zzamp.zzaw) {
                        int i38 = iZzr8 - 16;
                        byte[] bArr4 = new byte[i38];
                        zzarcVar7.zzk(bArr4, 0, i38);
                        listSingletonList = Collections.singletonList(bArr4);
                        str14 = MimeTypes.APPLICATION_TX3G;
                    } else if (iZzr9 == zzamp.zzax) {
                        str14 = MimeTypes.APPLICATION_MP4VTT;
                        listSingletonList = null;
                    } else if (iZzr9 == zzamp.zzay) {
                        listSingletonList = null;
                        j3 = 0;
                    } else {
                        if (iZzr9 != zzamp.zzaz) {
                            throw new IllegalStateException();
                        }
                        zzamsVar3.zzd = 1;
                        str14 = MimeTypes.APPLICATION_MP4CEA608;
                        listSingletonList = null;
                    }
                    zzams zzamsVar6 = zzamsVar3;
                    i3 = iZzr7;
                    i4 = i;
                    zzamsVar6.zzb = zzajt.zzd(Integer.toString(i22), str14, null, -1, 0, str6, -1, zzalqVar, j3, listSingletonList);
                    pair = pairCreate2;
                    zzamsVar = zzamsVar6;
                    i9 = iZzr8;
                    i8 = iZzg3;
                    i7 = i24;
                    str = str6;
                    zzarcVar = zzarcVar7;
                } else {
                    if (iZzr9 == zzamp.zzaP) {
                        zzamsVar3.zzb = zzajt.zzf(Integer.toString(i22), MimeTypes.APPLICATION_CAMERA_MOTION, null, i18, zzalqVar);
                    }
                    i9 = iZzr8;
                    i8 = iZzg3;
                    i7 = i24;
                    zzamsVar = zzamsVar3;
                    i3 = iZzr7;
                    str = str6;
                    zzarcVar = zzarcVar7;
                    i4 = i;
                    pair = pairCreate2;
                }
                zzarc zzarcVar13 = zzarcVar;
                zzarcVar13.zzi(i8 + i9);
                i24 = i7 + 1;
                zzamsVar3 = zzamsVar;
                zzarcVar7 = zzarcVar13;
                zzamvVar = zzamvVar;
                iZzr7 = i3;
                i = i4;
                str6 = str;
                pairCreate2 = pair;
                i18 = -1;
            }
            zzarc zzarcVar14 = zzarcVar;
            zzarcVar14.zzi(i8 + i9);
            i24 = i7 + 1;
            zzamsVar3 = zzamsVar;
            zzarcVar7 = zzarcVar14;
            zzamvVar = zzamvVar;
            iZzr7 = i3;
            i = i4;
            str6 = str;
            pairCreate2 = pair;
            i18 = -1;
        }
        zzams zzamsVar7 = zzamsVar3;
        int i39 = i;
        Pair pair3 = pairCreate2;
        zzamv zzamvVar2 = zzamvVar;
        zzamn zzamnVarZzd3 = zzamnVar.zzd(zzamp.zzS);
        if (zzamnVarZzd3 == null || (zzamoVarZzc = zzamnVarZzd3.zzc(zzamp.zzT)) == null) {
            zzanhVar = null;
            pairCreate = Pair.create(null, null);
        } else {
            zzarc zzarcVar15 = zzamoVarZzc.zza;
            zzarcVar15.zzi(8);
            int iZze3 = zzamp.zze(zzarcVar15.zzr());
            int iZzu2 = zzarcVar15.zzu();
            long[] jArr = new long[iZzu2];
            long[] jArr2 = new long[iZzu2];
            for (int i40 = 0; i40 < iZzu2; i40++) {
                jArr[i40] = iZze3 == 1 ? zzarcVar15.zzv() : zzarcVar15.zzp();
                jArr2[i40] = iZze3 == 1 ? zzarcVar15.zzs() : zzarcVar15.zzr();
                if (zzarcVar15.zzo() != 1) {
                    throw new IllegalArgumentException("Unsupported media rate.");
                }
                zzarcVar15.zzj(2);
            }
            pairCreate = Pair.create(jArr, jArr2);
            zzanhVar = null;
        }
        return zzamsVar7.zzb == null ? zzanhVar : new zzanh(zzamvVar2.zza, i39, ((Long) pair3.first).longValue(), jZzp2, jZzj, zzamsVar7.zzb, zzamsVar7.zzd, zzamsVar7.zza, zzamsVar7.zzc, (long[]) pairCreate.first, (long[]) pairCreate.second);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0238 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x023a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x023c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x023e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0244  */
    /* JADX WARN: Code duplicated, block: B:106:0x0248  */
    /* JADX WARN: Code duplicated, block: B:107:0x024f  */
    /* JADX WARN: Code duplicated, block: B:109:0x0258  */
    /* JADX WARN: Code duplicated, block: B:243:0x01a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x015c A[PHI: r8
      0x015c: PHI (r8v4 int) = (r8v3 int), (r8v3 int), (r8v3 int), (r8v25 int) binds: [B:36:0x00b3, B:38:0x00bf, B:39:0x00c1, B:56:0x015b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:59:0x0174 A[ADDED_TO_REGION, LOOP:10: B:59:0x0174->B:60:0x0176, LOOP_START, PHI: r14 r15 r22 r25
      0x0174: PHI (r14v3 int) = (r14v1 int), (r14v10 int) binds: [B:58:0x0172, B:60:0x0176] A[DONT_GENERATE, DONT_INLINE]
      0x0174: PHI (r15v3 int) = (r15v1 int), (r15v9 int) binds: [B:58:0x0172, B:60:0x0176] A[DONT_GENERATE, DONT_INLINE]
      0x0174: PHI (r22v2 int) = (r22v1 int), (r22v5 int) binds: [B:58:0x0172, B:60:0x0176] A[DONT_GENERATE, DONT_INLINE]
      0x0174: PHI (r25v2 long) = (r25v1 long), (r25v4 long) binds: [B:58:0x0172, B:60:0x0176] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:60:0x0176 A[LOOP:10: B:59:0x0174->B:60:0x0176, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x0194 A[ADDED_TO_REGION, LOOP:11: B:63:0x0194->B:65:0x0198, LOOP_START, PHI: r16 r21 r23
      0x0194: PHI (r16v6 int) = (r16v2 int), (r16v7 int) binds: [B:62:0x0192, B:65:0x0198] A[DONT_GENERATE, DONT_INLINE]
      0x0194: PHI (r21v3 int) = (r21v1 int), (r21v7 int) binds: [B:62:0x0192, B:65:0x0198] A[DONT_GENERATE, DONT_INLINE]
      0x0194: PHI (r23v8 int) = (r23v1 int), (r23v9 int) binds: [B:62:0x0192, B:65:0x0198] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x0196 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x0198 A[LOOP:11: B:63:0x0194->B:65:0x0198, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:71:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:72:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:79:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:81:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:86:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:91:0x021c  */
    /* JADX WARN: Code duplicated, block: B:92:0x021e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0224  */
    /* JADX WARN: Code duplicated, block: B:97:0x022a  */
    /* JADX WARN: Code duplicated, block: B:98:0x022c  */
    public static zzank zzb(zzanh zzanhVar, zzamn zzamnVar, zzaly zzalyVar) throws zzajw {
        zzamr zzamuVar;
        boolean z;
        int iZzu;
        int iZzu2;
        int iZzu3;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int i;
        int[] iArr2;
        long j;
        long j2;
        int i2;
        int i3;
        int iZzu4;
        int i4;
        int iZzr;
        int i5;
        boolean z2;
        int i6;
        int i7;
        int i8;
        int i9;
        int[] iArr3;
        long[] jArr3;
        long[] jArr4;
        int[] iArr4;
        boolean z3;
        int i10;
        int iZzb;
        int i11;
        int i12;
        int iZzu5;
        int iZzu6;
        int[] iArr5;
        long[] jArr5;
        int[] iArr6;
        int[] iArr7;
        int length;
        zzamo zzamoVarZzc = zzamnVar.zzc(zzamp.zzas);
        if (zzamoVarZzc != null) {
            zzamuVar = new zzamt(zzamoVarZzc);
        } else {
            zzamo zzamoVarZzc2 = zzamnVar.zzc(zzamp.zzat);
            if (zzamoVarZzc2 == null) {
                throw new zzajw("Track has no sample table size information");
            }
            zzamuVar = new zzamu(zzamoVarZzc2);
        }
        int iZza = zzamuVar.zza();
        if (iZza == 0) {
            return new zzank(new long[0], new int[0], 0, new long[0], new int[0]);
        }
        zzamo zzamoVarZzc3 = zzamnVar.zzc(zzamp.zzau);
        if (zzamoVarZzc3 == null) {
            zzamoVarZzc3 = zzamnVar.zzc(zzamp.zzav);
            z = true;
        } else {
            z = false;
        }
        zzarc zzarcVar = zzamoVarZzc3.zza;
        zzarc zzarcVar2 = zzamnVar.zzc(zzamp.zzar).zza;
        zzarc zzarcVar3 = zzamnVar.zzc(zzamp.zzao).zza;
        zzamo zzamoVarZzc4 = zzamnVar.zzc(zzamp.zzap);
        zzarc zzarcVar4 = zzamoVarZzc4 != null ? zzamoVarZzc4.zza : null;
        zzamo zzamoVarZzc5 = zzamnVar.zzc(zzamp.zzaq);
        zzarc zzarcVar5 = zzamoVarZzc5 != null ? zzamoVarZzc5.zza : null;
        zzamq zzamqVar = new zzamq(zzarcVar2, zzarcVar, z);
        zzarcVar3.zzi(12);
        int iZzu7 = zzarcVar3.zzu() - 1;
        int iZzu8 = zzarcVar3.zzu();
        int iZzu9 = zzarcVar3.zzu();
        if (zzarcVar5 != null) {
            zzarcVar5.zzi(12);
            iZzu = zzarcVar5.zzu();
        } else {
            iZzu = 0;
        }
        if (zzarcVar4 != null) {
            zzarcVar4.zzi(12);
            iZzu2 = zzarcVar4.zzu();
            if (iZzu2 > 0) {
                iZzu3 = zzarcVar4.zzu() - 1;
            } else {
                zzarcVar4 = null;
            }
            if (zzamuVar.zzc() || !MimeTypes.AUDIO_RAW.equals(zzanhVar.zzf.zzf) || iZzu7 != 0) {
                jArr = new long[iZza];
                iArr = new int[iZza];
                jArr2 = new long[iZza];
                i = iZzu2;
                iArr2 = new int[iZza];
                j = 0;
                j2 = 0;
                i2 = 0;
                i3 = 0;
                iZzu4 = 0;
                i4 = 0;
                iZzr = 0;
                while (i3 < iZza) {
                    while (i4 == 0) {
                        zzaqu.zzd(zzamqVar.zza());
                        j = zzamqVar.zzd;
                        i4 = zzamqVar.zzc;
                        iZzu8 = iZzu8;
                        iZzu9 = iZzu9;
                    }
                    int i13 = iZzu8;
                    i10 = iZzu9;
                    if (zzarcVar5 != null) {
                        while (iZzu4 == 0) {
                            if (iZzu > 0) {
                                iZzu4 = 0;
                                break;
                            }
                            iZzu4 = zzarcVar5.zzu();
                            iZzr = zzarcVar5.zzr();
                            iZzu--;
                        }
                        iZzu4--;
                    }
                    int i14 = iZzr;
                    jArr[i3] = j;
                    iZzb = zzamuVar.zzb();
                    iArr[i3] = iZzb;
                    if (iZzb > i2) {
                        i2 = iZzb;
                    }
                    jArr2[i3] = j2 + ((long) i14);
                    if (zzarcVar4 == null) {
                        i11 = 1;
                    } else {
                        i11 = 0;
                    }
                    iArr2[i3] = i11;
                    if (i3 == iZzu3) {
                        iArr2[i3] = 1;
                        i--;
                        if (i > 0) {
                            iZzu3 = zzarcVar4.zzu() - 1;
                        }
                    }
                    int[] iArr8 = iArr2;
                    j2 += (long) i10;
                    i12 = i13 - 1;
                    if (i12 == 0) {
                        iZzu5 = i10;
                        iZzu6 = i12;
                    } else if (iZzu7 > 0) {
                        iZzu6 = zzarcVar3.zzu();
                        iZzu5 = zzarcVar3.zzu();
                        iZzu7--;
                    } else {
                        iZzu5 = i10;
                        iZzu6 = 0;
                    }
                    int i15 = iZzu6;
                    int i16 = iZzu5;
                    j += (long) iArr[i3];
                    i4--;
                    i3++;
                    zzamuVar = zzamuVar;
                    jArr = jArr;
                    iArr2 = iArr8;
                    iZzu9 = i16;
                    iZzr = i14;
                    iZzu8 = i15;
                }
                long[] jArr6 = jArr;
                int[] iArr9 = iArr2;
                i5 = iZzu8;
                if (iZzu4 == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zzaqu.zza(z2);
                while (iZzu > 0) {
                    if (zzarcVar5.zzu() == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zzaqu.zza(z3);
                    zzarcVar5.zzr();
                    iZzu--;
                }
                if (i == 0) {
                    if (i5 == 0) {
                        i7 = i4;
                        i8 = i5;
                    } else if (i4 == 0) {
                        if (iZzu7 != 0) {
                            i8 = 0;
                            i7 = 0;
                        } else {
                            zzanhVar = zzanhVar;
                            i2 = i2;
                        }
                        i9 = i2;
                        iArr3 = iArr;
                        jArr3 = jArr2;
                        jArr4 = jArr6;
                        iArr4 = iArr9;
                    } else {
                        i8 = 0;
                        i7 = i4;
                    }
                    i6 = 0;
                } else {
                    zzanhVar = zzanhVar;
                    i2 = i2;
                    i6 = i;
                    i7 = i4;
                    i8 = i5;
                }
                int i17 = zzanhVar.zza;
                StringBuilder sb = new StringBuilder(215);
                sb.append("Inconsistent stbl box for track ");
                sb.append(i17);
                sb.append(": remainingSynchronizationSamples ");
                sb.append(i6);
                sb.append(", remainingSamplesAtTimestampDelta ");
                sb.append(i8);
                sb.append(", remainingSamplesInChunk ");
                sb.append(i7);
                sb.append(", remainingTimestampDeltaChanges ");
                sb.append(iZzu7);
                Log.w("AtomParsers", sb.toString());
                i9 = i2;
                iArr3 = iArr;
                jArr3 = jArr2;
                jArr4 = jArr6;
                iArr4 = iArr9;
            } else if (iZzu == 0 && iZzu2 == 0) {
                int i18 = zzamqVar.zza;
                long[] jArr7 = new long[i18];
                int[] iArr10 = new int[i18];
                while (zzamqVar.zza()) {
                    int i19 = zzamqVar.zzb;
                    jArr7[i19] = zzamqVar.zzd;
                    iArr10[i19] = zzamqVar.zzc;
                }
                int iZzb2 = zzamuVar.zzb();
                long j3 = iZzu9;
                int i20 = 8192 / iZzb2;
                int iZze = 0;
                for (int i21 = 0; i21 < i18; i21++) {
                    iZze += zzarj.zze(iArr10[i21], i20);
                }
                jArr4 = new long[iZze];
                int[] iArr11 = new int[iZze];
                jArr3 = new long[iZze];
                int[] iArr12 = new int[iZze];
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                int i25 = 0;
                while (i22 < i18) {
                    int i26 = iArr10[i22];
                    long j4 = jArr7[i22];
                    int i27 = i23;
                    int i28 = i24;
                    int i29 = i18;
                    int i30 = i28;
                    long[] jArr8 = jArr7;
                    int i31 = i26;
                    while (i31 > 0) {
                        int iMin = Math.min(i20, i31);
                        jArr4[i25] = j4;
                        int[] iArr13 = iArr10;
                        int i32 = iZzb2 * iMin;
                        iArr11[i25] = i32;
                        int iMax = Math.max(i27, i32);
                        jArr3[i25] = ((long) i30) * j3;
                        iArr12[i25] = 1;
                        j4 += (long) iArr11[i25];
                        i30 += iMin;
                        i31 -= iMin;
                        i25++;
                        iArr10 = iArr13;
                        i27 = iMax;
                    }
                    i22++;
                    i23 = i27;
                    jArr7 = jArr8;
                    i24 = i30;
                    i18 = i29;
                }
                zzanhVar = zzanhVar;
                iArr4 = iArr12;
                iArr3 = iArr11;
                i9 = i23;
                j2 = 0;
            } else {
                iZzu7 = 0;
                jArr = new long[iZza];
                iArr = new int[iZza];
                jArr2 = new long[iZza];
                i = iZzu2;
                iArr2 = new int[iZza];
                j = 0;
                j2 = 0;
                i2 = 0;
                i3 = 0;
                iZzu4 = 0;
                i4 = 0;
                iZzr = 0;
                while (i3 < iZza) {
                    while (i4 == 0) {
                        zzaqu.zzd(zzamqVar.zza());
                        j = zzamqVar.zzd;
                        i4 = zzamqVar.zzc;
                        iZzu8 = iZzu8;
                        iZzu9 = iZzu9;
                    }
                    int i110 = iZzu8;
                    i10 = iZzu9;
                    if (zzarcVar5 != null) {
                        while (iZzu4 == 0) {
                            if (iZzu > 0) {
                                iZzu4 = 0;
                                break;
                            }
                            iZzu4 = zzarcVar5.zzu();
                            iZzr = zzarcVar5.zzr();
                            iZzu--;
                        }
                        iZzu4--;
                    }
                    int i111 = iZzr;
                    jArr[i3] = j;
                    iZzb = zzamuVar.zzb();
                    iArr[i3] = iZzb;
                    if (iZzb > i2) {
                        i2 = iZzb;
                    }
                    jArr2[i3] = j2 + ((long) i111);
                    if (zzarcVar4 == null) {
                        i11 = 1;
                    } else {
                        i11 = 0;
                    }
                    iArr2[i3] = i11;
                    if (i3 == iZzu3) {
                        iArr2[i3] = 1;
                        i--;
                        if (i > 0) {
                            iZzu3 = zzarcVar4.zzu() - 1;
                        }
                    }
                    int[] iArr14 = iArr2;
                    j2 += (long) i10;
                    i12 = i110 - 1;
                    if (i12 == 0) {
                        iZzu5 = i10;
                        iZzu6 = i12;
                    } else if (iZzu7 > 0) {
                        iZzu6 = zzarcVar3.zzu();
                        iZzu5 = zzarcVar3.zzu();
                        iZzu7--;
                    } else {
                        iZzu5 = i10;
                        iZzu6 = 0;
                    }
                    int i112 = iZzu6;
                    int i113 = iZzu5;
                    j += (long) iArr[i3];
                    i4--;
                    i3++;
                    zzamuVar = zzamuVar;
                    jArr = jArr;
                    iArr2 = iArr14;
                    iZzu9 = i113;
                    iZzr = i111;
                    iZzu8 = i112;
                }
                long[] jArr9 = jArr;
                int[] iArr15 = iArr2;
                i5 = iZzu8;
                if (iZzu4 == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zzaqu.zza(z2);
                while (iZzu > 0) {
                    if (zzarcVar5.zzu() == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zzaqu.zza(z3);
                    zzarcVar5.zzr();
                    iZzu--;
                }
                if (i == 0) {
                    if (i5 == 0) {
                        i7 = i4;
                        i8 = i5;
                    } else if (i4 == 0) {
                        if (iZzu7 != 0) {
                            i8 = 0;
                            i7 = 0;
                        } else {
                            zzanhVar = zzanhVar;
                            i2 = i2;
                        }
                        i9 = i2;
                        iArr3 = iArr;
                        jArr3 = jArr2;
                        jArr4 = jArr9;
                        iArr4 = iArr15;
                    } else {
                        i8 = 0;
                        i7 = i4;
                    }
                    i6 = 0;
                } else {
                    zzanhVar = zzanhVar;
                    i2 = i2;
                    i6 = i;
                    i7 = i4;
                    i8 = i5;
                }
                int i114 = zzanhVar.zza;
                StringBuilder sb2 = new StringBuilder(215);
                sb2.append("Inconsistent stbl box for track ");
                sb2.append(i114);
                sb2.append(": remainingSynchronizationSamples ");
                sb2.append(i6);
                sb2.append(", remainingSamplesAtTimestampDelta ");
                sb2.append(i8);
                sb2.append(", remainingSamplesInChunk ");
                sb2.append(i7);
                sb2.append(", remainingTimestampDeltaChanges ");
                sb2.append(iZzu7);
                Log.w("AtomParsers", sb2.toString());
                i9 = i2;
                iArr3 = iArr;
                jArr3 = jArr2;
                jArr4 = jArr9;
                iArr4 = iArr15;
            }
            if (zzanhVar.zzi != null || zzalyVar.zzb()) {
                zzarj.zzk(jArr3, 1000000L, zzanhVar.zzc);
                return new zzank(jArr4, iArr3, i9, jArr3, iArr4);
            }
            long[] jArr10 = zzanhVar.zzi;
            if (jArr10.length == 1 && zzanhVar.zzb == 1 && (length = jArr3.length) >= 2) {
                long j5 = zzanhVar.zzj[0];
                long jZzj = j5 + zzarj.zzj(jArr10[0], zzanhVar.zzc, zzanhVar.zzd);
                long j6 = jArr3[0];
                if (j6 <= j5 && j5 < jArr3[1] && jArr3[length - 1] < jZzj && jZzj <= j2) {
                    long jZzj2 = zzarj.zzj(j5 - j6, zzanhVar.zzf.zzs, zzanhVar.zzc);
                    long jZzj3 = zzarj.zzj(j2 - jZzj, zzanhVar.zzf.zzs, zzanhVar.zzc);
                    if ((jZzj2 != 0 || jZzj3 != 0) && jZzj2 <= 2147483647L && jZzj3 <= 2147483647L) {
                        zzalyVar.zzb = (int) jZzj2;
                        zzalyVar.zzc = (int) jZzj3;
                        zzarj.zzk(jArr3, 1000000L, zzanhVar.zzc);
                        return new zzank(jArr4, iArr3, i9, jArr3, iArr4);
                    }
                }
            }
            long[] jArr11 = zzanhVar.zzi;
            if (jArr11.length == 1) {
                char c = 0;
                if (jArr11[0] == 0) {
                    int i33 = 0;
                    while (i33 < jArr3.length) {
                        jArr3[i33] = zzarj.zzj(jArr3[i33] - zzanhVar.zzj[c], 1000000L, zzanhVar.zzc);
                        i33++;
                        c = 0;
                    }
                    return new zzank(jArr4, iArr3, i9, jArr3, iArr4);
                }
            }
            boolean z4 = zzanhVar.zzb == 1;
            int i34 = 0;
            int i35 = 0;
            boolean z5 = false;
            int i36 = 0;
            while (true) {
                long[] jArr12 = zzanhVar.zzi;
                if (i36 >= jArr12.length) {
                    break;
                }
                int[] iArr16 = iArr3;
                int i37 = i9;
                long j7 = zzanhVar.zzj[i36];
                if (j7 != -1) {
                    long jZzj4 = zzarj.zzj(jArr12[i36], zzanhVar.zzc, zzanhVar.zzd);
                    int iZzi = zzarj.zzi(jArr3, j7, true, true);
                    int iZzi2 = zzarj.zzi(jArr3, j7 + jZzj4, z4, false);
                    i34 += iZzi2 - iZzi;
                    z5 = (i35 != iZzi) | z5;
                    i35 = iZzi2;
                }
                i36++;
                iArr3 = iArr16;
                jArr4 = jArr4;
                i9 = i37;
            }
            long[] jArr13 = jArr4;
            int[] iArr17 = iArr3;
            int i38 = i9;
            boolean z6 = (i34 != iZza) | z5;
            long[] jArr14 = z6 ? new long[i34] : jArr13;
            int[] iArr18 = z6 ? new int[i34] : iArr17;
            int i39 = true == z6 ? 0 : i38;
            int[] iArr19 = z6 ? new int[i34] : iArr4;
            long[] jArr15 = new long[i34];
            int i40 = i39;
            long j8 = 0;
            int i41 = 0;
            int i42 = 0;
            while (true) {
                long[] jArr16 = zzanhVar.zzi;
                if (i41 >= jArr16.length) {
                    break;
                }
                long j9 = j8;
                long j10 = zzanhVar.zzj[i41];
                long j11 = jArr16[i41];
                if (j10 != -1) {
                    int[] iArr20 = iArr19;
                    long jZzj5 = zzarj.zzj(j11, zzanhVar.zzc, zzanhVar.zzd);
                    int iZzi3 = zzarj.zzi(jArr3, j10, true, true);
                    int iZzi4 = zzarj.zzi(jArr3, jZzj5 + j10, z4, false);
                    if (z6) {
                        int i43 = iZzi4 - iZzi3;
                        System.arraycopy(jArr13, iZzi3, jArr14, i42, i43);
                        iArr5 = iArr17;
                        System.arraycopy(iArr5, iZzi3, iArr18, i42, i43);
                        iArr7 = iArr20;
                        System.arraycopy(iArr4, iZzi3, iArr7, i42, i43);
                    } else {
                        iArr5 = iArr17;
                        iArr7 = iArr20;
                    }
                    int i44 = i40;
                    while (iZzi3 < iZzi4) {
                        long[] jArr17 = jArr13;
                        int[] iArr21 = iArr7;
                        long j12 = j10;
                        jArr15[i42] = zzarj.zzj(j9, 1000000L, zzanhVar.zzd) + zzarj.zzj(jArr3[iZzi3] - j10, 1000000L, zzanhVar.zzc);
                        if (z6 && iArr18[i42] > i44) {
                            i44 = iArr5[iZzi3];
                        }
                        i42++;
                        iZzi3++;
                        j10 = j12;
                        iArr7 = iArr21;
                        jArr13 = jArr17;
                    }
                    jArr5 = jArr13;
                    iArr6 = iArr7;
                    i40 = i44;
                } else {
                    iArr5 = iArr17;
                    jArr5 = jArr13;
                    z4 = z4;
                    iArr6 = iArr19;
                }
                j8 = j9 + j11;
                i41++;
                iArr17 = iArr5;
                iArr19 = iArr6;
                z4 = z4;
                jArr13 = jArr5;
            }
            int[] iArr22 = iArr19;
            int i45 = 0;
            for (int i46 : iArr22) {
                if (i45 != 0) {
                    return new zzank(jArr14, iArr18, i40, jArr15, iArr22);
                }
                i45 = i46 & 1;
            }
            if (i45 == 0) {
                throw new zzajw("The edited sample sequence does not contain a sync sample.");
            }
            return new zzank(jArr14, iArr18, i40, jArr15, iArr22);
        }
        iZzu2 = 0;
        iZzu3 = -1;
        if (zzamuVar.zzc()) {
            jArr = new long[iZza];
            iArr = new int[iZza];
            jArr2 = new long[iZza];
            i = iZzu2;
            iArr2 = new int[iZza];
            j = 0;
            j2 = 0;
            i2 = 0;
            i3 = 0;
            iZzu4 = 0;
            i4 = 0;
            iZzr = 0;
            while (i3 < iZza) {
                while (i4 == 0) {
                    zzaqu.zzd(zzamqVar.zza());
                    j = zzamqVar.zzd;
                    i4 = zzamqVar.zzc;
                    iZzu8 = iZzu8;
                    iZzu9 = iZzu9;
                }
                int i115 = iZzu8;
                i10 = iZzu9;
                if (zzarcVar5 != null) {
                    while (iZzu4 == 0) {
                        if (iZzu > 0) {
                            iZzu4 = 0;
                            break;
                        }
                        iZzu4 = zzarcVar5.zzu();
                        iZzr = zzarcVar5.zzr();
                        iZzu--;
                    }
                    iZzu4--;
                }
                int i116 = iZzr;
                jArr[i3] = j;
                iZzb = zzamuVar.zzb();
                iArr[i3] = iZzb;
                if (iZzb > i2) {
                    i2 = iZzb;
                }
                jArr2[i3] = j2 + ((long) i116);
                if (zzarcVar4 == null) {
                    i11 = 1;
                } else {
                    i11 = 0;
                }
                iArr2[i3] = i11;
                if (i3 == iZzu3) {
                    iArr2[i3] = 1;
                    i--;
                    if (i > 0) {
                        iZzu3 = zzarcVar4.zzu() - 1;
                    }
                }
                int[] iArr110 = iArr2;
                j2 += (long) i10;
                i12 = i115 - 1;
                if (i12 == 0) {
                    iZzu5 = i10;
                    iZzu6 = i12;
                } else if (iZzu7 > 0) {
                    iZzu6 = zzarcVar3.zzu();
                    iZzu5 = zzarcVar3.zzu();
                    iZzu7--;
                } else {
                    iZzu5 = i10;
                    iZzu6 = 0;
                }
                int i117 = iZzu6;
                int i118 = iZzu5;
                j += (long) iArr[i3];
                i4--;
                i3++;
                zzamuVar = zzamuVar;
                jArr = jArr;
                iArr2 = iArr110;
                iZzu9 = i118;
                iZzr = i116;
                iZzu8 = i117;
            }
            long[] jArr18 = jArr;
            int[] iArr111 = iArr2;
            i5 = iZzu8;
            if (iZzu4 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            zzaqu.zza(z2);
            while (iZzu > 0) {
                if (zzarcVar5.zzu() == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zzaqu.zza(z3);
                zzarcVar5.zzr();
                iZzu--;
            }
            if (i == 0) {
                if (i5 == 0) {
                    i7 = i4;
                    i8 = i5;
                } else if (i4 == 0) {
                    if (iZzu7 != 0) {
                        i8 = 0;
                        i7 = 0;
                    } else {
                        zzanhVar = zzanhVar;
                        i2 = i2;
                    }
                    i9 = i2;
                    iArr3 = iArr;
                    jArr3 = jArr2;
                    jArr4 = jArr18;
                    iArr4 = iArr111;
                } else {
                    i8 = 0;
                    i7 = i4;
                }
                i6 = 0;
            } else {
                zzanhVar = zzanhVar;
                i2 = i2;
                i6 = i;
                i7 = i4;
                i8 = i5;
            }
            int i119 = zzanhVar.zza;
            StringBuilder sb3 = new StringBuilder(215);
            sb3.append("Inconsistent stbl box for track ");
            sb3.append(i119);
            sb3.append(": remainingSynchronizationSamples ");
            sb3.append(i6);
            sb3.append(", remainingSamplesAtTimestampDelta ");
            sb3.append(i8);
            sb3.append(", remainingSamplesInChunk ");
            sb3.append(i7);
            sb3.append(", remainingTimestampDeltaChanges ");
            sb3.append(iZzu7);
            Log.w("AtomParsers", sb3.toString());
            i9 = i2;
            iArr3 = iArr;
            jArr3 = jArr2;
            jArr4 = jArr18;
            iArr4 = iArr111;
        } else {
            jArr = new long[iZza];
            iArr = new int[iZza];
            jArr2 = new long[iZza];
            i = iZzu2;
            iArr2 = new int[iZza];
            j = 0;
            j2 = 0;
            i2 = 0;
            i3 = 0;
            iZzu4 = 0;
            i4 = 0;
            iZzr = 0;
            while (i3 < iZza) {
                while (i4 == 0) {
                    zzaqu.zzd(zzamqVar.zza());
                    j = zzamqVar.zzd;
                    i4 = zzamqVar.zzc;
                    iZzu8 = iZzu8;
                    iZzu9 = iZzu9;
                }
                int i1110 = iZzu8;
                i10 = iZzu9;
                if (zzarcVar5 != null) {
                    while (iZzu4 == 0) {
                        if (iZzu > 0) {
                            iZzu4 = 0;
                            break;
                        }
                        iZzu4 = zzarcVar5.zzu();
                        iZzr = zzarcVar5.zzr();
                        iZzu--;
                    }
                    iZzu4--;
                }
                int i1111 = iZzr;
                jArr[i3] = j;
                iZzb = zzamuVar.zzb();
                iArr[i3] = iZzb;
                if (iZzb > i2) {
                    i2 = iZzb;
                }
                jArr2[i3] = j2 + ((long) i1111);
                if (zzarcVar4 == null) {
                    i11 = 1;
                } else {
                    i11 = 0;
                }
                iArr2[i3] = i11;
                if (i3 == iZzu3) {
                    iArr2[i3] = 1;
                    i--;
                    if (i > 0) {
                        iZzu3 = zzarcVar4.zzu() - 1;
                    }
                }
                int[] iArr112 = iArr2;
                j2 += (long) i10;
                i12 = i1110 - 1;
                if (i12 == 0) {
                    iZzu5 = i10;
                    iZzu6 = i12;
                } else if (iZzu7 > 0) {
                    iZzu6 = zzarcVar3.zzu();
                    iZzu5 = zzarcVar3.zzu();
                    iZzu7--;
                } else {
                    iZzu5 = i10;
                    iZzu6 = 0;
                }
                int i1112 = iZzu6;
                int i1113 = iZzu5;
                j += (long) iArr[i3];
                i4--;
                i3++;
                zzamuVar = zzamuVar;
                jArr = jArr;
                iArr2 = iArr112;
                iZzu9 = i1113;
                iZzr = i1111;
                iZzu8 = i1112;
            }
            long[] jArr19 = jArr;
            int[] iArr113 = iArr2;
            i5 = iZzu8;
            if (iZzu4 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            zzaqu.zza(z2);
            while (iZzu > 0) {
                if (zzarcVar5.zzu() == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zzaqu.zza(z3);
                zzarcVar5.zzr();
                iZzu--;
            }
            if (i == 0) {
                if (i5 == 0) {
                    i7 = i4;
                    i8 = i5;
                } else if (i4 == 0) {
                    if (iZzu7 != 0) {
                        i8 = 0;
                        i7 = 0;
                    } else {
                        zzanhVar = zzanhVar;
                        i2 = i2;
                    }
                    i9 = i2;
                    iArr3 = iArr;
                    jArr3 = jArr2;
                    jArr4 = jArr19;
                    iArr4 = iArr113;
                } else {
                    i8 = 0;
                    i7 = i4;
                }
                i6 = 0;
            } else {
                zzanhVar = zzanhVar;
                i2 = i2;
                i6 = i;
                i7 = i4;
                i8 = i5;
            }
            int i1114 = zzanhVar.zza;
            StringBuilder sb4 = new StringBuilder(215);
            sb4.append("Inconsistent stbl box for track ");
            sb4.append(i1114);
            sb4.append(": remainingSynchronizationSamples ");
            sb4.append(i6);
            sb4.append(", remainingSamplesAtTimestampDelta ");
            sb4.append(i8);
            sb4.append(", remainingSamplesInChunk ");
            sb4.append(i7);
            sb4.append(", remainingTimestampDeltaChanges ");
            sb4.append(iZzu7);
            Log.w("AtomParsers", sb4.toString());
            i9 = i2;
            iArr3 = iArr;
            jArr3 = jArr2;
            jArr4 = jArr19;
            iArr4 = iArr113;
        }
        if (zzanhVar.zzi != null) {
        }
        zzarj.zzk(jArr3, 1000000L, zzanhVar.zzc);
        return new zzank(jArr4, iArr3, i9, jArr3, iArr4);
    }

    public static zzanz zzc(zzamo zzamoVar, boolean z) {
        if (z) {
            return null;
        }
        zzarc zzarcVar = zzamoVar.zza;
        zzarcVar.zzi(8);
        while (zzarcVar.zzd() >= 8) {
            int iZzg = zzarcVar.zzg();
            int iZzr = zzarcVar.zzr();
            if (zzarcVar.zzr() == zzamp.zzaD) {
                zzarcVar.zzi(iZzg);
                int i = iZzg + iZzr;
                zzarcVar.zzj(12);
                while (zzarcVar.zzg() < i) {
                    int iZzg2 = zzarcVar.zzg();
                    int iZzr2 = zzarcVar.zzr();
                    if (zzarcVar.zzr() == zzamp.zzaE) {
                        zzarcVar.zzi(iZzg2);
                        int i2 = iZzg2 + iZzr2;
                        zzarcVar.zzj(8);
                        ArrayList arrayList = new ArrayList();
                        while (zzarcVar.zzg() < i2) {
                            zzany zzanyVarZza = zzanc.zza(zzarcVar);
                            if (zzanyVarZza != null) {
                                arrayList.add(zzanyVarZza);
                            }
                        }
                        if (arrayList.isEmpty()) {
                            return null;
                        }
                        return new zzanz(arrayList);
                    }
                    zzarcVar.zzj(iZzr2 - 8);
                }
                return null;
            }
            zzarcVar.zzj(iZzr - 8);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0076  */
    private static Pair<String, byte[]> zzd(zzarc zzarcVar, int i) {
        zzarcVar.zzi(i + 12);
        zzarcVar.zzj(1);
        zzf(zzarcVar);
        zzarcVar.zzj(2);
        int iZzl = zzarcVar.zzl();
        if ((iZzl & 128) != 0) {
            zzarcVar.zzj(2);
        }
        if ((iZzl & 64) != 0) {
            zzarcVar.zzj(zzarcVar.zzm());
        }
        if ((iZzl & 32) != 0) {
            zzarcVar.zzj(2);
        }
        zzarcVar.zzj(1);
        zzf(zzarcVar);
        int iZzl2 = zzarcVar.zzl();
        String str = null;
        if (iZzl2 == 32) {
            str = MimeTypes.VIDEO_MP4V;
        } else if (iZzl2 == 33) {
            str = MimeTypes.VIDEO_H264;
        } else if (iZzl2 == 35) {
            str = MimeTypes.VIDEO_H265;
        } else if (iZzl2 == 64) {
            str = MimeTypes.AUDIO_AAC;
        } else {
            if (iZzl2 == 107) {
                return Pair.create(MimeTypes.AUDIO_MPEG, null);
            }
            if (iZzl2 == 165) {
                str = MimeTypes.AUDIO_AC3;
            } else if (iZzl2 != 166) {
                switch (iZzl2) {
                    case 102:
                    case 103:
                    case 104:
                        str = MimeTypes.AUDIO_AAC;
                        break;
                    default:
                        switch (iZzl2) {
                            case 169:
                            case TsExtractor.TS_STREAM_TYPE_AC4 /* 172 */:
                                return Pair.create(MimeTypes.AUDIO_DTS, null);
                            case 170:
                            case 171:
                                return Pair.create(MimeTypes.AUDIO_DTS_HD, null);
                        }
                }
            } else {
                str = MimeTypes.AUDIO_E_AC3;
            }
        }
        zzarcVar.zzj(12);
        zzarcVar.zzj(1);
        int iZzf = zzf(zzarcVar);
        byte[] bArr = new byte[iZzf];
        zzarcVar.zzk(bArr, 0, iZzf);
        return Pair.create(str, bArr);
    }

    private static int zze(zzarc zzarcVar, int i, int i2, zzams zzamsVar, int i3) {
        int iZzg = zzarcVar.zzg();
        while (true) {
            if (iZzg - i >= i2) {
                return 0;
            }
            zzarcVar.zzi(iZzg);
            int iZzr = zzarcVar.zzr();
            zzaqu.zzb(iZzr > 0, "childAtomSize should be positive");
            if (zzarcVar.zzr() == zzamp.zzY) {
                int i4 = iZzg + 8;
                Pair pairCreate = null;
                Integer numValueOf = null;
                zzani zzaniVar = null;
                boolean z = false;
                while (i4 - iZzg < iZzr) {
                    zzarcVar.zzi(i4);
                    int iZzr2 = zzarcVar.zzr();
                    int iZzr3 = zzarcVar.zzr();
                    if (iZzr3 == zzamp.zzae) {
                        numValueOf = Integer.valueOf(zzarcVar.zzr());
                    } else if (iZzr3 == zzamp.zzZ) {
                        zzarcVar.zzj(4);
                        z = zzarcVar.zzr() == zzg;
                    } else if (iZzr3 == zzamp.zzaa) {
                        int i5 = i4 + 8;
                        while (true) {
                            if (i5 - i4 >= iZzr2) {
                                zzaniVar = null;
                                break;
                            }
                            zzarcVar.zzi(i5);
                            int iZzr4 = zzarcVar.zzr();
                            if (zzarcVar.zzr() == zzamp.zzab) {
                                zzarcVar.zzj(6);
                                boolean z2 = zzarcVar.zzl() == 1;
                                int iZzl = zzarcVar.zzl();
                                byte[] bArr = new byte[16];
                                zzarcVar.zzk(bArr, 0, 16);
                                zzaniVar = new zzani(z2, iZzl, bArr);
                                break;
                            }
                            i5 += iZzr4;
                        }
                    }
                    i4 += iZzr2;
                }
                if (z) {
                    zzaqu.zzb(numValueOf != null, "frma atom is mandatory");
                    zzaqu.zzb(zzaniVar != null, "schi->tenc atom is mandatory");
                    pairCreate = Pair.create(numValueOf, zzaniVar);
                }
                if (pairCreate != null) {
                    zzamsVar.zza[i3] = (zzani) pairCreate.second;
                    return ((Integer) pairCreate.first).intValue();
                }
            }
            iZzg += iZzr;
        }
    }

    private static int zzf(zzarc zzarcVar) {
        int iZzl = zzarcVar.zzl();
        int i = iZzl & 127;
        while ((iZzl & 128) == 128) {
            iZzl = zzarcVar.zzl();
            i = (i << 7) | (iZzl & 127);
        }
        return i;
    }
}
