package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzags {
    private static final ArrayList<zzagq> zza = new ArrayList<>();
    private static final Pattern zzb = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    public static boolean zza(String str) {
        return MimeTypes.BASE_TYPE_AUDIO.equals(zzi(str));
    }

    public static boolean zzb(String str) {
        return "video".equals(zzi(str));
    }

    public static String zzd(String str) {
        zzagr zzagrVarZzh;
        String strZzu = zzaht.zzu(str.trim());
        if (strZzu.startsWith("avc1") || strZzu.startsWith("avc3")) {
            return MimeTypes.VIDEO_H264;
        }
        if (strZzu.startsWith("hev1") || strZzu.startsWith("hvc1")) {
            return MimeTypes.VIDEO_H265;
        }
        if (strZzu.startsWith("dvav") || strZzu.startsWith("dva1") || strZzu.startsWith("dvhe") || strZzu.startsWith("dvh1")) {
            return MimeTypes.VIDEO_DOLBY_VISION;
        }
        if (strZzu.startsWith("av01")) {
            return MimeTypes.VIDEO_AV1;
        }
        if (strZzu.startsWith("vp9") || strZzu.startsWith("vp09")) {
            return MimeTypes.VIDEO_VP9;
        }
        if (strZzu.startsWith("vp8") || strZzu.startsWith("vp08")) {
            return MimeTypes.VIDEO_VP8;
        }
        String strZze = null;
        if (strZzu.startsWith("mp4a")) {
            if (strZzu.startsWith("mp4a.") && (zzagrVarZzh = zzh(strZzu)) != null) {
                strZze = zze(zzagrVarZzh.zza);
            }
            return strZze == null ? MimeTypes.AUDIO_AAC : strZze;
        }
        if (strZzu.startsWith("ac-3") || strZzu.startsWith("dac3")) {
            return MimeTypes.AUDIO_AC3;
        }
        if (strZzu.startsWith("ec-3") || strZzu.startsWith("dec3")) {
            return MimeTypes.AUDIO_E_AC3;
        }
        if (strZzu.startsWith("ec+3")) {
            return MimeTypes.AUDIO_E_AC3_JOC;
        }
        if (strZzu.startsWith("ac-4") || strZzu.startsWith("dac4")) {
            return MimeTypes.AUDIO_AC4;
        }
        if (strZzu.startsWith("dtsc") || strZzu.startsWith("dtse")) {
            return MimeTypes.AUDIO_DTS;
        }
        if (strZzu.startsWith("dtsh") || strZzu.startsWith("dtsl")) {
            return MimeTypes.AUDIO_DTS_HD;
        }
        if (strZzu.startsWith("opus")) {
            return MimeTypes.AUDIO_OPUS;
        }
        if (strZzu.startsWith("vorbis")) {
            return MimeTypes.AUDIO_VORBIS;
        }
        if (strZzu.startsWith("flac")) {
            return MimeTypes.AUDIO_FLAC;
        }
        if (strZzu.startsWith("stpp")) {
            return MimeTypes.APPLICATION_TTML;
        }
        if (strZzu.startsWith("wvtt")) {
            return MimeTypes.TEXT_VTT;
        }
        if (strZzu.contains("cea708")) {
            return MimeTypes.APPLICATION_CEA708;
        }
        if (strZzu.contains("eia608") || strZzu.contains("cea608")) {
            return MimeTypes.APPLICATION_CEA608;
        }
        int size = zza.size();
        for (int i = 0; i < size; i++) {
            zzagq zzagqVar = zza.get(i);
            String str2 = zzagqVar.zzb;
            if (strZzu.startsWith(null)) {
                String str3 = zzagqVar.zza;
                break;
            }
        }
        return null;
    }

    public static String zze(int i) {
        if (i == 32) {
            return MimeTypes.VIDEO_MP4V;
        }
        if (i == 33) {
            return MimeTypes.VIDEO_H264;
        }
        if (i == 35) {
            return MimeTypes.VIDEO_H265;
        }
        if (i == 64) {
            return MimeTypes.AUDIO_AAC;
        }
        if (i == 163) {
            return MimeTypes.VIDEO_VC1;
        }
        if (i == 177) {
            return MimeTypes.VIDEO_VP9;
        }
        if (i == 165) {
            return MimeTypes.AUDIO_AC3;
        }
        if (i == 166) {
            return MimeTypes.AUDIO_E_AC3;
        }
        switch (i) {
            case 96:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
                return MimeTypes.VIDEO_MPEG2;
            case 102:
            case 103:
            case 104:
                return MimeTypes.AUDIO_AAC;
            case 105:
            case 107:
                return MimeTypes.AUDIO_MPEG;
            case 106:
                return MimeTypes.VIDEO_MPEG;
            default:
                switch (i) {
                    case 169:
                    case TsExtractor.TS_STREAM_TYPE_AC4 /* 172 */:
                        return MimeTypes.AUDIO_DTS;
                    case 170:
                    case 171:
                        return MimeTypes.AUDIO_DTS_HD;
                    case 173:
                        return MimeTypes.AUDIO_OPUS;
                    case 174:
                        return MimeTypes.AUDIO_AC4;
                    default:
                        return null;
                }
        }
    }

    public static int zzf(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (zza(str)) {
            return 1;
        }
        if (zzb(str)) {
            return 2;
        }
        if ("text".equals(zzi(str)) || MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str) || MimeTypes.APPLICATION_MP4CEA608.equals(str) || MimeTypes.APPLICATION_SUBRIP.equals(str) || MimeTypes.APPLICATION_TTML.equals(str) || MimeTypes.APPLICATION_TX3G.equals(str) || MimeTypes.APPLICATION_MP4VTT.equals(str) || MimeTypes.APPLICATION_RAWCC.equals(str) || MimeTypes.APPLICATION_VOBSUB.equals(str) || MimeTypes.APPLICATION_PGS.equals(str) || MimeTypes.APPLICATION_DVBSUBS.equals(str)) {
            return 3;
        }
        if (MimeTypes.APPLICATION_ID3.equals(str) || MimeTypes.APPLICATION_EMSG.equals(str) || MimeTypes.APPLICATION_SCTE35.equals(str)) {
            return 5;
        }
        if (MimeTypes.APPLICATION_CAMERA_MOTION.equals(str)) {
            return 6;
        }
        int size = zza.size();
        for (int i = 0; i < size; i++) {
            zzagq zzagqVar = zza.get(i);
            String str2 = zzagqVar.zza;
            if (str.equals(null)) {
                int i2 = zzagqVar.zzc;
                return 0;
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0034  */
    public static String zzg(String str) {
        byte b;
        int iHashCode = str.hashCode();
        if (iHashCode != -1007807498) {
            if (iHashCode != -586683234) {
                if (iHashCode == 187090231 && str.equals("audio/mp3")) {
                    b = 1;
                } else {
                    b = -1;
                }
            } else if (str.equals("audio/x-wav")) {
                b = 2;
            } else {
                b = -1;
            }
        } else if (str.equals("audio/x-flac")) {
            b = 0;
        } else {
            b = -1;
        }
        if (b == 0) {
            return MimeTypes.AUDIO_FLAC;
        }
        if (b != 1) {
            return b != 2 ? str : MimeTypes.AUDIO_WAV;
        }
        return MimeTypes.AUDIO_MPEG;
    }

    static zzagr zzh(String str) {
        Matcher matcher = zzb.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String strGroup = matcher.group(1);
        if (strGroup == null) {
            throw null;
        }
        String strGroup2 = matcher.group(2);
        try {
            return new zzagr(Integer.parseInt(strGroup, 16), strGroup2 != null ? Integer.parseInt(strGroup2) : 0);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    private static String zzi(String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, iIndexOf);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:41:0x0084  */
    public static boolean zzc(String str, String str2) {
        zzagr zzagrVarZzh;
        if (str == null) {
            return false;
        }
        char c = '\n';
        switch (str) {
            case "audio/mpeg":
            case "audio/mpeg-L1":
            case "audio/mpeg-L2":
            case "audio/raw":
            case "audio/g711-alaw":
            case "audio/g711-mlaw":
            case "audio/flac":
            case "audio/ac3":
            case "audio/eac3":
            case "audio/eac3-joc":
                return true;
            case "audio/mp4a-latm":
                if (str2 == null || (zzagrVarZzh = zzh(str2)) == null) {
                    return false;
                }
                int i = zzagrVarZzh.zzb;
                int i2 = zzlu.zza;
                if (i != 2) {
                    if (i == 5) {
                        c = 11;
                    } else if (i == 29) {
                        c = '\f';
                    } else if (i == 42) {
                        c = 16;
                    } else if (i != 22) {
                        c = i != 23 ? (char) 0 : (char) 15;
                    } else {
                        c = 0;
                    }
                }
                return (c == 0 || c == 16) ? false : true;
            default:
                return false;
        }
    }
}
