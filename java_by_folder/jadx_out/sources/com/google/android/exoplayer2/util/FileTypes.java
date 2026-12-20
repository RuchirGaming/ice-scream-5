package com.google.android.exoplayer2.util;

import android.net.Uri;
import com.google.common.base.Ascii;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class FileTypes {
    public static final int AC3 = 0;
    public static final int AC4 = 1;
    public static final int ADTS = 2;
    public static final int AMR = 3;
    private static final String EXTENSION_AAC = ".aac";
    private static final String EXTENSION_AC3 = ".ac3";
    private static final String EXTENSION_AC4 = ".ac4";
    private static final String EXTENSION_ADTS = ".adts";
    private static final String EXTENSION_AMR = ".amr";
    private static final String EXTENSION_EC3 = ".ec3";
    private static final String EXTENSION_FLAC = ".flac";
    private static final String EXTENSION_FLV = ".flv";
    private static final String EXTENSION_JPEG = ".jpeg";
    private static final String EXTENSION_JPG = ".jpg";
    private static final String EXTENSION_M2P = ".m2p";
    private static final String EXTENSION_MP3 = ".mp3";
    private static final String EXTENSION_MP4 = ".mp4";
    private static final String EXTENSION_MPEG = ".mpeg";
    private static final String EXTENSION_MPG = ".mpg";
    private static final String EXTENSION_OPUS = ".opus";
    private static final String EXTENSION_PREFIX_CMF = ".cmf";
    private static final String EXTENSION_PREFIX_M4 = ".m4";
    private static final String EXTENSION_PREFIX_MK = ".mk";
    private static final String EXTENSION_PREFIX_MP4 = ".mp4";
    private static final String EXTENSION_PREFIX_OG = ".og";
    private static final String EXTENSION_PREFIX_TS = ".ts";
    private static final String EXTENSION_PS = ".ps";
    private static final String EXTENSION_TS = ".ts";
    private static final String EXTENSION_VTT = ".vtt";
    private static final String EXTENSION_WAV = ".wav";
    private static final String EXTENSION_WAVE = ".wave";
    private static final String EXTENSION_WEBM = ".webm";
    private static final String EXTENSION_WEBVTT = ".webvtt";
    public static final int FLAC = 4;
    public static final int FLV = 5;
    static final String HEADER_CONTENT_TYPE = "Content-Type";
    public static final int JPEG = 14;
    public static final int MATROSKA = 6;
    public static final int MP3 = 7;
    public static final int MP4 = 8;
    public static final int OGG = 9;
    public static final int PS = 10;
    public static final int TS = 11;
    public static final int UNKNOWN = -1;
    public static final int WAV = 12;
    public static final int WEBVTT = 13;

    /* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Type {
    }

    private FileTypes() {
    }

    public static int inferFileTypeFromResponseHeaders(Map<String, List<String>> map) {
        List<String> list = map.get("Content-Type");
        return inferFileTypeFromMimeType((list == null || list.isEmpty()) ? null : list.get(0));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:80:0x0136  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static int inferFileTypeFromMimeType(String str) {
        byte b;
        if (str == null) {
            return -1;
        }
        String strNormalizeMimeType = MimeTypes.normalizeMimeType(str);
        switch (strNormalizeMimeType.hashCode()) {
            case -2123537834:
                if (!strNormalizeMimeType.equals(MimeTypes.AUDIO_E_AC3_JOC)) {
                    b = -1;
                } else {
                    b = 2;
                }
                break;
            case -1662384011:
                if (!strNormalizeMimeType.equals(MimeTypes.VIDEO_PS)) {
                    b = -1;
                } else {
                    b = 19;
                }
                break;
            case -1662384007:
                if (!strNormalizeMimeType.equals(MimeTypes.VIDEO_MP2T)) {
                    b = -1;
                } else {
                    b = Ascii.DC4;
                }
                break;
            case -1662095187:
                if (!strNormalizeMimeType.equals(MimeTypes.VIDEO_WEBM)) {
                    b = -1;
                } else {
                    b = Ascii.VT;
                }
                break;
            case -1606874997:
                if (!strNormalizeMimeType.equals(MimeTypes.AUDIO_AMR_WB)) {
                    b = -1;
                } else {
                    b = 6;
                }
                break;
            case -1487394660:
                if (!strNormalizeMimeType.equals(MimeTypes.IMAGE_JPEG)) {
                    b = -1;
                } else {
                    b = Ascii.ETB;
                }
                break;
            case -1248337486:
                if (!strNormalizeMimeType.equals(MimeTypes.APPLICATION_MP4)) {
                    b = -1;
                } else {
                    b = 17;
                }
                break;
            case -1004728940:
                if (!strNormalizeMimeType.equals(MimeTypes.TEXT_VTT)) {
                    b = -1;
                } else {
                    b = Ascii.SYN;
                }
                break;
            case -387023398:
                if (!strNormalizeMimeType.equals(MimeTypes.AUDIO_MATROSKA)) {
                    b = -1;
                } else {
                    b = 10;
                }
                break;
            case -43467528:
                if (!strNormalizeMimeType.equals(MimeTypes.APPLICATION_WEBM)) {
                    b = -1;
                } else {
                    b = Ascii.CR;
                }
                break;
            case 13915911:
                if (!strNormalizeMimeType.equals(MimeTypes.VIDEO_FLV)) {
                    b = -1;
                } else {
                    b = 8;
                }
                break;
            case 187078296:
                if (!strNormalizeMimeType.equals(MimeTypes.AUDIO_AC3)) {
                    b = -1;
                } else {
                    b = 0;
                }
                break;
            case 187078297:
                if (!strNormalizeMimeType.equals(MimeTypes.AUDIO_AC4)) {
                    b = -1;
                } else {
                    b = 3;
                }
                break;
            case 187078669:
                if (!strNormalizeMimeType.equals(MimeTypes.AUDIO_AMR)) {
                    b = -1;
                } else {
                    b = 4;
                }
                break;
            case 187090232:
                if (!strNormalizeMimeType.equals(MimeTypes.AUDIO_MP4)) {
                    b = -1;
                } else {
                    b = Ascii.DLE;
                }
                break;
            case 187091926:
                if (!strNormalizeMimeType.equals(MimeTypes.AUDIO_OGG)) {
                    b = -1;
                } else {
                    b = Ascii.DC2;
                }
                break;
            case 187099443:
                if (!strNormalizeMimeType.equals(MimeTypes.AUDIO_WAV)) {
                    b = -1;
                } else {
                    b = Ascii.NAK;
                }
                break;
            case 1331848029:
                if (!strNormalizeMimeType.equals(MimeTypes.VIDEO_MP4)) {
                    b = -1;
                } else {
                    b = Ascii.SI;
                }
                break;
            case 1503095341:
                if (!strNormalizeMimeType.equals(MimeTypes.AUDIO_AMR_NB)) {
                    b = -1;
                } else {
                    b = 5;
                }
                break;
            case 1504578661:
                if (!strNormalizeMimeType.equals(MimeTypes.AUDIO_E_AC3)) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case 1504619009:
                if (!strNormalizeMimeType.equals(MimeTypes.AUDIO_FLAC)) {
                    b = -1;
                } else {
                    b = 7;
                }
                break;
            case 1504831518:
                if (!strNormalizeMimeType.equals(MimeTypes.AUDIO_MPEG)) {
                    b = -1;
                } else {
                    b = Ascii.SO;
                }
                break;
            case 1505118770:
                if (!strNormalizeMimeType.equals(MimeTypes.AUDIO_WEBM)) {
                    b = -1;
                } else {
                    b = Ascii.FF;
                }
                break;
            case 2039520277:
                if (!strNormalizeMimeType.equals(MimeTypes.VIDEO_MATROSKA)) {
                    b = -1;
                } else {
                    b = 9;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
            case 1:
            case 2:
                return 0;
            case 3:
                return 1;
            case 4:
            case 5:
            case 6:
                return 3;
            case 7:
                return 4;
            case 8:
                return 5;
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                return 6;
            case 14:
                return 7;
            case 15:
            case 16:
            case 17:
                return 8;
            case 18:
                return 9;
            case 19:
                return 10;
            case 20:
                return 11;
            case 21:
                return 12;
            case 22:
                return 13;
            case 23:
                return 14;
            default:
                return -1;
        }
    }

    public static int inferFileTypeFromUri(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return -1;
        }
        if (lastPathSegment.endsWith(EXTENSION_AC3) || lastPathSegment.endsWith(EXTENSION_EC3)) {
            return 0;
        }
        if (lastPathSegment.endsWith(EXTENSION_AC4)) {
            return 1;
        }
        if (lastPathSegment.endsWith(EXTENSION_ADTS) || lastPathSegment.endsWith(EXTENSION_AAC)) {
            return 2;
        }
        if (lastPathSegment.endsWith(EXTENSION_AMR)) {
            return 3;
        }
        if (lastPathSegment.endsWith(EXTENSION_FLAC)) {
            return 4;
        }
        if (lastPathSegment.endsWith(EXTENSION_FLV)) {
            return 5;
        }
        if (lastPathSegment.startsWith(EXTENSION_PREFIX_MK, lastPathSegment.length() - 4) || lastPathSegment.endsWith(EXTENSION_WEBM)) {
            return 6;
        }
        if (lastPathSegment.endsWith(EXTENSION_MP3)) {
            return 7;
        }
        if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(EXTENSION_PREFIX_M4, lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(EXTENSION_PREFIX_CMF, lastPathSegment.length() - 5)) {
            return 8;
        }
        if (lastPathSegment.startsWith(EXTENSION_PREFIX_OG, lastPathSegment.length() - 4) || lastPathSegment.endsWith(EXTENSION_OPUS)) {
            return 9;
        }
        if (lastPathSegment.endsWith(EXTENSION_PS) || lastPathSegment.endsWith(EXTENSION_MPEG) || lastPathSegment.endsWith(EXTENSION_MPG) || lastPathSegment.endsWith(EXTENSION_M2P)) {
            return 10;
        }
        if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
            return 11;
        }
        if (lastPathSegment.endsWith(EXTENSION_WAV) || lastPathSegment.endsWith(EXTENSION_WAVE)) {
            return 12;
        }
        if (lastPathSegment.endsWith(EXTENSION_VTT) || lastPathSegment.endsWith(EXTENSION_WEBVTT)) {
            return 13;
        }
        return (lastPathSegment.endsWith(EXTENSION_JPG) || lastPathSegment.endsWith(EXTENSION_JPEG)) ? 14 : -1;
    }
}
