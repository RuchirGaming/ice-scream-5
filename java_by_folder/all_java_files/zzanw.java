package com.google.android.gms.internal.ads;

import android.media.MediaCodecInfo;
import android.util.Log;
import android.util.Pair;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzanw {
    private static final SparseIntArray zzd;
    private static final SparseIntArray zze;
    private static final Map<String, Integer> zzf;
    private static final zzanl zza = zzanl.zza("OMX.google.raw.decoder");
    private static final Pattern zzb = Pattern.compile("^\\D?(\\d+)$");
    private static final HashMap<zzanr, List<zzanl>> zzc = new HashMap<>();
    private static int zzg = -1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        zzd = sparseIntArray;
        sparseIntArray.put(66, 1);
        zzd.put(77, 2);
        zzd.put(88, 4);
        zzd.put(100, 8);
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        zze = sparseIntArray2;
        sparseIntArray2.put(10, 1);
        zze.put(11, 4);
        zze.put(12, 8);
        zze.put(13, 16);
        zze.put(20, 32);
        zze.put(21, 64);
        zze.put(22, 128);
        zze.put(30, 256);
        zze.put(31, 512);
        zze.put(32, 1024);
        zze.put(40, 2048);
        zze.put(41, 4096);
        zze.put(42, 8192);
        zze.put(50, 16384);
        zze.put(51, 32768);
        zze.put(52, 65536);
        HashMap map = new HashMap();
        zzf = map;
        map.put("L30", 1);
        zzf.put("L60", 4);
        zzf.put("L63", 16);
        zzf.put("L90", 64);
        zzf.put("L93", 256);
        zzf.put("L120", 1024);
        zzf.put("L123", 4096);
        zzf.put("L150", 16384);
        zzf.put("L153", 65536);
        zzf.put("L156", 262144);
        zzf.put("L180", 1048576);
        zzf.put("L183", 4194304);
        zzf.put("L186", 16777216);
        zzf.put("H30", 2);
        zzf.put("H60", 8);
        zzf.put("H63", 32);
        zzf.put("H90", 128);
        zzf.put("H93", 512);
        zzf.put("H120", 2048);
        zzf.put("H123", 8192);
        zzf.put("H150", 32768);
        zzf.put("H153", 131072);
        zzf.put("H156", 524288);
        zzf.put("H180", 2097152);
        zzf.put("H183", 8388608);
        zzf.put("H186", 33554432);
    }

    public static zzanl zza(String str, boolean z) throws zzans {
        List<zzanl> listZzb = zzb(str, z);
        if (listZzb.isEmpty()) {
            return null;
        }
        return listZzb.get(0);
    }

    public static synchronized List<zzanl> zzb(String str, boolean z) throws zzans {
        zzanr zzanrVar = new zzanr(str, z);
        List<zzanl> list = zzc.get(zzanrVar);
        if (list != null) {
            return list;
        }
        List<zzanl> listZze = zze(zzanrVar, zzarj.zza >= 21 ? new zzanv(z) : new zzanu(null));
        if (z && listZze.isEmpty() && zzarj.zza >= 21 && zzarj.zza <= 23) {
            listZze = zze(zzanrVar, new zzanu(null));
            if (!listZze.isEmpty()) {
                String str2 = listZze.get(0).zza;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 63 + String.valueOf(str2).length());
                sb.append("MediaCodecList API didn't list secure decoder for: ");
                sb.append(str);
                sb.append(". Assuming: ");
                sb.append(str2);
                Log.w("MediaCodecUtil", sb.toString());
            }
        }
        List<zzanl> listUnmodifiableList = Collections.unmodifiableList(listZze);
        zzc.put(zzanrVar, listUnmodifiableList);
        return listUnmodifiableList;
    }

    public static int zzc() throws zzans {
        if (zzg == -1) {
            int iMax = 0;
            zzanl zzanlVarZza = zza(MimeTypes.VIDEO_H264, false);
            if (zzanlVarZza != null) {
                MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrZzc = zzanlVarZza.zzc();
                int length = codecProfileLevelArrZzc.length;
                int iMax2 = 0;
                while (iMax < length) {
                    int i = codecProfileLevelArrZzc[iMax].level;
                    int i2 = 9437184;
                    if (i != 1 && i != 2) {
                        switch (i) {
                            case 8:
                            case 16:
                            case 32:
                                i2 = 101376;
                                break;
                            case 64:
                                i2 = 202752;
                                break;
                            case 128:
                            case 256:
                                i2 = 414720;
                                break;
                            case 512:
                                i2 = 921600;
                                break;
                            case 1024:
                                i2 = 1310720;
                                break;
                            case 2048:
                            case 4096:
                                i2 = 2097152;
                                break;
                            case 8192:
                                i2 = 2228224;
                                break;
                            case 16384:
                                i2 = 5652480;
                                break;
                            case 32768:
                            case 65536:
                                break;
                            default:
                                i2 = -1;
                                break;
                        }
                    } else {
                        i2 = 25344;
                    }
                    iMax2 = Math.max(i2, iMax2);
                    iMax++;
                }
                iMax = Math.max(iMax2, zzarj.zza >= 21 ? 345600 : 172800);
            }
            zzg = iMax;
        }
        return zzg;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x003c  */
    public static Pair<Integer, Integer> zzd(String str) {
        byte b;
        Integer numValueOf;
        Integer numValueOf2;
        String[] strArrSplit = str.split("\\.");
        int i = 2;
        switch (strArrSplit[0]) {
            case "avc1":
                b = 2;
                break;
            case "avc2":
                b = 3;
                break;
            case "hev1":
                b = 0;
                break;
            case "hvc1":
                b = 1;
                break;
            default:
                b = -1;
                break;
        }
        if (b != 0 && b != 1) {
            if (b != 2 && b != 3) {
                return null;
            }
            int length = strArrSplit.length;
            if (length < 2) {
                Log.w("MediaCodecUtil", str.length() != 0 ? "Ignoring malformed AVC codec string: ".concat(str) : new String("Ignoring malformed AVC codec string: "));
                return null;
            }
            try {
                if (strArrSplit[1].length() == 6) {
                    numValueOf = Integer.valueOf(Integer.parseInt(strArrSplit[1].substring(0, 2), 16));
                    numValueOf2 = Integer.valueOf(Integer.parseInt(strArrSplit[1].substring(4), 16));
                } else {
                    if (length < 3) {
                        Log.w("MediaCodecUtil", str.length() != 0 ? "Ignoring malformed AVC codec string: ".concat(str) : new String("Ignoring malformed AVC codec string: "));
                        return null;
                    }
                    numValueOf = Integer.valueOf(Integer.parseInt(strArrSplit[1]));
                    numValueOf2 = Integer.valueOf(Integer.parseInt(strArrSplit[2]));
                }
                return new Pair<>(Integer.valueOf(zzd.get(numValueOf.intValue())), Integer.valueOf(zze.get(numValueOf2.intValue())));
            } catch (NumberFormatException unused) {
                Log.w("MediaCodecUtil", str.length() != 0 ? "Ignoring malformed AVC codec string: ".concat(str) : new String("Ignoring malformed AVC codec string: "));
                return null;
            }
        }
        if (strArrSplit.length < 4) {
            Log.w("MediaCodecUtil", str.length() != 0 ? "Ignoring malformed HEVC codec string: ".concat(str) : new String("Ignoring malformed HEVC codec string: "));
            return null;
        }
        Matcher matcher = zzb.matcher(strArrSplit[1]);
        if (!matcher.matches()) {
            Log.w("MediaCodecUtil", str.length() != 0 ? "Ignoring malformed HEVC codec string: ".concat(str) : new String("Ignoring malformed HEVC codec string: "));
            return null;
        }
        String strGroup = matcher.group(1);
        if ("1".equals(strGroup)) {
            i = 1;
        } else if (!"2".equals(strGroup)) {
            String strValueOf = String.valueOf(strGroup);
            Log.w("MediaCodecUtil", strValueOf.length() != 0 ? "Unknown HEVC profile string: ".concat(strValueOf) : new String("Unknown HEVC profile string: "));
            return null;
        }
        Integer num = zzf.get(strArrSplit[3]);
        if (num != null) {
            return new Pair<>(Integer.valueOf(i), num);
        }
        String strValueOf2 = String.valueOf(matcher.group(1));
        Log.w("MediaCodecUtil", strValueOf2.length() != 0 ? "Unknown HEVC level string: ".concat(strValueOf2) : new String("Unknown HEVC level string: "));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:122:0x01f5  */
    private static List<zzanl> zze(zzanr zzanrVar, zzant zzantVar) throws zzans {
        int i;
        MediaCodecInfo mediaCodecInfo;
        boolean z;
        try {
            ArrayList arrayList = new ArrayList();
            String str = zzanrVar.zza;
            int iZza = zzantVar.zza();
            boolean zZzc = zzantVar.zzc();
            int i2 = 0;
            while (i2 < iZza) {
                MediaCodecInfo mediaCodecInfoZzb = zzantVar.zzb(i2);
                String name = mediaCodecInfoZzb.getName();
                if (!mediaCodecInfoZzb.isEncoder() && ((zZzc || !name.endsWith(".secure")) && ((zzarj.zza >= 21 || (!"CIPAACDecoder".equals(name) && !"CIPMP3Decoder".equals(name) && !"CIPVorbisDecoder".equals(name) && !"CIPAMRNBDecoder".equals(name) && !"AACDecoder".equals(name) && !"MP3Decoder".equals(name))) && ((zzarj.zza >= 18 || !"OMX.SEC.MP3.Decoder".equals(name)) && ((zzarj.zza >= 18 || !"OMX.MTK.AUDIO.DECODER.AAC".equals(name) || !"a70".equals(zzarj.zzb)) && ((zzarj.zza != 16 || !"OMX.qcom.audio.decoder.mp3".equals(name) || (!"dlxu".equals(zzarj.zzb) && !"protou".equals(zzarj.zzb) && !"ville".equals(zzarj.zzb) && !"villeplus".equals(zzarj.zzb) && !"villec2".equals(zzarj.zzb) && !zzarj.zzb.startsWith("gee") && !"C6602".equals(zzarj.zzb) && !"C6603".equals(zzarj.zzb) && !"C6606".equals(zzarj.zzb) && !"C6616".equals(zzarj.zzb) && !"L36h".equals(zzarj.zzb) && !"SO-02E".equals(zzarj.zzb))) && ((zzarj.zza != 16 || !"OMX.qcom.audio.decoder.aac".equals(name) || (!"C1504".equals(zzarj.zzb) && !"C1505".equals(zzarj.zzb) && !"C1604".equals(zzarj.zzb) && !"C1605".equals(zzarj.zzb))) && ((zzarj.zza > 19 || !"OMX.SEC.vp8.dec".equals(name) || !"samsung".equals(zzarj.zzc) || (!zzarj.zzb.startsWith("d2") && !zzarj.zzb.startsWith("serrano") && !zzarj.zzb.startsWith("jflte") && !zzarj.zzb.startsWith("santos") && !zzarj.zzb.startsWith("t0"))) && (zzarj.zza > 19 || !zzarj.zzb.startsWith("jflte") || !"OMX.qcom.video.decoder.vp8".equals(name)))))))))) {
                    String[] supportedTypes = mediaCodecInfoZzb.getSupportedTypes();
                    int length = supportedTypes.length;
                    int i3 = 0;
                    while (i3 < length) {
                        String str2 = supportedTypes[i3];
                        if (str2.equalsIgnoreCase(str)) {
                            try {
                                MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoZzb.getCapabilitiesForType(str2);
                                boolean zZzd = zzantVar.zzd(str, capabilitiesForType);
                                i = iZza;
                                mediaCodecInfo = mediaCodecInfoZzb;
                                if (zzarj.zza <= 22) {
                                    try {
                                        if ((zzarj.zzd.equals("ODROID-XU3") || zzarj.zzd.equals("Nexus 10")) && ("OMX.Exynos.AVC.Decoder".equals(name) || "OMX.Exynos.AVC.Decoder.secure".equals(name))) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                    } catch (Exception e) {
                                        e = e;
                                        if (zzarj.zza <= 23 || arrayList.isEmpty()) {
                                            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 25 + String.valueOf(str2).length());
                                            sb.append("Failed to query codec ");
                                            sb.append(name);
                                            sb.append(" (");
                                            sb.append(str2);
                                            sb.append(")");
                                            Log.e("MediaCodecUtil", sb.toString());
                                            throw e;
                                        }
                                        StringBuilder sb2 = new StringBuilder(String.valueOf(name).length() + 46);
                                        sb2.append("Skipping codec ");
                                        sb2.append(name);
                                        sb2.append(" (failed to query capabilities)");
                                        Log.e("MediaCodecUtil", sb2.toString());
                                        i3++;
                                        zzantVar = zzantVar;
                                        iZza = i;
                                        mediaCodecInfoZzb = mediaCodecInfo;
                                    }
                                } else {
                                    z = false;
                                }
                                if (zZzc && zzanrVar.zzb == zZzd) {
                                    arrayList.add(zzanl.zzb(name, str, capabilitiesForType, z, false));
                                } else if (!zZzc && !zzanrVar.zzb) {
                                    try {
                                        arrayList.add(zzanl.zzb(name, str, capabilitiesForType, z, false));
                                    } catch (Exception e2) {
                                        e = e2;
                                        if (zzarj.zza <= 23) {
                                        }
                                        StringBuilder sb3 = new StringBuilder(String.valueOf(name).length() + 25 + String.valueOf(str2).length());
                                        sb3.append("Failed to query codec ");
                                        sb3.append(name);
                                        sb3.append(" (");
                                        sb3.append(str2);
                                        sb3.append(")");
                                        Log.e("MediaCodecUtil", sb3.toString());
                                        throw e;
                                    }
                                } else if (!zZzc && zZzd) {
                                    arrayList.add(zzanl.zzb(String.valueOf(name).concat(".secure"), str, capabilitiesForType, z, true));
                                    return arrayList;
                                }
                            } catch (Exception e3) {
                                e = e3;
                                i = iZza;
                                mediaCodecInfo = mediaCodecInfoZzb;
                            }
                        } else {
                            i = iZza;
                            mediaCodecInfo = mediaCodecInfoZzb;
                        }
                        i3++;
                        zzantVar = zzantVar;
                        iZza = i;
                        mediaCodecInfoZzb = mediaCodecInfo;
                    }
                }
                i2++;
                iZza = iZza;
            }
            return arrayList;
        } catch (Exception e4) {
            throw new zzans(e4, null);
        }
    }
}
