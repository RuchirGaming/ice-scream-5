package com.inmobi.media;

import android.graphics.Point;
import android.webkit.URLUtil;
import com.google.ads.mediation.inmobi.InMobiNetworkValues;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.ironsource.sdk.constants.Constants;
import com.tapjoy.TJAdUnitConstants;
import com.vungle.warren.model.AdvertisementDBAdapter;
import com.yandex.mobile.ads.video.tracking.Tracker;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: NativeDataModel.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class bl {
    private static final String m = bl.class.getSimpleName();
    public byte a;
    public boolean b;
    public boolean c;
    public bj d;
    public JSONArray e;
    public bl f;
    public Map<String, String> g;
    public cz h;
    public a i;
    public boolean j;
    public bv k;
    HashMap<String, String> l;
    private JSONObject n;
    private JSONObject o;
    private Map<String, List<bh>> p;
    private Map<String, bh> q;
    private Map<String, String> r;
    private ez s;
    private int t;
    private boolean u;

    /* JADX INFO: compiled from: NativeDataModel.java */
    public class a {
        public JSONObject a;
        public C0156a b = new C0156a();
        public bh c;

        public a() {
        }

        /* JADX INFO: renamed from: com.inmobi.media.bl$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NativeDataModel.java */
        public class C0156a {
            public String a;
            public String b;
            public String c;
            public String d;
            public float e;
            public String f;
            public boolean g;

            public C0156a() {
            }
        }
    }

    public bl() {
        this.f = null;
    }

    public bl(int i, JSONObject jSONObject, ez ezVar, HashMap<String, String> map, cz czVar) {
        this(i, jSONObject, null, false, ezVar, map, czVar);
    }

    public bl(int i, JSONObject jSONObject, bl blVar, boolean z, ez ezVar) {
        this(i, jSONObject, blVar, z, ezVar, blVar == null ? null : blVar.l, null);
    }

    private bl(int i, JSONObject jSONObject, bl blVar, boolean z, ez ezVar, HashMap<String, String> map, cz czVar) {
        this.t = i;
        this.f = blVar;
        this.s = ezVar;
        this.n = jSONObject;
        this.a = (byte) 0;
        this.b = false;
        this.h = czVar;
        this.q = new HashMap();
        this.r = new HashMap();
        this.p = new HashMap();
        this.i = new a();
        this.u = z;
        this.l = map;
        i();
    }

    public final HashMap<String, String> a() {
        HashMap<String, String> map = this.l;
        return map == null ? new HashMap<>() : map;
    }

    public final JSONObject b() {
        try {
            return this.e.getJSONObject(0);
        } catch (JSONException e) {
            fq.a().a(new gq(e));
            return null;
        }
    }

    private bj f() {
        for (bh bhVar : this.d) {
            if (bhVar.d.equalsIgnoreCase("card_scrollable")) {
                return (bj) bhVar;
            }
        }
        return null;
    }

    public final int c() {
        bj bjVar = this.d;
        if (bjVar == null) {
            return 0;
        }
        for (bh bhVar : bjVar) {
            if (bhVar.d.equalsIgnoreCase("card_scrollable")) {
                return ((bj) bhVar).C;
            }
        }
        return 0;
    }

    public final bj a(int i) {
        for (bh bhVar : this.d) {
            if (bhVar.d.equalsIgnoreCase("card_scrollable")) {
                bj bjVar = (bj) bhVar;
                if (i >= bjVar.C) {
                    return null;
                }
                return (bj) bjVar.a(i);
            }
        }
        return null;
    }

    public static bj a(bh bhVar) {
        if (bhVar instanceof bj) {
            bj bjVar = (bj) bhVar;
            if (a(bjVar)) {
                return bjVar;
            }
        }
        for (bj bjVar2 = (bj) bhVar.t; bjVar2 != null; bjVar2 = (bj) bjVar2.t) {
            if (a(bjVar2)) {
                return bjVar2;
            }
        }
        return null;
    }

    private void g() {
        bh bhVarA;
        for (bh bhVar : c("IMAGE")) {
            if (!URLUtil.isValidUrl((String) bhVar.e) && (bhVarA = a(this, bhVar)) != null) {
                if (!bhVarA.b.equals(bhVar.b)) {
                    if ("VIDEO".equals(bhVarA.b) && 1 != bhVarA.m && 2 == bhVarA.m) {
                        bu buVar = (bu) bhVarA;
                        da daVarB = buVar.b();
                        ct ctVarA = cs.a(buVar, bhVar);
                        ct.a aVar = null;
                        List<ct.a> listA = ctVarA == null ? null : ctVarA.a(1);
                        if (listA != null) {
                            for (ct.a aVar2 : listA) {
                                if (URLUtil.isValidUrl(aVar2.b)) {
                                    aVar = aVar2;
                                    break;
                                }
                            }
                        }
                        if (ctVarA == null || aVar == null) {
                            if (daVarB.e().size() > 0) {
                                a(buVar);
                            }
                        } else {
                            daVarB.a(ctVarA);
                            bhVar.e = aVar.b;
                            bhVar.a(ctVarA.a(Tracker.Events.CREATIVE_VIEW));
                            for (bt btVar : buVar.u) {
                                if ("error".equals(btVar.d)) {
                                    bhVar.u.add(btVar);
                                }
                            }
                        }
                    }
                } else {
                    bhVar.e = bhVarA.e;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00d1  */
    private void h() {
        bh bhVarA;
        String str;
        for (bh bhVar : c("WEBVIEW")) {
            bv bvVar = (bv) bhVar;
            if (!"URL".equals(bvVar.z) && !"HTML".equals(bvVar.z) && (bhVarA = a(this, bhVar)) != null) {
                if (!bhVarA.b.equals(bhVar.b)) {
                    if ("VIDEO".equals(bhVarA.b) && 2 == bhVarA.m) {
                        bu buVar = (bu) bhVarA;
                        da daVarB = buVar.b();
                        ct ctVarA = cs.a(buVar, bhVar);
                        if (ctVarA == null) {
                            str = null;
                        } else if ("REF_HTML".equals(bvVar.z)) {
                            List<ct.a> listA = ctVarA.a(2);
                            if (listA.size() > 0) {
                                str = listA.get(0).b;
                            } else {
                                List<ct.a> listA2 = ctVarA.a(3);
                                if (listA2.size() > 0) {
                                    str = listA2.get(0).b;
                                    if (URLUtil.isValidUrl(str)) {
                                        bvVar.z = "REF_IFRAME";
                                    } else {
                                        str = null;
                                    }
                                } else {
                                    str = null;
                                }
                            }
                        } else if ("REF_IFRAME".equals(bvVar.z)) {
                            List<ct.a> listA3 = ctVarA.a(3);
                            if (listA3.size() > 0) {
                                str = listA3.get(0).b;
                                if (URLUtil.isValidUrl(str)) {
                                    bvVar.z = "REF_IFRAME";
                                } else {
                                    str = null;
                                }
                            } else {
                                List<ct.a> listA4 = ctVarA.a(2);
                                if (listA4.size() > 0) {
                                    bvVar.z = "REF_HTML";
                                    str = listA4.get(0).b;
                                } else {
                                    str = null;
                                }
                            }
                        } else {
                            str = null;
                        }
                        boolean zEquals = "REF_IFRAME".equals(bvVar.z);
                        boolean zEquals2 = "REF_HTML".equals(bvVar.z);
                        if (ctVarA == null || ((zEquals && !URLUtil.isValidUrl(str)) || (zEquals2 && str == null))) {
                            if (daVarB.e().size() > 0) {
                                a(buVar);
                            }
                            bvVar.z = "UNKNOWN";
                        } else {
                            daVarB.a(ctVarA);
                            bhVar.e = str;
                            bhVar.a(ctVarA.a(Tracker.Events.CREATIVE_VIEW));
                        }
                    }
                } else {
                    bhVar.e = bhVarA.e;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006e  */
    private void i() {
        byte b;
        byte b2;
        bh bhVar;
        int i;
        String string;
        boolean z;
        JSONObject jSONObject;
        try {
            this.o = this.n.optJSONObject("styleRefs");
            if (!this.n.isNull("orientation")) {
                String strTrim = this.n.getString("orientation").toLowerCase(Locale.US).trim();
                int iHashCode = strTrim.hashCode();
                if (iHashCode != -1626174665) {
                    if (iHashCode != 729267099) {
                        if (iHashCode == 1430647483 && strTrim.equals("landscape")) {
                            b = 3;
                        } else {
                            b = -1;
                        }
                    } else if (strTrim.equals("portrait")) {
                        b = 2;
                    } else {
                        b = -1;
                    }
                } else if (strTrim.equals("unspecified")) {
                    b = 1;
                } else {
                    b = -1;
                }
                b2 = b != 2 ? b != 3 ? (byte) 0 : (byte) 2 : (byte) 1;
            }
            this.a = b2;
            this.j = this.n.optBoolean("shouldAutoOpenLandingPage", true);
            this.b = this.n.optBoolean("disableBackButton", false);
            this.d = (bj) a(this.n.getJSONObject("rootContainer"), "CONTAINER", "/rootContainer");
            try {
                if (!this.n.isNull("passThroughJson")) {
                    this.i.a = this.n.getJSONObject("passThroughJson");
                }
                if (!this.n.isNull("adContent") && (jSONObject = this.n.getJSONObject("adContent")) != null) {
                    a aVar = this.i;
                    aVar.getClass();
                    a.C0156a c0156a = aVar.new C0156a();
                    c0156a.a = jSONObject.optString("title", null);
                    c0156a.b = jSONObject.optString(InMobiNetworkValues.DESCRIPTION, null);
                    c0156a.d = jSONObject.optString("ctaText", null);
                    c0156a.c = jSONObject.optString("iconUrl", null);
                    c0156a.e = jSONObject.optLong(InMobiNetworkValues.RATING, 0L);
                    c0156a.f = jSONObject.optString("landingPageUrl", null);
                    c0156a.g = jSONObject.optBoolean("isApp");
                    this.i.b = c0156a;
                }
                bh bhVar2 = new bh();
                if (!this.n.isNull("onClick")) {
                    JSONObject jSONObject2 = this.n.getJSONObject("onClick");
                    try {
                        String string2 = "";
                        if (jSONObject2.isNull("itemUrl")) {
                            string = "";
                            z = false;
                        } else {
                            string = jSONObject2.getString("itemUrl");
                            z = true;
                        }
                        if (!jSONObject2.isNull(Constants.ParametersKeys.ACTION)) {
                            string2 = jSONObject2.getString(Constants.ParametersKeys.ACTION);
                            z = true;
                        }
                        bhVar2.a(string);
                        bhVar2.b(jSONObject2.optString("fallbackUrl"));
                        bhVar2.j = string2;
                        bhVar2.h = z;
                        bhVar2.w = jSONObject2.optString("appBundleId");
                    } catch (JSONException unused) {
                    }
                    if (!jSONObject2.isNull("openMode")) {
                        bhVar2.i = d(jSONObject2.getString("openMode"));
                        bhVar2.b(jSONObject2.optString("fallbackUrl"));
                    }
                }
                if (!this.n.isNull("trackers")) {
                    bhVar2.a(b(this.n));
                }
                this.i.c = bhVar2;
            } catch (JSONException e) {
                fq.a().a(new gq(e));
            }
            this.c = false;
            if (this.n.has("rewards")) {
                this.g = new HashMap();
            }
            Map<String, String> mapB = ai.b(this.n);
            if (mapB != null) {
                this.g.putAll(mapB);
            }
            g();
            h();
            for (Map.Entry<String, String> entry : this.r.entrySet()) {
                String value = entry.getValue();
                bh bhVar3 = this.q.get(entry.getKey());
                if (bhVar3 != null && 4 == bhVar3.n && ((bhVar3.o != -1 || bhVar3.p != -1) && (bhVar = this.q.get(value)) != null && "VIDEO".equals(bhVar.b))) {
                    String[] strArrSplit = ((cz) ((bu) bhVar).b()).b.split(":");
                    try {
                        try {
                            i = (Integer.parseInt(strArrSplit[1]) * 60) + Integer.parseInt(strArrSplit[2]);
                        } catch (ArrayIndexOutOfBoundsException e2) {
                            e = e2;
                            fq.a().a(new gq(e));
                            i = 0;
                        }
                    } catch (ArrayIndexOutOfBoundsException e3) {
                        e = e3;
                    }
                    if (i == 0) {
                        bhVar3.o = 0;
                    } else {
                        int i2 = bhVar3.o;
                        if (i2 != -1 && i2 != 0) {
                            if (i2 == 50) {
                                bhVar3.o = i / 2;
                            } else if (i2 == 75) {
                                bhVar3.o = (i * 3) / 4;
                            } else if (i2 != 100) {
                                bhVar3.o = i / 4;
                            } else {
                                bhVar3.o = i;
                            }
                        }
                        int i3 = bhVar3.p;
                        if (i3 != -1 && i3 != 0) {
                            if (i3 == 50) {
                                bhVar3.p = i / 2;
                            } else if (i3 == 75) {
                                bhVar3.p = (i * 3) / 4;
                            } else if (i3 != 100) {
                                bhVar3.p = i / 4;
                            } else {
                                bhVar3.p = i;
                            }
                        }
                    }
                    ((bu) bhVar).z.add(bhVar3);
                }
            }
            if (this.n.isNull("pages")) {
                this.e = new JSONArray();
            } else {
                this.e = this.n.getJSONArray("pages");
            }
        } catch (JSONException e4) {
            fq.a().a(new gq(e4));
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003c  */
    public static byte a(String str) {
        byte b;
        String strTrim = str.toLowerCase(Locale.US).trim();
        int iHashCode = strTrim.hashCode();
        if (iHashCode != -1412832500) {
            if (iHashCode != 0) {
                if (iHashCode == 112202875 && strTrim.equals("video")) {
                    b = 2;
                } else {
                    b = -1;
                }
            } else if (strTrim.equals("")) {
                b = 1;
            } else {
                b = -1;
            }
        } else if (strTrim.equals("companion")) {
            b = 3;
        } else {
            b = -1;
        }
        if (b == 1 || b == 2) {
            return (byte) 1;
        }
        return b != 3 ? (byte) 0 : (byte) 2;
    }

    public final boolean d() {
        if (this.d == null) {
            return false;
        }
        if (f() == null) {
            return j();
        }
        if (c() <= 0) {
            return false;
        }
        return j();
    }

    private boolean j() {
        List<cu> listC;
        List<bh> listC2 = c("VIDEO");
        if (listC2 != null && listC2.size() > 0) {
            for (bh bhVar : listC2) {
                bhVar.a.length();
                bu buVar = (bu) bhVar;
                if (buVar.b() != null && (listC = buVar.b().c()) != null && listC.size() != 0) {
                    String strB = buVar.b().b();
                    if (strB == null || strB.length() == 0) {
                        HashMap map = new HashMap();
                        map.put("[ERRORCODE]", "403");
                        buVar.a("error", map);
                    }
                }
                return false;
            }
        }
        return true;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 23441. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    private com.inmobi.media.bh a(org.json.JSONObject r47, java.lang.String r48, java.lang.String r49) {
        /*
            Method dump skipped, instruction units count: 2344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.bl.a(org.json.JSONObject, java.lang.String, java.lang.String):com.inmobi.media.bh");
    }

    private static void a(bh bhVar, JSONObject jSONObject) throws JSONException {
        String string;
        String string2;
        boolean z;
        boolean z2 = true;
        String str = "";
        if (p(jSONObject)) {
            if (jSONObject.getJSONObject("assetOnclick").isNull("itemUrl")) {
                string2 = "";
                z = false;
            } else {
                string2 = jSONObject.getJSONObject("assetOnclick").getString("itemUrl");
                z = true;
            }
            if (jSONObject.getJSONObject("assetOnclick").isNull(Constants.ParametersKeys.ACTION)) {
                string = "";
                str = string2;
                z2 = z;
            } else {
                string = jSONObject.getJSONObject("assetOnclick").getString(Constants.ParametersKeys.ACTION);
                str = string2;
            }
        } else {
            string = "";
            z2 = false;
        }
        bhVar.a(str);
        bhVar.j = string;
        bhVar.h = z2;
    }

    public final bh b(String str) {
        if (str != null && str.length() != 0) {
            if (this.q.get(str) != null) {
                return this.q.get(str);
            }
            bl blVar = this.f;
            if (blVar != null) {
                return blVar.q.get(str);
            }
        }
        return null;
    }

    public final List<String> e() {
        return new ArrayList(this.p.keySet());
    }

    public final List<bh> c(String str) {
        if (this.p.containsKey(str)) {
            return this.p.get(str);
        }
        return Collections.emptyList();
    }

    private static boolean a(JSONObject jSONObject, String str) {
        if (jSONObject.isNull("geometry")) {
            return false;
        }
        try {
            if (!a(jSONObject.getJSONArray("geometry"))) {
                return false;
            }
            switch (str) {
                case "CONTAINER":
                case "ICON":
                case "IMAGE":
                case "VIDEO":
                case "TIMER":
                case "WEBVIEW":
                case "GIF":
                    return true;
                case "TEXT":
                case "CTA":
                    if (jSONObject.isNull("text")) {
                        return false;
                    }
                    try {
                        return ((int) Double.parseDouble(jSONObject.getJSONObject("text").getString("size"))) > 0;
                    } catch (NumberFormatException e) {
                        fq.a().a(new gq(e));
                        return false;
                    }
                default:
                    return false;
            }
            fq.a().a(new gq(e));
            return false;
        } catch (JSONException e2) {
            fq.a().a(new gq(e2));
            return false;
        }
    }

    private static boolean a(JSONArray jSONArray) {
        try {
            return jSONArray.getInt(2) > 0 && jSONArray.getInt(3) > 0;
        } catch (JSONException e) {
            fq.a().a(new gq(e));
            return false;
        }
    }

    private static bt a(int i, String str, JSONObject jSONObject) throws JSONException {
        String strTrim = jSONObject.isNull("url") ? "" : jSONObject.getString("url").trim();
        HashMap map = new HashMap();
        if ("VideoImpression".equals(str)) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("events");
            if ((strTrim.length() == 0 || ((strTrim.startsWith("http") && !URLUtil.isValidUrl(strTrim)) || !strTrim.startsWith("http"))) && jSONArrayOptJSONArray == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    String strA = bt.a(jSONArrayOptJSONArray.getString(i2));
                    if (Tracker.Events.CREATIVE_VIEW.equals(strA) || "start".equals(strA) || "Impression".equals(strA)) {
                        arrayList.add(strA);
                    }
                }
            }
            map.put("referencedEvents", arrayList);
        } else if (strTrim.length() == 0 || !URLUtil.isValidUrl(strTrim)) {
            return null;
        }
        HashMap map2 = new HashMap();
        try {
            if (!jSONObject.isNull("params")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("params");
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map2.put(next, jSONObject2.getString(next));
                }
            }
        } catch (JSONException e) {
            fq.a().a(new gq(e));
        }
        bt btVar = new bt(strTrim, i, str, map2);
        btVar.f = new HashMap(map);
        return btVar;
    }

    private static List<bt> a(JSONObject jSONObject) {
        LinkedList linkedList = new LinkedList();
        try {
            HashMap map = new HashMap();
            if (!jSONObject.isNull("macros")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("macros");
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject2.getString(next));
                }
            }
            JSONArray jSONArray = jSONObject.getJSONArray("adVerifications");
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                if (!jSONObject3.isNull("url")) {
                    linkedList.add(new dw(jSONObject3.optString("vendor"), jSONObject3.optString("verificationParams"), jSONObject3.getString("url"), "OMID_VIEWABILITY", map));
                }
            }
            if (linkedList.isEmpty()) {
                linkedList.add(new bt("", 0, "OMID_VIEWABILITY", map));
            }
        } catch (Exception e) {
            fq.a().a(new gq(e));
        }
        return linkedList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:30:0x0071  */
    /* JADX WARN: Code duplicated, block: B:71:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:97:0x0155  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static List<bt> b(JSONObject jSONObject) {
        byte b;
        String str;
        byte b2;
        byte b3;
        if (jSONObject.isNull("trackers")) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("trackers");
            int length = jSONArray.length();
            if (length == 0) {
                return linkedList;
            }
            int i = 0;
            int i2 = 0;
            while (i2 < length) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                if (!jSONObject2.isNull("trackerType")) {
                    String strTrim = jSONObject2.getString("trackerType").toUpperCase(Locale.US).trim();
                    int iHashCode = strTrim.hashCode();
                    if (iHashCode != -1430070305) {
                        if (iHashCode != -158113182) {
                            if (iHashCode == 1110926088 && strTrim.equals("URL_WEBVIEW_PING")) {
                                b = 2;
                            } else {
                                b = -1;
                            }
                        } else if (strTrim.equals("URL_PING")) {
                            b = 1;
                        } else {
                            b = -1;
                        }
                    } else if (strTrim.equals("HTML_SCRIPT")) {
                        b = 3;
                    } else {
                        b = -1;
                    }
                    if (b == 1) {
                        str = "url_ping";
                    } else if (b != 2) {
                        str = b != 3 ? "unknown" : "html_script";
                    } else {
                        str = "webview_ping";
                    }
                    if ("url_ping".equals(str)) {
                        int iOptInt = jSONObject2.optInt("eventId", i);
                        if (!jSONObject2.isNull("uiEvent")) {
                            String string = jSONObject2.getString("uiEvent");
                            switch (string.toUpperCase(Locale.US).trim()) {
                                case "RENDER":
                                    b2 = 3;
                                    break;
                                case "FALLBACK_URL_CLICK":
                                    b2 = 8;
                                    break;
                                case "LOAD":
                                    b2 = 1;
                                    break;
                                case "VIEW":
                                    b2 = 4;
                                    break;
                                case "CLICK":
                                    b2 = 5;
                                    break;
                                case "OMID_VIEWABILITY":
                                    b2 = 7;
                                    break;
                                case "VIDEO_VIEWABILITY":
                                    b2 = 6;
                                    break;
                                case "CLIENT_FILL":
                                    b2 = 2;
                                    break;
                                default:
                                    b2 = -1;
                                    break;
                            }
                            String str2 = "TRACKER_EVENT_TYPE_FALLBACK_URL";
                            switch (b2) {
                                case 1:
                                    str2 = "load";
                                    break;
                                case 2:
                                    str2 = "client_fill";
                                    break;
                                case 3:
                                    str2 = "Impression";
                                    break;
                                case 4:
                                    str2 = "page_view";
                                    break;
                                case 5:
                                    str2 = TJAdUnitConstants.String.CLICK;
                                    break;
                                case 6:
                                    str2 = "VideoImpression";
                                    break;
                                case 7:
                                    str2 = "OMID_VIEWABILITY";
                                    break;
                                case 8:
                                    break;
                                default:
                                    String strTrim2 = string.toUpperCase(Locale.US).trim();
                                    switch (strTrim2.hashCode()) {
                                        case -1836567951:
                                            if (!strTrim2.equals("DOWNLOADER_DOWNLOADED")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 3;
                                            }
                                            break;
                                        case -1099027408:
                                            if (!strTrim2.equals("DOWNLOADER_DOWNLOADING")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 2;
                                            }
                                            break;
                                        case 1331888222:
                                            if (!strTrim2.equals("DOWNLOADER_ERROR")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 4;
                                            }
                                            break;
                                        case 1346121898:
                                            if (!strTrim2.equals("DOWNLOADER_INITIALIZED")) {
                                                b3 = -1;
                                            } else {
                                                b3 = 1;
                                            }
                                            break;
                                        default:
                                            b3 = -1;
                                            break;
                                    }
                                    if (b3 != 1) {
                                        if (b3 == 2) {
                                            str2 = "TRACKER_EVENT_TYPE_DOWNLOADER_DOWNLOADING";
                                        } else if (b3 == 3) {
                                            str2 = "TRACKER_EVENT_TYPE_DOWNLOADER_DOWNLOADED";
                                        } else if (b3 == 4) {
                                            str2 = "TRACKER_EVENT_TYPE_DOWNLOADER_ERROR";
                                        } else {
                                            str2 = "unknown";
                                        }
                                    }
                                    break;
                            }
                            if (!"unknown".equals(str2)) {
                                if (!"OMID_VIEWABILITY".equals(str2)) {
                                    bt btVarA = a(iOptInt, str2, jSONObject2);
                                    if (btVarA != null) {
                                        linkedList.add(btVarA);
                                    }
                                } else {
                                    linkedList.addAll(a(jSONObject2));
                                }
                            }
                        }
                    }
                }
                i2++;
                i = 0;
            }
            return linkedList;
        } catch (JSONException e) {
            fq.a().a(new gq(e));
            return linkedList;
        }
    }

    private da a(JSONObject jSONObject, String str, bh bhVar) {
        if (f(jSONObject).equalsIgnoreCase("VIDEO")) {
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("assetValue");
                if (jSONArray != null && jSONArray.length() != 0) {
                    if (bhVar instanceof bu) {
                        return (da) bhVar.e;
                    }
                    return new cw(this.s.vastVideo).a(str);
                }
                return null;
            } catch (JSONException e) {
                fq.a().a(new gq(e));
            }
        }
        return null;
    }

    private static String c(JSONObject jSONObject) {
        try {
            return ((f(jSONObject).equalsIgnoreCase("ICON") || f(jSONObject).equalsIgnoreCase("IMAGE") || f(jSONObject).equalsIgnoreCase("GIF")) && jSONObject.getJSONArray("assetValue").getString(0).length() != 0) ? jSONObject.getJSONArray("assetValue").getString(0) : "";
        } catch (JSONException e) {
            fq.a().a(new gq(e));
            return "";
        }
    }

    private static String d(JSONObject jSONObject) {
        try {
            return jSONObject.getString("assetId");
        } catch (JSONException e) {
            fq.a().a(new gq(e));
            return Integer.toString(jSONObject.hashCode());
        }
    }

    private static String e(JSONObject jSONObject) {
        try {
            return jSONObject.getString("assetName");
        } catch (JSONException e) {
            fq.a().a(new gq(e));
            return "";
        }
    }

    private static String f(JSONObject jSONObject) {
        try {
            return jSONObject.getString("assetType");
        } catch (JSONException e) {
            fq.a().a(new gq(e));
            return "";
        }
    }

    private static String g(JSONObject jSONObject) {
        try {
            return jSONObject.getString("valueType");
        } catch (JSONException e) {
            fq.a().a(new gq(e));
            return "";
        }
    }

    private static String h(JSONObject jSONObject) {
        try {
            return jSONObject.getString("dataType");
        } catch (JSONException e) {
            fq.a().a(new gq(e));
            return "";
        }
    }

    private JSONObject i(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = jSONObject.isNull("assetStyle") ? null : jSONObject.getJSONObject("assetStyle");
            if (jSONObject2 != null) {
                return jSONObject2;
            }
            if (jSONObject.isNull("assetStyleRef")) {
                return new JSONObject();
            }
            return this.o == null ? new JSONObject() : this.o.getJSONObject(jSONObject.getString("assetStyleRef"));
        } catch (JSONException e) {
            fq.a().a(new gq(e));
            return new JSONObject();
        }
    }

    private Point j(JSONObject jSONObject) {
        Point point = new Point();
        try {
            JSONObject jSONObjectI = i(jSONObject);
            if (jSONObjectI.isNull("geometry")) {
                return point;
            }
            JSONArray jSONArray = jSONObjectI.getJSONArray("geometry");
            point.x = hj.a(jSONArray.getInt(0));
            point.y = hj.a(jSONArray.getInt(1));
        } catch (JSONException e) {
            fq.a().a(new gq(e));
        }
        return point;
    }

    private Point a(JSONObject jSONObject, Point point) {
        try {
            JSONObject jSONObjectI = i(jSONObject);
            if (jSONObjectI.isNull("finalGeometry")) {
                return point;
            }
            Point point2 = new Point();
            JSONArray jSONArray = jSONObjectI.getJSONArray("finalGeometry");
            point2.x = hj.a(jSONArray.getInt(0));
            point2.y = hj.a(jSONArray.getInt(1));
            return point2;
        } catch (JSONException unused) {
            return point;
        }
    }

    private Point k(JSONObject jSONObject) {
        Point point = new Point();
        try {
            JSONObject jSONObjectI = i(jSONObject);
            if (jSONObjectI.isNull("geometry")) {
                return point;
            }
            JSONArray jSONArray = jSONObjectI.getJSONArray("geometry");
            point.x = hj.a(jSONArray.getInt(2));
            point.y = hj.a(jSONArray.getInt(3));
        } catch (JSONException e) {
            fq.a().a(new gq(e));
        }
        return point;
    }

    private Point b(JSONObject jSONObject, Point point) {
        try {
            JSONObject jSONObjectI = i(jSONObject);
            if (jSONObjectI.isNull("finalGeometry")) {
                return point;
            }
            Point point2 = new Point();
            JSONArray jSONArray = jSONObjectI.getJSONArray("finalGeometry");
            point2.x = hj.a(jSONArray.getInt(2));
            point2.y = hj.a(jSONArray.getInt(3));
            return point2;
        } catch (JSONException unused) {
            return point;
        }
    }

    private static byte l(JSONObject jSONObject) {
        try {
            JSONObject jSONObjectN = n(jSONObject);
            if (jSONObjectN.isNull("type")) {
                return (byte) 2;
            }
            String lowerCase = jSONObjectN.getString("type").trim().toLowerCase(Locale.US);
            byte b = -1;
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != -921832806) {
                if (iHashCode != -284840886) {
                    if (iHashCode == 1728122231 && lowerCase.equals("absolute")) {
                        b = 2;
                    }
                } else if (lowerCase.equals("unknown")) {
                    b = 1;
                }
            } else if (lowerCase.equals("percentage")) {
                b = 3;
            }
            if (b != 2) {
                return b != 3 ? (byte) 1 : (byte) 4;
            }
            return (byte) 3;
        } catch (JSONException e) {
            fq.a().a(new gq(e));
            return (byte) 2;
        }
    }

    private static int a(JSONObject jSONObject, boolean z) {
        try {
            JSONObject jSONObjectN = n(jSONObject);
            String str = AdvertisementDBAdapter.AdvertisementColumns.COLUMN_DELAY;
            if (jSONObjectN.isNull(z ? AdvertisementDBAdapter.AdvertisementColumns.COLUMN_DELAY : "hideAfterDelay")) {
                return -1;
            }
            if (!z) {
                str = "hideAfterDelay";
            }
            int i = jSONObjectN.getInt(str);
            if (3 == l(jSONObject)) {
                return i;
            }
            if (4 == l(jSONObject)) {
                if (i == 0) {
                    return i;
                }
                if (i > 0 && i <= 100) {
                    int[] iArr = {25, 50, 75, 100};
                    double d = Double.MAX_VALUE;
                    int i2 = -1;
                    for (int i3 = 0; i3 < 4; i3++) {
                        int i4 = i - iArr[i3];
                        double d2 = i4 * i4;
                        if (d2 < d) {
                            i2 = i3;
                            d = d2;
                        }
                    }
                    return iArr[i2];
                }
            }
            return -1;
        } catch (JSONException e) {
            fq.a().a(new gq(e));
            return -1;
        }
    }

    private static String m(JSONObject jSONObject) {
        try {
            JSONObject jSONObjectN = n(jSONObject);
            return jSONObjectN.isNull("reference") ? "" : jSONObjectN.getString("reference");
        } catch (JSONException e) {
            fq.a().a(new gq(e));
            return "";
        }
    }

    private static JSONObject n(JSONObject jSONObject) {
        if (jSONObject.isNull("display")) {
            return new JSONObject();
        }
        try {
            return jSONObject.getJSONObject("display");
        } catch (JSONException e) {
            fq.a().a(new gq(e));
            return new JSONObject();
        }
    }

    private static JSONArray o(JSONObject jSONObject) {
        try {
            return jSONObject.getJSONArray("assetValue");
        } catch (JSONException e) {
            fq.a().a(new gq(e));
            return new JSONArray();
        }
    }

    private static boolean p(JSONObject jSONObject) {
        return !jSONObject.isNull("assetOnclick");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    private static byte d(String str) {
        byte b;
        switch (str.toUpperCase(Locale.US).trim()) {
            case "DOWNLOAD":
                b = 4;
                break;
            case "EXTERNAL":
                b = 1;
                break;
            case "INAPP":
                b = 2;
                break;
            case "DEEPLINK":
                b = 3;
                break;
            default:
                b = -1;
                break;
        }
        if (b == 2) {
            return (byte) 1;
        }
        if (b != 3) {
            return b != 4 ? (byte) 2 : (byte) 4;
        }
        return (byte) 3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x0048  */
    private static String e(String str) {
        byte b;
        switch (str.toLowerCase(Locale.US).trim()) {
            case "italic":
                b = 3;
                break;
            case "underline":
                b = 5;
                break;
            case "strike":
                b = 4;
                break;
            case "bold":
                b = 2;
                break;
            case "none":
                b = 1;
                break;
            default:
                b = -1;
                break;
        }
        if (b == 2) {
            return TtmlNode.BOLD;
        }
        if (b == 3) {
            return TtmlNode.ITALIC;
        }
        if (b != 4) {
            return b != 5 ? "none" : TtmlNode.UNDERLINE;
        }
        return "strike";
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002e  */
    private static String f(String str) {
        byte b;
        String strTrim = str.toLowerCase(Locale.US).trim();
        int iHashCode = strTrim.hashCode();
        if (iHashCode != 3321844) {
            if (iHashCode == 3387192 && strTrim.equals("none")) {
                b = 1;
            } else {
                b = -1;
            }
        } else if (strTrim.equals("line")) {
            b = 2;
        } else {
            b = -1;
        }
        return b != 2 ? "none" : "line";
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002e  */
    private static String g(String str) {
        byte b;
        String strTrim = str.toLowerCase(Locale.US).trim();
        int iHashCode = strTrim.hashCode();
        if (iHashCode != -1349116587) {
            if (iHashCode == 1787472634 && strTrim.equals("straight")) {
                b = 1;
            } else {
                b = -1;
            }
        } else if (strTrim.equals("curved")) {
            b = 2;
        } else {
            b = -1;
        }
        return b != 2 ? "straight" : "curved";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0037  */
    private static String h(String str) {
        byte b;
        switch (str.trim()) {
            case "unspecified":
                b = 1;
                break;
            case "aspectFit":
                b = 4;
                break;
            case "fill":
                b = 2;
                break;
            case "aspectFill":
                b = 3;
                break;
            default:
                b = -1;
                break;
        }
        if (b == 2) {
            return "fill";
        }
        if (b != 3) {
            return b != 4 ? "unspecified" : "aspectFit";
        }
        return "aspectFill";
    }

    private bq.a q(JSONObject jSONObject) {
        return new bq.a(jSONObject.optLong("absolute"), jSONObject.optLong("percentage"), jSONObject.optString("reference"), this);
    }

    private bq.a r(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return new bq.a(jSONObject.optLong("absolute"), jSONObject.optLong("percentage"), jSONObject.optString("reference"), this);
    }

    private bi a(Point point, Point point2, Point point3, Point point4, JSONObject jSONObject) throws JSONException {
        String strF = "none";
        String strTrim = "#ff000000";
        String strG = "straight";
        if (!jSONObject.isNull("border")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("border");
            if (!jSONObject2.isNull("style")) {
                strF = f(jSONObject2.getString("style"));
                strG = jSONObject2.isNull("corner") ? "straight" : g(jSONObject2.getString("corner"));
                if (!jSONObject2.isNull("color")) {
                    strTrim = jSONObject2.getString("color").trim();
                }
            }
        }
        return new bi(point.x, point.y, point2.x, point2.y, point3.x, point3.y, point4.x, point4.y, !jSONObject.isNull("contentMode") ? h(jSONObject.getString("contentMode")) : "fill", strF, strG, strTrim, jSONObject.isNull("backgroundColor") ? "#00000000" : jSONObject.getString("backgroundColor").trim(), s(jSONObject));
    }

    private bq s(JSONObject jSONObject) throws JSONException {
        return new bq(!jSONObject.isNull("startOffset") ? r(jSONObject.optJSONObject("startOffset")) : null, jSONObject.isNull("timerDuration") ? null : r(jSONObject.optJSONObject("timerDuration")));
    }

    /* JADX WARN: Code duplicated, block: B:4:0x001c  */
    private bp.a b(Point point, Point point2, Point point3, Point point4, JSONObject jSONObject) throws JSONException {
        String strTrim;
        String str;
        String str2;
        int length;
        String[] strArr;
        byte b;
        if (jSONObject.isNull("border")) {
            str2 = "straight";
            strTrim = "#ff000000";
            str = "none";
        } else {
            JSONObject jSONObject2 = jSONObject.getJSONObject("border");
            if (jSONObject2.isNull("style")) {
                str2 = "straight";
                strTrim = "#ff000000";
                str = "none";
            } else {
                String strF = f(jSONObject2.getString("style"));
                String strG = jSONObject2.isNull("corner") ? "straight" : g(jSONObject2.getString("corner"));
                if (jSONObject2.isNull("color")) {
                    str = strF;
                    str2 = strG;
                    strTrim = "#ff000000";
                } else {
                    strTrim = jSONObject2.getString("color").trim();
                    str = strF;
                    str2 = strG;
                }
            }
        }
        String strTrim2 = jSONObject.isNull("backgroundColor") ? "#00000000" : jSONObject.getString("backgroundColor").trim();
        JSONObject jSONObject3 = jSONObject.getJSONObject("text");
        try {
            int i = (int) Double.parseDouble(jSONObject3.getString("size"));
            int i2 = jSONObject3.isNull("length") ? Integer.MAX_VALUE : Integer.parseInt(jSONObject3.getString("length"));
            String strTrim3 = jSONObject3.isNull("color") ? "#ff000000" : jSONObject3.getString("color").trim();
            byte b2 = 0;
            if (jSONObject3.isNull("style") || (length = jSONObject3.getJSONArray("style").length()) == 0) {
                String[] strArr2 = {"none"};
                strArr = strArr2;
            } else {
                String[] strArr3 = new String[length];
                for (int i3 = 0; i3 < length; i3++) {
                    strArr3[i3] = e(jSONObject3.getJSONArray("style").getString(i3));
                }
                strArr = strArr3;
            }
            if (jSONObject3.isNull("align")) {
                b = 0;
            } else {
                String strTrim4 = jSONObject3.getString("align").trim();
                byte b3 = -1;
                int iHashCode = strTrim4.hashCode();
                if (iHashCode != -1364013605) {
                    if (iHashCode != 3317767) {
                        if (iHashCode == 108511772 && strTrim4.equals("right")) {
                            b3 = 2;
                        }
                    } else if (strTrim4.equals("left")) {
                        b3 = 1;
                    }
                } else if (strTrim4.equals("centre")) {
                    b3 = 3;
                }
                if (b3 == 2) {
                    b2 = 1;
                } else if (b3 == 3) {
                    b2 = 2;
                }
                b = b2;
            }
            return new bp.a(point.x, point.y, point2.x, point2.y, point3.x, point3.y, point4.x, point4.y, str, str2, strTrim, strTrim2, i, b, i2, strTrim3, strArr, s(jSONObject));
        } catch (NumberFormatException e) {
            JSONException jSONException = new JSONException(e.getMessage());
            fq.a().a(new gq(e));
            throw jSONException;
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x001c  */
    private bp.a c(Point point, Point point2, Point point3, Point point4, JSONObject jSONObject) throws JSONException {
        String strTrim;
        String str;
        String str2;
        int length;
        String[] strArr;
        if (jSONObject.isNull("border")) {
            str2 = "straight";
            strTrim = "#ff000000";
            str = "none";
        } else {
            JSONObject jSONObject2 = jSONObject.getJSONObject("border");
            if (jSONObject2.isNull("style")) {
                str2 = "straight";
                strTrim = "#ff000000";
                str = "none";
            } else {
                String strF = f(jSONObject2.getString("style"));
                String strG = jSONObject2.isNull("corner") ? "straight" : g(jSONObject2.getString("corner"));
                if (jSONObject2.isNull("color")) {
                    str = strF;
                    str2 = strG;
                    strTrim = "#ff000000";
                } else {
                    strTrim = jSONObject2.getString("color").trim();
                    str = strF;
                    str2 = strG;
                }
            }
        }
        String strTrim2 = jSONObject.isNull("backgroundColor") ? "#00000000" : jSONObject.getString("backgroundColor").trim();
        JSONObject jSONObject3 = jSONObject.getJSONObject("text");
        try {
            int i = (int) Double.parseDouble(jSONObject3.getString("size"));
            String strTrim3 = jSONObject3.isNull("color") ? "#ff000000" : jSONObject3.getString("color").trim();
            if (jSONObject3.isNull("style") || (length = jSONObject3.getJSONArray("style").length()) == 0) {
                String[] strArr2 = {"none"};
                strArr = strArr2;
            } else {
                String[] strArr3 = new String[length];
                for (int i2 = 0; i2 < length; i2++) {
                    strArr3[i2] = e(jSONObject3.getJSONArray("style").getString(i2));
                }
                strArr = strArr3;
            }
            return new bk.a(point.x, point.y, point2.x, point2.y, point3.x, point3.y, point4.x, point4.y, str, str2, strTrim, strTrim2, i, strTrim3, strArr, s(jSONObject));
        } catch (NumberFormatException e) {
            JSONException jSONException = new JSONException(e.getMessage());
            fq.a().a(new gq(e));
            throw jSONException;
        }
    }

    private static boolean a(bj bjVar) {
        return "card_scrollable".equalsIgnoreCase(bjVar.d);
    }

    private static void a(bu buVar) {
        buVar.x = 8;
        HashMap map = new HashMap();
        map.put("[ERRORCODE]", "601");
        buVar.a("error", map);
    }

    private static bh a(bl blVar, bh bhVar) {
        do {
            String str = (String) bhVar.e;
            if (str == null || str.length() == 0) {
                return null;
            }
            String[] strArrSplit = str.split("\\|");
            bh bhVarB = blVar.b(strArrSplit[0]);
            if (bhVarB != null) {
                if (bhVarB.equals(bhVar)) {
                    return null;
                }
                if (1 == strArrSplit.length) {
                    bhVarB.m = (byte) 1;
                    return bhVarB;
                }
                bhVarB.m = a(strArrSplit[1]);
                return bhVarB;
            }
            blVar = blVar.f;
        } while (blVar != null);
        return null;
    }
}
