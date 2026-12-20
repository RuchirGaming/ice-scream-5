package com.google.android.exoplayer2.text.ttml;

import android.text.Layout;
import com.fyber.inneractive.sdk.external.InneractiveMediationDefs;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ColorParser;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.XmlPullParserUtil;
import com.google.common.base.Ascii;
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

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class TtmlDecoder extends SimpleSubtitleDecoder {
    private static final String ATTR_BEGIN = "begin";
    private static final String ATTR_DURATION = "dur";
    private static final String ATTR_END = "end";
    private static final String ATTR_IMAGE = "backgroundImage";
    private static final String ATTR_REGION = "region";
    private static final String ATTR_STYLE = "style";
    private static final int DEFAULT_FRAME_RATE = 30;
    private static final String TAG = "TtmlDecoder";
    private static final String TTP = "http://www.w3.org/ns/ttml#parameter";
    private final XmlPullParserFactory xmlParserFactory;
    private static final Pattern CLOCK_TIME = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    private static final Pattern OFFSET_TIME = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    private static final Pattern FONT_SIZE = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    static final Pattern SIGNED_PERCENTAGE = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    static final Pattern PERCENTAGE_COORDINATES = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");
    private static final Pattern PIXEL_COORDINATES = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");
    private static final Pattern CELL_RESOLUTION = Pattern.compile("^(\\d+) (\\d+)$");
    private static final FrameAndTickRate DEFAULT_FRAME_AND_TICK_RATE = new FrameAndTickRate(30.0f, 1, 1);
    private static final CellResolution DEFAULT_CELL_RESOLUTION = new CellResolution(32, 15);

    public TtmlDecoder() {
        super(TAG);
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.xmlParserFactory = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    @Override // com.google.android.exoplayer2.text.SimpleSubtitleDecoder
    protected Subtitle decode(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        FrameAndTickRate frameAndTickRate;
        try {
            XmlPullParser xmlPullParserNewPullParser = this.xmlParserFactory.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new TtmlRegion(""));
            TtsExtent ttsExtent = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, 0, i), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            FrameAndTickRate frameAndTickRates = DEFAULT_FRAME_AND_TICK_RATE;
            CellResolution cellResolution = DEFAULT_CELL_RESOLUTION;
            TtmlSubtitle ttmlSubtitle = null;
            int i2 = 0;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                TtmlNode ttmlNode = (TtmlNode) arrayDeque.peek();
                if (i2 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if (TtmlNode.TAG_TT.equals(name)) {
                            frameAndTickRates = parseFrameAndTickRates(xmlPullParserNewPullParser);
                            cellResolution = parseCellResolution(xmlPullParserNewPullParser, DEFAULT_CELL_RESOLUTION);
                            ttsExtent = parseTtsExtent(xmlPullParserNewPullParser);
                        }
                        TtsExtent ttsExtent2 = ttsExtent;
                        FrameAndTickRate frameAndTickRate2 = frameAndTickRates;
                        CellResolution cellResolution2 = cellResolution;
                        if (isSupportedTag(name)) {
                            if (TtmlNode.TAG_HEAD.equals(name)) {
                                frameAndTickRate = frameAndTickRate2;
                                parseHeader(xmlPullParserNewPullParser, map, cellResolution2, ttsExtent2, map2, map3);
                            } else {
                                frameAndTickRate = frameAndTickRate2;
                                try {
                                    TtmlNode node = parseNode(xmlPullParserNewPullParser, ttmlNode, map2, frameAndTickRate);
                                    arrayDeque.push(node);
                                    if (ttmlNode != null) {
                                        ttmlNode.addChild(node);
                                    }
                                } catch (SubtitleDecoderException e) {
                                    Log.w(TAG, "Suppressing parser error", e);
                                    i2++;
                                }
                            }
                            frameAndTickRates = frameAndTickRate;
                        } else {
                            Log.i(TAG, "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                            i2++;
                            frameAndTickRates = frameAndTickRate2;
                        }
                        ttsExtent = ttsExtent2;
                        cellResolution = cellResolution2;
                    } else if (eventType == 4) {
                        ((TtmlNode) Assertions.checkNotNull(ttmlNode)).addChild(TtmlNode.buildTextNode(xmlPullParserNewPullParser.getText()));
                    } else if (eventType == 3) {
                        if (xmlPullParserNewPullParser.getName().equals(TtmlNode.TAG_TT)) {
                            ttmlSubtitle = new TtmlSubtitle((TtmlNode) Assertions.checkNotNull((TtmlNode) arrayDeque.peek()), map, map2, map3);
                        }
                        arrayDeque.pop();
                    }
                } else if (eventType == 2) {
                    i2++;
                } else if (eventType == 3) {
                    i2--;
                }
                xmlPullParserNewPullParser.next();
            }
            if (ttmlSubtitle != null) {
                return ttmlSubtitle;
            }
            throw new SubtitleDecoderException("No TTML subtitles found");
        } catch (IOException e2) {
            throw new IllegalStateException("Unexpected error when reading input.", e2);
        } catch (XmlPullParserException e3) {
            throw new SubtitleDecoderException("Unable to decode source", e3);
        }
    }

    private static FrameAndTickRate parseFrameAndTickRates(XmlPullParser xmlPullParser) throws SubtitleDecoderException {
        String attributeValue = xmlPullParser.getAttributeValue(TTP, "frameRate");
        int i = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        float f = 1.0f;
        String attributeValue2 = xmlPullParser.getAttributeValue(TTP, "frameRateMultiplier");
        if (attributeValue2 != null) {
            String[] strArrSplit = Util.split(attributeValue2, " ");
            if (strArrSplit.length != 2) {
                throw new SubtitleDecoderException("frameRateMultiplier doesn't have 2 parts");
            }
            f = Integer.parseInt(strArrSplit[0]) / Integer.parseInt(strArrSplit[1]);
        }
        int i2 = DEFAULT_FRAME_AND_TICK_RATE.subFrameRate;
        String attributeValue3 = xmlPullParser.getAttributeValue(TTP, "subFrameRate");
        if (attributeValue3 != null) {
            i2 = Integer.parseInt(attributeValue3);
        }
        int i3 = DEFAULT_FRAME_AND_TICK_RATE.tickRate;
        String attributeValue4 = xmlPullParser.getAttributeValue(TTP, "tickRate");
        if (attributeValue4 != null) {
            i3 = Integer.parseInt(attributeValue4);
        }
        return new FrameAndTickRate(i * f, i2, i3);
    }

    private static CellResolution parseCellResolution(XmlPullParser xmlPullParser, CellResolution cellResolution) throws SubtitleDecoderException {
        String attributeValue = xmlPullParser.getAttributeValue(TTP, "cellResolution");
        if (attributeValue == null) {
            return cellResolution;
        }
        Matcher matcher = CELL_RESOLUTION.matcher(attributeValue);
        if (!matcher.matches()) {
            Log.w(TAG, "Ignoring malformed cell resolution: " + attributeValue);
            return cellResolution;
        }
        try {
            int i = Integer.parseInt((String) Assertions.checkNotNull(matcher.group(1)));
            int i2 = Integer.parseInt((String) Assertions.checkNotNull(matcher.group(2)));
            if (i == 0 || i2 == 0) {
                throw new SubtitleDecoderException("Invalid cell resolution " + i + " " + i2);
            }
            return new CellResolution(i, i2);
        } catch (NumberFormatException unused) {
            Log.w(TAG, "Ignoring malformed cell resolution: " + attributeValue);
            return cellResolution;
        }
    }

    private static TtsExtent parseTtsExtent(XmlPullParser xmlPullParser) {
        String attributeValue = XmlPullParserUtil.getAttributeValue(xmlPullParser, TtmlNode.ATTR_TTS_EXTENT);
        if (attributeValue == null) {
            return null;
        }
        Matcher matcher = PIXEL_COORDINATES.matcher(attributeValue);
        if (!matcher.matches()) {
            Log.w(TAG, "Ignoring non-pixel tts extent: " + attributeValue);
            return null;
        }
        try {
            return new TtsExtent(Integer.parseInt((String) Assertions.checkNotNull(matcher.group(1))), Integer.parseInt((String) Assertions.checkNotNull(matcher.group(2))));
        } catch (NumberFormatException unused) {
            Log.w(TAG, "Ignoring malformed tts extent: " + attributeValue);
            return null;
        }
    }

    private static Map<String, TtmlStyle> parseHeader(XmlPullParser xmlPullParser, Map<String, TtmlStyle> map, CellResolution cellResolution, TtsExtent ttsExtent, Map<String, TtmlRegion> map2, Map<String, String> map3) throws XmlPullParserException, IOException {
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.isStartTag(xmlPullParser, "style")) {
                String attributeValue = XmlPullParserUtil.getAttributeValue(xmlPullParser, "style");
                TtmlStyle styleAttributes = parseStyleAttributes(xmlPullParser, new TtmlStyle());
                if (attributeValue != null) {
                    for (String str : parseStyleIds(attributeValue)) {
                        styleAttributes.chain(map.get(str));
                    }
                }
                String id = styleAttributes.getId();
                if (id != null) {
                    map.put(id, styleAttributes);
                }
            } else if (XmlPullParserUtil.isStartTag(xmlPullParser, "region")) {
                TtmlRegion regionAttributes = parseRegionAttributes(xmlPullParser, cellResolution, ttsExtent);
                if (regionAttributes != null) {
                    map2.put(regionAttributes.id, regionAttributes);
                }
            } else if (XmlPullParserUtil.isStartTag(xmlPullParser, "metadata")) {
                parseMetadata(xmlPullParser, map3);
            }
        } while (!XmlPullParserUtil.isEndTag(xmlPullParser, TtmlNode.TAG_HEAD));
        return map;
    }

    private static void parseMetadata(XmlPullParser xmlPullParser, Map<String, String> map) throws XmlPullParserException, IOException {
        String attributeValue;
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.isStartTag(xmlPullParser, "image") && (attributeValue = XmlPullParserUtil.getAttributeValue(xmlPullParser, "id")) != null) {
                map.put(attributeValue, xmlPullParser.nextText());
            }
        } while (!XmlPullParserUtil.isEndTag(xmlPullParser, "metadata"));
    }

    /* JADX WARN: Code duplicated, block: B:48:0x016d  */
    /* JADX WARN: Code duplicated, block: B:54:0x017d  */
    /* JADX WARN: Code duplicated, block: B:78:0x01cd  */
    private static TtmlRegion parseRegionAttributes(XmlPullParser xmlPullParser, CellResolution cellResolution, TtsExtent ttsExtent) {
        float f;
        float f2;
        float f3;
        float f4;
        int i;
        byte b;
        String attributeValue = XmlPullParserUtil.getAttributeValue(xmlPullParser, "id");
        if (attributeValue == null) {
            return null;
        }
        String attributeValue2 = XmlPullParserUtil.getAttributeValue(xmlPullParser, "origin");
        if (attributeValue2 != null) {
            Matcher matcher = PERCENTAGE_COORDINATES.matcher(attributeValue2);
            Matcher matcher2 = PIXEL_COORDINATES.matcher(attributeValue2);
            int i2 = 1;
            if (matcher.matches()) {
                try {
                    float f5 = Float.parseFloat((String) Assertions.checkNotNull(matcher.group(1))) / 100.0f;
                    f = Float.parseFloat((String) Assertions.checkNotNull(matcher.group(2))) / 100.0f;
                    f2 = f5;
                } catch (NumberFormatException unused) {
                    Log.w(TAG, "Ignoring region with malformed origin: " + attributeValue2);
                    return null;
                }
            } else {
                if (!matcher2.matches()) {
                    Log.w(TAG, "Ignoring region with unsupported origin: " + attributeValue2);
                    return null;
                }
                if (ttsExtent == null) {
                    Log.w(TAG, "Ignoring region with missing tts:extent: " + attributeValue2);
                    return null;
                }
                try {
                    int i3 = Integer.parseInt((String) Assertions.checkNotNull(matcher2.group(1)));
                    int i4 = Integer.parseInt((String) Assertions.checkNotNull(matcher2.group(2)));
                    f2 = i3 / ttsExtent.width;
                    f = i4 / ttsExtent.height;
                } catch (NumberFormatException unused2) {
                    Log.w(TAG, "Ignoring region with malformed origin: " + attributeValue2);
                    return null;
                }
            }
            String attributeValue3 = XmlPullParserUtil.getAttributeValue(xmlPullParser, TtmlNode.ATTR_TTS_EXTENT);
            if (attributeValue3 != null) {
                Matcher matcher3 = PERCENTAGE_COORDINATES.matcher(attributeValue3);
                Matcher matcher4 = PIXEL_COORDINATES.matcher(attributeValue3);
                if (matcher3.matches()) {
                    try {
                        f3 = Float.parseFloat((String) Assertions.checkNotNull(matcher3.group(1))) / 100.0f;
                        f4 = Float.parseFloat((String) Assertions.checkNotNull(matcher3.group(2))) / 100.0f;
                    } catch (NumberFormatException unused3) {
                        Log.w(TAG, "Ignoring region with malformed extent: " + attributeValue2);
                        return null;
                    }
                } else {
                    if (!matcher4.matches()) {
                        Log.w(TAG, "Ignoring region with unsupported extent: " + attributeValue2);
                        return null;
                    }
                    if (ttsExtent == null) {
                        Log.w(TAG, "Ignoring region with missing tts:extent: " + attributeValue2);
                        return null;
                    }
                    try {
                        int i5 = Integer.parseInt((String) Assertions.checkNotNull(matcher4.group(1)));
                        int i6 = Integer.parseInt((String) Assertions.checkNotNull(matcher4.group(2)));
                        f3 = i5 / ttsExtent.width;
                        f4 = i6 / ttsExtent.height;
                    } catch (NumberFormatException unused4) {
                        Log.w(TAG, "Ignoring region with malformed extent: " + attributeValue2);
                        return null;
                    }
                }
                String attributeValue4 = XmlPullParserUtil.getAttributeValue(xmlPullParser, TtmlNode.ATTR_TTS_DISPLAY_ALIGN);
                byte b2 = -1;
                if (attributeValue4 == null) {
                    i = 0;
                } else {
                    String lowerInvariant = Util.toLowerInvariant(attributeValue4);
                    int iHashCode = lowerInvariant.hashCode();
                    if (iHashCode != -1364013995) {
                        if (iHashCode == 92734940 && lowerInvariant.equals(TtmlNode.ANNOTATION_POSITION_AFTER)) {
                            b = 1;
                        } else {
                            b = -1;
                        }
                    } else if (lowerInvariant.equals(TtmlNode.CENTER)) {
                        b = 0;
                    } else {
                        b = -1;
                    }
                    if (b == 0) {
                        f += f4 / 2.0f;
                        i = 1;
                    } else if (b != 1) {
                        i = 0;
                    } else {
                        f += f4;
                        i = 2;
                    }
                }
                float f6 = 1.0f / cellResolution.rows;
                String attributeValue5 = XmlPullParserUtil.getAttributeValue(xmlPullParser, TtmlNode.ATTR_TTS_WRITING_MODE);
                if (attributeValue5 == null) {
                    i2 = Integer.MIN_VALUE;
                } else {
                    String lowerInvariant2 = Util.toLowerInvariant(attributeValue5);
                    int iHashCode2 = lowerInvariant2.hashCode();
                    if (iHashCode2 != 3694) {
                        if (iHashCode2 != 3553396) {
                            if (iHashCode2 == 3553576 && lowerInvariant2.equals(TtmlNode.VERTICAL_RL)) {
                                b2 = 2;
                            }
                        } else if (lowerInvariant2.equals(TtmlNode.VERTICAL_LR)) {
                            b2 = 1;
                        }
                    } else if (lowerInvariant2.equals(TtmlNode.VERTICAL)) {
                        b2 = 0;
                    }
                    if (b2 == 0 || b2 == 1) {
                        i2 = 2;
                    } else if (b2 != 2) {
                        i2 = Integer.MIN_VALUE;
                    }
                }
                return new TtmlRegion(attributeValue, f2, f, 0, i, f3, f4, 1, f6, i2);
            }
            Log.w(TAG, "Ignoring region without an extent");
            return null;
        }
        Log.w(TAG, "Ignoring region without an origin");
        return null;
    }

    private static String[] parseStyleIds(String str) {
        String strTrim = str.trim();
        return strTrim.isEmpty() ? new String[0] : Util.split(strTrim, "\\s+");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:49:0x00b5  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static TtmlStyle parseStyleAttributes(XmlPullParser xmlPullParser, TtmlStyle ttmlStyle) {
        byte b;
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            String attributeValue = xmlPullParser.getAttributeValue(i);
            String attributeName = xmlPullParser.getAttributeName(i);
            byte b2 = -1;
            switch (attributeName.hashCode()) {
                case -1550943582:
                    if (attributeName.equals(TtmlNode.ATTR_TTS_FONT_STYLE)) {
                        b = 6;
                    } else {
                        b = -1;
                    }
                    break;
                case -1224696685:
                    if (attributeName.equals(TtmlNode.ATTR_TTS_FONT_FAMILY)) {
                        b = 3;
                    } else {
                        b = -1;
                    }
                    break;
                case -1065511464:
                    if (attributeName.equals(TtmlNode.ATTR_TTS_TEXT_ALIGN)) {
                        b = 7;
                    } else {
                        b = -1;
                    }
                    break;
                case -879295043:
                    if (attributeName.equals(TtmlNode.ATTR_TTS_TEXT_DECORATION)) {
                        b = Ascii.VT;
                    } else {
                        b = -1;
                    }
                    break;
                case -734428249:
                    if (attributeName.equals(TtmlNode.ATTR_TTS_FONT_WEIGHT)) {
                        b = 5;
                    } else {
                        b = -1;
                    }
                    break;
                case 3355:
                    if (attributeName.equals("id")) {
                        b = 0;
                    } else {
                        b = -1;
                    }
                    break;
                case 3511770:
                    if (attributeName.equals(TtmlNode.ATTR_TTS_RUBY)) {
                        b = 9;
                    } else {
                        b = -1;
                    }
                    break;
                case 94842723:
                    if (attributeName.equals("color")) {
                        b = 2;
                    } else {
                        b = -1;
                    }
                    break;
                case 109403361:
                    if (attributeName.equals(TtmlNode.ATTR_TTS_SHEAR)) {
                        b = Ascii.CR;
                    } else {
                        b = -1;
                    }
                    break;
                case 110138194:
                    if (attributeName.equals(TtmlNode.ATTR_TTS_TEXT_COMBINE)) {
                        b = 8;
                    } else {
                        b = -1;
                    }
                    break;
                case 365601008:
                    if (attributeName.equals(TtmlNode.ATTR_TTS_FONT_SIZE)) {
                        b = 4;
                    } else {
                        b = -1;
                    }
                    break;
                case 921125321:
                    if (attributeName.equals(TtmlNode.ATTR_TTS_TEXT_EMPHASIS)) {
                        b = Ascii.FF;
                    } else {
                        b = -1;
                    }
                    break;
                case 1115953443:
                    if (attributeName.equals(TtmlNode.ATTR_TTS_RUBY_POSITION)) {
                        b = 10;
                    } else {
                        b = -1;
                    }
                    break;
                case 1287124693:
                    if (attributeName.equals("backgroundColor")) {
                        b = 1;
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
                    if ("style".equals(xmlPullParser.getName())) {
                        ttmlStyle = createIfNull(ttmlStyle).setId(attributeValue);
                    }
                    break;
                case 1:
                    ttmlStyle = createIfNull(ttmlStyle);
                    try {
                        ttmlStyle.setBackgroundColor(ColorParser.parseTtmlColor(attributeValue));
                    } catch (IllegalArgumentException unused) {
                        Log.w(TAG, "Failed parsing background value: " + attributeValue);
                    }
                    break;
                case 2:
                    ttmlStyle = createIfNull(ttmlStyle);
                    try {
                        ttmlStyle.setFontColor(ColorParser.parseTtmlColor(attributeValue));
                    } catch (IllegalArgumentException unused2) {
                        Log.w(TAG, "Failed parsing color value: " + attributeValue);
                    }
                    break;
                case 3:
                    ttmlStyle = createIfNull(ttmlStyle).setFontFamily(attributeValue);
                    break;
                case 4:
                    try {
                        ttmlStyle = createIfNull(ttmlStyle);
                        parseFontSize(attributeValue, ttmlStyle);
                    } catch (SubtitleDecoderException unused3) {
                        Log.w(TAG, "Failed parsing fontSize value: " + attributeValue);
                    }
                    break;
                case 5:
                    ttmlStyle = createIfNull(ttmlStyle).setBold(TtmlNode.BOLD.equalsIgnoreCase(attributeValue));
                    break;
                case 6:
                    ttmlStyle = createIfNull(ttmlStyle).setItalic(TtmlNode.ITALIC.equalsIgnoreCase(attributeValue));
                    break;
                case 7:
                    String lowerInvariant = Util.toLowerInvariant(attributeValue);
                    switch (lowerInvariant.hashCode()) {
                        case -1364013995:
                            if (lowerInvariant.equals(TtmlNode.CENTER)) {
                                b2 = 4;
                            }
                            break;
                        case 100571:
                            if (lowerInvariant.equals("end")) {
                                b2 = 3;
                            }
                            break;
                        case 3317767:
                            if (lowerInvariant.equals("left")) {
                                b2 = 0;
                            }
                            break;
                        case 108511772:
                            if (lowerInvariant.equals("right")) {
                                b2 = 2;
                            }
                            break;
                        case 109757538:
                            if (lowerInvariant.equals("start")) {
                                b2 = 1;
                            }
                            break;
                    }
                    if (b2 == 0 || b2 == 1) {
                        ttmlStyle = createIfNull(ttmlStyle).setTextAlign(Layout.Alignment.ALIGN_NORMAL);
                    } else if (b2 == 2 || b2 == 3) {
                        ttmlStyle = createIfNull(ttmlStyle).setTextAlign(Layout.Alignment.ALIGN_OPPOSITE);
                    } else if (b2 == 4) {
                        ttmlStyle = createIfNull(ttmlStyle).setTextAlign(Layout.Alignment.ALIGN_CENTER);
                    }
                    break;
                case 8:
                    String lowerInvariant2 = Util.toLowerInvariant(attributeValue);
                    int iHashCode = lowerInvariant2.hashCode();
                    if (iHashCode != 96673) {
                        if (iHashCode == 3387192 && lowerInvariant2.equals("none")) {
                            b2 = 0;
                        }
                    } else if (lowerInvariant2.equals(TtmlNode.COMBINE_ALL)) {
                        b2 = 1;
                    }
                    if (b2 == 0) {
                        ttmlStyle = createIfNull(ttmlStyle).setTextCombine(false);
                    } else if (b2 == 1) {
                        ttmlStyle = createIfNull(ttmlStyle).setTextCombine(true);
                    }
                    break;
                case 9:
                    String lowerInvariant3 = Util.toLowerInvariant(attributeValue);
                    switch (lowerInvariant3.hashCode()) {
                        case -618561360:
                            if (lowerInvariant3.equals(TtmlNode.RUBY_BASE_CONTAINER)) {
                                b2 = 2;
                            }
                            break;
                        case -410956671:
                            if (lowerInvariant3.equals(TtmlNode.RUBY_CONTAINER)) {
                                b2 = 0;
                            }
                            break;
                        case -250518009:
                            if (lowerInvariant3.equals(TtmlNode.RUBY_DELIMITER)) {
                                b2 = 5;
                            }
                            break;
                        case -136074796:
                            if (lowerInvariant3.equals(TtmlNode.RUBY_TEXT_CONTAINER)) {
                                b2 = 4;
                            }
                            break;
                        case 3016401:
                            if (lowerInvariant3.equals(TtmlNode.RUBY_BASE)) {
                                b2 = 1;
                            }
                            break;
                        case 3556653:
                            if (lowerInvariant3.equals("text")) {
                                b2 = 3;
                            }
                            break;
                    }
                    if (b2 == 0) {
                        ttmlStyle = createIfNull(ttmlStyle).setRubyType(1);
                    } else if (b2 == 1 || b2 == 2) {
                        ttmlStyle = createIfNull(ttmlStyle).setRubyType(2);
                    } else if (b2 == 3 || b2 == 4) {
                        ttmlStyle = createIfNull(ttmlStyle).setRubyType(3);
                    } else if (b2 == 5) {
                        ttmlStyle = createIfNull(ttmlStyle).setRubyType(4);
                    }
                    break;
                case 10:
                    String lowerInvariant4 = Util.toLowerInvariant(attributeValue);
                    int iHashCode2 = lowerInvariant4.hashCode();
                    if (iHashCode2 != -1392885889) {
                        if (iHashCode2 == 92734940 && lowerInvariant4.equals(TtmlNode.ANNOTATION_POSITION_AFTER)) {
                            b2 = 1;
                        }
                    } else if (lowerInvariant4.equals(TtmlNode.ANNOTATION_POSITION_BEFORE)) {
                        b2 = 0;
                    }
                    if (b2 == 0) {
                        ttmlStyle = createIfNull(ttmlStyle).setRubyPosition(1);
                    } else if (b2 == 1) {
                        ttmlStyle = createIfNull(ttmlStyle).setRubyPosition(2);
                    }
                    break;
                case 11:
                    String lowerInvariant5 = Util.toLowerInvariant(attributeValue);
                    switch (lowerInvariant5.hashCode()) {
                        case -1461280213:
                            if (lowerInvariant5.equals(TtmlNode.NO_UNDERLINE)) {
                                b2 = 3;
                            }
                            break;
                        case -1026963764:
                            if (lowerInvariant5.equals(TtmlNode.UNDERLINE)) {
                                b2 = 2;
                            }
                            break;
                        case 913457136:
                            if (lowerInvariant5.equals(TtmlNode.NO_LINETHROUGH)) {
                                b2 = 1;
                            }
                            break;
                        case 1679736913:
                            if (lowerInvariant5.equals(TtmlNode.LINETHROUGH)) {
                                b2 = 0;
                            }
                            break;
                    }
                    if (b2 == 0) {
                        ttmlStyle = createIfNull(ttmlStyle).setLinethrough(true);
                    } else if (b2 == 1) {
                        ttmlStyle = createIfNull(ttmlStyle).setLinethrough(false);
                    } else if (b2 == 2) {
                        ttmlStyle = createIfNull(ttmlStyle).setUnderline(true);
                    } else if (b2 == 3) {
                        ttmlStyle = createIfNull(ttmlStyle).setUnderline(false);
                    }
                    break;
                case 12:
                    ttmlStyle = createIfNull(ttmlStyle).setTextEmphasis(TextEmphasis.parse(Util.toLowerInvariant(attributeValue)));
                    break;
                case 13:
                    ttmlStyle = createIfNull(ttmlStyle).setShearPercentage(parseShear(attributeValue));
                    break;
            }
        }
        return ttmlStyle;
    }

    private static TtmlStyle createIfNull(TtmlStyle ttmlStyle) {
        return ttmlStyle == null ? new TtmlStyle() : ttmlStyle;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x0072  */
    /* JADX WARN: Code duplicated, block: B:71:0x00fc  */
    private static TtmlNode parseNode(XmlPullParser xmlPullParser, TtmlNode ttmlNode, Map<String, TtmlRegion> map, FrameAndTickRate frameAndTickRate) throws SubtitleDecoderException {
        long j;
        long j2;
        byte b;
        int attributeCount = xmlPullParser.getAttributeCount();
        TtmlStyle styleAttributes = parseStyleAttributes(xmlPullParser, null);
        String strSubstring = null;
        String str = "";
        long timeExpression = C.TIME_UNSET;
        long timeExpression2 = C.TIME_UNSET;
        long timeExpression3 = C.TIME_UNSET;
        String[] strArr = null;
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            String attributeValue = xmlPullParser.getAttributeValue(i);
            switch (attributeName) {
                case "region":
                    b = 4;
                    break;
                case "dur":
                    b = 2;
                    break;
                case "end":
                    b = 1;
                    break;
                case "begin":
                    b = 0;
                    break;
                case "style":
                    b = 3;
                    break;
                case "backgroundImage":
                    b = 5;
                    break;
                default:
                    b = -1;
                    break;
            }
            if (b == 0) {
                timeExpression = parseTimeExpression(attributeValue, frameAndTickRate);
            } else if (b == 1) {
                timeExpression2 = parseTimeExpression(attributeValue, frameAndTickRate);
            } else if (b == 2) {
                timeExpression3 = parseTimeExpression(attributeValue, frameAndTickRate);
            } else if (b == 3) {
                String[] styleIds = parseStyleIds(attributeValue);
                if (styleIds.length > 0) {
                    strArr = styleIds;
                }
            } else if (b == 4) {
                if (map.containsKey(attributeValue)) {
                    str = attributeValue;
                }
            } else if (b == 5 && attributeValue.startsWith("#")) {
                strSubstring = attributeValue.substring(1);
            }
        }
        if (ttmlNode != null) {
            long j3 = ttmlNode.startTimeUs;
            j = C.TIME_UNSET;
            if (j3 != C.TIME_UNSET) {
                if (timeExpression != C.TIME_UNSET) {
                    timeExpression += ttmlNode.startTimeUs;
                }
                if (timeExpression2 != C.TIME_UNSET) {
                    timeExpression2 += ttmlNode.startTimeUs;
                }
            }
        } else {
            j = C.TIME_UNSET;
        }
        long j4 = timeExpression;
        if (timeExpression2 != j) {
            j2 = timeExpression2;
        } else if (timeExpression3 != j) {
            j2 = j4 + timeExpression3;
        } else if (ttmlNode == null || ttmlNode.endTimeUs == j) {
            j2 = timeExpression2;
        } else {
            j2 = ttmlNode.endTimeUs;
        }
        return TtmlNode.buildNode(xmlPullParser.getName(), j4, j2, styleAttributes, strArr, str, strSubstring, ttmlNode);
    }

    private static boolean isSupportedTag(String str) {
        return str.equals(TtmlNode.TAG_TT) || str.equals(TtmlNode.TAG_HEAD) || str.equals(TtmlNode.TAG_BODY) || str.equals(TtmlNode.TAG_DIV) || str.equals(TtmlNode.TAG_P) || str.equals(TtmlNode.TAG_SPAN) || str.equals(TtmlNode.TAG_BR) || str.equals("style") || str.equals(TtmlNode.TAG_STYLING) || str.equals(TtmlNode.TAG_LAYOUT) || str.equals("region") || str.equals("metadata") || str.equals("image") || str.equals("data") || str.equals(TtmlNode.TAG_INFORMATION);
    }

    private static void parseFontSize(String str, TtmlStyle ttmlStyle) throws SubtitleDecoderException {
        Matcher matcher;
        String[] strArrSplit = Util.split(str, "\\s+");
        if (strArrSplit.length == 1) {
            matcher = FONT_SIZE.matcher(str);
        } else if (strArrSplit.length == 2) {
            matcher = FONT_SIZE.matcher(strArrSplit[1]);
            Log.w(TAG, "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        } else {
            throw new SubtitleDecoderException("Invalid number of entries for fontSize: " + strArrSplit.length + ".");
        }
        if (matcher.matches()) {
            String str2 = (String) Assertions.checkNotNull(matcher.group(3));
            byte b = -1;
            int iHashCode = str2.hashCode();
            if (iHashCode != 37) {
                if (iHashCode != 3240) {
                    if (iHashCode == 3592 && str2.equals("px")) {
                        b = 0;
                    }
                } else if (str2.equals("em")) {
                    b = 1;
                }
            } else if (str2.equals("%")) {
                b = 2;
            }
            if (b == 0) {
                ttmlStyle.setFontSizeUnit(1);
            } else if (b == 1) {
                ttmlStyle.setFontSizeUnit(2);
            } else if (b == 2) {
                ttmlStyle.setFontSizeUnit(3);
            } else {
                throw new SubtitleDecoderException("Invalid unit for fontSize: '" + str2 + "'.");
            }
            ttmlStyle.setFontSize(Float.parseFloat((String) Assertions.checkNotNull(matcher.group(1))));
            return;
        }
        throw new SubtitleDecoderException("Invalid expression for fontSize: '" + str + "'.");
    }

    private static float parseShear(String str) {
        Matcher matcher = SIGNED_PERCENTAGE.matcher(str);
        if (!matcher.matches()) {
            Log.w(TAG, "Invalid value for shear: " + str);
            return Float.MAX_VALUE;
        }
        try {
            return Math.min(100.0f, Math.max(-100.0f, Float.parseFloat((String) Assertions.checkNotNull(matcher.group(1)))));
        } catch (NumberFormatException e) {
            Log.w(TAG, "Failed to parse shear: " + str, e);
            return Float.MAX_VALUE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0117  */
    private static long parseTimeExpression(String str, FrameAndTickRate frameAndTickRate) throws SubtitleDecoderException {
        double d;
        double d2;
        Matcher matcher = CLOCK_TIME.matcher(str);
        byte b = 2;
        if (matcher.matches()) {
            double d3 = Long.parseLong((String) Assertions.checkNotNull(matcher.group(1))) * 3600;
            double d4 = Long.parseLong((String) Assertions.checkNotNull(matcher.group(2))) * 60;
            Double.isNaN(d3);
            Double.isNaN(d4);
            double d5 = Long.parseLong((String) Assertions.checkNotNull(matcher.group(3)));
            Double.isNaN(d5);
            double d6 = d3 + d4 + d5;
            String strGroup = matcher.group(4);
            double d7 = 0.0d;
            double d8 = d6 + (strGroup != null ? Double.parseDouble(strGroup) : 0.0d);
            String strGroup2 = matcher.group(5);
            double d9 = d8 + (strGroup2 != null ? Long.parseLong(strGroup2) / frameAndTickRate.effectiveFrameRate : 0.0d);
            String strGroup3 = matcher.group(6);
            if (strGroup3 != null) {
                double d10 = Long.parseLong(strGroup3);
                double d11 = frameAndTickRate.subFrameRate;
                Double.isNaN(d10);
                Double.isNaN(d11);
                double d12 = frameAndTickRate.effectiveFrameRate;
                Double.isNaN(d12);
                d7 = (d10 / d11) / d12;
            }
            return (long) ((d9 + d7) * 1000000.0d);
        }
        Matcher matcher2 = OFFSET_TIME.matcher(str);
        if (matcher2.matches()) {
            double d13 = Double.parseDouble((String) Assertions.checkNotNull(matcher2.group(1)));
            String str2 = (String) Assertions.checkNotNull(matcher2.group(2));
            int iHashCode = str2.hashCode();
            if (iHashCode != 102) {
                if (iHashCode != 104) {
                    if (iHashCode != 109) {
                        if (iHashCode != 3494) {
                            if (iHashCode != 115) {
                                if (iHashCode == 116 && str2.equals("t")) {
                                    b = 5;
                                } else {
                                    b = -1;
                                }
                            } else if (!str2.equals("s")) {
                                b = -1;
                            }
                        } else if (str2.equals("ms")) {
                            b = 3;
                        } else {
                            b = -1;
                        }
                    } else if (str2.equals(InneractiveMediationDefs.GENDER_MALE)) {
                        b = 1;
                    } else {
                        b = -1;
                    }
                } else if (str2.equals("h")) {
                    b = 0;
                } else {
                    b = -1;
                }
            } else if (str2.equals(InneractiveMediationDefs.GENDER_FEMALE)) {
                b = 4;
            } else {
                b = -1;
            }
            if (b != 0) {
                if (b != 1) {
                    if (b == 3) {
                        d2 = 1000.0d;
                    } else if (b == 4) {
                        d2 = frameAndTickRate.effectiveFrameRate;
                        Double.isNaN(d2);
                    } else if (b == 5) {
                        d2 = frameAndTickRate.tickRate;
                        Double.isNaN(d2);
                    }
                    d13 /= d2;
                } else {
                    d = 60.0d;
                }
                return (long) (d13 * 1000000.0d);
            }
            d = 3600.0d;
            d13 *= d;
            return (long) (d13 * 1000000.0d);
        }
        throw new SubtitleDecoderException("Malformed time expression: " + str);
    }

    private static final class FrameAndTickRate {
        final float effectiveFrameRate;
        final int subFrameRate;
        final int tickRate;

        FrameAndTickRate(float f, int i, int i2) {
            this.effectiveFrameRate = f;
            this.subFrameRate = i;
            this.tickRate = i2;
        }
    }

    private static final class CellResolution {
        final int columns;
        final int rows;

        CellResolution(int i, int i2) {
            this.columns = i;
            this.rows = i2;
        }
    }

    private static final class TtsExtent {
        final int height;
        final int width;

        TtsExtent(int i, int i2) {
            this.width = i;
            this.height = i2;
        }
    }
}
