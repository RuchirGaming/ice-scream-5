package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.video.models.ad.VideoAd;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class aus {
    private final aue a = new aue();
    private final aul b = new aul();
    private final auv c = new auv();

    aus() {
    }

    final VideoAd a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        aue.a(xmlPullParser, "Ad");
        VideoAd videoAdB = null;
        while (aue.b(xmlPullParser)) {
            if (aue.a(xmlPullParser)) {
                String name = xmlPullParser.getName();
                if ("InLine".equals(name)) {
                    videoAdB = this.b.a(xmlPullParser);
                } else if ("Wrapper".equals(name)) {
                    videoAdB = this.c.a(xmlPullParser);
                } else {
                    aue.d(xmlPullParser);
                }
            }
        }
        return videoAdB;
    }
}
