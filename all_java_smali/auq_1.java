package com.yandex.mobile.ads.impl;

import android.util.Xml;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class auq {
    private final aue a = new aue();
    private final auo b = new auo();

    public final atf a(String str) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
        xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.nextTag();
        aue.a(xmlPullParserNewPullParser, "VAST");
        return this.b.a(xmlPullParserNewPullParser);
    }
}
