package com.google.android.gms.internal.ads;

import android.media.MediaCodecInfo;
import android.util.Log;
import android.util.Pair;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.base.Ascii;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzxn {
    public static final /* synthetic */ int zza = 0;
    private static final Pattern zzb = Pattern.compile("^\\D?(\\d+)$");
    private static final HashMap<zzxh, List<zzwx>> zzc = new HashMap<>();
    private static int zzd = -1;

    public static zzwx zza() throws zzxi {
        return zzb(MimeTypes.AUDIO_RAW, false, false);
    }

    public static zzwx zzb(String str, boolean z, boolean z2) throws zzxi {
        List<zzwx> listZzc = zzc(str, false, false);
        if (listZzc.isEmpty()) {
            return null;
        }
        return listZzc.get(0);
    }

    public static synchronized List<zzwx> zzc(String str, boolean z, boolean z2) throws zzxi {
        zzxh zzxhVar = new zzxh(str, z, z2);
        List<zzwx> list = zzc.get(zzxhVar);
        if (list != null) {
            return list;
        }
        ArrayList<zzwx> arrayListZzg = zzg(zzxhVar, zzaht.zza >= 21 ? new zzxl(z, z2) : new zzxk(null));
        if (z && arrayListZzg.isEmpty() && zzaht.zza >= 21 && zzaht.zza <= 23) {
            arrayListZzg = zzg(zzxhVar, new zzxk(null));
            if (!arrayListZzg.isEmpty()) {
                String str2 = arrayListZzg.get(0).zza;
                StringBuilder sb = new StringBuilder(str.length() + 63 + String.valueOf(str2).length());
                sb.append("MediaCodecList API didn't list secure decoder for: ");
                sb.append(str);
                sb.append(". Assuming: ");
                sb.append(str2);
                Log.w("MediaCodecUtil", sb.toString());
            }
        }
        if (MimeTypes.AUDIO_RAW.equals(str)) {
            if (zzaht.zza < 26 && zzaht.zzb.equals("R9") && arrayListZzg.size() == 1 && arrayListZzg.get(0).zza.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                arrayListZzg.add(zzwx.zza("OMX.google.raw.decoder", MimeTypes.AUDIO_RAW, MimeTypes.AUDIO_RAW, null, false, true, false, false, false));
            }
            zzi(arrayListZzg, zzxd.zza);
        }
        if (zzaht.zza < 21 && arrayListZzg.size() > 1) {
            String str3 = arrayListZzg.get(0).zza;
            if ("OMX.SEC.mp3.dec".equals(str3) || "OMX.SEC.MP3.Decoder".equals(str3) || "OMX.brcm.audio.mp3.decoder".equals(str3)) {
                zzi(arrayListZzg, zzxe.zza);
            }
        }
        if (zzaht.zza < 30 && arrayListZzg.size() > 1 && "OMX.qti.audio.decoder.flac".equals(arrayListZzg.get(0).zza)) {
            arrayListZzg.add(arrayListZzg.remove(0));
        }
        List<zzwx> listUnmodifiableList = Collections.unmodifiableList(arrayListZzg);
        zzc.put(zzxhVar, listUnmodifiableList);
        return listUnmodifiableList;
    }

    public static List<zzwx> zzd(List<zzwx> list, final zzjq zzjqVar) {
        ArrayList arrayList = new ArrayList(list);
        zzi(arrayList, new zzxm(zzjqVar) { // from class: com.google.android.gms.internal.ads.zzxc
            private final zzjq zza;

            {
                this.zza = zzjqVar;
            }

            @Override // com.google.android.gms.internal.ads.zzxm
            public final int zza(Object obj) {
                zzjq zzjqVar2 = this.zza;
                zzwx zzwxVar = (zzwx) obj;
                int i = zzxn.zza;
                try {
                    return !zzwxVar.zzc(zzjqVar2) ? 0 : 1;
                } catch (zzxi unused) {
                    return -1;
                }
            }
        });
        return arrayList;
    }

    public static int zze() throws zzxi {
        int i;
        if (zzd == -1) {
            int iMax = 0;
            zzwx zzwxVarZzb = zzb(MimeTypes.VIDEO_H264, false, false);
            if (zzwxVarZzb != null) {
                MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrZzb = zzwxVarZzb.zzb();
                int length = codecProfileLevelArrZzb.length;
                int iMax2 = 0;
                while (iMax < length) {
                    int i2 = codecProfileLevelArrZzb[iMax].level;
                    if (i2 != 1 && i2 != 2) {
                        switch (i2) {
                            case 8:
                            case 16:
                            case 32:
                                i = 101376;
                                break;
                            case 64:
                                i = 202752;
                                break;
                            case 128:
                            case 256:
                                i = 414720;
                                break;
                            case 512:
                                i = 921600;
                                break;
                            case 1024:
                                i = 1310720;
                                break;
                            case 2048:
                            case 4096:
                                i = 2097152;
                                break;
                            case 8192:
                                i = 2228224;
                                break;
                            case 16384:
                                i = 5652480;
                                break;
                            case 32768:
                            case 65536:
                                i = 9437184;
                                break;
                            default:
                                i = -1;
                                break;
                        }
                    } else {
                        i = 25344;
                    }
                    iMax2 = Math.max(i, iMax2);
                    iMax++;
                }
                iMax = Math.max(iMax2, zzaht.zza >= 21 ? 345600 : 172800);
            }
            zzd = iMax;
        }
        return zzd;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:155:0x027a  */
    /* JADX WARN: Code duplicated, block: B:197:0x0301 A[Catch: NumberFormatException -> 0x0311, TRY_LEAVE, TryCatch #0 {NumberFormatException -> 0x0311, blocks: (B:168:0x02a6, B:170:0x02b8, B:181:0x02d4, B:197:0x0301), top: B:554:0x02a6 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x007d  */
    /* JADX WARN: Code duplicated, block: B:290:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:372:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:79:0x0146  */
    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v118 int, still in use, count: 1, list:
      (r1v118 int) from 0x0150: SWITCH (r1v118 int)
     case 1567: goto B:93:0x0182
     case 1568: goto B:90:0x0172
     case 1569: goto B:87:0x0162
     case 1570: goto B:84:0x0154
     default: goto B:79:0x0146 A[RegionRef:SW:82]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Pair<Integer, Integer> zzf(zzjq zzjqVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        byte b;
        Integer num;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        Integer num2;
        Integer num3;
        String str = zzjqVar.zzi;
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("\\.");
        int i13 = 2;
        int i14 = 1;
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(zzjqVar.zzl)) {
            String str2 = zzjqVar.zzi;
            if (strArrSplit.length < 3) {
                String strValueOf = String.valueOf(str2);
                Log.w("MediaCodecUtil", strValueOf.length() != 0 ? "Ignoring malformed Dolby Vision codec string: ".concat(strValueOf) : new String("Ignoring malformed Dolby Vision codec string: "));
            } else {
                Matcher matcher = zzb.matcher(strArrSplit[1]);
                if (matcher.matches()) {
                    String strGroup = matcher.group(1);
                    if (strGroup != null) {
                        switch (strGroup) {
                            case "00":
                                num2 = 1;
                                break;
                            case "01":
                                num2 = 2;
                                break;
                            case "02":
                                num2 = 4;
                                break;
                            case "03":
                                num2 = 8;
                                break;
                            case "04":
                                num2 = 16;
                                break;
                            case "05":
                                num2 = 32;
                                break;
                            case "06":
                                num2 = 64;
                                break;
                            case "07":
                                num2 = 128;
                                break;
                            case "08":
                                num2 = 256;
                                break;
                            case "09":
                                num2 = 512;
                                break;
                            default:
                                num2 = null;
                                break;
                        }
                    } else {
                        num2 = null;
                    }
                    if (num2 == null) {
                        String strValueOf2 = String.valueOf(strGroup);
                        Log.w("MediaCodecUtil", strValueOf2.length() != 0 ? "Unknown Dolby Vision profile string: ".concat(strValueOf2) : new String("Unknown Dolby Vision profile string: "));
                    } else {
                        String str3 = strArrSplit[2];
                        if (str3 != null) {
                            switch (str3) {
                                case "01":
                                    num3 = 1;
                                    break;
                                case "02":
                                    num3 = 2;
                                    break;
                                case "03":
                                    num3 = 4;
                                    break;
                                case "04":
                                    num3 = 8;
                                    break;
                                case "05":
                                    num3 = 16;
                                    break;
                                case "06":
                                    num3 = 32;
                                    break;
                                case "07":
                                    num3 = 64;
                                    break;
                                case "08":
                                    num3 = 128;
                                    break;
                                case "09":
                                    num3 = 256;
                                    break;
                                default:
                                    switch (str3) {
                                        case 1567:
                                            if (!str3.equals("10")) {
                                                num3 = null;
                                            } else {
                                                num3 = 512;
                                            }
                                            break;
                                        case 1568:
                                            if (!str3.equals("11")) {
                                                num3 = null;
                                            } else {
                                                num3 = 1024;
                                            }
                                            break;
                                        case 1569:
                                            if (!str3.equals("12")) {
                                                num3 = null;
                                            } else {
                                                num3 = 2048;
                                            }
                                            break;
                                        case 1570:
                                            if (!str3.equals("13")) {
                                                num3 = null;
                                            } else {
                                                num3 = 4096;
                                            }
                                            break;
                                        default:
                                            num3 = null;
                                            break;
                                    }
                            }
                        } else {
                            num3 = null;
                        }
                        if (num3 != null) {
                            return new Pair<>(num2, num3);
                        }
                        String strValueOf3 = String.valueOf(str3);
                        Log.w("MediaCodecUtil", strValueOf3.length() != 0 ? "Unknown Dolby Vision level string: ".concat(strValueOf3) : new String("Unknown Dolby Vision level string: "));
                    }
                } else {
                    String strValueOf4 = String.valueOf(str2);
                    Log.w("MediaCodecUtil", strValueOf4.length() != 0 ? "Ignoring malformed Dolby Vision codec string: ".concat(strValueOf4) : new String("Ignoring malformed Dolby Vision codec string: "));
                }
            }
            return null;
        }
        switch (strArrSplit[0]) {
            case "avc1":
            case "avc2":
                String str4 = zzjqVar.zzi;
                int length = strArrSplit.length;
                if (length < 2) {
                    String strValueOf5 = String.valueOf(str4);
                    Log.w("MediaCodecUtil", strValueOf5.length() != 0 ? "Ignoring malformed AVC codec string: ".concat(strValueOf5) : new String("Ignoring malformed AVC codec string: "));
                } else {
                    try {
                        if (strArrSplit[1].length() == 6) {
                            i = Integer.parseInt(strArrSplit[1].substring(0, 2), 16);
                            i2 = Integer.parseInt(strArrSplit[1].substring(4), 16);
                        } else if (length >= 3) {
                            i = Integer.parseInt(strArrSplit[1]);
                            i2 = Integer.parseInt(strArrSplit[2]);
                        } else {
                            String strValueOf6 = String.valueOf(str4);
                            Log.w("MediaCodecUtil", strValueOf6.length() != 0 ? "Ignoring malformed AVC codec string: ".concat(strValueOf6) : new String("Ignoring malformed AVC codec string: "));
                        }
                        if (i == 66) {
                            i3 = -1;
                            i13 = 1;
                        } else if (i == 77) {
                            i3 = -1;
                        } else if (i == 88) {
                            i3 = -1;
                            i13 = 4;
                        } else if (i == 100) {
                            i3 = -1;
                            i13 = 8;
                        } else if (i == 110) {
                            i3 = -1;
                            i13 = 16;
                        } else if (i == 122) {
                            i3 = -1;
                            i13 = 32;
                        } else if (i != 244) {
                            i3 = -1;
                            i13 = -1;
                        } else {
                            i3 = -1;
                            i13 = 64;
                        }
                        if (i13 == i3) {
                            StringBuilder sb = new StringBuilder(32);
                            sb.append("Unknown AVC profile: ");
                            sb.append(i);
                            Log.w("MediaCodecUtil", sb.toString());
                        } else {
                            switch (i2) {
                                case 10:
                                    i4 = 1;
                                    break;
                                case 11:
                                    i4 = 4;
                                    break;
                                case 12:
                                    i4 = 8;
                                    break;
                                case 13:
                                    i4 = 16;
                                    break;
                                default:
                                    switch (i2) {
                                        case 20:
                                            i4 = 32;
                                            break;
                                        case 21:
                                            i4 = 64;
                                            break;
                                        case 22:
                                            i4 = 128;
                                            break;
                                        default:
                                            switch (i2) {
                                                case 30:
                                                    i4 = 256;
                                                    break;
                                                case 31:
                                                    i4 = 512;
                                                    break;
                                                case 32:
                                                    i4 = 1024;
                                                    break;
                                                default:
                                                    switch (i2) {
                                                        case 40:
                                                            i4 = 2048;
                                                            break;
                                                        case 41:
                                                            i4 = 4096;
                                                            break;
                                                        case 42:
                                                            i4 = 8192;
                                                            break;
                                                        default:
                                                            switch (i2) {
                                                                case 50:
                                                                    i4 = 16384;
                                                                    break;
                                                                case 51:
                                                                    i4 = 32768;
                                                                    break;
                                                                case 52:
                                                                    i4 = 65536;
                                                                    break;
                                                                default:
                                                                    i4 = -1;
                                                                    break;
                                                            }
                                                            break;
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            if (i4 != -1) {
                                return new Pair<>(Integer.valueOf(i13), Integer.valueOf(i4));
                            }
                            StringBuilder sb2 = new StringBuilder(30);
                            sb2.append("Unknown AVC level: ");
                            sb2.append(i2);
                            Log.w("MediaCodecUtil", sb2.toString());
                        }
                    } catch (NumberFormatException unused) {
                        String strValueOf7 = String.valueOf(str4);
                        Log.w("MediaCodecUtil", strValueOf7.length() != 0 ? "Ignoring malformed AVC codec string: ".concat(strValueOf7) : new String("Ignoring malformed AVC codec string: "));
                    }
                }
                return null;
            case "vp09":
                String str5 = zzjqVar.zzi;
                if (strArrSplit.length < 3) {
                    String strValueOf8 = String.valueOf(str5);
                    Log.w("MediaCodecUtil", strValueOf8.length() != 0 ? "Ignoring malformed VP9 codec string: ".concat(strValueOf8) : new String("Ignoring malformed VP9 codec string: "));
                } else {
                    try {
                        int i15 = Integer.parseInt(strArrSplit[1]);
                        int i16 = Integer.parseInt(strArrSplit[2]);
                        if (i15 == 0) {
                            i5 = 1;
                        } else if (i15 == 1) {
                            i5 = 2;
                        } else if (i15 != 2) {
                            i5 = i15 != 3 ? -1 : 8;
                        } else {
                            i5 = 4;
                        }
                        if (i5 == -1) {
                            StringBuilder sb3 = new StringBuilder(32);
                            sb3.append("Unknown VP9 profile: ");
                            sb3.append(i15);
                            Log.w("MediaCodecUtil", sb3.toString());
                        } else {
                            if (i16 == 10) {
                                i6 = -1;
                            } else if (i16 == 11) {
                                i6 = -1;
                                i14 = 2;
                            } else if (i16 == 20) {
                                i6 = -1;
                                i14 = 4;
                            } else if (i16 == 21) {
                                i6 = -1;
                                i14 = 8;
                            } else if (i16 == 30) {
                                i6 = -1;
                                i14 = 16;
                            } else if (i16 == 31) {
                                i6 = -1;
                                i14 = 32;
                            } else if (i16 == 40) {
                                i6 = -1;
                                i14 = 64;
                            } else if (i16 == 41) {
                                i6 = -1;
                                i14 = 128;
                            } else if (i16 == 50) {
                                i6 = -1;
                                i14 = 256;
                            } else if (i16 != 51) {
                                switch (i16) {
                                    case 60:
                                        i6 = -1;
                                        i14 = 2048;
                                        break;
                                    case 61:
                                        i6 = -1;
                                        i14 = 4096;
                                        break;
                                    case 62:
                                        i14 = 8192;
                                        i6 = -1;
                                        break;
                                    default:
                                        i6 = -1;
                                        i14 = -1;
                                        break;
                                }
                            } else {
                                i6 = -1;
                                i14 = 512;
                            }
                            if (i14 != i6) {
                                return new Pair<>(Integer.valueOf(i5), Integer.valueOf(i14));
                            }
                            StringBuilder sb4 = new StringBuilder(30);
                            sb4.append("Unknown VP9 level: ");
                            sb4.append(i16);
                            Log.w("MediaCodecUtil", sb4.toString());
                        }
                    } catch (NumberFormatException unused2) {
                        String strValueOf9 = String.valueOf(str5);
                        Log.w("MediaCodecUtil", strValueOf9.length() != 0 ? "Ignoring malformed VP9 codec string: ".concat(strValueOf9) : new String("Ignoring malformed VP9 codec string: "));
                    }
                }
                return null;
            case "hev1":
            case "hvc1":
                String str6 = zzjqVar.zzi;
                if (strArrSplit.length < 4) {
                    String strValueOf10 = String.valueOf(str6);
                    Log.w("MediaCodecUtil", strValueOf10.length() != 0 ? "Ignoring malformed HEVC codec string: ".concat(strValueOf10) : new String("Ignoring malformed HEVC codec string: "));
                } else {
                    Matcher matcher2 = zzb.matcher(strArrSplit[1]);
                    if (matcher2.matches()) {
                        String strGroup2 = matcher2.group(1);
                        if ("1".equals(strGroup2)) {
                            i7 = 1;
                        } else if ("2".equals(strGroup2)) {
                            i7 = 2;
                        } else {
                            String strValueOf11 = String.valueOf(strGroup2);
                            Log.w("MediaCodecUtil", strValueOf11.length() != 0 ? "Unknown HEVC profile string: ".concat(strValueOf11) : new String("Unknown HEVC profile string: "));
                        }
                        String str7 = strArrSplit[3];
                        if (str7 != null) {
                            switch (str7.hashCode()) {
                                case 70821:
                                    if (!str7.equals("H30")) {
                                        b = -1;
                                    } else {
                                        b = Ascii.CR;
                                    }
                                    break;
                                case 70914:
                                    if (!str7.equals("H60")) {
                                        b = -1;
                                    } else {
                                        b = Ascii.SO;
                                    }
                                    break;
                                case 70917:
                                    if (!str7.equals("H63")) {
                                        b = -1;
                                    } else {
                                        b = Ascii.SI;
                                    }
                                    break;
                                case 71007:
                                    if (!str7.equals("H90")) {
                                        b = -1;
                                    } else {
                                        b = Ascii.DLE;
                                    }
                                    break;
                                case 71010:
                                    if (!str7.equals("H93")) {
                                        b = -1;
                                    } else {
                                        b = 17;
                                    }
                                    break;
                                case 74665:
                                    if (!str7.equals("L30")) {
                                        b = -1;
                                    } else {
                                        b = 0;
                                    }
                                    break;
                                case 74758:
                                    if (!str7.equals("L60")) {
                                        b = -1;
                                    } else {
                                        b = 1;
                                    }
                                    break;
                                case 74761:
                                    if (!str7.equals("L63")) {
                                        b = -1;
                                    } else {
                                        b = 2;
                                    }
                                    break;
                                case 74851:
                                    if (!str7.equals("L90")) {
                                        b = -1;
                                    } else {
                                        b = 3;
                                    }
                                    break;
                                case 74854:
                                    if (!str7.equals("L93")) {
                                        b = -1;
                                    } else {
                                        b = 4;
                                    }
                                    break;
                                case 2193639:
                                    if (!str7.equals("H120")) {
                                        b = -1;
                                    } else {
                                        b = Ascii.DC2;
                                    }
                                    break;
                                case 2193642:
                                    if (!str7.equals("H123")) {
                                        b = -1;
                                    } else {
                                        b = 19;
                                    }
                                    break;
                                case 2193732:
                                    if (!str7.equals("H150")) {
                                        b = -1;
                                    } else {
                                        b = Ascii.DC4;
                                    }
                                    break;
                                case 2193735:
                                    if (!str7.equals("H153")) {
                                        b = -1;
                                    } else {
                                        b = Ascii.NAK;
                                    }
                                    break;
                                case 2193738:
                                    if (!str7.equals("H156")) {
                                        b = -1;
                                    } else {
                                        b = Ascii.SYN;
                                    }
                                    break;
                                case 2193825:
                                    if (!str7.equals("H180")) {
                                        b = -1;
                                    } else {
                                        b = Ascii.ETB;
                                    }
                                    break;
                                case 2193828:
                                    if (!str7.equals("H183")) {
                                        b = -1;
                                    } else {
                                        b = Ascii.CAN;
                                    }
                                    break;
                                case 2193831:
                                    if (!str7.equals("H186")) {
                                        b = -1;
                                    } else {
                                        b = Ascii.EM;
                                    }
                                    break;
                                case 2312803:
                                    if (!str7.equals("L120")) {
                                        b = -1;
                                    } else {
                                        b = 5;
                                    }
                                    break;
                                case 2312806:
                                    if (!str7.equals("L123")) {
                                        b = -1;
                                    } else {
                                        b = 6;
                                    }
                                    break;
                                case 2312896:
                                    if (!str7.equals("L150")) {
                                        b = -1;
                                    } else {
                                        b = 7;
                                    }
                                    break;
                                case 2312899:
                                    if (!str7.equals("L153")) {
                                        b = -1;
                                    } else {
                                        b = 8;
                                    }
                                    break;
                                case 2312902:
                                    if (!str7.equals("L156")) {
                                        b = -1;
                                    } else {
                                        b = 9;
                                    }
                                    break;
                                case 2312989:
                                    if (!str7.equals("L180")) {
                                        b = -1;
                                    } else {
                                        b = 10;
                                    }
                                    break;
                                case 2312992:
                                    if (!str7.equals("L183")) {
                                        b = -1;
                                    } else {
                                        b = Ascii.VT;
                                    }
                                    break;
                                case 2312995:
                                    if (!str7.equals("L186")) {
                                        b = -1;
                                    } else {
                                        b = Ascii.FF;
                                    }
                                    break;
                                default:
                                    b = -1;
                                    break;
                            }
                            switch (b) {
                                case 0:
                                    num = 1;
                                    break;
                                case 1:
                                    num = 4;
                                    break;
                                case 2:
                                    num = 16;
                                    break;
                                case 3:
                                    num = 64;
                                    break;
                                case 4:
                                    num = 256;
                                    break;
                                case 5:
                                    num = 1024;
                                    break;
                                case 6:
                                    num = 4096;
                                    break;
                                case 7:
                                    num = 16384;
                                    break;
                                case 8:
                                    num = 65536;
                                    break;
                                case 9:
                                    num = 262144;
                                    break;
                                case 10:
                                    num = 1048576;
                                    break;
                                case 11:
                                    num = 4194304;
                                    break;
                                case 12:
                                    num = 16777216;
                                    break;
                                case 13:
                                    num = 2;
                                    break;
                                case 14:
                                    num = 8;
                                    break;
                                case 15:
                                    num = 32;
                                    break;
                                case 16:
                                    num = 128;
                                    break;
                                case 17:
                                    num = 512;
                                    break;
                                case 18:
                                    num = 2048;
                                    break;
                                case 19:
                                    num = 8192;
                                    break;
                                case 20:
                                    num = 32768;
                                    break;
                                case 21:
                                    num = 131072;
                                    break;
                                case 22:
                                    num = 524288;
                                    break;
                                case 23:
                                    num = 2097152;
                                    break;
                                case 24:
                                    num = 8388608;
                                    break;
                                case 25:
                                    num = 33554432;
                                    break;
                                default:
                                    num = null;
                                    break;
                            }
                        } else {
                            num = null;
                        }
                        if (num != null) {
                            return new Pair<>(Integer.valueOf(i7), num);
                        }
                        String strValueOf12 = String.valueOf(str7);
                        Log.w("MediaCodecUtil", strValueOf12.length() != 0 ? "Unknown HEVC level string: ".concat(strValueOf12) : new String("Unknown HEVC level string: "));
                    } else {
                        String strValueOf13 = String.valueOf(str6);
                        Log.w("MediaCodecUtil", strValueOf13.length() != 0 ? "Ignoring malformed HEVC codec string: ".concat(strValueOf13) : new String("Ignoring malformed HEVC codec string: "));
                    }
                }
                return null;
            case "av01":
                String str8 = zzjqVar.zzi;
                zzahx zzahxVar = zzjqVar.zzx;
                if (strArrSplit.length < 4) {
                    String strValueOf14 = String.valueOf(str8);
                    Log.w("MediaCodecUtil", strValueOf14.length() != 0 ? "Ignoring malformed AV1 codec string: ".concat(strValueOf14) : new String("Ignoring malformed AV1 codec string: "));
                } else {
                    try {
                        int i17 = Integer.parseInt(strArrSplit[1]);
                        int i18 = Integer.parseInt(strArrSplit[2].substring(0, 2));
                        int i19 = Integer.parseInt(strArrSplit[3]);
                        if (i17 != 0) {
                            StringBuilder sb5 = new StringBuilder(32);
                            sb5.append("Unknown AV1 profile: ");
                            sb5.append(i17);
                            Log.w("MediaCodecUtil", sb5.toString());
                        } else {
                            if (i19 == 8) {
                                i8 = 1;
                            } else if (i19 != 10) {
                                StringBuilder sb6 = new StringBuilder(34);
                                sb6.append("Unknown AV1 bit depth: ");
                                sb6.append(i19);
                                Log.w("MediaCodecUtil", sb6.toString());
                            } else {
                                i8 = (zzahxVar == null || !(zzahxVar.zzd != null || (i10 = zzahxVar.zzc) == 7 || i10 == 6)) ? 2 : 4096;
                            }
                            switch (i18) {
                                case 0:
                                    i9 = 1;
                                    break;
                                case 1:
                                    i9 = 2;
                                    break;
                                case 2:
                                    i9 = 4;
                                    break;
                                case 3:
                                    i9 = 8;
                                    break;
                                case 4:
                                    i9 = 16;
                                    break;
                                case 5:
                                    i9 = 32;
                                    break;
                                case 6:
                                    i9 = 64;
                                    break;
                                case 7:
                                    i9 = 128;
                                    break;
                                case 8:
                                    i9 = 256;
                                    break;
                                case 9:
                                    i9 = 512;
                                    break;
                                case 10:
                                    i9 = 1024;
                                    break;
                                case 11:
                                    i9 = 2048;
                                    break;
                                case 12:
                                    i9 = 4096;
                                    break;
                                case 13:
                                    i9 = 8192;
                                    break;
                                case 14:
                                    i9 = 16384;
                                    break;
                                case 15:
                                    i9 = 32768;
                                    break;
                                case 16:
                                    i9 = 65536;
                                    break;
                                case 17:
                                    i9 = 131072;
                                    break;
                                case 18:
                                    i9 = 262144;
                                    break;
                                case 19:
                                    i9 = 524288;
                                    break;
                                case 20:
                                    i9 = 1048576;
                                    break;
                                case 21:
                                    i9 = 2097152;
                                    break;
                                case 22:
                                    i9 = 4194304;
                                    break;
                                case 23:
                                    i9 = 8388608;
                                    break;
                                default:
                                    i9 = -1;
                                    break;
                            }
                            if (i9 != -1) {
                                return new Pair<>(Integer.valueOf(i8), Integer.valueOf(i9));
                            }
                            StringBuilder sb7 = new StringBuilder(30);
                            sb7.append("Unknown AV1 level: ");
                            sb7.append(i18);
                            Log.w("MediaCodecUtil", sb7.toString());
                        }
                    } catch (NumberFormatException unused3) {
                        String strValueOf15 = String.valueOf(str8);
                        Log.w("MediaCodecUtil", strValueOf15.length() != 0 ? "Ignoring malformed AV1 codec string: ".concat(strValueOf15) : new String("Ignoring malformed AV1 codec string: "));
                    }
                }
                return null;
            case "mp4a":
                String str9 = zzjqVar.zzi;
                if (strArrSplit.length != 3) {
                    String strValueOf16 = String.valueOf(str9);
                    Log.w("MediaCodecUtil", strValueOf16.length() != 0 ? "Ignoring malformed MP4A codec string: ".concat(strValueOf16) : new String("Ignoring malformed MP4A codec string: "));
                } else {
                    try {
                        if (MimeTypes.AUDIO_AAC.equals(zzags.zze(Integer.parseInt(strArrSplit[1], 16)))) {
                            int i20 = Integer.parseInt(strArrSplit[2]);
                            if (i20 != 17) {
                                if (i20 == 20) {
                                    i12 = -1;
                                    i11 = 20;
                                } else if (i20 == 23) {
                                    i11 = 23;
                                } else if (i20 == 29) {
                                    i11 = 29;
                                } else if (i20 == 39) {
                                    i11 = 39;
                                } else if (i20 != 42) {
                                    switch (i20) {
                                        case 1:
                                            i12 = -1;
                                            i11 = 1;
                                            break;
                                        case 2:
                                            i12 = -1;
                                            i11 = 2;
                                            break;
                                        case 3:
                                            i12 = -1;
                                            i11 = 3;
                                            break;
                                        case 4:
                                            i12 = -1;
                                            i11 = 4;
                                            break;
                                        case 5:
                                            i12 = -1;
                                            i11 = 5;
                                            break;
                                        case 6:
                                            i12 = -1;
                                            i11 = 6;
                                            break;
                                        default:
                                            i12 = -1;
                                            i11 = -1;
                                            break;
                                    }
                                } else {
                                    i11 = 42;
                                }
                                if (i11 != i12) {
                                    return new Pair<>(Integer.valueOf(i11), 0);
                                }
                            } else {
                                i11 = 17;
                            }
                            i12 = -1;
                            if (i11 != i12) {
                                return new Pair<>(Integer.valueOf(i11), 0);
                            }
                        }
                    } catch (NumberFormatException unused4) {
                        String strValueOf17 = String.valueOf(str9);
                        Log.w("MediaCodecUtil", strValueOf17.length() != 0 ? "Ignoring malformed MP4A codec string: ".concat(strValueOf17) : new String("Ignoring malformed MP4A codec string: "));
                    }
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:159:0x02a0 A[EDGE_INSN: B:159:0x02a0->B:160:0x02a1 BREAK  A[LOOP:1: B:133:0x0245->B:137:0x0251]] */
    /* JADX WARN: Code duplicated, block: B:169:0x02c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:170:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:171:0x02cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:172:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:175:0x02d4 A[Catch: Exception -> 0x0361, TryCatch #2 {Exception -> 0x0361, blocks: (B:161:0x02a3, B:167:0x02ba, B:173:0x02ce, B:175:0x02d4, B:180:0x02e3, B:182:0x02ed, B:192:0x0317, B:195:0x031d, B:183:0x02f2, B:185:0x0302, B:187:0x030a, B:176:0x02da), top: B:226:0x02a3 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x02da A[Catch: Exception -> 0x0361, TryCatch #2 {Exception -> 0x0361, blocks: (B:161:0x02a3, B:167:0x02ba, B:173:0x02ce, B:175:0x02d4, B:180:0x02e3, B:182:0x02ed, B:192:0x0317, B:195:0x031d, B:183:0x02f2, B:185:0x0302, B:187:0x030a, B:176:0x02da), top: B:226:0x02a3 }] */
    /* JADX WARN: Code duplicated, block: B:178:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:179:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:182:0x02ed A[Catch: Exception -> 0x0361, TryCatch #2 {Exception -> 0x0361, blocks: (B:161:0x02a3, B:167:0x02ba, B:173:0x02ce, B:175:0x02d4, B:180:0x02e3, B:182:0x02ed, B:192:0x0317, B:195:0x031d, B:183:0x02f2, B:185:0x0302, B:187:0x030a, B:176:0x02da), top: B:226:0x02a3 }] */
    /* JADX WARN: Code duplicated, block: B:183:0x02f2 A[Catch: Exception -> 0x0361, TryCatch #2 {Exception -> 0x0361, blocks: (B:161:0x02a3, B:167:0x02ba, B:173:0x02ce, B:175:0x02d4, B:180:0x02e3, B:182:0x02ed, B:192:0x0317, B:195:0x031d, B:183:0x02f2, B:185:0x0302, B:187:0x030a, B:176:0x02da), top: B:226:0x02a3 }] */
    /* JADX WARN: Code duplicated, block: B:185:0x0302 A[Catch: Exception -> 0x0361, TryCatch #2 {Exception -> 0x0361, blocks: (B:161:0x02a3, B:167:0x02ba, B:173:0x02ce, B:175:0x02d4, B:180:0x02e3, B:182:0x02ed, B:192:0x0317, B:195:0x031d, B:183:0x02f2, B:185:0x0302, B:187:0x030a, B:176:0x02da), top: B:226:0x02a3 }] */
    /* JADX WARN: Code duplicated, block: B:190:0x0314  */
    /* JADX WARN: Code duplicated, block: B:192:0x0317 A[Catch: Exception -> 0x0361, TryCatch #2 {Exception -> 0x0361, blocks: (B:161:0x02a3, B:167:0x02ba, B:173:0x02ce, B:175:0x02d4, B:180:0x02e3, B:182:0x02ed, B:192:0x0317, B:195:0x031d, B:183:0x02f2, B:185:0x0302, B:187:0x030a, B:176:0x02da), top: B:226:0x02a3 }] */
    /* JADX WARN: Code duplicated, block: B:194:0x031b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:203:0x0348 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:234:0x03d0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x002c  */
    private static ArrayList<zzwx> zzg(zzxh zzxhVar, zzxj zzxjVar) throws zzxi {
        String str;
        String str2;
        String str3;
        int i;
        int i2;
        String str4;
        boolean zZzd;
        boolean zZze;
        boolean zIsHardwareAccelerated;
        String strZzu;
        boolean zIsVendor;
        try {
            ArrayList<zzwx> arrayList = new ArrayList<>();
            String str5 = zzxhVar.zza;
            boolean zZzc = zzxjVar.zzc();
            int i3 = 0;
            for (int iZza = zzxjVar.zza(); i3 < iZza; iZza = i2) {
                MediaCodecInfo mediaCodecInfoZzb = zzxjVar.zzb(i3);
                if (zzaht.zza < 29 || !mediaCodecInfoZzb.isAlias()) {
                    String name = mediaCodecInfoZzb.getName();
                    if (mediaCodecInfoZzb.isEncoder() || ((!zZzc && name.endsWith(".secure")) || ((zzaht.zza < 21 && ("CIPAACDecoder".equals(name) || "CIPMP3Decoder".equals(name) || "CIPVorbisDecoder".equals(name) || "CIPAMRNBDecoder".equals(name) || "AACDecoder".equals(name) || "MP3Decoder".equals(name))) || ((zzaht.zza < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals(name) && ("a70".equals(zzaht.zzb) || ("Xiaomi".equals(zzaht.zzc) && zzaht.zzb.startsWith("HM")))) || ((zzaht.zza == 16 && "OMX.qcom.audio.decoder.mp3".equals(name) && ("dlxu".equals(zzaht.zzb) || "protou".equals(zzaht.zzb) || "ville".equals(zzaht.zzb) || "villeplus".equals(zzaht.zzb) || "villec2".equals(zzaht.zzb) || zzaht.zzb.startsWith("gee") || "C6602".equals(zzaht.zzb) || "C6603".equals(zzaht.zzb) || "C6606".equals(zzaht.zzb) || "C6616".equals(zzaht.zzb) || "L36h".equals(zzaht.zzb) || "SO-02E".equals(zzaht.zzb))) || ((zzaht.zza == 16 && "OMX.qcom.audio.decoder.aac".equals(name) && ("C1504".equals(zzaht.zzb) || "C1505".equals(zzaht.zzb) || "C1604".equals(zzaht.zzb) || "C1605".equals(zzaht.zzb))) || ((zzaht.zza < 24 && (("OMX.SEC.aac.dec".equals(name) || "OMX.Exynos.AAC.Decoder".equals(name)) && "samsung".equals(zzaht.zzc) && (zzaht.zzb.startsWith("zeroflte") || zzaht.zzb.startsWith("zerolte") || zzaht.zzb.startsWith("zenlte") || "SC-05G".equals(zzaht.zzb) || "marinelteatt".equals(zzaht.zzb) || "404SC".equals(zzaht.zzb) || "SC-04G".equals(zzaht.zzb) || "SCV31".equals(zzaht.zzb)))) || ((zzaht.zza <= 19 && "OMX.SEC.vp8.dec".equals(name) && "samsung".equals(zzaht.zzc) && (zzaht.zzb.startsWith("d2") || zzaht.zzb.startsWith("serrano") || zzaht.zzb.startsWith("jflte") || zzaht.zzb.startsWith("santos") || zzaht.zzb.startsWith("t0"))) || ((zzaht.zza <= 19 && zzaht.zzb.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(name)) || (MimeTypes.AUDIO_E_AC3_JOC.equals(str5) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(name))))))))))) {
                        i = i3;
                        i2 = iZza;
                        str4 = str5;
                    } else {
                        String[] supportedTypes = mediaCodecInfoZzb.getSupportedTypes();
                        int length = supportedTypes.length;
                        int i4 = 0;
                        while (true) {
                            if (i4 < length) {
                                str = supportedTypes[i4];
                                if (!str.equalsIgnoreCase(str5)) {
                                    i4++;
                                }
                            } else if (str5.equals(MimeTypes.VIDEO_DOLBY_VISION)) {
                                if (!"OMX.MS.HEVCDV.Decoder".equals(name)) {
                                    if (!"OMX.RTK.video.decoder".equals(name) && !"OMX.realtek.video.decoder.tunneled".equals(name)) {
                                        str2 = null;
                                        break;
                                    }
                                    str = "video/dv_hevc";
                                } else {
                                    str = "video/hevcdv";
                                }
                            } else if (str5.equals(MimeTypes.AUDIO_ALAC) && "OMX.lge.alac.decoder".equals(name)) {
                                str = "audio/x-lg-alac";
                            } else {
                                if (!str5.equals(MimeTypes.AUDIO_FLAC) || !"OMX.lge.flac.decoder".equals(name)) {
                                    str2 = null;
                                    break;
                                }
                                str = "audio/x-lg-flac";
                            }
                            str2 = str;
                            break;
                        }
                        if (str2 != null) {
                            try {
                                MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoZzb.getCapabilitiesForType(str2);
                                boolean zZzd2 = zzxjVar.zzd("tunneled-playback", str2, capabilitiesForType);
                                boolean zZze2 = zzxjVar.zze("tunneled-playback", str2, capabilitiesForType);
                                if (zzxhVar.zzc) {
                                    if (zZzd2) {
                                        zZzd = zzxjVar.zzd("secure-playback", str2, capabilitiesForType);
                                        zZze = zzxjVar.zze("secure-playback", str2, capabilitiesForType);
                                        if (zzxhVar.zzb) {
                                            if (zZzd) {
                                                zZzd = true;
                                                if (zzaht.zza >= 29) {
                                                    zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                                } else if (zzh(mediaCodecInfoZzb)) {
                                                    zIsHardwareAccelerated = false;
                                                } else {
                                                    zIsHardwareAccelerated = true;
                                                }
                                                boolean zZzh = zzh(mediaCodecInfoZzb);
                                                if (zzaht.zza >= 29) {
                                                    zIsVendor = mediaCodecInfoZzb.isVendor();
                                                } else {
                                                    strZzu = zzaht.zzu(mediaCodecInfoZzb.getName());
                                                    if (strZzu.startsWith("omx.google.")) {
                                                        zIsVendor = false;
                                                    } else {
                                                        zIsVendor = false;
                                                    }
                                                }
                                                if (zZzc) {
                                                    str3 = name;
                                                    i = i3;
                                                    i2 = iZza;
                                                    str4 = str5;
                                                    if (zZzc) {
                                                        continue;
                                                    }
                                                } else {
                                                    str3 = name;
                                                    i = i3;
                                                    i2 = iZza;
                                                    str4 = str5;
                                                    if (zZzc) {
                                                        continue;
                                                    }
                                                }
                                            }
                                        } else if (!zZze) {
                                            if (zzaht.zza >= 29) {
                                                zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                            } else if (zzh(mediaCodecInfoZzb)) {
                                                zIsHardwareAccelerated = true;
                                            } else {
                                                zIsHardwareAccelerated = false;
                                            }
                                            boolean zZzh2 = zzh(mediaCodecInfoZzb);
                                            if (zzaht.zza >= 29) {
                                                zIsVendor = mediaCodecInfoZzb.isVendor();
                                            } else {
                                                strZzu = zzaht.zzu(mediaCodecInfoZzb.getName());
                                                if (strZzu.startsWith("omx.google.")) {
                                                    zIsVendor = false;
                                                } else {
                                                    zIsVendor = false;
                                                }
                                            }
                                            if (zZzc) {
                                                str3 = name;
                                                i = i3;
                                                i2 = iZza;
                                                str4 = str5;
                                                if (zZzc) {
                                                    continue;
                                                }
                                            } else {
                                                str3 = name;
                                                i = i3;
                                                i2 = iZza;
                                                str4 = str5;
                                                if (zZzc) {
                                                    continue;
                                                }
                                            }
                                        }
                                    }
                                } else if (!zZze2) {
                                    zZzd = zzxjVar.zzd("secure-playback", str2, capabilitiesForType);
                                    zZze = zzxjVar.zze("secure-playback", str2, capabilitiesForType);
                                    if (zzxhVar.zzb) {
                                        if (!zZze) {
                                            if (zzaht.zza >= 29) {
                                                zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                            } else if (zzh(mediaCodecInfoZzb)) {
                                                zIsHardwareAccelerated = true;
                                            } else {
                                                zIsHardwareAccelerated = false;
                                            }
                                            boolean zZzh3 = zzh(mediaCodecInfoZzb);
                                            if (zzaht.zza >= 29) {
                                                zIsVendor = mediaCodecInfoZzb.isVendor();
                                            } else {
                                                strZzu = zzaht.zzu(mediaCodecInfoZzb.getName());
                                                if (strZzu.startsWith("omx.google.") || strZzu.startsWith("c2.android.") || strZzu.startsWith("c2.google.")) {
                                                    zIsVendor = false;
                                                } else {
                                                    zIsVendor = true;
                                                }
                                            }
                                            if ((zZzc || zzxhVar.zzb != zZzd) && (zZzc || zzxhVar.zzb)) {
                                                str3 = name;
                                                i = i3;
                                                i2 = iZza;
                                                str4 = str5;
                                                if (zZzc && zZzd) {
                                                    arrayList.add(zzwx.zza(String.valueOf(str3).concat(".secure"), str4, str2, capabilitiesForType, zIsHardwareAccelerated, zZzh3, zIsVendor, false, true));
                                                    return arrayList;
                                                }
                                            } else {
                                                str3 = name;
                                                i = i3;
                                                i2 = iZza;
                                                str4 = str5;
                                                try {
                                                    arrayList.add(zzwx.zza(name, str5, str2, capabilitiesForType, zIsHardwareAccelerated, zZzh3, zIsVendor, false, false));
                                                } catch (Exception e) {
                                                    e = e;
                                                    if (zzaht.zza > 23 || arrayList.isEmpty()) {
                                                        String str6 = str3;
                                                        StringBuilder sb = new StringBuilder(String.valueOf(str6).length() + 25 + str2.length());
                                                        sb.append("Failed to query codec ");
                                                        sb.append(str6);
                                                        sb.append(" (");
                                                        sb.append(str2);
                                                        sb.append(")");
                                                        Log.e("MediaCodecUtil", sb.toString());
                                                        throw e;
                                                    }
                                                    StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 46);
                                                    sb2.append("Skipping codec ");
                                                    sb2.append(str3);
                                                    sb2.append(" (failed to query capabilities)");
                                                    Log.e("MediaCodecUtil", sb2.toString());
                                                }
                                            }
                                        }
                                    } else if (zZzd) {
                                        zZzd = true;
                                        if (zzaht.zza >= 29) {
                                            zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                        } else if (zzh(mediaCodecInfoZzb)) {
                                            zIsHardwareAccelerated = true;
                                        } else {
                                            zIsHardwareAccelerated = false;
                                        }
                                        boolean zZzh4 = zzh(mediaCodecInfoZzb);
                                        if (zzaht.zza >= 29) {
                                            zIsVendor = mediaCodecInfoZzb.isVendor();
                                        } else {
                                            strZzu = zzaht.zzu(mediaCodecInfoZzb.getName());
                                            if (strZzu.startsWith("omx.google.")) {
                                                zIsVendor = false;
                                            } else {
                                                zIsVendor = false;
                                            }
                                        }
                                        if (zZzc) {
                                            str3 = name;
                                            i = i3;
                                            i2 = iZza;
                                            str4 = str5;
                                            if (zZzc) {
                                                continue;
                                            }
                                        } else {
                                            str3 = name;
                                            i = i3;
                                            i2 = iZza;
                                            str4 = str5;
                                            if (zZzc) {
                                                continue;
                                            }
                                        }
                                    }
                                }
                                i = i3;
                                i2 = iZza;
                                str4 = str5;
                            } catch (Exception e2) {
                                e = e2;
                                str3 = name;
                                i = i3;
                                i2 = iZza;
                                str4 = str5;
                            }
                        } else {
                            i = i3;
                            i2 = iZza;
                            str4 = str5;
                        }
                    }
                } else {
                    i = i3;
                    i2 = iZza;
                    str4 = str5;
                }
                i3 = i + 1;
                str5 = str4;
            }
            return arrayList;
        } catch (Exception e3) {
            throw new zzxi(e3, null);
        }
    }

    private static boolean zzh(MediaCodecInfo mediaCodecInfo) {
        if (zzaht.zza >= 29) {
            return mediaCodecInfo.isSoftwareOnly();
        }
        String strZzu = zzaht.zzu(mediaCodecInfo.getName());
        if (strZzu.startsWith("arc.")) {
            return false;
        }
        return strZzu.startsWith("omx.google.") || strZzu.startsWith("omx.ffmpeg.") || (strZzu.startsWith("omx.sec.") && strZzu.contains(".sw.")) || strZzu.equals("omx.qcom.video.decoder.hevcswvdec") || strZzu.startsWith("c2.android.") || strZzu.startsWith("c2.google.") || !(strZzu.startsWith("omx.") || strZzu.startsWith("c2."));
    }

    private static <T> void zzi(List<T> list, final zzxm<T> zzxmVar) {
        Collections.sort(list, new Comparator(zzxmVar) { // from class: com.google.android.gms.internal.ads.zzxf
            private final zzxm zza;

            {
                this.zza = zzxmVar;
            }

            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                zzxm zzxmVar2 = this.zza;
                int i = zzxn.zza;
                return zzxmVar2.zza(obj2) - zzxmVar2.zza(obj);
            }
        });
    }
}
