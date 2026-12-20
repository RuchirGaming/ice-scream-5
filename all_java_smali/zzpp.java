package com.google.android.gms.internal.ads;

import android.net.Uri;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.base.Ascii;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzpp implements zzpx {
    private static final int[] zza = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 14};
    private static final Constructor<? extends zzpr> zzc;

    static {
        Constructor<? extends zzpr> constructor = null;
        try {
            if (Boolean.TRUE.equals(Class.forName("com.google.android.exoplayer2.ext.flac.FlacLibrary").getMethod("isAvailable", new Class[0]).invoke(null, new Object[0]))) {
                constructor = Class.forName("com.google.android.exoplayer2.ext.flac.FlacExtractor").asSubclass(zzpr.class).getConstructor(Integer.TYPE);
            }
        } catch (ClassNotFoundException unused) {
        } catch (Exception e) {
            throw new RuntimeException("Error instantiating FLAC extension", e);
        }
        zzc = constructor;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x018a  */
    /* JADX WARN: Code duplicated, block: B:87:0x0157  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.zzpx
    public final synchronized zzpr[] zza(Uri uri, Map<String, List<String>> map) {
        ArrayList arrayList;
        byte b;
        int i;
        arrayList = new ArrayList(14);
        List<String> list = map.get("Content-Type");
        String str = null;
        if (list != null && !list.isEmpty()) {
            str = list.get(0);
        }
        int i2 = 10;
        if (str != null) {
            String strZzg = zzags.zzg(str);
            switch (strZzg.hashCode()) {
                case -2123537834:
                    if (strZzg.equals(MimeTypes.AUDIO_E_AC3_JOC)) {
                        b = 2;
                    } else {
                        b = -1;
                    }
                    break;
                case -1662384011:
                    if (strZzg.equals(MimeTypes.VIDEO_PS)) {
                        b = 19;
                    } else {
                        b = -1;
                    }
                    break;
                case -1662384007:
                    if (strZzg.equals(MimeTypes.VIDEO_MP2T)) {
                        b = Ascii.DC4;
                    } else {
                        b = -1;
                    }
                    break;
                case -1662095187:
                    if (strZzg.equals(MimeTypes.VIDEO_WEBM)) {
                        b = Ascii.VT;
                    } else {
                        b = -1;
                    }
                    break;
                case -1606874997:
                    if (strZzg.equals(MimeTypes.AUDIO_AMR_WB)) {
                        b = 6;
                    } else {
                        b = -1;
                    }
                    break;
                case -1487394660:
                    if (strZzg.equals(MimeTypes.IMAGE_JPEG)) {
                        b = Ascii.ETB;
                    } else {
                        b = -1;
                    }
                    break;
                case -1248337486:
                    if (strZzg.equals(MimeTypes.APPLICATION_MP4)) {
                        b = 17;
                    } else {
                        b = -1;
                    }
                    break;
                case -1004728940:
                    if (strZzg.equals(MimeTypes.TEXT_VTT)) {
                        b = Ascii.SYN;
                    } else {
                        b = -1;
                    }
                    break;
                case -387023398:
                    if (strZzg.equals(MimeTypes.AUDIO_MATROSKA)) {
                        b = 10;
                    } else {
                        b = -1;
                    }
                    break;
                case -43467528:
                    if (strZzg.equals(MimeTypes.APPLICATION_WEBM)) {
                        b = Ascii.CR;
                    } else {
                        b = -1;
                    }
                    break;
                case 13915911:
                    if (strZzg.equals(MimeTypes.VIDEO_FLV)) {
                        b = 8;
                    } else {
                        b = -1;
                    }
                    break;
                case 187078296:
                    if (strZzg.equals(MimeTypes.AUDIO_AC3)) {
                        b = 0;
                    } else {
                        b = -1;
                    }
                    break;
                case 187078297:
                    if (strZzg.equals(MimeTypes.AUDIO_AC4)) {
                        b = 3;
                    } else {
                        b = -1;
                    }
                    break;
                case 187078669:
                    if (strZzg.equals(MimeTypes.AUDIO_AMR)) {
                        b = 4;
                    } else {
                        b = -1;
                    }
                    break;
                case 187090232:
                    if (strZzg.equals(MimeTypes.AUDIO_MP4)) {
                        b = Ascii.DLE;
                    } else {
                        b = -1;
                    }
                    break;
                case 187091926:
                    if (strZzg.equals(MimeTypes.AUDIO_OGG)) {
                        b = Ascii.DC2;
                    } else {
                        b = -1;
                    }
                    break;
                case 187099443:
                    if (strZzg.equals(MimeTypes.AUDIO_WAV)) {
                        b = Ascii.NAK;
                    } else {
                        b = -1;
                    }
                    break;
                case 1331848029:
                    if (strZzg.equals(MimeTypes.VIDEO_MP4)) {
                        b = Ascii.SI;
                    } else {
                        b = -1;
                    }
                    break;
                case 1503095341:
                    if (strZzg.equals(MimeTypes.AUDIO_AMR_NB)) {
                        b = 5;
                    } else {
                        b = -1;
                    }
                    break;
                case 1504578661:
                    if (strZzg.equals(MimeTypes.AUDIO_E_AC3)) {
                        b = 1;
                    } else {
                        b = -1;
                    }
                    break;
                case 1504619009:
                    if (strZzg.equals(MimeTypes.AUDIO_FLAC)) {
                        b = 7;
                    } else {
                        b = -1;
                    }
                    break;
                case 1504831518:
                    if (strZzg.equals(MimeTypes.AUDIO_MPEG)) {
                        b = Ascii.SO;
                    } else {
                        b = -1;
                    }
                    break;
                case 1505118770:
                    if (strZzg.equals(MimeTypes.AUDIO_WEBM)) {
                        b = Ascii.FF;
                    } else {
                        b = -1;
                    }
                    break;
                case 2039520277:
                    if (strZzg.equals(MimeTypes.VIDEO_MATROSKA)) {
                        b = 9;
                    } else {
                        b = -1;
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
                    i = 0;
                    break;
                case 3:
                    i = 1;
                    break;
                case 4:
                case 5:
                case 6:
                    i = 3;
                    break;
                case 7:
                    i = 4;
                    break;
                case 8:
                    i = 5;
                    break;
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                    i = 6;
                    break;
                case 14:
                    i = 7;
                    break;
                case 15:
                case 16:
                case 17:
                    i = 8;
                    break;
                case 18:
                    i = 9;
                    break;
                case 19:
                    i = 10;
                    break;
                case 20:
                    i = 11;
                    break;
                case 21:
                    i = 12;
                    break;
                case 22:
                    i = 13;
                    break;
                case 23:
                    i = 14;
                    break;
                default:
                    i = -1;
                    break;
            }
        } else {
            i = -1;
        }
        if (i != -1) {
            zzb(i, arrayList);
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            i2 = -1;
        } else if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
            i2 = 0;
        } else if (lastPathSegment.endsWith(".ac4")) {
            i2 = 1;
        } else if (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) {
            i2 = 2;
        } else if (lastPathSegment.endsWith(".amr")) {
            i2 = 3;
        } else if (lastPathSegment.endsWith(".flac")) {
            i2 = 4;
        } else if (lastPathSegment.endsWith(".flv")) {
            i2 = 5;
        } else if (lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".webm")) {
            i2 = 6;
        } else if (lastPathSegment.endsWith(".mp3")) {
            i2 = 7;
        } else if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
            i2 = 8;
        } else if (lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".opus")) {
            i2 = 9;
        } else if (!lastPathSegment.endsWith(".ps") && !lastPathSegment.endsWith(".mpeg") && !lastPathSegment.endsWith(".mpg") && !lastPathSegment.endsWith(".m2p")) {
            if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
                i2 = 11;
            } else if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) {
                i2 = 12;
            } else if (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) {
                i2 = 13;
            } else if (lastPathSegment.endsWith(".jpg") || lastPathSegment.endsWith(".jpeg")) {
                i2 = 14;
            } else {
                i2 = -1;
            }
        }
        if (i2 != -1 && i2 != i) {
            zzb(i2, arrayList);
        }
        int[] iArr = zza;
        int length = iArr.length;
        for (int i3 = 0; i3 < 14; i3++) {
            int i4 = iArr[i3];
            if (i4 != i && i4 != i2) {
                zzb(i4, arrayList);
            }
        }
        return (zzpr[]) arrayList.toArray(new zzpr[arrayList.size()]);
    }

    private static final void zzb(int i, List<zzpr> list) {
        switch (i) {
            case 0:
                list.add(new zzui());
                return;
            case 1:
                list.add(new zzul());
                return;
            case 2:
                list.add(new zzuo(0));
                return;
            case 3:
                list.add(new zzqx(0));
                return;
            case 4:
                Constructor<? extends zzpr> constructor = zzc;
                if (constructor == null) {
                    list.add(new zzrd(0));
                    return;
                }
                try {
                    list.add(constructor.newInstance(0));
                    return;
                } catch (Exception e) {
                    throw new IllegalStateException("Unexpected error creating FLAC extractor", e);
                }
            case 5:
                list.add(new zzrg());
                return;
            case 6:
                list.add(new zzsb(0));
                return;
            case 7:
                list.add(new zzsj(0));
                return;
            case 8:
                list.add(new zztd(0, null));
                list.add(new zzti(0));
                return;
            case 9:
                list.add(new zztw());
                return;
            case 10:
                list.add(new zzvr());
                return;
            case 11:
                list.add(new zzwb(1, 0, TsExtractor.DEFAULT_TIMESTAMP_SEARCH_BYTES));
                return;
            case 12:
                list.add(new zzwn());
                return;
            case 13:
            default:
                return;
            case 14:
                list.add(new zzrl());
                return;
        }
    }
}
