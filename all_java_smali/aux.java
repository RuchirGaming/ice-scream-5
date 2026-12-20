package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import com.yandex.mobile.ads.video.models.vmap.AdSource;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class aux {
    private final aue a;
    private final auy b;

    public aux(aue aueVar) {
        this.a = aueVar;
        this.b = new auy(aueVar);
    }

    static AdSource a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        aue.a(xmlPullParser, "AdSource");
        Boolean boolB = aue.b(xmlPullParser, "allowMultipleAds");
        Boolean boolB2 = aue.b(xmlPullParser, "followRedirects");
        String attributeValue = xmlPullParser.getAttributeValue(null, "id");
        AdSource adSourceA = null;
        while (aue.b(xmlPullParser)) {
            if (aue.a(xmlPullParser)) {
                if (!"AdTagURI".equals(xmlPullParser.getName())) {
                    aue.d(xmlPullParser);
                } else {
                    aue.a(xmlPullParser, "AdTagURI");
                    String attributeValue2 = xmlPullParser.getAttributeValue(null, "templateType");
                    String strC = aue.c(xmlPullParser);
                    com.yandex.mobile.ads.video.models.vmap.c cVarA = !TextUtils.isEmpty(strC) ? com.yandex.mobile.ads.video.models.vmap.d.a(strC, attributeValue2) : null;
                    if (cVarA != null) {
                        adSourceA = com.yandex.mobile.ads.video.models.vmap.d.a(cVarA, boolB, boolB2, attributeValue);
                    }
                }
            }
        }
        return adSourceA;
    }
}
