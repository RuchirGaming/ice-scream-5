package com.inmobi.media;

import com.google.common.base.Ascii;
import com.tapjoy.TJAdUnitConstants;
import com.yandex.mobile.ads.video.tracking.Tracker;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: NativeTracker.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class bt {
    private static final String g = bt.class.getSimpleName();
    protected String a;
    public String b;
    protected int c;
    public String d;
    public Map<String, String> e;
    public Map<String, Object> f;

    public bt(String str, int i, String str2, Map<String, String> map) {
        this("url_ping", str, i, str2, map);
    }

    private bt(String str, String str2, int i, String str3, Map<String, String> map) {
        this.e = new HashMap();
        this.a = str;
        this.b = str2.trim();
        this.c = i;
        this.d = str3;
        this.e = map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:91:0x01a3 A[PHI: r3 r6 r9 r12 r15 r16 r17 r18 r19 r20 r21 r22
      0x01a3: PHI (r3v17 java.lang.String) = (r3v1 java.lang.String), (r3v2 java.lang.String), (r3v18 java.lang.String) binds: [B:89:0x019e, B:86:0x0183, B:13:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x01a3: PHI (r6v9 java.lang.String) = (r6v1 java.lang.String), (r6v2 java.lang.String), (r6v10 java.lang.String) binds: [B:89:0x019e, B:86:0x0183, B:13:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x01a3: PHI (r9v11 java.lang.String) = (r9v1 java.lang.String), (r9v2 java.lang.String), (r9v12 java.lang.String) binds: [B:89:0x019e, B:86:0x0183, B:13:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x01a3: PHI (r12v5 java.lang.String) = (r12v1 java.lang.String), (r12v2 java.lang.String), (r12v6 java.lang.String) binds: [B:89:0x019e, B:86:0x0183, B:13:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x01a3: PHI (r15v7 java.lang.String) = (r15v1 java.lang.String), (r15v2 java.lang.String), (r15v8 java.lang.String) binds: [B:89:0x019e, B:86:0x0183, B:13:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x01a3: PHI (r16v10 java.lang.String) = (r16v1 java.lang.String), (r16v1 java.lang.String), (r16v11 java.lang.String) binds: [B:89:0x019e, B:86:0x0183, B:13:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x01a3: PHI (r17v9 java.lang.String) = (r17v0 java.lang.String), (r17v0 java.lang.String), (r17v10 java.lang.String) binds: [B:89:0x019e, B:86:0x0183, B:13:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x01a3: PHI (r18v9 java.lang.String) = (r18v0 java.lang.String), (r18v0 java.lang.String), (r18v10 java.lang.String) binds: [B:89:0x019e, B:86:0x0183, B:13:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x01a3: PHI (r19v11 java.lang.String) = (r19v1 java.lang.String), (r19v2 java.lang.String), (r19v12 java.lang.String) binds: [B:89:0x019e, B:86:0x0183, B:13:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x01a3: PHI (r20v9 java.lang.String) = (r20v1 java.lang.String), (r20v2 java.lang.String), (r20v10 java.lang.String) binds: [B:89:0x019e, B:86:0x0183, B:13:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x01a3: PHI (r21v7 java.lang.String) = (r21v1 java.lang.String), (r21v2 java.lang.String), (r21v8 java.lang.String) binds: [B:89:0x019e, B:86:0x0183, B:13:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x01a3: PHI (r22v5 java.lang.String) = (r22v1 java.lang.String), (r22v2 java.lang.String), (r22v6 java.lang.String) binds: [B:89:0x019e, B:86:0x0183, B:13:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    public static String a(String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        byte b;
        if (str == null || str.length() == 0) {
            return "unknown";
        }
        String str11 = "unknown";
        String str12 = "load";
        String str13 = "client_fill";
        switch (str.hashCode()) {
            case -1638835128:
                str2 = "complete";
                str3 = "VideoImpression";
                str4 = "zMoatVASTIDs";
                str5 = "page_view";
                str6 = "unmute";
                str7 = TJAdUnitConstants.String.CLICK;
                str8 = Tracker.Events.CREATIVE_RESUME;
                str9 = "start";
                str10 = "thirdQuartile";
                if (!str.equals("midpoint")) {
                    b = -1;
                } else {
                    b = 10;
                }
                break;
            case -1337830390:
                str2 = "complete";
                str3 = "VideoImpression";
                str4 = "zMoatVASTIDs";
                str5 = "page_view";
                str6 = "unmute";
                str7 = TJAdUnitConstants.String.CLICK;
                str8 = Tracker.Events.CREATIVE_RESUME;
                str9 = "start";
                str10 = "thirdQuartile";
                if (!str.equals(str10)) {
                    b = -1;
                } else {
                    b = Ascii.VT;
                }
                break;
            case -934426579:
                str2 = "complete";
                str3 = "VideoImpression";
                str4 = "zMoatVASTIDs";
                str5 = "page_view";
                str6 = "unmute";
                str7 = TJAdUnitConstants.String.CLICK;
                str8 = Tracker.Events.CREATIVE_RESUME;
                if (str.equals(str8)) {
                    b = 19;
                    str9 = "start";
                    str10 = "thirdQuartile";
                }
                str9 = "start";
                str10 = "thirdQuartile";
                b = -1;
                break;
            case -840405966:
                str2 = "complete";
                str3 = "VideoImpression";
                str4 = "zMoatVASTIDs";
                str5 = "page_view";
                str6 = "unmute";
                if (str.equals(str6)) {
                    b = 17;
                    str7 = TJAdUnitConstants.String.CLICK;
                    str8 = Tracker.Events.CREATIVE_RESUME;
                    str9 = "start";
                    str10 = "thirdQuartile";
                }
                str7 = TJAdUnitConstants.String.CLICK;
                str8 = Tracker.Events.CREATIVE_RESUME;
                str9 = "start";
                str10 = "thirdQuartile";
                b = -1;
                break;
            case -667101923:
                str2 = "complete";
                str3 = "VideoImpression";
                str4 = "zMoatVASTIDs";
                if (str.equals(str4)) {
                    b = Ascii.SYN;
                    str5 = "page_view";
                    str6 = "unmute";
                    str7 = TJAdUnitConstants.String.CLICK;
                    str8 = Tracker.Events.CREATIVE_RESUME;
                    str9 = "start";
                    str10 = "thirdQuartile";
                }
                str5 = "page_view";
                str6 = "unmute";
                str7 = TJAdUnitConstants.String.CLICK;
                str8 = Tracker.Events.CREATIVE_RESUME;
                str9 = "start";
                str10 = "thirdQuartile";
                b = -1;
                break;
            case -599445191:
                str2 = "complete";
                if (str.equals(str2)) {
                    b = Ascii.FF;
                    str3 = "VideoImpression";
                    str4 = "zMoatVASTIDs";
                    str5 = "page_view";
                    str6 = "unmute";
                    str7 = TJAdUnitConstants.String.CLICK;
                    str8 = Tracker.Events.CREATIVE_RESUME;
                    str9 = "start";
                    str10 = "thirdQuartile";
                }
                str3 = "VideoImpression";
                str4 = "zMoatVASTIDs";
                str5 = "page_view";
                str6 = "unmute";
                str7 = TJAdUnitConstants.String.CLICK;
                str8 = Tracker.Events.CREATIVE_RESUME;
                str9 = "start";
                str10 = "thirdQuartile";
                b = -1;
                break;
            case -284840886:
                if (!str.equals(str11)) {
                    str11 = str11;
                    str2 = "complete";
                    str3 = "VideoImpression";
                    str4 = "zMoatVASTIDs";
                    str5 = "page_view";
                    str6 = "unmute";
                    str7 = TJAdUnitConstants.String.CLICK;
                    str8 = Tracker.Events.CREATIVE_RESUME;
                    str9 = "start";
                    str10 = "thirdQuartile";
                    b = -1;
                } else {
                    b = 1;
                    str11 = str11;
                    str2 = "complete";
                    str3 = "VideoImpression";
                    str4 = "zMoatVASTIDs";
                    str5 = "page_view";
                    str6 = "unmute";
                    str7 = TJAdUnitConstants.String.CLICK;
                    str8 = Tracker.Events.CREATIVE_RESUME;
                    str9 = "start";
                    str10 = "thirdQuartile";
                }
                break;
            case -174104201:
                if (!str.equals(str13)) {
                    str13 = str13;
                    str2 = "complete";
                    str3 = "VideoImpression";
                    str4 = "zMoatVASTIDs";
                    str5 = "page_view";
                    str6 = "unmute";
                    str7 = TJAdUnitConstants.String.CLICK;
                    str8 = Tracker.Events.CREATIVE_RESUME;
                    str9 = "start";
                    str10 = "thirdQuartile";
                    b = -1;
                } else {
                    b = 3;
                    str13 = str13;
                    str2 = "complete";
                    str3 = "VideoImpression";
                    str4 = "zMoatVASTIDs";
                    str5 = "page_view";
                    str6 = "unmute";
                    str7 = TJAdUnitConstants.String.CLICK;
                    str8 = Tracker.Events.CREATIVE_RESUME;
                    str9 = "start";
                    str10 = "thirdQuartile";
                }
                break;
            case 3327206:
                if (!str.equals(str12)) {
                    str12 = str12;
                    str2 = "complete";
                    str3 = "VideoImpression";
                    str4 = "zMoatVASTIDs";
                    str5 = "page_view";
                    str6 = "unmute";
                    str7 = TJAdUnitConstants.String.CLICK;
                    str8 = Tracker.Events.CREATIVE_RESUME;
                    str9 = "start";
                    str10 = "thirdQuartile";
                    b = -1;
                } else {
                    b = 2;
                    str12 = str12;
                    str2 = "complete";
                    str3 = "VideoImpression";
                    str4 = "zMoatVASTIDs";
                    str5 = "page_view";
                    str6 = "unmute";
                    str7 = TJAdUnitConstants.String.CLICK;
                    str8 = Tracker.Events.CREATIVE_RESUME;
                    str9 = "start";
                    str10 = "thirdQuartile";
                }
                break;
            case 3363353:
                if (str.equals("mute")) {
                    b = Ascii.DLE;
                    str2 = "complete";
                    str3 = "VideoImpression";
                    str4 = "zMoatVASTIDs";
                    str5 = "page_view";
                    str6 = "unmute";
                    str7 = TJAdUnitConstants.String.CLICK;
                    str8 = Tracker.Events.CREATIVE_RESUME;
                    str9 = "start";
                    str10 = "thirdQuartile";
                }
                str2 = "complete";
                str3 = "VideoImpression";
                str4 = "zMoatVASTIDs";
                str5 = "page_view";
                str6 = "unmute";
                str7 = TJAdUnitConstants.String.CLICK;
                str8 = Tracker.Events.CREATIVE_RESUME;
                str9 = "start";
                str10 = "thirdQuartile";
                b = -1;
                break;
            case 94750088:
                if (str.equals(TJAdUnitConstants.String.CLICK)) {
                    b = 7;
                    str2 = "complete";
                    str3 = "VideoImpression";
                    str4 = "zMoatVASTIDs";
                    str5 = "page_view";
                    str6 = "unmute";
                    str7 = TJAdUnitConstants.String.CLICK;
                    str8 = Tracker.Events.CREATIVE_RESUME;
                    str9 = "start";
                    str10 = "thirdQuartile";
                }
                str2 = "complete";
                str3 = "VideoImpression";
                str4 = "zMoatVASTIDs";
                str5 = "page_view";
                str6 = "unmute";
                str7 = TJAdUnitConstants.String.CLICK;
                str8 = Tracker.Events.CREATIVE_RESUME;
                str9 = "start";
                str10 = "thirdQuartile";
                b = -1;
                break;
            case 96784904:
                if (str.equals("error")) {
                    b = Ascii.DC4;
                    str2 = "complete";
                    str3 = "VideoImpression";
                    str4 = "zMoatVASTIDs";
                    str5 = "page_view";
                    str6 = "unmute";
                    str7 = TJAdUnitConstants.String.CLICK;
                    str8 = Tracker.Events.CREATIVE_RESUME;
                    str9 = "start";
                    str10 = "thirdQuartile";
                }
                str2 = "complete";
                str3 = "VideoImpression";
                str4 = "zMoatVASTIDs";
                str5 = "page_view";
                str6 = "unmute";
                str7 = TJAdUnitConstants.String.CLICK;
                str8 = Tracker.Events.CREATIVE_RESUME;
                str9 = "start";
                str10 = "thirdQuartile";
                b = -1;
                break;
            case 106440182:
                if (str.equals(Tracker.Events.CREATIVE_PAUSE)) {
                    b = Ascii.DC2;
                    str2 = "complete";
                    str3 = "VideoImpression";
                    str4 = "zMoatVASTIDs";
                    str5 = "page_view";
                    str6 = "unmute";
                    str7 = TJAdUnitConstants.String.CLICK;
                    str8 = Tracker.Events.CREATIVE_RESUME;
                    str9 = "start";
                    str10 = "thirdQuartile";
                }
                str2 = "complete";
                str3 = "VideoImpression";
                str4 = "zMoatVASTIDs";
                str5 = "page_view";
                str6 = "unmute";
                str7 = TJAdUnitConstants.String.CLICK;
                str8 = Tracker.Events.CREATIVE_RESUME;
                str9 = "start";
                str10 = "thirdQuartile";
                b = -1;
                break;
            case 109757538:
                if (str.equals("start")) {
                    b = 8;
                    str2 = "complete";
                    str3 = "VideoImpression";
                    str4 = "zMoatVASTIDs";
                    str5 = "page_view";
                    str6 = "unmute";
                    str7 = TJAdUnitConstants.String.CLICK;
                    str8 = Tracker.Events.CREATIVE_RESUME;
                    str9 = "start";
                    str10 = "thirdQuartile";
                }
                str2 = "complete";
                str3 = "VideoImpression";
                str4 = "zMoatVASTIDs";
                str5 = "page_view";
                str6 = "unmute";
                str7 = TJAdUnitConstants.String.CLICK;
                str8 = Tracker.Events.CREATIVE_RESUME;
                str9 = "start";
                str10 = "thirdQuartile";
                b = -1;
                break;
            case 110066619:
                if (str.equals(Tracker.Events.CREATIVE_FULLSCREEN)) {
                    b = Ascii.SO;
                    str2 = "complete";
                    str3 = "VideoImpression";
                    str4 = "zMoatVASTIDs";
                    str5 = "page_view";
                    str6 = "unmute";
                    str7 = TJAdUnitConstants.String.CLICK;
                    str8 = Tracker.Events.CREATIVE_RESUME;
                    str9 = "start";
                    str10 = "thirdQuartile";
                }
                str2 = "complete";
                str3 = "VideoImpression";
                str4 = "zMoatVASTIDs";
                str5 = "page_view";
                str6 = "unmute";
                str7 = TJAdUnitConstants.String.CLICK;
                str8 = Tracker.Events.CREATIVE_RESUME;
                str9 = "start";
                str10 = "thirdQuartile";
                b = -1;
                break;
            case 113951609:
                if (str.equals("exitFullscreen")) {
                    b = Ascii.SI;
                    str2 = "complete";
                    str3 = "VideoImpression";
                    str4 = "zMoatVASTIDs";
                    str5 = "page_view";
                    str6 = "unmute";
                    str7 = TJAdUnitConstants.String.CLICK;
                    str8 = Tracker.Events.CREATIVE_RESUME;
                    str9 = "start";
                    str10 = "thirdQuartile";
                }
                str2 = "complete";
                str3 = "VideoImpression";
                str4 = "zMoatVASTIDs";
                str5 = "page_view";
                str6 = "unmute";
                str7 = TJAdUnitConstants.String.CLICK;
                str8 = Tracker.Events.CREATIVE_RESUME;
                str9 = "start";
                str10 = "thirdQuartile";
                b = -1;
                break;
            case 354294980:
                if (str.equals("VideoImpression")) {
                    b = 5;
                    str2 = "complete";
                    str3 = "VideoImpression";
                    str4 = "zMoatVASTIDs";
                    str5 = "page_view";
                    str6 = "unmute";
                    str7 = TJAdUnitConstants.String.CLICK;
                    str8 = Tracker.Events.CREATIVE_RESUME;
                    str9 = "start";
                    str10 = "thirdQuartile";
                }
                str2 = "complete";
                str3 = "VideoImpression";
                str4 = "zMoatVASTIDs";
                str5 = "page_view";
                str6 = "unmute";
                str7 = TJAdUnitConstants.String.CLICK;
                str8 = Tracker.Events.CREATIVE_RESUME;
                str9 = "start";
                str10 = "thirdQuartile";
                b = -1;
                break;
            case 368426751:
                if (str.equals("OMID_VIEWABILITY")) {
                    b = Ascii.NAK;
                    str2 = "complete";
                    str3 = "VideoImpression";
                    str4 = "zMoatVASTIDs";
                    str5 = "page_view";
                    str6 = "unmute";
                    str7 = TJAdUnitConstants.String.CLICK;
                    str8 = Tracker.Events.CREATIVE_RESUME;
                    str9 = "start";
                    str10 = "thirdQuartile";
                }
                str2 = "complete";
                str3 = "VideoImpression";
                str4 = "zMoatVASTIDs";
                str5 = "page_view";
                str6 = "unmute";
                str7 = TJAdUnitConstants.String.CLICK;
                str8 = Tracker.Events.CREATIVE_RESUME;
                str9 = "start";
                str10 = "thirdQuartile";
                b = -1;
                break;
            case 560220243:
                if (str.equals("firstQuartile")) {
                    b = 9;
                    str2 = "complete";
                    str3 = "VideoImpression";
                    str4 = "zMoatVASTIDs";
                    str5 = "page_view";
                    str6 = "unmute";
                    str7 = TJAdUnitConstants.String.CLICK;
                    str8 = Tracker.Events.CREATIVE_RESUME;
                    str9 = "start";
                    str10 = "thirdQuartile";
                }
                str2 = "complete";
                str3 = "VideoImpression";
                str4 = "zMoatVASTIDs";
                str5 = "page_view";
                str6 = "unmute";
                str7 = TJAdUnitConstants.String.CLICK;
                str8 = Tracker.Events.CREATIVE_RESUME;
                str9 = "start";
                str10 = "thirdQuartile";
                b = -1;
                break;
            case 883937877:
                if (str.equals("page_view")) {
                    b = 6;
                    str2 = "complete";
                    str3 = "VideoImpression";
                    str4 = "zMoatVASTIDs";
                    str5 = "page_view";
                    str6 = "unmute";
                    str7 = TJAdUnitConstants.String.CLICK;
                    str8 = Tracker.Events.CREATIVE_RESUME;
                    str9 = "start";
                    str10 = "thirdQuartile";
                }
                str2 = "complete";
                str3 = "VideoImpression";
                str4 = "zMoatVASTIDs";
                str5 = "page_view";
                str6 = "unmute";
                str7 = TJAdUnitConstants.String.CLICK;
                str8 = Tracker.Events.CREATIVE_RESUME;
                str9 = "start";
                str10 = "thirdQuartile";
                b = -1;
                break;
            case 1342121331:
                if (str.equals("closeEndCard")) {
                    b = Ascii.ETB;
                    str2 = "complete";
                    str3 = "VideoImpression";
                    str4 = "zMoatVASTIDs";
                    str5 = "page_view";
                    str6 = "unmute";
                    str7 = TJAdUnitConstants.String.CLICK;
                    str8 = Tracker.Events.CREATIVE_RESUME;
                    str9 = "start";
                    str10 = "thirdQuartile";
                }
                str2 = "complete";
                str3 = "VideoImpression";
                str4 = "zMoatVASTIDs";
                str5 = "page_view";
                str6 = "unmute";
                str7 = TJAdUnitConstants.String.CLICK;
                str8 = Tracker.Events.CREATIVE_RESUME;
                str9 = "start";
                str10 = "thirdQuartile";
                b = -1;
                break;
            case 1778167540:
                if (str.equals(Tracker.Events.CREATIVE_VIEW)) {
                    b = Ascii.CR;
                    str2 = "complete";
                    str3 = "VideoImpression";
                    str4 = "zMoatVASTIDs";
                    str5 = "page_view";
                    str6 = "unmute";
                    str7 = TJAdUnitConstants.String.CLICK;
                    str8 = Tracker.Events.CREATIVE_RESUME;
                    str9 = "start";
                    str10 = "thirdQuartile";
                }
                str2 = "complete";
                str3 = "VideoImpression";
                str4 = "zMoatVASTIDs";
                str5 = "page_view";
                str6 = "unmute";
                str7 = TJAdUnitConstants.String.CLICK;
                str8 = Tracker.Events.CREATIVE_RESUME;
                str9 = "start";
                str10 = "thirdQuartile";
                b = -1;
                break;
            case 2114088489:
                if (str.equals("Impression")) {
                    b = 4;
                    str2 = "complete";
                    str3 = "VideoImpression";
                    str4 = "zMoatVASTIDs";
                    str5 = "page_view";
                    str6 = "unmute";
                    str7 = TJAdUnitConstants.String.CLICK;
                    str8 = Tracker.Events.CREATIVE_RESUME;
                    str9 = "start";
                    str10 = "thirdQuartile";
                }
                str2 = "complete";
                str3 = "VideoImpression";
                str4 = "zMoatVASTIDs";
                str5 = "page_view";
                str6 = "unmute";
                str7 = TJAdUnitConstants.String.CLICK;
                str8 = Tracker.Events.CREATIVE_RESUME;
                str9 = "start";
                str10 = "thirdQuartile";
                b = -1;
                break;
            default:
                str2 = "complete";
                str3 = "VideoImpression";
                str4 = "zMoatVASTIDs";
                str5 = "page_view";
                str6 = "unmute";
                str7 = TJAdUnitConstants.String.CLICK;
                str8 = Tracker.Events.CREATIVE_RESUME;
                str9 = "start";
                str10 = "thirdQuartile";
                b = -1;
                break;
        }
        switch (b) {
            case 2:
                return str12;
            case 3:
                return str13;
            case 4:
                return "Impression";
            case 5:
                return str3;
            case 6:
                return str5;
            case 7:
                return str7;
            case 8:
                return str9;
            case 9:
                return "firstQuartile";
            case 10:
                return "midpoint";
            case 11:
                return str10;
            case 12:
                return str2;
            case 13:
                return Tracker.Events.CREATIVE_VIEW;
            case 14:
                return Tracker.Events.CREATIVE_FULLSCREEN;
            case 15:
                return "exitFullscreen";
            case 16:
                return "mute";
            case 17:
                return str6;
            case 18:
                return Tracker.Events.CREATIVE_PAUSE;
            case 19:
                return str8;
            case 20:
                return "error";
            case 21:
                return "OMID_VIEWABILITY";
            case 22:
                return str4;
            case 23:
                return "closeEndCard";
            default:
                return str11;
        }
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", this.a);
            jSONObject.put("url", this.b);
            jSONObject.put("eventType", this.d);
            jSONObject.put("eventId", this.c);
            jSONObject.put("extras", hb.a((Map<String, String>) (this.e == null ? new HashMap() : this.e), ","));
            return jSONObject.toString();
        } catch (JSONException e) {
            fq.a().a(new gq(e));
            return "";
        }
    }
}
