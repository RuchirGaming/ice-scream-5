package com.yandex.mobile.ads.impl;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.yandex.mobile.ads.video.models.ad.Icon;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class auk implements atz<Icon> {
    private final aue a = new aue();

    auk() {
    }

    @Override // com.yandex.mobile.ads.impl.atz
    public final /* synthetic */ Icon a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        aue.a(xmlPullParser, "Icon");
        Icon.a aVar = new Icon.a();
        String strD = aue.d(xmlPullParser, "program");
        String strD2 = aue.d(xmlPullParser, "height");
        String strD3 = aue.d(xmlPullParser, "width");
        String strD4 = aue.d(xmlPullParser, "xPosition");
        String strD5 = aue.d(xmlPullParser, "yPosition");
        String strD6 = aue.d(xmlPullParser, "apiFramework");
        String strD7 = aue.d(xmlPullParser, "offset");
        String strD8 = aue.d(xmlPullParser, IronSourceConstants.EVENTS_DURATION);
        while (aue.b(xmlPullParser)) {
            if (aue.a(xmlPullParser)) {
                String name = xmlPullParser.getName();
                if (Icon.IconResourceType.a(name)) {
                    aVar.b(name).a(aue.c(xmlPullParser));
                } else {
                    aue.d(xmlPullParser);
                }
            }
        }
        return aVar.c(strD).e(strD2).d(strD3).f(strD4).g(strD5).h(strD6).i(strD7).j(strD8).a();
    }
}
