package com.fyber.inneractive.sdk.player.c.e;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.util.SparseIntArray;
import com.fyber.inneractive.sdk.player.c.k.t;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class d {
    private static final SparseIntArray d;
    private static final SparseIntArray e;
    private static final Map<String, Integer> f;
    private static final com.fyber.inneractive.sdk.player.c.e.a a = new com.fyber.inneractive.sdk.player.c.e.a("OMX.google.raw.decoder", null, null, false);
    private static final Pattern b = Pattern.compile("^\\D?(\\d+)$");
    private static final HashMap<a, List<com.fyber.inneractive.sdk.player.c.e.a>> c = new HashMap<>();
    private static int g = -1;

    private interface c {
        int a();

        MediaCodecInfo a(int i);

        boolean a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities);

        boolean b();
    }

    public static class b extends Exception {
        /* synthetic */ b(Throwable th, byte b) {
            this(th);
        }

        private b(Throwable th) {
            super("Failed to query underlying media codecs", th);
        }
    }

    public static com.fyber.inneractive.sdk.player.c.e.a a() {
        return a;
    }

    public static com.fyber.inneractive.sdk.player.c.e.a a(String str, boolean z) throws b {
        List<com.fyber.inneractive.sdk.player.c.e.a> listB = b(str, z);
        if (listB.isEmpty()) {
            return null;
        }
        return listB.get(0);
    }

    private static synchronized List<com.fyber.inneractive.sdk.player.c.e.a> b(String str, boolean z) throws b {
        a aVar = new a(str, z);
        List<com.fyber.inneractive.sdk.player.c.e.a> list = c.get(aVar);
        if (list != null) {
            return list;
        }
        byte b2 = 0;
        List<com.fyber.inneractive.sdk.player.c.e.a> listA = a(aVar, t.a >= 21 ? new e(z) : new C0106d(b2));
        if (z && listA.isEmpty() && 21 <= t.a && t.a <= 23) {
            listA = a(aVar, new C0106d(b2));
            if (!listA.isEmpty()) {
                Log.w("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + listA.get(0).a);
            }
        }
        a(listA);
        List<com.fyber.inneractive.sdk.player.c.e.a> listUnmodifiableList = Collections.unmodifiableList(listA);
        c.put(aVar, listUnmodifiableList);
        return listUnmodifiableList;
    }

    public static int b() throws b {
        if (g == -1) {
            int iMax = 0;
            com.fyber.inneractive.sdk.player.c.e.a aVarA = a(MimeTypes.VIDEO_H264, false);
            if (aVarA != null) {
                MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrA = aVarA.a();
                int length = codecProfileLevelArrA.length;
                int iMax2 = 0;
                while (iMax < length) {
                    int i = codecProfileLevelArrA[iMax].level;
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
                iMax = Math.max(iMax2, t.a >= 21 ? 345600 : 172800);
            }
            g = iMax;
        }
        return g;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x0040  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Pair<Integer, Integer> a(String str) {
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("\\.");
        byte b2 = 0;
        String str2 = strArrSplit[0];
        int i = 2;
        switch (str2.hashCode()) {
            case 3006243:
                if (!str2.equals("avc1")) {
                    b2 = -1;
                } else {
                    b2 = 2;
                }
                break;
            case 3006244:
                if (!str2.equals("avc2")) {
                    b2 = -1;
                } else {
                    b2 = 3;
                }
                break;
            case 3199032:
                if (!str2.equals("hev1")) {
                    b2 = -1;
                }
                break;
            case 3214780:
                if (!str2.equals("hvc1")) {
                    b2 = -1;
                } else {
                    b2 = 1;
                }
                break;
            default:
                b2 = -1;
                break;
        }
        if (b2 != 0 && b2 != 1) {
            if (b2 == 2 || b2 == 3) {
                return a(str, strArrSplit);
            }
            return null;
        }
        if (strArrSplit.length < 4) {
            Log.w("MediaCodecUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        Matcher matcher = b.matcher(strArrSplit[1]);
        if (!matcher.matches()) {
            Log.w("MediaCodecUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        if ("1".equals(strGroup)) {
            i = 1;
        } else if (!"2".equals(strGroup)) {
            Log.w("MediaCodecUtil", "Unknown HEVC profile string: " + strGroup);
            return null;
        }
        Integer num = f.get(strArrSplit[3]);
        if (num == null) {
            Log.w("MediaCodecUtil", "Unknown HEVC level string: " + matcher.group(1));
            return null;
        }
        return new Pair<>(Integer.valueOf(i), num);
    }

    /* JADX WARN: Code duplicated, block: B:127:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:136:0x0211 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:171:0x0273 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    private static List<com.fyber.inneractive.sdk.player.c.e.a> a(a aVar, c cVar) throws b {
        int i;
        boolean z;
        try {
            ArrayList arrayList = new ArrayList();
            String str = aVar.a;
            int iA = cVar.a();
            boolean zB = cVar.b();
            int i2 = 0;
            while (i2 < iA) {
                MediaCodecInfo mediaCodecInfoA = cVar.a(i2);
                String name = mediaCodecInfoA.getName();
                if (!mediaCodecInfoA.isEncoder() && (zB || !name.endsWith(".secure")) && ((t.a >= 21 || !("CIPAACDecoder".equals(name) || "CIPMP3Decoder".equals(name) || "CIPVorbisDecoder".equals(name) || "CIPAMRNBDecoder".equals(name) || "AACDecoder".equals(name) || "MP3Decoder".equals(name))) && ((t.a >= 18 || !"OMX.SEC.MP3.Decoder".equals(name)) && !((t.a < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals(name) && "a70".equals(t.b)) || ((t.a == 16 && "OMX.qcom.audio.decoder.mp3".equals(name) && ("dlxu".equals(t.b) || "protou".equals(t.b) || "ville".equals(t.b) || "villeplus".equals(t.b) || "villec2".equals(t.b) || t.b.startsWith("gee") || "C6602".equals(t.b) || "C6603".equals(t.b) || "C6606".equals(t.b) || "C6616".equals(t.b) || "L36h".equals(t.b) || "SO-02E".equals(t.b))) || ((t.a == 16 && "OMX.qcom.audio.decoder.aac".equals(name) && ("C1504".equals(t.b) || "C1505".equals(t.b) || "C1604".equals(t.b) || "C1605".equals(t.b))) || ((t.a <= 19 && "OMX.SEC.vp8.dec".equals(name) && "samsung".equals(t.c) && (t.b.startsWith("d2") || t.b.startsWith("serrano") || t.b.startsWith("jflte") || t.b.startsWith("santos") || t.b.startsWith("t0"))) || (t.a <= 19 && t.b.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(name))))))))) {
                    String[] supportedTypes = mediaCodecInfoA.getSupportedTypes();
                    int length = supportedTypes.length;
                    int i3 = 0;
                    while (i3 < length) {
                        String str2 = supportedTypes[i3];
                        if (str2.equalsIgnoreCase(str)) {
                            try {
                                MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoA.getCapabilitiesForType(str2);
                                boolean zA = cVar.a(str, capabilitiesForType);
                                i = iA;
                                if (t.a <= 22) {
                                    try {
                                        if ((t.d.equals("ODROID-XU3") || t.d.equals("Nexus 10")) && ("OMX.Exynos.AVC.Decoder".equals(name) || "OMX.Exynos.AVC.Decoder.secure".equals(name))) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if ((!zB && aVar.b == zA) || (!zB && !aVar.b)) {
                                            arrayList.add(com.fyber.inneractive.sdk.player.c.e.a.a(name, str, capabilitiesForType, z));
                                        } else if (zB && zA) {
                                            arrayList.add(com.fyber.inneractive.sdk.player.c.e.a.a(name + ".secure", str, capabilitiesForType, z));
                                            return arrayList;
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        if (t.a <= 23 && !arrayList.isEmpty()) {
                                            Log.e("MediaCodecUtil", "Skipping codec " + name + " (failed to query capabilities)");
                                        } else {
                                            Log.e("MediaCodecUtil", "Failed to query codec " + name + " (" + str2 + ")");
                                            throw e;
                                        }
                                    }
                                } else {
                                    z = false;
                                    if (!zB) {
                                        if (zB) {
                                            continue;
                                        }
                                    } else if (zB) {
                                        continue;
                                    }
                                }
                            } catch (Exception e3) {
                                e = e3;
                                i = iA;
                            }
                        } else {
                            i = iA;
                        }
                        i3++;
                        cVar = cVar;
                        iA = i;
                    }
                }
                i2++;
                iA = iA;
            }
            return arrayList;
        } catch (Exception e4) {
            throw new b(e4, (byte) 0);
        }
    }

    private static void a(List<com.fyber.inneractive.sdk.player.c.e.a> list) {
        if (t.a < 26) {
            if (list.size() <= 1 || !"OMX.MTK.AUDIO.DECODER.RAW".equals(list.get(0).a)) {
                return;
            }
            for (int i = 1; i < list.size(); i++) {
                com.fyber.inneractive.sdk.player.c.e.a aVar = list.get(i);
                if ("OMX.google.raw.decoder".equals(aVar.a)) {
                    list.remove(i);
                    list.add(0, aVar);
                    return;
                }
            }
        }
    }

    private static Pair<Integer, Integer> a(String str, String[] strArr) {
        Integer numValueOf;
        Integer numValueOf2;
        if (strArr.length < 2) {
            Log.w("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
        try {
            if (strArr[1].length() == 6) {
                numValueOf2 = Integer.valueOf(Integer.parseInt(strArr[1].substring(0, 2), 16));
                numValueOf = Integer.valueOf(Integer.parseInt(strArr[1].substring(4), 16));
            } else if (strArr.length >= 3) {
                Integer numValueOf3 = Integer.valueOf(Integer.parseInt(strArr[1]));
                numValueOf = Integer.valueOf(Integer.parseInt(strArr[2]));
                numValueOf2 = numValueOf3;
            } else {
                Log.w("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
                return null;
            }
            Integer numValueOf4 = Integer.valueOf(d.get(numValueOf2.intValue()));
            if (numValueOf4 == null) {
                Log.w("MediaCodecUtil", "Unknown AVC profile: " + numValueOf2);
                return null;
            }
            Integer numValueOf5 = Integer.valueOf(e.get(numValueOf.intValue()));
            if (numValueOf5 == null) {
                Log.w("MediaCodecUtil", "Unknown AVC level: " + numValueOf);
                return null;
            }
            return new Pair<>(numValueOf4, numValueOf5);
        } catch (NumberFormatException unused) {
            Log.w("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
    }

    private static final class e implements c {
        private final int a;
        private MediaCodecInfo[] b;

        @Override // com.fyber.inneractive.sdk.player.c.e.d.c
        public final boolean b() {
            return true;
        }

        public e(boolean z) {
            this.a = z ? 1 : 0;
        }

        @Override // com.fyber.inneractive.sdk.player.c.e.d.c
        public final int a() {
            c();
            return this.b.length;
        }

        @Override // com.fyber.inneractive.sdk.player.c.e.d.c
        public final MediaCodecInfo a(int i) {
            c();
            return this.b[i];
        }

        @Override // com.fyber.inneractive.sdk.player.c.e.d.c
        public final boolean a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported("secure-playback");
        }

        private void c() {
            if (this.b == null) {
                this.b = new MediaCodecList(this.a).getCodecInfos();
            }
        }
    }

    /* JADX INFO: renamed from: com.fyber.inneractive.sdk.player.c.e.d$d, reason: collision with other inner class name */
    private static final class C0106d implements c {
        @Override // com.fyber.inneractive.sdk.player.c.e.d.c
        public final boolean b() {
            return false;
        }

        private C0106d() {
        }

        /* synthetic */ C0106d(byte b) {
            this();
        }

        @Override // com.fyber.inneractive.sdk.player.c.e.d.c
        public final int a() {
            return MediaCodecList.getCodecCount();
        }

        @Override // com.fyber.inneractive.sdk.player.c.e.d.c
        public final MediaCodecInfo a(int i) {
            return MediaCodecList.getCodecInfoAt(i);
        }

        @Override // com.fyber.inneractive.sdk.player.c.e.d.c
        public final boolean a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return MimeTypes.VIDEO_H264.equals(str);
        }
    }

    private static final class a {
        public final String a;
        public final boolean b;

        public a(String str, boolean z) {
            this.a = str;
            this.b = z;
        }

        public final int hashCode() {
            String str = this.a;
            return (((str == null ? 0 : str.hashCode()) + 31) * 31) + (this.b ? 1231 : 1237);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && obj.getClass() == a.class) {
                a aVar = (a) obj;
                if (TextUtils.equals(this.a, aVar.a) && this.b == aVar.b) {
                    return true;
                }
            }
            return false;
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        d = sparseIntArray;
        sparseIntArray.put(66, 1);
        d.put(77, 2);
        d.put(88, 4);
        d.put(100, 8);
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        e = sparseIntArray2;
        sparseIntArray2.put(10, 1);
        e.put(11, 4);
        e.put(12, 8);
        e.put(13, 16);
        e.put(20, 32);
        e.put(21, 64);
        e.put(22, 128);
        e.put(30, 256);
        e.put(31, 512);
        e.put(32, 1024);
        e.put(40, 2048);
        e.put(41, 4096);
        e.put(42, 8192);
        e.put(50, 16384);
        e.put(51, 32768);
        e.put(52, 65536);
        HashMap map = new HashMap();
        f = map;
        map.put("L30", 1);
        f.put("L60", 4);
        f.put("L63", 16);
        f.put("L90", 64);
        f.put("L93", 256);
        f.put("L120", 1024);
        f.put("L123", 4096);
        f.put("L150", 16384);
        f.put("L153", 65536);
        f.put("L156", 262144);
        f.put("L180", 1048576);
        f.put("L183", 4194304);
        f.put("L186", 16777216);
        f.put("H30", 2);
        f.put("H60", 8);
        f.put("H63", 32);
        f.put("H90", 128);
        f.put("H93", 512);
        f.put("H120", 2048);
        f.put("H123", 8192);
        f.put("H150", 32768);
        f.put("H153", 131072);
        f.put("H156", 524288);
        f.put("H180", 2097152);
        f.put("H183", 8388608);
        f.put("H186", 33554432);
    }
}
