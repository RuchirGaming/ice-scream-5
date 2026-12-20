package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.video.models.ad.Creative;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class auh implements atz<Creative> {
    private final aue a = new aue();
    private final aum b = new aum();
    private final aug c = new aug();

    auh() {
    }

    @Override // com.yandex.mobile.ads.impl.atz
    public final /* synthetic */ Creative a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        aue.a(xmlPullParser, "Creative");
        String strD = aue.d(xmlPullParser, "id");
        Creative.a aVar = new Creative.a();
        aVar.a(strD);
        boolean z = false;
        while (aue.b(xmlPullParser)) {
            if (aue.a(xmlPullParser)) {
                String name = xmlPullParser.getName();
                if ("Linear".equals(name)) {
                    this.b.a(xmlPullParser, aVar);
                    z = true;
                } else if ("CreativeExtensions".equals(name)) {
                    aVar.a(this.c.a(xmlPullParser));
                } else {
                    aue.d(xmlPullParser);
                }
            }
        }
        if (z) {
            return aVar.a();
        }
        return null;
    }
}
