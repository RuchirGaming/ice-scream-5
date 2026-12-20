package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aud implements atz<com.yandex.mobile.ads.video.models.common.b> {
    private final aue a = new aue();

    @Override // com.yandex.mobile.ads.impl.atz
    public final /* synthetic */ com.yandex.mobile.ads.video.models.common.b a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        return b(xmlPullParser);
    }

    public static com.yandex.mobile.ads.video.models.common.b b(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        aue.a(xmlPullParser, "Tracking");
        String attributeValue = xmlPullParser.getAttributeValue(null, "event");
        String strC = aue.c(xmlPullParser);
        boolean z = !TextUtils.isEmpty(attributeValue);
        boolean z2 = !TextUtils.isEmpty(strC);
        if (z && z2) {
            return new com.yandex.mobile.ads.video.models.common.b(attributeValue, strC);
        }
        return null;
    }
}
