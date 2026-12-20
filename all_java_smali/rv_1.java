package com.yandex.mobile.ads.impl;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class rv {
    private static final SparseIntArray c;
    private static final SparseIntArray d;
    private static final SparseIntArray e;
    private static final SparseIntArray f;
    private static final Map<String, Integer> g;
    private static final Map<String, Integer> h;
    private static final Map<String, Integer> i;
    private static final SparseIntArray j;
    private static final SparseIntArray k;
    private static final Pattern a = Pattern.compile("^\\D?(\\d+)$");
    private static final HashMap<a, List<rs>> b = new HashMap<>();
    private static int l = -1;

    /* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
    private interface c {
        int a();

        MediaCodecInfo a(int i);

        boolean a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities);

        boolean a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        boolean b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface f<T> {
        int getScore(T t);
    }

    public static class b extends Exception {
        /* synthetic */ b(Throwable th, byte b) {
            this(th);
        }

        private b(Throwable th) {
            super("Failed to query underlying media codecs", th);
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        c = sparseIntArray;
        sparseIntArray.put(66, 1);
        c.put(77, 2);
        c.put(88, 4);
        c.put(100, 8);
        c.put(110, 16);
        c.put(122, 32);
        c.put(244, 64);
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        d = sparseIntArray2;
        sparseIntArray2.put(10, 1);
        d.put(11, 4);
        d.put(12, 8);
        d.put(13, 16);
        d.put(20, 32);
        d.put(21, 64);
        d.put(22, 128);
        d.put(30, 256);
        d.put(31, 512);
        d.put(32, 1024);
        d.put(40, 2048);
        d.put(41, 4096);
        d.put(42, 8192);
        d.put(50, 16384);
        d.put(51, 32768);
        d.put(52, 65536);
        SparseIntArray sparseIntArray3 = new SparseIntArray();
        e = sparseIntArray3;
        sparseIntArray3.put(0, 1);
        e.put(1, 2);
        e.put(2, 4);
        e.put(3, 8);
        SparseIntArray sparseIntArray4 = new SparseIntArray();
        f = sparseIntArray4;
        sparseIntArray4.put(10, 1);
        f.put(11, 2);
        f.put(20, 4);
        f.put(21, 8);
        f.put(30, 16);
        f.put(31, 32);
        f.put(40, 64);
        f.put(41, 128);
        f.put(50, 256);
        f.put(51, 512);
        f.put(60, 2048);
        f.put(61, 4096);
        f.put(62, 8192);
        HashMap map = new HashMap();
        g = map;
        map.put("L30", 1);
        g.put("L60", 4);
        g.put("L63", 16);
        g.put("L90", 64);
        g.put("L93", 256);
        g.put("L120", 1024);
        g.put("L123", 4096);
        g.put("L150", 16384);
        g.put("L153", 65536);
        g.put("L156", 262144);
        g.put("L180", 1048576);
        g.put("L183", 4194304);
        g.put("L186", 16777216);
        g.put("H30", 2);
        g.put("H60", 8);
        g.put("H63", 32);
        g.put("H90", 128);
        g.put("H93", 512);
        g.put("H120", 2048);
        g.put("H123", 8192);
        g.put("H150", 32768);
        g.put("H153", 131072);
        g.put("H156", 524288);
        g.put("H180", 2097152);
        g.put("H183", 8388608);
        g.put("H186", 33554432);
        HashMap map2 = new HashMap();
        h = map2;
        map2.put("00", 1);
        h.put("01", 2);
        h.put("02", 4);
        h.put("03", 8);
        h.put("04", 16);
        h.put("05", 32);
        h.put("06", 64);
        h.put("07", 128);
        h.put("08", 256);
        h.put("09", 512);
        HashMap map3 = new HashMap();
        i = map3;
        map3.put("01", 1);
        i.put("02", 2);
        i.put("03", 4);
        i.put("04", 8);
        i.put("05", 16);
        i.put("06", 32);
        i.put("07", 64);
        i.put("08", 128);
        i.put("09", 256);
        SparseIntArray sparseIntArray5 = new SparseIntArray();
        j = sparseIntArray5;
        sparseIntArray5.put(0, 1);
        j.put(1, 2);
        j.put(2, 4);
        j.put(3, 8);
        j.put(4, 16);
        j.put(5, 32);
        j.put(6, 64);
        j.put(7, 128);
        j.put(8, 256);
        j.put(9, 512);
        j.put(10, 1024);
        j.put(11, 2048);
        j.put(12, 4096);
        j.put(13, 8192);
        j.put(14, 16384);
        j.put(15, 32768);
        j.put(16, 65536);
        j.put(17, 131072);
        j.put(18, 262144);
        j.put(19, 524288);
        j.put(20, 1048576);
        j.put(21, 2097152);
        j.put(22, 4194304);
        j.put(23, 8388608);
        SparseIntArray sparseIntArray6 = new SparseIntArray();
        k = sparseIntArray6;
        sparseIntArray6.put(1, 1);
        k.put(2, 2);
        k.put(3, 3);
        k.put(4, 4);
        k.put(5, 5);
        k.put(6, 6);
        k.put(17, 17);
        k.put(20, 20);
        k.put(23, 23);
        k.put(29, 29);
        k.put(39, 39);
        k.put(42, 42);
    }

    public static rs a() throws b {
        rs rsVarA = a(MimeTypes.AUDIO_RAW);
        if (rsVarA == null) {
            return null;
        }
        return rs.a(rsVarA.a);
    }

    private static rs a(String str) throws b {
        List<rs> listA = a(str, false, false);
        if (listA.isEmpty()) {
            return null;
        }
        return listA.get(0);
    }

    public static synchronized List<rs> a(String str, boolean z, boolean z2) throws b {
        a aVar = new a(str, z, z2);
        List<rs> list = b.get(aVar);
        if (list != null) {
            return list;
        }
        byte b2 = 0;
        ArrayList<rs> arrayListA = a(aVar, yw.a >= 21 ? new e(z, z2) : new d(b2));
        if (z && arrayListA.isEmpty() && 21 <= yw.a && yw.a <= 23) {
            arrayListA = a(aVar, new d(b2));
            if (!arrayListA.isEmpty()) {
                ye.c("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + arrayListA.get(0).a);
            }
        }
        if (MimeTypes.AUDIO_RAW.equals(str)) {
            if (yw.a < 26 && yw.b.equals("R9") && arrayListA.size() == 1 && arrayListA.get(0).a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                arrayListA.add(rs.a("OMX.google.raw.decoder", MimeTypes.AUDIO_RAW, MimeTypes.AUDIO_RAW, null, false, true, false, false, false));
            }
            a(arrayListA, new f() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$rv$8BV4ZMFQ81PnB_8RxwZ7HgnHfnM
                @Override // com.yandex.mobile.ads.impl.rv.f
                public final int getScore(Object obj) {
                    return rv.b((rs) obj);
                }
            });
        }
        if (yw.a < 21 && arrayListA.size() > 1) {
            String str2 = arrayListA.get(0).a;
            if ("OMX.SEC.mp3.dec".equals(str2) || "OMX.SEC.MP3.Decoder".equals(str2) || "OMX.brcm.audio.mp3.decoder".equals(str2)) {
                a(arrayListA, new f() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$rv$fGoqebVEX5FoRrR4ykUCwDFQntM
                    @Override // com.yandex.mobile.ads.impl.rv.f
                    public final int getScore(Object obj) {
                        return rv.a((rs) obj);
                    }
                });
            }
        }
        if (yw.a < 30 && arrayListA.size() > 1 && "OMX.qti.audio.decoder.flac".equals(arrayListA.get(0).a)) {
            arrayListA.add(arrayListA.remove(0));
        }
        List<rs> listUnmodifiableList = Collections.unmodifiableList(arrayListA);
        b.put(aVar, listUnmodifiableList);
        return listUnmodifiableList;
    }

    public static List<rs> a(List<rs> list, final le leVar) {
        ArrayList arrayList = new ArrayList(list);
        a(arrayList, new f() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$rv$n71YqDVkz6L28NCtBTeVAbW6_sc
            @Override // com.yandex.mobile.ads.impl.rv.f
            public final int getScore(Object obj) {
                return rv.a(leVar, (rs) obj);
            }
        });
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int a(le leVar, rs rsVar) {
        try {
            return rsVar.a(leVar) ? 1 : 0;
        } catch (b unused) {
            return -1;
        }
    }

    public static int b() throws b {
        int i2;
        if (l == -1) {
            rs rsVarA = a(MimeTypes.VIDEO_H264);
            int iMax = 0;
            if (rsVarA != null) {
                MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrA = rsVarA.a();
                int length = codecProfileLevelArrA.length;
                int iMax2 = 0;
                while (iMax < length) {
                    int i3 = codecProfileLevelArrA[iMax].level;
                    if (i3 != 1 && i3 != 2) {
                        switch (i3) {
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
                                i2 = 9437184;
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
                iMax = Math.max(iMax2, yw.a >= 21 ? 345600 : 172800);
            }
            l = iMax;
        }
        return l;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:49:0x00d8  */
    public static Pair<Integer, Integer> a(le leVar) {
        if (leVar.f == null) {
            return null;
        }
        String[] strArrSplit = leVar.f.split("\\.");
        int i2 = 2;
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(leVar.i)) {
            String str = leVar.f;
            if (strArrSplit.length < 3) {
                ye.c("MediaCodecUtil", "Ignoring malformed Dolby Vision codec string: ".concat(String.valueOf(str)));
                return null;
            }
            Matcher matcher = a.matcher(strArrSplit[1]);
            if (!matcher.matches()) {
                ye.c("MediaCodecUtil", "Ignoring malformed Dolby Vision codec string: ".concat(String.valueOf(str)));
                return null;
            }
            String strGroup = matcher.group(1);
            Integer num = h.get(strGroup);
            if (num == null) {
                ye.c("MediaCodecUtil", "Unknown Dolby Vision profile string: ".concat(String.valueOf(strGroup)));
                return null;
            }
            String str2 = strArrSplit[2];
            Integer num2 = i.get(str2);
            if (num2 == null) {
                ye.c("MediaCodecUtil", "Unknown Dolby Vision level string: ".concat(String.valueOf(str2)));
                return null;
            }
            return new Pair<>(num, num2);
        }
        byte b2 = 0;
        String str3 = strArrSplit[0];
        switch (str3.hashCode()) {
            case 3004662:
                if (!str3.equals("av01")) {
                    b2 = -1;
                } else {
                    b2 = 5;
                }
                break;
            case 3006243:
                if (!str3.equals("avc1")) {
                    b2 = -1;
                }
                break;
            case 3006244:
                if (!str3.equals("avc2")) {
                    b2 = -1;
                } else {
                    b2 = 1;
                }
                break;
            case 3199032:
                if (!str3.equals("hev1")) {
                    b2 = -1;
                } else {
                    b2 = 3;
                }
                break;
            case 3214780:
                if (!str3.equals("hvc1")) {
                    b2 = -1;
                } else {
                    b2 = 4;
                }
                break;
            case 3356560:
                if (!str3.equals("mp4a")) {
                    b2 = -1;
                } else {
                    b2 = 6;
                }
                break;
            case 3624515:
                if (!str3.equals("vp09")) {
                    b2 = -1;
                } else {
                    b2 = 2;
                }
                break;
            default:
                b2 = -1;
                break;
        }
        switch (b2) {
            case 0:
            case 1:
                return a(leVar.f, strArrSplit);
            case 2:
                return b(leVar.f, strArrSplit);
            case 3:
            case 4:
                String str4 = leVar.f;
                if (strArrSplit.length < 4) {
                    ye.c("MediaCodecUtil", "Ignoring malformed HEVC codec string: ".concat(String.valueOf(str4)));
                    return null;
                }
                Matcher matcher2 = a.matcher(strArrSplit[1]);
                if (!matcher2.matches()) {
                    ye.c("MediaCodecUtil", "Ignoring malformed HEVC codec string: ".concat(String.valueOf(str4)));
                    return null;
                }
                String strGroup2 = matcher2.group(1);
                if ("1".equals(strGroup2)) {
                    i2 = 1;
                } else if (!"2".equals(strGroup2)) {
                    ye.c("MediaCodecUtil", "Unknown HEVC profile string: ".concat(String.valueOf(strGroup2)));
                    return null;
                }
                String str5 = strArrSplit[3];
                Integer num3 = g.get(str5);
                if (num3 == null) {
                    ye.c("MediaCodecUtil", "Unknown HEVC level string: ".concat(String.valueOf(str5)));
                    return null;
                }
                return new Pair<>(Integer.valueOf(i2), num3);
            case 5:
                return a(leVar.f, strArrSplit, leVar.u);
            case 6:
                return c(leVar.f, strArrSplit);
            default:
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:198:0x030a  */
    /* JADX WARN: Code duplicated, block: B:204:0x0337  */
    /* JADX WARN: Code duplicated, block: B:222:0x0381 A[Catch: Exception -> 0x03ce, TRY_ENTER, TryCatch #2 {Exception -> 0x03ce, blocks: (B:3:0x0008, B:5:0x001a, B:7:0x0024, B:12:0x002f, B:16:0x003d, B:19:0x0045, B:21:0x004b, B:23:0x0053, B:25:0x005b, B:27:0x0063, B:29:0x006b, B:31:0x0073, B:34:0x007d, B:36:0x0083, B:38:0x008b, B:40:0x0095, B:42:0x009f, B:45:0x00ab, B:47:0x00b1, B:49:0x00b9, B:51:0x00c3, B:53:0x00cd, B:55:0x00d7, B:57:0x00e1, B:59:0x00eb, B:61:0x00f5, B:63:0x00ff, B:65:0x0109, B:67:0x0113, B:69:0x011d, B:71:0x0127, B:74:0x0133, B:76:0x0137, B:78:0x013f, B:80:0x0149, B:82:0x0153, B:84:0x015d, B:87:0x0169, B:90:0x0171, B:92:0x0179, B:94:0x0181, B:96:0x0189, B:98:0x0193, B:100:0x019d, B:102:0x01a7, B:104:0x01b1, B:106:0x01bb, B:108:0x01c5, B:110:0x01cf, B:113:0x01db, B:116:0x01e3, B:118:0x01eb, B:120:0x01f3, B:122:0x01fd, B:124:0x0207, B:126:0x020f, B:128:0x0219, B:131:0x0224, B:133:0x0228, B:135:0x0230, B:138:0x0239, B:140:0x0241, B:146:0x024f, B:219:0x0379, B:222:0x0381, B:224:0x0387, B:225:0x039e, B:226:0x03bc), top: B:238:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:227:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:248:0x039e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    private static ArrayList<rs> a(a aVar, c cVar) throws b {
        int i2;
        int i3;
        String str;
        String strA;
        String str2;
        boolean zIsHardwareAccelerated;
        boolean zIsVendor;
        a aVar2 = aVar;
        try {
            ArrayList<rs> arrayList = new ArrayList<>();
            String str3 = aVar2.a;
            int iA = cVar.a();
            boolean zB = cVar.b();
            int i4 = 0;
            while (i4 < iA) {
                MediaCodecInfo mediaCodecInfoA = cVar.a(i4);
                if (yw.a >= 29 && mediaCodecInfoA.isAlias()) {
                    i2 = i4;
                    i3 = iA;
                    str = str3;
                } else {
                    String name = mediaCodecInfoA.getName();
                    if (!(!mediaCodecInfoA.isEncoder() && (zB || !name.endsWith(".secure")) && ((yw.a >= 21 || !("CIPAACDecoder".equals(name) || "CIPMP3Decoder".equals(name) || "CIPVorbisDecoder".equals(name) || "CIPAMRNBDecoder".equals(name) || "AACDecoder".equals(name) || "MP3Decoder".equals(name))) && (!(yw.a < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals(name) && ("a70".equals(yw.b) || ("Xiaomi".equals(yw.c) && yw.b.startsWith("HM")))) && (!(yw.a == 16 && "OMX.qcom.audio.decoder.mp3".equals(name) && ("dlxu".equals(yw.b) || "protou".equals(yw.b) || "ville".equals(yw.b) || "villeplus".equals(yw.b) || "villec2".equals(yw.b) || yw.b.startsWith("gee") || "C6602".equals(yw.b) || "C6603".equals(yw.b) || "C6606".equals(yw.b) || "C6616".equals(yw.b) || "L36h".equals(yw.b) || "SO-02E".equals(yw.b))) && (!(yw.a == 16 && "OMX.qcom.audio.decoder.aac".equals(name) && ("C1504".equals(yw.b) || "C1505".equals(yw.b) || "C1604".equals(yw.b) || "C1605".equals(yw.b))) && ((yw.a >= 24 || !(("OMX.SEC.aac.dec".equals(name) || "OMX.Exynos.AAC.Decoder".equals(name)) && "samsung".equals(yw.c) && (yw.b.startsWith("zeroflte") || yw.b.startsWith("zerolte") || yw.b.startsWith("zenlte") || "SC-05G".equals(yw.b) || "marinelteatt".equals(yw.b) || "404SC".equals(yw.b) || "SC-04G".equals(yw.b) || "SCV31".equals(yw.b)))) && !((yw.a <= 19 && "OMX.SEC.vp8.dec".equals(name) && "samsung".equals(yw.c) && (yw.b.startsWith("d2") || yw.b.startsWith("serrano") || yw.b.startsWith("jflte") || yw.b.startsWith("santos") || yw.b.startsWith("t0"))) || ((yw.a <= 19 && yw.b.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(name)) || (MimeTypes.AUDIO_E_AC3_JOC.equals(str3) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(name)))))))))) || (strA = a(mediaCodecInfoA, name, str3)) == null) {
                        i2 = i4;
                        i3 = iA;
                        str = str3;
                    } else {
                        try {
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoA.getCapabilitiesForType(strA);
                            boolean zA = cVar.a("tunneled-playback", strA, capabilitiesForType);
                            boolean zA2 = cVar.a("tunneled-playback", capabilitiesForType);
                            if ((aVar2.c || !zA2) && (!aVar2.c || zA)) {
                                boolean zA3 = cVar.a("secure-playback", strA, capabilitiesForType);
                                boolean zA4 = cVar.a("secure-playback", capabilitiesForType);
                                if ((aVar2.b || !zA4) && (!aVar2.b || zA3)) {
                                    if (yw.a < 29) {
                                        zIsHardwareAccelerated = !a(mediaCodecInfoA);
                                    } else {
                                        zIsHardwareAccelerated = mediaCodecInfoA.isHardwareAccelerated();
                                    }
                                    boolean zA5 = a(mediaCodecInfoA);
                                    if (yw.a < 29) {
                                        String strD = yw.d(mediaCodecInfoA.getName());
                                        zIsVendor = (strD.startsWith("omx.google.") || strD.startsWith("c2.android.") || strD.startsWith("c2.google.")) ? false : true;
                                    } else {
                                        zIsVendor = mediaCodecInfoA.isVendor();
                                    }
                                    boolean z = yw.a <= 22 && ("ODROID-XU3".equals(yw.d) || "Nexus 10".equals(yw.d)) && ("OMX.Exynos.AVC.Decoder".equals(name) || "OMX.Exynos.AVC.Decoder.secure".equals(name));
                                    if (zB && aVar2.b == zA3) {
                                        i2 = i4;
                                        i3 = iA;
                                        str = str3;
                                        arrayList.add(rs.a(name, str3, strA, capabilitiesForType, zIsHardwareAccelerated, zA5, zIsVendor, z, false));
                                    } else if (zB) {
                                        i2 = i4;
                                        i3 = iA;
                                        str = str3;
                                        if (!zB) {
                                            continue;
                                        }
                                    } else {
                                        try {
                                            if (aVar2.b) {
                                                i2 = i4;
                                                i3 = iA;
                                                str = str3;
                                                if (!zB && zA3) {
                                                    StringBuilder sb = new StringBuilder();
                                                    try {
                                                        sb.append(name);
                                                        sb.append(".secure");
                                                        str2 = name;
                                                        try {
                                                            arrayList.add(rs.a(sb.toString(), str, strA, capabilitiesForType, zIsHardwareAccelerated, zA5, zIsVendor, z, true));
                                                            return arrayList;
                                                        } catch (Exception e2) {
                                                            e = e2;
                                                            if (yw.a > 23) {
                                                            }
                                                            ye.d("MediaCodecUtil", "Failed to query codec " + str2 + " (" + strA + ")");
                                                            throw e;
                                                        }
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                        str2 = name;
                                                    }
                                                }
                                            } else {
                                                i2 = i4;
                                                i3 = iA;
                                                str = str3;
                                                try {
                                                    arrayList.add(rs.a(name, str3, strA, capabilitiesForType, zIsHardwareAccelerated, zA5, zIsVendor, z, false));
                                                } catch (Exception e4) {
                                                    e = e4;
                                                    str2 = name;
                                                    if (yw.a > 23) {
                                                    }
                                                    ye.d("MediaCodecUtil", "Failed to query codec " + str2 + " (" + strA + ")");
                                                    throw e;
                                                }
                                            }
                                        } catch (Exception e5) {
                                            e = e5;
                                            i2 = i4;
                                            i3 = iA;
                                            str = str3;
                                            str2 = name;
                                            if (yw.a > 23 && !arrayList.isEmpty()) {
                                                ye.d("MediaCodecUtil", "Skipping codec " + str2 + " (failed to query capabilities)");
                                                i4 = i2 + 1;
                                                aVar2 = aVar;
                                                iA = i3;
                                                str3 = str;
                                            } else {
                                                ye.d("MediaCodecUtil", "Failed to query codec " + str2 + " (" + strA + ")");
                                                throw e;
                                            }
                                        }
                                    }
                                } else {
                                    i2 = i4;
                                    i3 = iA;
                                    str = str3;
                                }
                            } else {
                                i2 = i4;
                                i3 = iA;
                                str = str3;
                            }
                        } catch (Exception e6) {
                            e = e6;
                            str2 = name;
                            i2 = i4;
                            i3 = iA;
                            str = str3;
                        }
                    }
                }
                i4 = i2 + 1;
                aVar2 = aVar;
                iA = i3;
                str3 = str;
            }
            return arrayList;
        } catch (Exception e7) {
            throw new b(e7, (byte) 0);
        }
    }

    private static String a(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals(MimeTypes.VIDEO_DOLBY_VISION)) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals(MimeTypes.AUDIO_ALAC) && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals(MimeTypes.AUDIO_FLAC) && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int b(rs rsVar) {
        String str = rsVar.a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (yw.a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int a(rs rsVar) {
        return rsVar.a.startsWith("OMX.google") ? 1 : 0;
    }

    private static boolean a(MediaCodecInfo mediaCodecInfo) {
        if (yw.a < 29) {
            String strD = yw.d(mediaCodecInfo.getName());
            if (strD.startsWith("arc.")) {
                return false;
            }
            if (strD.startsWith("omx.google.") || strD.startsWith("omx.ffmpeg.")) {
                return true;
            }
            if ((strD.startsWith("omx.sec.") && strD.contains(".sw.")) || strD.equals("omx.qcom.video.decoder.hevcswvdec") || strD.startsWith("c2.android.") || strD.startsWith("c2.google.")) {
                return true;
            }
            return (strD.startsWith("omx.") || strD.startsWith("c2.")) ? false : true;
        }
        return mediaCodecInfo.isSoftwareOnly();
    }

    private static Pair<Integer, Integer> a(String str, String[] strArr) {
        int i2;
        int i3;
        if (strArr.length < 2) {
            ye.c("MediaCodecUtil", "Ignoring malformed AVC codec string: ".concat(String.valueOf(str)));
            return null;
        }
        try {
            if (strArr[1].length() == 6) {
                i3 = Integer.parseInt(strArr[1].substring(0, 2), 16);
                i2 = Integer.parseInt(strArr[1].substring(4), 16);
            } else if (strArr.length >= 3) {
                int i4 = Integer.parseInt(strArr[1]);
                i2 = Integer.parseInt(strArr[2]);
                i3 = i4;
            } else {
                ye.c("MediaCodecUtil", "Ignoring malformed AVC codec string: ".concat(String.valueOf(str)));
                return null;
            }
            int i5 = c.get(i3, -1);
            if (i5 == -1) {
                ye.c("MediaCodecUtil", "Unknown AVC profile: ".concat(String.valueOf(i3)));
                return null;
            }
            int i6 = d.get(i2, -1);
            if (i6 == -1) {
                ye.c("MediaCodecUtil", "Unknown AVC level: ".concat(String.valueOf(i2)));
                return null;
            }
            return new Pair<>(Integer.valueOf(i5), Integer.valueOf(i6));
        } catch (NumberFormatException unused) {
            ye.c("MediaCodecUtil", "Ignoring malformed AVC codec string: ".concat(String.valueOf(str)));
            return null;
        }
    }

    private static Pair<Integer, Integer> b(String str, String[] strArr) {
        if (strArr.length < 3) {
            ye.c("MediaCodecUtil", "Ignoring malformed VP9 codec string: ".concat(String.valueOf(str)));
            return null;
        }
        try {
            int i2 = Integer.parseInt(strArr[1]);
            int i3 = Integer.parseInt(strArr[2]);
            int i4 = e.get(i2, -1);
            if (i4 == -1) {
                ye.c("MediaCodecUtil", "Unknown VP9 profile: ".concat(String.valueOf(i2)));
                return null;
            }
            int i5 = f.get(i3, -1);
            if (i5 == -1) {
                ye.c("MediaCodecUtil", "Unknown VP9 level: ".concat(String.valueOf(i3)));
                return null;
            }
            return new Pair<>(Integer.valueOf(i4), Integer.valueOf(i5));
        } catch (NumberFormatException unused) {
            ye.c("MediaCodecUtil", "Ignoring malformed VP9 codec string: ".concat(String.valueOf(str)));
            return null;
        }
    }

    private static Pair<Integer, Integer> a(String str, String[] strArr, yz yzVar) {
        if (strArr.length < 4) {
            ye.c("MediaCodecUtil", "Ignoring malformed AV1 codec string: ".concat(String.valueOf(str)));
            return null;
        }
        int i2 = 1;
        try {
            int i3 = Integer.parseInt(strArr[1]);
            int i4 = Integer.parseInt(strArr[2].substring(0, 2));
            int i5 = Integer.parseInt(strArr[3]);
            if (i3 != 0) {
                ye.c("MediaCodecUtil", "Unknown AV1 profile: ".concat(String.valueOf(i3)));
                return null;
            }
            if (i5 != 8 && i5 != 10) {
                ye.c("MediaCodecUtil", "Unknown AV1 bit depth: ".concat(String.valueOf(i5)));
                return null;
            }
            if (i5 != 8) {
                i2 = (yzVar == null || !(yzVar.d != null || yzVar.c == 7 || yzVar.c == 6)) ? 2 : 4096;
            }
            int i6 = j.get(i4, -1);
            if (i6 == -1) {
                ye.c("MediaCodecUtil", "Unknown AV1 level: ".concat(String.valueOf(i4)));
                return null;
            }
            return new Pair<>(Integer.valueOf(i2), Integer.valueOf(i6));
        } catch (NumberFormatException unused) {
            ye.c("MediaCodecUtil", "Ignoring malformed AV1 codec string: ".concat(String.valueOf(str)));
            return null;
        }
    }

    private static Pair<Integer, Integer> c(String str, String[] strArr) {
        if (strArr.length != 3) {
            ye.c("MediaCodecUtil", "Ignoring malformed MP4A codec string: ".concat(String.valueOf(str)));
            return null;
        }
        try {
            if (MimeTypes.AUDIO_AAC.equals(yh.a(Integer.parseInt(strArr[1], 16)))) {
                int i2 = k.get(Integer.parseInt(strArr[2]), -1);
                if (i2 != -1) {
                    return new Pair<>(Integer.valueOf(i2), 0);
                }
            }
        } catch (NumberFormatException unused) {
            ye.c("MediaCodecUtil", "Ignoring malformed MP4A codec string: ".concat(String.valueOf(str)));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int a(f fVar, Object obj, Object obj2) {
        return fVar.getScore(obj2) - fVar.getScore(obj);
    }

    private static <T> void a(List<T> list, final f<T> fVar) {
        Collections.sort(list, new Comparator() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$rv$n40Uzow-KwbNoeEfObD5g6S6lBU
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return rv.a(fVar, obj, obj2);
            }
        });
    }

    /* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
    private static final class e implements c {
        private final int a;
        private MediaCodecInfo[] b;

        @Override // com.yandex.mobile.ads.impl.rv.c
        public final boolean b() {
            return true;
        }

        public e(boolean z, boolean z2) {
            this.a = (z || z2) ? 1 : 0;
        }

        @Override // com.yandex.mobile.ads.impl.rv.c
        public final int a() {
            c();
            return this.b.length;
        }

        @Override // com.yandex.mobile.ads.impl.rv.c
        public final MediaCodecInfo a(int i) {
            c();
            return this.b[i];
        }

        @Override // com.yandex.mobile.ads.impl.rv.c
        public final boolean a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported(str);
        }

        @Override // com.yandex.mobile.ads.impl.rv.c
        public final boolean a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureRequired(str);
        }

        @EnsuresNonNull({"mediaCodecInfos"})
        private void c() {
            if (this.b == null) {
                this.b = new MediaCodecList(this.a).getCodecInfos();
            }
        }
    }

    private static final class d implements c {
        @Override // com.yandex.mobile.ads.impl.rv.c
        public final boolean a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return false;
        }

        @Override // com.yandex.mobile.ads.impl.rv.c
        public final boolean b() {
            return false;
        }

        private d() {
        }

        /* synthetic */ d(byte b) {
            this();
        }

        @Override // com.yandex.mobile.ads.impl.rv.c
        public final int a() {
            return MediaCodecList.getCodecCount();
        }

        @Override // com.yandex.mobile.ads.impl.rv.c
        public final MediaCodecInfo a(int i) {
            return MediaCodecList.getCodecInfoAt(i);
        }

        @Override // com.yandex.mobile.ads.impl.rv.c
        public final boolean a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return "secure-playback".equals(str) && MimeTypes.VIDEO_H264.equals(str2);
        }
    }

    private static final class a {
        public final String a;
        public final boolean b;
        public final boolean c;

        public a(String str, boolean z, boolean z2) {
            this.a = str;
            this.b = z;
            this.c = z2;
        }

        public final int hashCode() {
            return ((((this.a.hashCode() + 31) * 31) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && obj.getClass() == a.class) {
                a aVar = (a) obj;
                if (TextUtils.equals(this.a, aVar.a) && this.b == aVar.b && this.c == aVar.c) {
                    return true;
                }
            }
            return false;
        }
    }
}
