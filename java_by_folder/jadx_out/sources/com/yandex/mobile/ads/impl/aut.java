package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class aut implements atz<com.yandex.mobile.ads.video.models.ad.d> {
    private final aue a = new aue();

    @Override // com.yandex.mobile.ads.impl.atz
    public final /* synthetic */ com.yandex.mobile.ads.video.models.ad.d a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        return b(xmlPullParser);
    }

    aut() {
    }

    public static com.yandex.mobile.ads.video.models.ad.d b(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        aue.a(xmlPullParser, "VideoClicks");
        ArrayList arrayList = new ArrayList();
        String str = null;
        while (aue.b(xmlPullParser)) {
            if (aue.a(xmlPullParser)) {
                String name = xmlPullParser.getName();
                if ("ClickThrough".equals(name)) {
                    String strC = aue.c(xmlPullParser);
                    if (!TextUtils.isEmpty(strC)) {
                        str = strC;
                    }
                } else if ("ClickTracking".equals(name)) {
                    String strC2 = aue.c(xmlPullParser);
                    if (!TextUtils.isEmpty(strC2)) {
                        arrayList.add(strC2);
                    }
                } else {
                    aue.d(xmlPullParser);
                }
            }
        }
        return new com.yandex.mobile.ads.video.models.ad.d(arrayList, str);
    }
}
