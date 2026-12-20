package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.video.models.ad.Creative;
import com.yandex.mobile.ads.video.models.ad.VideoAd;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class aur {
    private final aue a = new aue();
    private final aty<Creative> b = new aty<>(new auh(), "Creatives", "Creative");
    private final auc c = new auc(this.a);

    aur() {
    }

    final void a(XmlPullParser xmlPullParser, VideoAd.a aVar) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if ("Impression".equals(name)) {
            aVar.g(aue.c(xmlPullParser));
            return;
        }
        if ("Error".equals(name)) {
            aVar.f(aue.c(xmlPullParser));
            return;
        }
        if ("Survey".equals(name)) {
            aVar.e(aue.c(xmlPullParser));
            return;
        }
        if ("Description".equals(name)) {
            aVar.d(aue.c(xmlPullParser));
            return;
        }
        if ("AdTitle".equals(name)) {
            aVar.c(aue.c(xmlPullParser));
            return;
        }
        if ("AdSystem".equals(name)) {
            aVar.b(aue.c(xmlPullParser));
            return;
        }
        if ("Creatives".equals(name)) {
            aVar.a(this.b.a(xmlPullParser));
        } else if ("Extensions".equals(name)) {
            aVar.a(auc.a(xmlPullParser));
        } else {
            aue.d(xmlPullParser);
        }
    }
}
