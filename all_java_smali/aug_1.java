package com.yandex.mobile.ads.impl;

import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aug {
    private final auf<ev> b = new auf<>(new auj());
    private final aue a = new aue();

    public final com.yandex.mobile.ads.video.models.ad.a a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        aue.a(xmlPullParser, "CreativeExtensions");
        com.yandex.mobile.ads.video.models.ad.a.C0210a c0210a = new com.yandex.mobile.ads.video.models.ad.a.C0210a();
        while (aue.b(xmlPullParser)) {
            if (aue.a(xmlPullParser)) {
                if ("CreativeExtension".equals(xmlPullParser.getName())) {
                    if ("false_click".equals(xmlPullParser.getAttributeValue(null, "type"))) {
                        c0210a.a(this.b.a(xmlPullParser));
                    } else {
                        aue.d(xmlPullParser);
                    }
                } else {
                    aue.d(xmlPullParser);
                }
            }
        }
        return new com.yandex.mobile.ads.video.models.ad.a(c0210a);
    }
}
