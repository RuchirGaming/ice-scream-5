package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.video.models.ad.VideoAd;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class auv implements atz<VideoAd> {
    private final aue a = new aue();
    private final aur b = new aur();
    private final auu c = new auu();

    auv() {
    }

    @Override // com.yandex.mobile.ads.impl.atz
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final VideoAd a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        aue.a(xmlPullParser, "Wrapper");
        VideoAd.a aVar = new VideoAd.a(true);
        aVar.a(auu.a(xmlPullParser));
        while (aue.b(xmlPullParser)) {
            if (aue.a(xmlPullParser)) {
                if ("VASTAdTagURI".equals(xmlPullParser.getName())) {
                    aVar.a(aue.c(xmlPullParser));
                } else {
                    this.b.a(xmlPullParser, aVar);
                }
            }
        }
        return aVar.a();
    }
}
