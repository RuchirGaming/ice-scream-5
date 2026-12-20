package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import com.yandex.mobile.ads.video.models.common.Extension;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class auc {
    private final aue a;
    private final aub b;

    public auc(aue aueVar) {
        this.a = aueVar;
        this.b = new aub(aueVar);
    }

    public static List<Extension> a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        aue.a(xmlPullParser, "Extensions");
        ArrayList arrayList = new ArrayList();
        while (aue.b(xmlPullParser)) {
            if (aue.a(xmlPullParser)) {
                if (!"Extension".equals(xmlPullParser.getName())) {
                    aue.d(xmlPullParser);
                } else {
                    aue.a(xmlPullParser, "Extension");
                    Extension extensionA = null;
                    String attributeValue = xmlPullParser.getAttributeValue(null, "type");
                    String strC = aue.c(xmlPullParser);
                    if (!TextUtils.isEmpty(attributeValue) && !TextUtils.isEmpty(strC)) {
                        extensionA = com.yandex.mobile.ads.video.models.common.a.a(attributeValue, strC);
                    }
                    if (extensionA != null) {
                        arrayList.add(extensionA);
                    }
                }
            }
        }
        return arrayList;
    }
}
