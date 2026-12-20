package com.google.android.gms.internal.ads;

import android.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzrr {
    private static final String[] zza = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    private static final String[] zzb = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    private static final String[] zzc = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    public static zzrn zza(String str) throws IOException {
        long j;
        try {
            XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
            xmlPullParserNewPullParser.setInput(new StringReader(str));
            xmlPullParserNewPullParser.next();
            if (!zzahu.zzb(xmlPullParserNewPullParser, "x:xmpmeta")) {
                throw new zzkr("Couldn't find xmp metadata");
            }
            zzfgz<zzrm> zzfgzVarZzi = zzfgz.zzi();
            long j2 = -9223372036854775807L;
            do {
                xmlPullParserNewPullParser.next();
                if (zzahu.zzb(xmlPullParserNewPullParser, "rdf:Description")) {
                    String[] strArr = zza;
                    int i = 0;
                    for (int i2 = 0; i2 < 4; i2++) {
                        String strZzc = zzahu.zzc(xmlPullParserNewPullParser, strArr[i2]);
                        if (strZzc != null) {
                            if (Integer.parseInt(strZzc) != 1) {
                                return null;
                            }
                            String[] strArr2 = zzb;
                            int i3 = 0;
                            while (true) {
                                if (i3 < 4) {
                                    String strZzc2 = zzahu.zzc(xmlPullParserNewPullParser, strArr2[i3]);
                                    if (strZzc2 != null) {
                                        j = Long.parseLong(strZzc2);
                                        if (j != -1) {
                                            break;
                                        }
                                    } else {
                                        i3++;
                                    }
                                }
                                j = -9223372036854775807L;
                                break;
                            }
                            String[] strArr3 = zzc;
                            while (true) {
                                if (i >= 2) {
                                    zzfgzVarZzi = zzfgz.zzi();
                                    break;
                                }
                                String strZzc3 = zzahu.zzc(xmlPullParserNewPullParser, strArr3[i]);
                                if (strZzc3 != null) {
                                    zzfgzVarZzi = zzfgz.zzk(new zzrm(MimeTypes.IMAGE_JPEG, "Primary", 0L, 0L), new zzrm(MimeTypes.VIDEO_MP4, "MotionPhoto", Long.parseLong(strZzc3), 0L));
                                    break;
                                }
                                i++;
                            }
                            j2 = j;
                        }
                    }
                    return null;
                }
                if (zzahu.zzb(xmlPullParserNewPullParser, "Container:Directory")) {
                    zzfgzVarZzi = zzb(xmlPullParserNewPullParser, "Container", "Item");
                } else if (zzahu.zzb(xmlPullParserNewPullParser, "GContainer:Directory")) {
                    zzfgzVarZzi = zzb(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
                }
            } while (!zzahu.zza(xmlPullParserNewPullParser, "x:xmpmeta"));
            if (zzfgzVarZzi.isEmpty()) {
                return null;
            }
            return new zzrn(j2, zzfgzVarZzi);
        } catch (zzkr | NumberFormatException | XmlPullParserException unused) {
            Log.w("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    private static zzfgz<zzrm> zzb(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        zzfgw zzfgwVarZzu = zzfgz.zzu();
        String strConcat = str.concat(":Item");
        String strConcat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (zzahu.zzb(xmlPullParser, strConcat)) {
                String strConcat3 = str2.concat(":Mime");
                String strConcat4 = str2.concat(":Semantic");
                String strConcat5 = str2.concat(":Length");
                String strConcat6 = str2.concat(":Padding");
                String strZzc = zzahu.zzc(xmlPullParser, strConcat3);
                String strZzc2 = zzahu.zzc(xmlPullParser, strConcat4);
                String strZzc3 = zzahu.zzc(xmlPullParser, strConcat5);
                String strZzc4 = zzahu.zzc(xmlPullParser, strConcat6);
                if (strZzc == null || strZzc2 == null) {
                    return zzfgz.zzi();
                }
                zzfgwVarZzu.zze(new zzrm(strZzc, strZzc2, strZzc3 != null ? Long.parseLong(strZzc3) : 0L, strZzc4 != null ? Long.parseLong(strZzc4) : 0L));
            }
        } while (!zzahu.zza(xmlPullParser, strConcat2));
        return zzfgwVarZzu.zzf();
    }
}
