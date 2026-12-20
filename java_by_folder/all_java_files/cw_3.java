package com.inmobi.media;

import android.text.TextUtils;
import android.webkit.URLUtil;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.tapjoy.TJAdUnitConstants;
import com.yandex.mobile.ads.video.tracking.Tracker;
import java.io.IOException;
import java.io.StringReader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: VastParser.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class cw {
    private static final String a = cw.class.getSimpleName();
    private static final Map<String, String> f;
    private cz b;
    private ez.i c;
    private boolean d;
    private int e;

    private static boolean b(int i) {
        return i == 3;
    }

    static {
        HashMap map = new HashMap();
        f = map;
        map.put("Error", "error");
        f.put("Impression", "Impression");
        f.put("ClickTracking", TJAdUnitConstants.String.CLICK);
        f.put(Tracker.Events.CREATIVE_VIEW, Tracker.Events.CREATIVE_VIEW);
        f.put("start", "start");
        f.put("firstQuartile", "firstQuartile");
        f.put("midpoint", "midpoint");
        f.put("thirdQuartile", "thirdQuartile");
        f.put("complete", "complete");
        f.put("mute", "mute");
        f.put("unmute", "unmute");
        f.put(Tracker.Events.CREATIVE_PAUSE, Tracker.Events.CREATIVE_PAUSE);
        f.put(Tracker.Events.CREATIVE_RESUME, Tracker.Events.CREATIVE_RESUME);
        f.put(Tracker.Events.CREATIVE_FULLSCREEN, Tracker.Events.CREATIVE_FULLSCREEN);
        f.put("exitFullscreen", "exitFullscreen");
        f.put("closeEndCard", "closeEndCard");
    }

    public cw(ez.i iVar) {
        this.c = iVar;
        this.b = new cz(iVar);
    }

    public final cz a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                a(303);
                return this.b;
            }
            XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
            xmlPullParserNewPullParser.setInput(new StringReader(str));
            String[] strArr = {"Wrapper", "InLine"};
            a(xmlPullParserNewPullParser, "VAST");
            if (a("VAST", xmlPullParserNewPullParser)) {
                a(xmlPullParserNewPullParser, "Ad");
                if (a("Ad", xmlPullParserNewPullParser)) {
                    a(xmlPullParserNewPullParser, strArr);
                    if (a("InLine", xmlPullParserNewPullParser)) {
                        b(xmlPullParserNewPullParser);
                    } else if (a("Wrapper", xmlPullParserNewPullParser)) {
                        a(xmlPullParserNewPullParser);
                    } else {
                        a(101);
                    }
                } else {
                    a(303);
                }
            } else {
                a(101);
            }
            return this.b;
        } catch (XmlPullParserException e) {
            a(100);
            fq.a().a(new gq(e));
        } catch (Exception e2) {
            a(900);
            fq.a().a(new gq(e2));
        }
    }

    private void a(XmlPullParser xmlPullParser) {
        int i = this.e + 1;
        this.e = i;
        if (i > this.c.maxWrapperLimit) {
            a(IronSourceConstants.OFFERWALL_AVAILABLE);
            return;
        }
        int i2 = i(xmlPullParser);
        boolean z = false;
        boolean z2 = false;
        while (true) {
            if (xmlPullParser.getName() != null && xmlPullParser.getName().equals("Wrapper") && b(i2)) {
                if (z && z2) {
                    return;
                }
                a(101);
                return;
            }
            if (xmlPullParser.getName() != null && !b(i2)) {
                switch (xmlPullParser.getName()) {
                    case "Impression":
                        if (i(xmlPullParser) != 4 || !a("Impression", xmlPullParser.getText())) {
                            a(101);
                            return;
                        } else {
                            z2 = true;
                            break;
                        }
                        break;
                    case "Error":
                        if (i(xmlPullParser) == 4) {
                            a("error", xmlPullParser.getText());
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "VASTAdTagURI":
                        if (i(xmlPullParser) == 4) {
                            String text = xmlPullParser.getText();
                            String strTrim = TextUtils.isEmpty(text) ? null : text.trim();
                            if (strTrim == null) {
                                a(300);
                                return;
                            }
                            if (!URLUtil.isValidUrl(strTrim)) {
                                a(300);
                            } else {
                                gh ghVar = new gh("GET", strTrim);
                                ghVar.q = false;
                                ghVar.w = false;
                                ghVar.o = true;
                                gi giVarA = new gk(ghVar).a();
                                if (giVarA.a()) {
                                    a(301);
                                } else {
                                    a(giVarA.b());
                                }
                            }
                            if (this.b.f != 0) {
                                return;
                            } else {
                                z = true;
                            }
                            break;
                        } else {
                            a(101);
                            return;
                        }
                        break;
                    case "TrackingEvents":
                        d(xmlPullParser);
                        break;
                    case "VideoClicks":
                        a(xmlPullParser, false);
                        break;
                    case "AdVerifications":
                        g(xmlPullParser);
                        break;
                    case "Extensions":
                        e(xmlPullParser);
                        break;
                }
            }
            i2 = i(xmlPullParser);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:162:0x021c  */
    /* JADX WARN: Code duplicated, block: B:291:0x045b  */
    /* JADX WARN: Code duplicated, block: B:36:0x007b  */
    /* JADX WARN: Code duplicated, block: B:86:0x010b  */
    private void b(XmlPullParser xmlPullParser) {
        byte b;
        byte b2;
        byte b3;
        boolean z;
        int i;
        int i2;
        int i3;
        boolean z2;
        int i4;
        byte b4;
        boolean z3;
        int i5 = i(xmlPullParser);
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            int i6 = 101;
            if (xmlPullParser.getName() != null && xmlPullParser.getName().equals("InLine") && b(i5)) {
                if (z4 && z5) {
                    return;
                }
                a(101);
                return;
            }
            boolean z6 = true;
            if (xmlPullParser.getName() != null && !b(i5)) {
                char c = 2;
                switch (xmlPullParser.getName()) {
                    case "AdVerifications":
                        b = 3;
                        break;
                    case "Creatives":
                        b = 2;
                        break;
                    case "Error":
                        b = 1;
                        break;
                    case "Extensions":
                        b = 4;
                        break;
                    case "Impression":
                        b = 0;
                        break;
                    default:
                        b = -1;
                        break;
                }
                if (b != 0) {
                    if (b == 1) {
                        i(xmlPullParser);
                        a("error", xmlPullParser.getText());
                    } else if (b == 2) {
                        int i7 = i(xmlPullParser);
                        boolean z7 = false;
                        boolean z8 = false;
                        boolean z9 = false;
                        while (true) {
                            if (xmlPullParser.getName() != null && xmlPullParser.getName().equals("Creatives") && b(i7)) {
                                if (!z7) {
                                    a(i6);
                                }
                                if (!z8) {
                                    a(201);
                                }
                                if (!(z7 && z8 && z9)) {
                                    return;
                                } else {
                                    z4 = true;
                                }
                            } else {
                                if (xmlPullParser.getName() == null || b(i7)) {
                                    z7 = z7;
                                } else {
                                    String name = xmlPullParser.getName();
                                    int iHashCode = name.hashCode();
                                    if (iHashCode != -2018804923) {
                                        if (iHashCode != 1150879268) {
                                            if (iHashCode == 1885066191 && name.equals("Creative")) {
                                                b2 = 0;
                                            } else {
                                                b2 = -1;
                                            }
                                        } else if (name.equals("CompanionAds")) {
                                            b2 = 2;
                                        } else {
                                            b2 = -1;
                                        }
                                    } else if (name.equals("Linear")) {
                                        b2 = 1;
                                    } else {
                                        b2 = -1;
                                    }
                                    if (b2 == 0) {
                                        z7 = true;
                                    } else if (b2 != z6) {
                                        if (b2 == c) {
                                            int i8 = i(xmlPullParser);
                                            int i9 = 0;
                                            while (true) {
                                                if (xmlPullParser.getName() == null || !xmlPullParser.getName().equals("CompanionAds") || !b(i8)) {
                                                    if (xmlPullParser.getName() != null && "Companion".equals(xmlPullParser.getName()) && !b(i8)) {
                                                        i9++;
                                                        try {
                                                            i = Integer.parseInt(xmlPullParser.getAttributeValue(null, "width"));
                                                            try {
                                                                i2 = Integer.parseInt(xmlPullParser.getAttributeValue(null, "height"));
                                                            } catch (Exception unused) {
                                                                i2 = 0;
                                                            }
                                                        } catch (Exception unused2) {
                                                            i = 0;
                                                        }
                                                        if (i <= 0 || i2 <= 0) {
                                                            z = z7;
                                                            i8 = i(xmlPullParser);
                                                            i9 = i9;
                                                            z7 = z;
                                                        } else {
                                                            ct ctVar = new ct(i, i2, xmlPullParser.getAttributeValue(null, "ID"));
                                                            int i10 = i(xmlPullParser);
                                                            String strTrim = null;
                                                            while (true) {
                                                                if (xmlPullParser.getName() == null || !xmlPullParser.getName().equals("Companion") || !b(i10)) {
                                                                    if (xmlPullParser.getName() == null || b(i10)) {
                                                                        i3 = i8;
                                                                    } else {
                                                                        i3 = i8;
                                                                        switch (xmlPullParser.getName()) {
                                                                            case "IFrameResource":
                                                                                b4 = 2;
                                                                                break;
                                                                            case "CompanionClickThrough":
                                                                                b4 = 4;
                                                                                break;
                                                                            case "TrackingEvents":
                                                                                b4 = 5;
                                                                                break;
                                                                            case "StaticResource":
                                                                                b4 = 0;
                                                                                break;
                                                                            case "CompanionClickTracking":
                                                                                b4 = 3;
                                                                                break;
                                                                            case "HTMLResource":
                                                                                b4 = 1;
                                                                                break;
                                                                            default:
                                                                                b4 = -1;
                                                                                break;
                                                                        }
                                                                        if (b4 == 0) {
                                                                            i4 = i9;
                                                                            z2 = z7;
                                                                            String attributeValue = xmlPullParser.getAttributeValue(null, "creativeType");
                                                                            if (i(xmlPullParser) == 4) {
                                                                                String text = xmlPullParser.getText();
                                                                                strTrim = TextUtils.isEmpty(text) ? null : text.trim();
                                                                            }
                                                                            if (attributeValue != null && !attributeValue.trim().isEmpty()) {
                                                                                int size = ct.f.size();
                                                                                int i11 = 0;
                                                                                while (true) {
                                                                                    if (i11 >= size) {
                                                                                        z3 = false;
                                                                                    } else if (attributeValue.equalsIgnoreCase(ct.f.get(i11))) {
                                                                                        z3 = true;
                                                                                    } else {
                                                                                        i11++;
                                                                                    }
                                                                                }
                                                                                if (z3) {
                                                                                    ctVar.a(new ct.a((byte) 1, strTrim));
                                                                                } else {
                                                                                    this.d = true;
                                                                                }
                                                                            }
                                                                        } else if (b4 == 1) {
                                                                            i4 = i9;
                                                                            z2 = z7;
                                                                            if (i(xmlPullParser) == 4) {
                                                                                String text2 = xmlPullParser.getText();
                                                                                if (!TextUtils.isEmpty(text2)) {
                                                                                    ctVar.a(new ct.a((byte) 2, text2));
                                                                                }
                                                                            }
                                                                        } else if (b4 == 2) {
                                                                            i4 = i9;
                                                                            z2 = z7;
                                                                            if (i(xmlPullParser) == 4) {
                                                                                String text3 = xmlPullParser.getText();
                                                                                if (!TextUtils.isEmpty(text3)) {
                                                                                    ctVar.a(new ct.a((byte) 3, text3));
                                                                                }
                                                                            }
                                                                        } else if (b4 == 3) {
                                                                            i4 = i9;
                                                                            z2 = z7;
                                                                            if (i(xmlPullParser) == 4) {
                                                                                String text4 = xmlPullParser.getText();
                                                                                strTrim = TextUtils.isEmpty(text4) ? null : text4.trim();
                                                                                if (URLUtil.isValidUrl(strTrim)) {
                                                                                    ctVar.a(new bt(strTrim, 0, TJAdUnitConstants.String.CLICK, null));
                                                                                }
                                                                            }
                                                                        } else if (b4 == 4) {
                                                                            i4 = i9;
                                                                            z2 = z7;
                                                                            if (i(xmlPullParser) == 4) {
                                                                                String text5 = xmlPullParser.getText();
                                                                                String strTrim2 = TextUtils.isEmpty(text5) ? null : text5.trim();
                                                                                if (URLUtil.isValidUrl(strTrim2)) {
                                                                                    ctVar.e = strTrim2;
                                                                                }
                                                                            }
                                                                        } else if (b4 == 5) {
                                                                            int i12 = i(xmlPullParser);
                                                                            while (true) {
                                                                                if (xmlPullParser.getName() == null || !xmlPullParser.getName().equals("TrackingEvents") || !b(i12)) {
                                                                                    if ("Tracking".equals(xmlPullParser.getName()) && !b(i12)) {
                                                                                        int attributeCount = xmlPullParser.getAttributeCount();
                                                                                        int i13 = 0;
                                                                                        while (true) {
                                                                                            if (i13 < attributeCount) {
                                                                                                int i14 = attributeCount;
                                                                                                if (xmlPullParser.getAttributeName(i13).equals("event")) {
                                                                                                    String attributeValue2 = xmlPullParser.getAttributeValue(i13);
                                                                                                    if (i(xmlPullParser) == 4) {
                                                                                                        String text6 = xmlPullParser.getText();
                                                                                                        if (URLUtil.isValidUrl(text6 == null ? null : text6.trim())) {
                                                                                                            ctVar.a(new bt(xmlPullParser.getText(), 0, f.get(attributeValue2), null));
                                                                                                            break;
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    i13++;
                                                                                                    attributeCount = i14;
                                                                                                }
                                                                                            }
                                                                                            break;
                                                                                            break;
                                                                                        }
                                                                                    } else {
                                                                                        break;
                                                                                    }
                                                                                    i12 = i(xmlPullParser);
                                                                                    i9 = i9;
                                                                                    z7 = z7;
                                                                                }
                                                                            }
                                                                        }
                                                                        i10 = i(xmlPullParser);
                                                                        i8 = i3;
                                                                        i9 = i4;
                                                                        z7 = z2;
                                                                    }
                                                                    i4 = i9;
                                                                    z2 = z7;
                                                                    i10 = i(xmlPullParser);
                                                                    i8 = i3;
                                                                    i9 = i4;
                                                                    z7 = z2;
                                                                } else {
                                                                    List<ct.a> list = ctVar.c;
                                                                    if (list != null && list.size() != 0) {
                                                                        this.b.e.add(ctVar);
                                                                        z = z7;
                                                                        i8 = i(xmlPullParser);
                                                                        z7 = z;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        z = z7;
                                                        i8 = i(xmlPullParser);
                                                        z7 = z;
                                                    }
                                                    z6 = true;
                                                } else {
                                                    int size2 = this.b.e.size();
                                                    if (size2 == 0 && this.d) {
                                                        c(604);
                                                    } else if (i9 > 0 && size2 == 0) {
                                                        c(IronSourceError.ERROR_BN_LOAD_AFTER_INIT_FAILED);
                                                    }
                                                }
                                            }
                                        }
                                        z7 = z7;
                                    } else {
                                        boolean z10 = z7;
                                        int i15 = i(xmlPullParser);
                                        boolean zC = false;
                                        boolean z11 = false;
                                        boolean z12 = false;
                                        while (true) {
                                            if (xmlPullParser.getName() != null && xmlPullParser.getName().equals("Linear") && b(i15)) {
                                                if (!z11 || !z12) {
                                                    a(101);
                                                }
                                                if (z11 && z12 && zC) {
                                                    z6 = true;
                                                    z9 = true;
                                                } else {
                                                    z6 = true;
                                                }
                                            } else {
                                                if (xmlPullParser.getName() != null && !b(i15)) {
                                                    switch (xmlPullParser.getName()) {
                                                        case "VideoClicks":
                                                            b3 = 2;
                                                            break;
                                                        case "Duration":
                                                            b3 = 0;
                                                            break;
                                                        case "MediaFiles":
                                                            b3 = 3;
                                                            break;
                                                        case "TrackingEvents":
                                                            b3 = 1;
                                                            break;
                                                        default:
                                                            b3 = -1;
                                                            break;
                                                    }
                                                    if (b3 == 0) {
                                                        z6 = true;
                                                        if (i(xmlPullParser) == 4) {
                                                            String text7 = xmlPullParser.getText();
                                                            if (TextUtils.isEmpty(text7) || !text7.matches("\\d*:[0-5][0-9]:[0-5][0-9](:[0-9][0-9][0-9])?")) {
                                                                a(101);
                                                            } else {
                                                                this.b.b = text7;
                                                                z11 = true;
                                                            }
                                                        } else {
                                                            continue;
                                                        }
                                                    } else if (b3 == 1) {
                                                        d(xmlPullParser);
                                                    } else if (b3 == 2) {
                                                        a(xmlPullParser, true);
                                                    } else if (b3 == 3) {
                                                        zC = c(xmlPullParser);
                                                        z12 = true;
                                                    }
                                                }
                                                i15 = i(xmlPullParser);
                                            }
                                            z9 = false;
                                        }
                                        z7 = z10;
                                        z8 = true;
                                    }
                                }
                                i7 = i(xmlPullParser);
                                i6 = 101;
                                c = 2;
                            }
                        }
                    } else if (b == 3) {
                        g(xmlPullParser);
                    } else if (b == 4) {
                        e(xmlPullParser);
                    }
                } else {
                    if (i(xmlPullParser) != 4 || !a("Impression", xmlPullParser.getText())) {
                        a(101);
                        return;
                    }
                    z5 = true;
                }
            }
            i5 = i(xmlPullParser);
        }
    }

    private static void a(XmlPullParser xmlPullParser, String str) {
        int next = 0;
        while (true) {
            try {
                next = xmlPullParser.next();
            } catch (IOException | XmlPullParserException unused) {
            }
            if (next == 1) {
                return;
            }
            if (xmlPullParser.getName() != null && xmlPullParser.getName().equals(str)) {
                return;
            }
        }
    }

    private static void a(XmlPullParser xmlPullParser, String[] strArr) {
        int next = 0;
        boolean z = false;
        do {
            try {
                next = xmlPullParser.next();
            } catch (IOException | XmlPullParserException unused) {
            }
            if (next == 1) {
                return;
            }
            if (xmlPullParser.getName() != null) {
                for (int i = 0; i < 2; i++) {
                    if (xmlPullParser.getName().equals(strArr[i])) {
                        z = true;
                        break;
                    }
                }
            }
        } while (!z);
    }

    private boolean c(XmlPullParser xmlPullParser) {
        int i = i(xmlPullParser);
        boolean z = false;
        while (true) {
            if (xmlPullParser.getName() != null && xmlPullParser.getName().equals("MediaFiles") && b(i)) {
                break;
            }
            if (xmlPullParser.getName() != null && "MediaFile".equals(xmlPullParser.getName()) && !b(i)) {
                ez.b bVar = this.c.bitRate;
                int attributeCount = xmlPullParser.getAttributeCount();
                String attributeValue = null;
                String attributeValue2 = null;
                int iIntValue = 0;
                for (int i2 = 0; i2 < attributeCount; i2++) {
                    String attributeName = xmlPullParser.getAttributeName(i2);
                    byte b = -1;
                    int iHashCode = attributeName.hashCode();
                    if (iHashCode != -102270099) {
                        if (iHashCode != 3575610) {
                            if (iHashCode == 823466996 && attributeName.equals("delivery")) {
                                b = 0;
                            }
                        } else if (attributeName.equals("type")) {
                            b = 1;
                        }
                    } else if (attributeName.equals("bitrate")) {
                        b = 2;
                    }
                    if (b == 0) {
                        attributeValue = xmlPullParser.getAttributeValue(i2);
                    } else if (b == 1) {
                        attributeValue2 = xmlPullParser.getAttributeValue(i2);
                    } else if (b == 2) {
                        try {
                            iIntValue = Integer.valueOf(xmlPullParser.getAttributeValue(i2)).intValue();
                        } catch (Exception unused) {
                        }
                    }
                }
                int i3 = i(xmlPullParser);
                if (i3 == 4) {
                    String text = xmlPullParser.getText();
                    String strTrim = TextUtils.isEmpty(text) ? null : text.trim();
                    if (!URLUtil.isValidUrl(strTrim) || ((bVar.bitrate_mandatory && iIntValue <= 0) || attributeValue == null || !attributeValue.trim().equalsIgnoreCase("Progressive"))) {
                        i = i3;
                        z = true;
                    } else {
                        List<String> list = this.c.allowedContentType;
                        if (attributeValue2 != null) {
                            for (int i4 = 0; i4 < list.size(); i4++) {
                                if (attributeValue2.equalsIgnoreCase(list.get(i4))) {
                                    this.b.a.add(new cu(strTrim, attributeValue, attributeValue2, iIntValue));
                                }
                            }
                        }
                    }
                }
                z = true;
            }
            i = i(xmlPullParser);
        }
        if (!z) {
            a(401);
            return false;
        }
        if (!this.b.a.isEmpty()) {
            return true;
        }
        a(403);
        return false;
    }

    private void a(XmlPullParser xmlPullParser, boolean z) {
        int i = i(xmlPullParser);
        while (true) {
            if (xmlPullParser.getName() != null && xmlPullParser.getName().equals("VideoClicks") && b(i)) {
                return;
            }
            if (xmlPullParser.getName() != null && !b(i)) {
                String name = xmlPullParser.getName();
                byte b = -1;
                int iHashCode = name.hashCode();
                if (iHashCode != -617879491) {
                    if (iHashCode == 2107600959 && name.equals("ClickTracking")) {
                        b = 1;
                    }
                } else if (name.equals("ClickThrough")) {
                    b = 0;
                }
                if (b == 0) {
                    if (z && i(xmlPullParser) == 4) {
                        String text = xmlPullParser.getText();
                        this.b.c = TextUtils.isEmpty(text) ? null : text.trim();
                    }
                } else if (b == 1 && i(xmlPullParser) == 4) {
                    a(TJAdUnitConstants.String.CLICK, xmlPullParser.getText());
                }
            }
            i = i(xmlPullParser);
        }
    }

    private void d(XmlPullParser xmlPullParser) {
        int i = i(xmlPullParser);
        while (true) {
            if (xmlPullParser.getName() != null && xmlPullParser.getName().equals("TrackingEvents") && b(i)) {
                return;
            }
            if (xmlPullParser.getName() != null && "Tracking".equals(xmlPullParser.getName()) && !b(i)) {
                int attributeCount = xmlPullParser.getAttributeCount();
                for (int i2 = 0; i2 < attributeCount; i2++) {
                    if (xmlPullParser.getAttributeName(i2).equals("event")) {
                        String attributeValue = xmlPullParser.getAttributeValue(i2);
                        if (i(xmlPullParser) != 4 || !f.containsKey(attributeValue)) {
                            break;
                        }
                        a(f.get(attributeValue), xmlPullParser.getText());
                        break;
                    }
                }
            }
            i = i(xmlPullParser);
        }
    }

    private void e(XmlPullParser xmlPullParser) {
        String attributeValue;
        int i = i(xmlPullParser);
        while (true) {
            if (xmlPullParser.getName() != null && xmlPullParser.getName().equals("Extensions") && b(i)) {
                return;
            }
            if (xmlPullParser.getName() != null && !b(i)) {
                String name = xmlPullParser.getName();
                byte b = -1;
                int iHashCode = name.hashCode();
                if (iHashCode != -1788091386) {
                    if (iHashCode == 1391410207 && name.equals("Extension")) {
                        b = 1;
                    }
                } else if (name.equals("CompanionAdTracking")) {
                    b = 0;
                }
                if (b == 0) {
                    f(xmlPullParser);
                } else if (b == 1 && (attributeValue = xmlPullParser.getAttributeValue(null, "type")) != null && attributeValue.equals("AdVerifications")) {
                    g(xmlPullParser);
                }
            }
            i = i(xmlPullParser);
        }
    }

    private void f(XmlPullParser xmlPullParser) {
        int i = i(xmlPullParser);
        while (true) {
            if (xmlPullParser.getName() != null && xmlPullParser.getName().equals("CompanionAdTracking") && b(i)) {
                return;
            }
            if (xmlPullParser.getName() != null && !b(i) && "TrackingEvents".equals(xmlPullParser.getName())) {
                d(xmlPullParser);
            }
            i = i(xmlPullParser);
        }
    }

    private void g(XmlPullParser xmlPullParser) {
        String attributeValue;
        int i = i(xmlPullParser);
        while (true) {
            if (xmlPullParser.getName() != null && xmlPullParser.getName().equals("AdVerifications") && b(i)) {
                return;
            }
            if (xmlPullParser.getName() != null && !b(i)) {
                String name = xmlPullParser.getName();
                byte b = -1;
                if (name.hashCode() == -1320080837 && name.equals("Verification")) {
                    b = 0;
                }
                if (b == 0 && (attributeValue = xmlPullParser.getAttributeValue(null, "vendor")) != null) {
                    if (attributeValue.equals("Moat")) {
                        h(xmlPullParser);
                    } else {
                        b(xmlPullParser, attributeValue);
                    }
                }
            }
            i = i(xmlPullParser);
        }
    }

    private void h(XmlPullParser xmlPullParser) {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        int i = i(xmlPullParser);
        while (true) {
            if (xmlPullParser.getName() != null && xmlPullParser.getName().equals("Verification") && b(i)) {
                break;
            }
            if (xmlPullParser.getName() != null && !b(i)) {
                String name = xmlPullParser.getName();
                byte b = -1;
                if (name.hashCode() == 1083804936 && name.equals("ViewableImpression")) {
                    b = 0;
                }
                if (b == 0) {
                    String name2 = xmlPullParser.getName();
                    String name3 = xmlPullParser.getName();
                    int attributeCount = xmlPullParser.getAttributeCount();
                    for (int i2 = 0; i2 < attributeCount; i2++) {
                        sb2.append(' ');
                        sb2.append(xmlPullParser.getAttributeName(i2));
                        sb2.append("=\"");
                        sb2.append(xmlPullParser.getAttributeValue(i2));
                        sb2.append("\"");
                    }
                    do {
                        try {
                            i = xmlPullParser.nextToken();
                        } catch (IOException | XmlPullParserException unused) {
                        }
                        if (i == 4) {
                            sb3.append(xmlPullParser.getText());
                        } else if (i == 5) {
                            sb3.append("<![CDATA[");
                            sb3.append(xmlPullParser.getText());
                            sb3.append("]]>");
                        }
                    } while (!b(i));
                    sb.append("<");
                    sb.append(name2);
                    sb.append((CharSequence) sb2);
                    sb.append(">");
                    sb.append((CharSequence) sb3);
                    sb.append("<");
                    sb.append("/");
                    sb.append(name3);
                    sb.append(">");
                }
            }
            i = i(xmlPullParser);
        }
        if (sb.length() != 0) {
            this.b.a(new bt(sb.toString(), 0, "zMoatVASTIDs", null));
        }
    }

    private void b(XmlPullParser xmlPullParser, String str) {
        int i = i(xmlPullParser);
        String text = null;
        String strTrim = null;
        while (true) {
            if (xmlPullParser.getName() != null && xmlPullParser.getName().equals("Verification") && b(i)) {
                break;
            }
            if (xmlPullParser.getName() != null && !b(i)) {
                String name = xmlPullParser.getName();
                byte b = -1;
                int iHashCode = name.hashCode();
                if (iHashCode != 1561251035) {
                    if (iHashCode == 1749252741 && name.equals("VerificationParameters")) {
                        b = 1;
                    }
                } else if (name.equals("JavaScriptResource")) {
                    b = 0;
                }
                if (b == 0) {
                    String attributeValue = xmlPullParser.getAttributeValue(null, "apiFramework");
                    if (attributeValue != null && attributeValue.startsWith("omid") && i(xmlPullParser) == 4) {
                        String text2 = xmlPullParser.getText();
                        strTrim = TextUtils.isEmpty(text2) ? null : text2.trim();
                    }
                } else if (b == 1 && i(xmlPullParser) == 5) {
                    text = TextUtils.isEmpty(xmlPullParser.getText()) ? null : xmlPullParser.getText();
                }
            }
            i = i(xmlPullParser);
        }
        if (URLUtil.isValidUrl(strTrim)) {
            this.b.a(new dw(str, text, strTrim, "OMID_VIEWABILITY", null));
        }
    }

    private static int i(XmlPullParser xmlPullParser) {
        try {
            return xmlPullParser.next();
        } catch (IOException | XmlPullParserException unused) {
            return -1;
        }
    }

    private static boolean a(String str, XmlPullParser xmlPullParser) {
        return str.equals(xmlPullParser.getName());
    }

    private void a(int i) {
        this.b.f = i;
        c(i);
    }

    private void c(int i) {
        ay ayVarA = ay.a();
        HashMap map = new HashMap();
        map.put("[ERRORCODE]", String.valueOf(i));
        for (bt btVar : this.b.d) {
            if ("error".equals(btVar.d)) {
                ayVarA.a(hb.a(btVar.b, map), btVar.e, true);
            }
        }
    }

    private boolean a(String str, String str2) {
        String strTrim = TextUtils.isEmpty(str2) ? null : str2.trim();
        if (!URLUtil.isValidUrl(strTrim)) {
            return !str.equals("Impression");
        }
        this.b.a(new bt(strTrim, 0, str, null));
        return true;
    }
}
