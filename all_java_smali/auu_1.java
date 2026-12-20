package com.yandex.mobile.ads.impl;

import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class auu {
    auu() {
    }

    static ath a(XmlPullParser xmlPullParser) {
        return new ath(a(xmlPullParser, "allowMultipleAds"), a(xmlPullParser, "followAdditionalWrappers"));
    }

    private static boolean a(XmlPullParser xmlPullParser, String str) {
        return Boolean.parseBoolean(xmlPullParser.getAttributeValue(null, str));
    }
}
