package com.yandex.mobile.ads.impl;

import android.text.Layout;
import com.fyber.inneractive.sdk.external.InneractiveMediationDefs;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class va extends tz {
    private static final Pattern a = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    private static final Pattern b = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    private static final Pattern c = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    private static final Pattern d = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");
    private static final Pattern e = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");
    private static final Pattern f = Pattern.compile("^(\\d+) (\\d+)$");
    private static final b g = new b(30.0f, 1, 1);
    private static final a h = new a(32, 15);
    private final XmlPullParserFactory i;

    public va() {
        super("TtmlDecoder");
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.i = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e2) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e2);
        }
    }

    @Override // com.yandex.mobile.ads.impl.tz
    protected final ub a(byte[] bArr, int i, boolean z) throws ud {
        c cVarA;
        b bVar;
        b bVar2;
        try {
            XmlPullParser xmlPullParserNewPullParser = this.i.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new vc());
            c cVar = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, 0, i), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            int eventType = xmlPullParserNewPullParser.getEventType();
            b bVar3 = g;
            a aVarA = h;
            ve veVar = null;
            int i2 = 0;
            while (eventType != 1) {
                vb vbVar = (vb) arrayDeque.peek();
                if (i2 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if (TtmlNode.TAG_TT.equals(name)) {
                            String attributeValue = xmlPullParserNewPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
                            int i3 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
                            float f2 = 1.0f;
                            String attributeValue2 = xmlPullParserNewPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
                            if (attributeValue2 != null) {
                                String[] strArrA = yw.a(attributeValue2, " ");
                                if (strArrA.length != 2) {
                                    throw new ud("frameRateMultiplier doesn't have 2 parts");
                                }
                                f2 = Integer.parseInt(strArrA[0]) / Integer.parseInt(strArrA[1]);
                            }
                            int i4 = g.b;
                            String attributeValue3 = xmlPullParserNewPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
                            if (attributeValue3 != null) {
                                i4 = Integer.parseInt(attributeValue3);
                            }
                            int i5 = g.c;
                            String attributeValue4 = xmlPullParserNewPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
                            if (attributeValue4 != null) {
                                i5 = Integer.parseInt(attributeValue4);
                            }
                            bVar = new b(i3 * f2, i4, i5);
                            aVarA = a(xmlPullParserNewPullParser, h);
                            cVarA = a(xmlPullParserNewPullParser);
                        } else {
                            cVarA = cVar;
                            bVar = bVar3;
                        }
                        a aVar = aVarA;
                        if (!(name.equals(TtmlNode.TAG_TT) || name.equals(TtmlNode.TAG_HEAD) || name.equals(TtmlNode.TAG_BODY) || name.equals(TtmlNode.TAG_DIV) || name.equals(TtmlNode.TAG_P) || name.equals(TtmlNode.TAG_SPAN) || name.equals(TtmlNode.TAG_BR) || name.equals("style") || name.equals(TtmlNode.TAG_STYLING) || name.equals(TtmlNode.TAG_LAYOUT) || name.equals(TtmlNode.TAG_REGION) || name.equals("metadata") || name.equals("image") || name.equals("data") || name.equals(TtmlNode.TAG_INFORMATION))) {
                            ye.b("TtmlDecoder", "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                            i2++;
                            bVar3 = bVar;
                        } else {
                            if (TtmlNode.TAG_HEAD.equals(name)) {
                                bVar2 = bVar;
                                a(xmlPullParserNewPullParser, map, aVar, cVarA, map2, map3);
                            } else {
                                bVar2 = bVar;
                                try {
                                    vb vbVarA = a(xmlPullParserNewPullParser, vbVar, map2, bVar2);
                                    arrayDeque.push(vbVarA);
                                    if (vbVar != null) {
                                        vbVar.a(vbVarA);
                                    }
                                } catch (ud e2) {
                                    ye.a("TtmlDecoder", "Suppressing parser error", e2);
                                    i2++;
                                }
                            }
                            bVar3 = bVar2;
                        }
                        cVar = cVarA;
                        aVarA = aVar;
                    } else if (eventType == 4) {
                        vbVar.a(vb.a(xmlPullParserNewPullParser.getText()));
                    } else if (eventType == 3) {
                        if (xmlPullParserNewPullParser.getName().equals(TtmlNode.TAG_TT)) {
                            veVar = new ve((vb) arrayDeque.peek(), map, map2, map3);
                        }
                        arrayDeque.pop();
                    }
                } else if (eventType == 2) {
                    i2++;
                } else if (eventType == 3) {
                    i2--;
                }
                xmlPullParserNewPullParser.next();
                eventType = xmlPullParserNewPullParser.getEventType();
            }
            return veVar;
        } catch (IOException e3) {
            throw new IllegalStateException("Unexpected error when reading input.", e3);
        } catch (XmlPullParserException e4) {
            throw new ud("Unable to decode source", e4);
        }
    }

    private static a a(XmlPullParser xmlPullParser, a aVar) throws ud {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return aVar;
        }
        Matcher matcher = f.matcher(attributeValue);
        if (!matcher.matches()) {
            ye.c("TtmlDecoder", "Ignoring malformed cell resolution: ".concat(String.valueOf(attributeValue)));
            return aVar;
        }
        try {
            int i = Integer.parseInt(matcher.group(1));
            int i2 = Integer.parseInt(matcher.group(2));
            if (i == 0 || i2 == 0) {
                throw new ud("Invalid cell resolution " + i + " " + i2);
            }
            return new a(i, i2);
        } catch (NumberFormatException unused) {
            ye.c("TtmlDecoder", "Ignoring malformed cell resolution: ".concat(String.valueOf(attributeValue)));
            return aVar;
        }
    }

    private static c a(XmlPullParser xmlPullParser) {
        String strC = yx.c(xmlPullParser, TtmlNode.ATTR_TTS_EXTENT);
        if (strC == null) {
            return null;
        }
        Matcher matcher = e.matcher(strC);
        if (!matcher.matches()) {
            ye.c("TtmlDecoder", "Ignoring non-pixel tts extent: ".concat(String.valueOf(strC)));
            return null;
        }
        try {
            return new c(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)));
        } catch (NumberFormatException unused) {
            ye.c("TtmlDecoder", "Ignoring malformed tts extent: ".concat(String.valueOf(strC)));
            return null;
        }
    }

    private static Map<String, vd> a(XmlPullParser xmlPullParser, Map<String, vd> map, a aVar, c cVar, Map<String, vc> map2, Map<String, String> map3) throws XmlPullParserException, IOException {
        String strC;
        do {
            xmlPullParser.next();
            if (yx.b(xmlPullParser, "style")) {
                String strC2 = yx.c(xmlPullParser, "style");
                vd vdVarA = a(xmlPullParser, new vd());
                if (strC2 != null) {
                    for (String str : a(strC2)) {
                        vdVarA.a(map.get(str));
                    }
                }
                if (vdVarA.i() != null) {
                    map.put(vdVarA.i(), vdVarA);
                }
            } else if (yx.b(xmlPullParser, TtmlNode.TAG_REGION)) {
                vc vcVarA = a(xmlPullParser, aVar, cVar);
                if (vcVarA != null) {
                    map2.put(vcVarA.a, vcVarA);
                }
            } else if (yx.b(xmlPullParser, "metadata")) {
                do {
                    xmlPullParser.next();
                    if (yx.b(xmlPullParser, "image") && (strC = yx.c(xmlPullParser, "id")) != null) {
                        map3.put(strC, xmlPullParser.nextText());
                    }
                } while (!yx.a(xmlPullParser, "metadata"));
            }
        } while (!yx.a(xmlPullParser, TtmlNode.TAG_HEAD));
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x012f  */
    private static vc a(XmlPullParser xmlPullParser, a aVar, c cVar) {
        float f2;
        float f3;
        float f4;
        float f5;
        int i;
        String strC = yx.c(xmlPullParser, "id");
        if (strC == null) {
            return null;
        }
        String strC2 = yx.c(xmlPullParser, "origin");
        if (strC2 != null) {
            Matcher matcher = d.matcher(strC2);
            Matcher matcher2 = e.matcher(strC2);
            if (matcher.matches()) {
                try {
                    float f6 = Float.parseFloat(matcher.group(1)) / 100.0f;
                    f2 = Float.parseFloat(matcher.group(2)) / 100.0f;
                    f3 = f6;
                } catch (NumberFormatException unused) {
                    ye.c("TtmlDecoder", "Ignoring region with malformed origin: ".concat(String.valueOf(strC2)));
                    return null;
                }
            } else {
                if (!matcher2.matches()) {
                    ye.c("TtmlDecoder", "Ignoring region with unsupported origin: ".concat(String.valueOf(strC2)));
                    return null;
                }
                if (cVar == null) {
                    ye.c("TtmlDecoder", "Ignoring region with missing tts:extent: ".concat(String.valueOf(strC2)));
                    return null;
                }
                try {
                    int i2 = Integer.parseInt(matcher2.group(1));
                    int i3 = Integer.parseInt(matcher2.group(2));
                    f3 = i2 / cVar.a;
                    f2 = i3 / cVar.b;
                } catch (NumberFormatException unused2) {
                    ye.c("TtmlDecoder", "Ignoring region with malformed origin: ".concat(String.valueOf(strC2)));
                    return null;
                }
            }
            String strC3 = yx.c(xmlPullParser, TtmlNode.ATTR_TTS_EXTENT);
            if (strC3 != null) {
                Matcher matcher3 = d.matcher(strC3);
                Matcher matcher4 = e.matcher(strC3);
                if (matcher3.matches()) {
                    try {
                        f4 = Float.parseFloat(matcher3.group(1)) / 100.0f;
                        f5 = Float.parseFloat(matcher3.group(2)) / 100.0f;
                    } catch (NumberFormatException unused3) {
                        ye.c("TtmlDecoder", "Ignoring region with malformed extent: ".concat(String.valueOf(strC2)));
                        return null;
                    }
                } else {
                    if (!matcher4.matches()) {
                        ye.c("TtmlDecoder", "Ignoring region with unsupported extent: ".concat(String.valueOf(strC2)));
                        return null;
                    }
                    if (cVar == null) {
                        ye.c("TtmlDecoder", "Ignoring region with missing tts:extent: ".concat(String.valueOf(strC2)));
                        return null;
                    }
                    try {
                        int i4 = Integer.parseInt(matcher4.group(1));
                        int i5 = Integer.parseInt(matcher4.group(2));
                        f4 = i4 / cVar.a;
                        f5 = i5 / cVar.b;
                    } catch (NumberFormatException unused4) {
                        ye.c("TtmlDecoder", "Ignoring region with malformed extent: ".concat(String.valueOf(strC2)));
                        return null;
                    }
                }
                String strC4 = yx.c(xmlPullParser, TtmlNode.ATTR_TTS_DISPLAY_ALIGN);
                if (strC4 != null) {
                    String strD = yw.d(strC4);
                    byte b2 = -1;
                    int iHashCode = strD.hashCode();
                    if (iHashCode != -1364013995) {
                        if (iHashCode == 92734940 && strD.equals(TtmlNode.ANNOTATION_POSITION_AFTER)) {
                            b2 = 1;
                        }
                    } else if (strD.equals(TtmlNode.CENTER)) {
                        b2 = 0;
                    }
                    if (b2 == 0) {
                        f2 += f5 / 2.0f;
                        i = 1;
                    } else if (b2 != 1) {
                        i = 0;
                    } else {
                        f2 += f5;
                        i = 2;
                    }
                } else {
                    i = 0;
                }
                return new vc(strC, f3, f2, 0, i, f4, f5, 1, 1.0f / aVar.b);
            }
            ye.c("TtmlDecoder", "Ignoring region without an extent");
            return null;
        }
        ye.c("TtmlDecoder", "Ignoring region without an origin");
        return null;
    }

    private static String[] a(String str) {
        String strTrim = str.trim();
        return strTrim.isEmpty() ? new String[0] : yw.a(strTrim, "\\s+");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:34:0x0078  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static vd a(XmlPullParser xmlPullParser, vd vdVar) {
        Matcher matcher;
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            String attributeValue = xmlPullParser.getAttributeValue(i);
            byte b2 = -1;
            switch (xmlPullParser.getAttributeName(i)) {
                case "id":
                    if (!"style".equals(xmlPullParser.getName())) {
                        break;
                    } else {
                        vdVar = a(vdVar).b(attributeValue);
                        break;
                    }
                    break;
                case "backgroundColor":
                    vdVar = a(vdVar);
                    try {
                        vdVar.b(xy.a(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused) {
                        ye.c("TtmlDecoder", "Failed parsing background value: ".concat(String.valueOf(attributeValue)));
                        break;
                    }
                    break;
                case "color":
                    vdVar = a(vdVar);
                    try {
                        vdVar.a(xy.a(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused2) {
                        ye.c("TtmlDecoder", "Failed parsing color value: ".concat(String.valueOf(attributeValue)));
                        break;
                    }
                    break;
                case "fontFamily":
                    vdVar = a(vdVar).a(attributeValue);
                    break;
                case "fontSize":
                    try {
                        vdVar = a(vdVar);
                        String[] strArrA = yw.a(attributeValue, "\\s+");
                        if (strArrA.length == 1) {
                            matcher = c.matcher(attributeValue);
                        } else if (strArrA.length == 2) {
                            matcher = c.matcher(strArrA[1]);
                            ye.c("TtmlDecoder", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
                        } else {
                            throw new ud("Invalid number of entries for fontSize: " + strArrA.length + ".");
                        }
                        if (matcher.matches()) {
                            String strGroup = matcher.group(3);
                            int iHashCode = strGroup.hashCode();
                            if (iHashCode != 37) {
                                if (iHashCode != 3240) {
                                    if (iHashCode == 3592 && strGroup.equals("px")) {
                                        b2 = 0;
                                    }
                                } else if (strGroup.equals("em")) {
                                    b2 = 1;
                                }
                            } else if (strGroup.equals("%")) {
                                b2 = 2;
                            }
                            if (b2 == 0) {
                                vdVar.c(1);
                            } else if (b2 == 1) {
                                vdVar.c(2);
                            } else if (b2 == 2) {
                                vdVar.c(3);
                            } else {
                                throw new ud("Invalid unit for fontSize: '" + strGroup + "'.");
                            }
                            vdVar.a(Float.valueOf(matcher.group(1)).floatValue());
                        } else {
                            throw new ud("Invalid expression for fontSize: '" + attributeValue + "'.");
                        }
                        break;
                    } catch (ud unused3) {
                        ye.c("TtmlDecoder", "Failed parsing fontSize value: ".concat(String.valueOf(attributeValue)));
                        break;
                    }
                    break;
                case "fontWeight":
                    vdVar = a(vdVar).c(TtmlNode.BOLD.equalsIgnoreCase(attributeValue));
                    break;
                case "fontStyle":
                    vdVar = a(vdVar).d(TtmlNode.ITALIC.equalsIgnoreCase(attributeValue));
                    break;
                case "textAlign":
                    String strD = yw.d(attributeValue);
                    switch (strD.hashCode()) {
                        case -1364013995:
                            if (strD.equals(TtmlNode.CENTER)) {
                                b2 = 4;
                            }
                            break;
                        case 100571:
                            if (strD.equals(TtmlNode.END)) {
                                b2 = 3;
                            }
                            break;
                        case 3317767:
                            if (strD.equals("left")) {
                                b2 = 0;
                            }
                            break;
                        case 108511772:
                            if (strD.equals("right")) {
                                b2 = 2;
                            }
                            break;
                        case 109757538:
                            if (strD.equals("start")) {
                                b2 = 1;
                            }
                            break;
                    }
                    if (b2 == 0) {
                        vdVar = a(vdVar).a(Layout.Alignment.ALIGN_NORMAL);
                        break;
                    } else {
                        if (b2 == 1) {
                            vdVar = a(vdVar).a(Layout.Alignment.ALIGN_NORMAL);
                        } else if (b2 == 2) {
                            vdVar = a(vdVar).a(Layout.Alignment.ALIGN_OPPOSITE);
                        } else if (b2 == 3) {
                            vdVar = a(vdVar).a(Layout.Alignment.ALIGN_OPPOSITE);
                        } else if (b2 == 4) {
                            vdVar = a(vdVar).a(Layout.Alignment.ALIGN_CENTER);
                        }
                        break;
                    }
                    break;
                case "textDecoration":
                    String strD2 = yw.d(attributeValue);
                    switch (strD2.hashCode()) {
                        case -1461280213:
                            if (strD2.equals(TtmlNode.NO_UNDERLINE)) {
                                b2 = 3;
                            }
                            break;
                        case -1026963764:
                            if (strD2.equals(TtmlNode.UNDERLINE)) {
                                b2 = 2;
                            }
                            break;
                        case 913457136:
                            if (strD2.equals(TtmlNode.NO_LINETHROUGH)) {
                                b2 = 1;
                            }
                            break;
                        case 1679736913:
                            if (strD2.equals(TtmlNode.LINETHROUGH)) {
                                b2 = 0;
                            }
                            break;
                    }
                    if (b2 == 0) {
                        vdVar = a(vdVar).a(true);
                        break;
                    } else {
                        if (b2 == 1) {
                            vdVar = a(vdVar).a(false);
                        } else if (b2 == 2) {
                            vdVar = a(vdVar).b(true);
                        } else if (b2 == 3) {
                            vdVar = a(vdVar).b(false);
                        }
                        break;
                    }
                    break;
            }
        }
        return vdVar;
    }

    private static vd a(vd vdVar) {
        return vdVar == null ? new vd() : vdVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x0072  */
    /* JADX WARN: Code duplicated, block: B:71:0x00fe  */
    private static vb a(XmlPullParser xmlPullParser, vb vbVar, Map<String, vc> map, b bVar) throws ud {
        long j;
        long j2;
        byte b2;
        int attributeCount = xmlPullParser.getAttributeCount();
        vd vdVarA = a(xmlPullParser, (vd) null);
        String[] strArr = null;
        String strSubstring = null;
        String str = "";
        long jA = C.TIME_UNSET;
        long jA2 = C.TIME_UNSET;
        long jA3 = C.TIME_UNSET;
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            String attributeValue = xmlPullParser.getAttributeValue(i);
            switch (attributeName) {
                case "region":
                    b2 = 4;
                    break;
                case "dur":
                    b2 = 2;
                    break;
                case "end":
                    b2 = 1;
                    break;
                case "begin":
                    b2 = 0;
                    break;
                case "style":
                    b2 = 3;
                    break;
                case "backgroundImage":
                    b2 = 5;
                    break;
                default:
                    b2 = -1;
                    break;
            }
            if (b2 == 0) {
                jA = a(attributeValue, bVar);
            } else if (b2 == 1) {
                jA2 = a(attributeValue, bVar);
            } else if (b2 == 2) {
                jA3 = a(attributeValue, bVar);
            } else if (b2 == 3) {
                String[] strArrA = a(attributeValue);
                if (strArrA.length > 0) {
                    strArr = strArrA;
                }
            } else if (b2 == 4) {
                if (map.containsKey(attributeValue)) {
                    str = attributeValue;
                }
            } else if (b2 == 5 && attributeValue.startsWith("#")) {
                strSubstring = attributeValue.substring(1);
            }
        }
        if (vbVar != null) {
            long j3 = vbVar.d;
            j = C.TIME_UNSET;
            if (j3 != C.TIME_UNSET) {
                if (jA != C.TIME_UNSET) {
                    jA += vbVar.d;
                }
                if (jA2 != C.TIME_UNSET) {
                    jA2 += vbVar.d;
                }
            }
        } else {
            j = C.TIME_UNSET;
        }
        long j4 = jA;
        if (jA2 != j) {
            j2 = jA2;
        } else if (jA3 != j) {
            j2 = j4 + jA3;
        } else if (vbVar == null || vbVar.e == j) {
            j2 = jA2;
        } else {
            j2 = vbVar.e;
        }
        return vb.a(xmlPullParser.getName(), j4, j2, vdVarA, strArr, str, strSubstring);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00f9  */
    private static long a(String str, b bVar) throws ud {
        double d2;
        double d3;
        Matcher matcher = a.matcher(str);
        byte b2 = 2;
        if (matcher.matches()) {
            double d4 = Long.parseLong(matcher.group(1)) * 3600;
            double d5 = Long.parseLong(matcher.group(2)) * 60;
            Double.isNaN(d4);
            Double.isNaN(d5);
            double d6 = Long.parseLong(matcher.group(3));
            Double.isNaN(d6);
            double d7 = d4 + d5 + d6;
            String strGroup = matcher.group(4);
            double d8 = 0.0d;
            double d9 = d7 + (strGroup != null ? Double.parseDouble(strGroup) : 0.0d);
            String strGroup2 = matcher.group(5);
            double d10 = d9 + (strGroup2 != null ? Long.parseLong(strGroup2) / bVar.a : 0.0d);
            String strGroup3 = matcher.group(6);
            if (strGroup3 != null) {
                double d11 = Long.parseLong(strGroup3);
                double d12 = bVar.b;
                Double.isNaN(d11);
                Double.isNaN(d12);
                double d13 = bVar.a;
                Double.isNaN(d13);
                d8 = (d11 / d12) / d13;
            }
            return (long) ((d10 + d8) * 1000000.0d);
        }
        Matcher matcher2 = b.matcher(str);
        if (matcher2.matches()) {
            double d14 = Double.parseDouble(matcher2.group(1));
            String strGroup4 = matcher2.group(2);
            int iHashCode = strGroup4.hashCode();
            if (iHashCode != 102) {
                if (iHashCode != 104) {
                    if (iHashCode != 109) {
                        if (iHashCode != 3494) {
                            if (iHashCode != 115) {
                                if (iHashCode == 116 && strGroup4.equals("t")) {
                                    b2 = 5;
                                } else {
                                    b2 = -1;
                                }
                            } else if (!strGroup4.equals("s")) {
                                b2 = -1;
                            }
                        } else if (strGroup4.equals("ms")) {
                            b2 = 3;
                        } else {
                            b2 = -1;
                        }
                    } else if (strGroup4.equals(InneractiveMediationDefs.GENDER_MALE)) {
                        b2 = 1;
                    } else {
                        b2 = -1;
                    }
                } else if (strGroup4.equals("h")) {
                    b2 = 0;
                } else {
                    b2 = -1;
                }
            } else if (strGroup4.equals(InneractiveMediationDefs.GENDER_FEMALE)) {
                b2 = 4;
            } else {
                b2 = -1;
            }
            if (b2 != 0) {
                if (b2 != 1) {
                    if (b2 == 3) {
                        d3 = 1000.0d;
                    } else if (b2 == 4) {
                        d3 = bVar.a;
                        Double.isNaN(d3);
                    } else if (b2 == 5) {
                        d3 = bVar.c;
                        Double.isNaN(d3);
                    }
                    d14 /= d3;
                } else {
                    d2 = 60.0d;
                }
                return (long) (d14 * 1000000.0d);
            }
            d2 = 3600.0d;
            d14 *= d2;
            return (long) (d14 * 1000000.0d);
        }
        throw new ud("Malformed time expression: ".concat(String.valueOf(str)));
    }

    private static final class b {
        final float a;
        final int b;
        final int c;

        b(float f, int i, int i2) {
            this.a = f;
            this.b = i;
            this.c = i2;
        }
    }

    private static final class a {
        final int a;
        final int b;

        a(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }

    private static final class c {
        final int a;
        final int b;

        c(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }
}
