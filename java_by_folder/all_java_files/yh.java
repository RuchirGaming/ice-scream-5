package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class yh {
    private static final ArrayList<a> a = new ArrayList<>();

    private static final class a {
        public final String a;
        public final String b;
        public final int c;
    }

    public static String a(int i) {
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

    public static boolean a(String str) {
        return MimeTypes.BASE_TYPE_AUDIO.equals(h(str));
    }

    public static boolean b(String str) {
        return "video".equals(h(str));
    }

    public static boolean c(String str) {
        return "text".equals(h(str));
    }

    public static boolean d(String str) {
        if (str == null) {
            return false;
        }
        switch (str) {
            case "audio/mpeg":
            case "audio/mpeg-L1":
            case "audio/mpeg-L2":
            case "audio/raw":
            case "audio/g711-alaw":
            case "audio/g711-mlaw":
            case "audio/opus":
            case "audio/flac":
            case "audio/ac3":
            case "audio/eac3":
            case "audio/eac3-joc":
                return true;
            default:
                return false;
        }
    }

    public static String e(String str) {
        String strA = null;
        if (str == null) {
            return null;
        }
        String strD = yw.d(str.trim());
        if (strD.startsWith("avc1") || strD.startsWith("avc3")) {
            return MimeTypes.VIDEO_H264;
        }
        if (strD.startsWith("hev1") || strD.startsWith("hvc1")) {
            return MimeTypes.VIDEO_H265;
        }
        if (strD.startsWith("dvav") || strD.startsWith("dva1") || strD.startsWith("dvhe") || strD.startsWith("dvh1")) {
            return MimeTypes.VIDEO_DOLBY_VISION;
        }
        if (strD.startsWith("av01")) {
            return MimeTypes.VIDEO_AV1;
        }
        if (strD.startsWith("vp9") || strD.startsWith("vp09")) {
            return MimeTypes.VIDEO_VP9;
        }
        if (strD.startsWith("vp8") || strD.startsWith("vp08")) {
            return MimeTypes.VIDEO_VP8;
        }
        if (strD.startsWith("mp4a")) {
            if (strD.startsWith("mp4a.")) {
                String strSubstring = strD.substring(5);
                if (strSubstring.length() >= 2) {
                    try {
                        strA = a(Integer.parseInt(yw.e(strSubstring.substring(0, 2)), 16));
                    } catch (NumberFormatException unused) {
                    }
                }
            }
            return strA == null ? MimeTypes.AUDIO_AAC : strA;
        }
        if (strD.startsWith("ac-3") || strD.startsWith("dac3")) {
            return MimeTypes.AUDIO_AC3;
        }
        if (strD.startsWith("ec-3") || strD.startsWith("dec3")) {
            return MimeTypes.AUDIO_E_AC3;
        }
        if (strD.startsWith("ec+3")) {
            return MimeTypes.AUDIO_E_AC3_JOC;
        }
        if (strD.startsWith("ac-4") || strD.startsWith("dac4")) {
            return MimeTypes.AUDIO_AC4;
        }
        if (strD.startsWith("dtsc") || strD.startsWith("dtse")) {
            return MimeTypes.AUDIO_DTS;
        }
        if (strD.startsWith("dtsh") || strD.startsWith("dtsl")) {
            return MimeTypes.AUDIO_DTS_HD;
        }
        if (strD.startsWith("opus")) {
            return MimeTypes.AUDIO_OPUS;
        }
        if (strD.startsWith("vorbis")) {
            return MimeTypes.AUDIO_VORBIS;
        }
        if (strD.startsWith("flac")) {
            return MimeTypes.AUDIO_FLAC;
        }
        if (strD.startsWith("stpp")) {
            return MimeTypes.APPLICATION_TTML;
        }
        if (strD.startsWith("wvtt")) {
            return MimeTypes.TEXT_VTT;
        }
        int size = a.size();
        for (int i = 0; i < size; i++) {
            a aVar = a.get(i);
            if (strD.startsWith(aVar.b)) {
                return aVar.a;
            }
        }
        return null;
    }

    public static int f(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (a(str)) {
            return 1;
        }
        if (b(str)) {
            return 2;
        }
        if (c(str) || MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str) || MimeTypes.APPLICATION_MP4CEA608.equals(str) || MimeTypes.APPLICATION_SUBRIP.equals(str) || MimeTypes.APPLICATION_TTML.equals(str) || MimeTypes.APPLICATION_TX3G.equals(str) || MimeTypes.APPLICATION_MP4VTT.equals(str) || MimeTypes.APPLICATION_RAWCC.equals(str) || MimeTypes.APPLICATION_VOBSUB.equals(str) || MimeTypes.APPLICATION_PGS.equals(str) || MimeTypes.APPLICATION_DVBSUBS.equals(str)) {
            return 3;
        }
        if (MimeTypes.APPLICATION_ID3.equals(str) || MimeTypes.APPLICATION_EMSG.equals(str) || MimeTypes.APPLICATION_SCTE35.equals(str)) {
            return 4;
        }
        if (MimeTypes.APPLICATION_CAMERA_MOTION.equals(str)) {
            return 5;
        }
        int size = a.size();
        for (int i = 0; i < size; i++) {
            a aVar = a.get(i);
            if (str.equals(aVar.a)) {
                return aVar.c;
            }
        }
        return -1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x005c  */
    public static int g(String str) {
        switch (str) {
            case "audio/mpeg":
                return 9;
            case "audio/ac3":
                return 5;
            case "audio/eac3":
                return 6;
            case "audio/eac3-joc":
                return 18;
            case "audio/ac4":
                return 17;
            case "audio/vnd.dts":
                return 7;
            case "audio/vnd.dts.hd":
                return 8;
            case "audio/true-hd":
                return 14;
            default:
                return 0;
        }
    }

    private static String h(String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, iIndexOf);
    }
}
