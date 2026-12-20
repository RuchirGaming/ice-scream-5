package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import android.util.Xml;
import com.unity3d.ads.metadata.MediationMetaData;
import com.yandex.mobile.ads.video.models.vmap.AdBreak;
import com.yandex.mobile.ads.video.models.vmap.Vmap;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ave {
    private final auw a;
    private final auc b;
    private final aue c;
    private final com.yandex.mobile.ads.video.models.vmap.a d;
    private final avg e;

    public ave() {
        aue aueVar = new aue();
        this.c = aueVar;
        auc aucVar = new auc(aueVar);
        this.b = aucVar;
        this.a = new auw(this.c, aucVar);
        this.d = new com.yandex.mobile.ads.video.models.vmap.a();
        this.e = new avg();
    }

    public final Vmap a(String str) throws XmlPullParserException, avd, IOException {
        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
        xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.nextTag();
        return a(xmlPullParserNewPullParser);
    }

    private static Vmap a(XmlPullParser xmlPullParser) throws XmlPullParserException, avd, IOException {
        aue.a(xmlPullParser, "VMAP");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String attributeValue = xmlPullParser.getAttributeValue(null, MediationMetaData.KEY_VERSION);
        while (aue.b(xmlPullParser)) {
            if (aue.a(xmlPullParser)) {
                String name = xmlPullParser.getName();
                if ("AdBreak".equals(name)) {
                    AdBreak adBreakA = auw.a(xmlPullParser);
                    if (adBreakA != null) {
                        arrayList.add(adBreakA);
                    }
                } else if ("Extensions".equals(name)) {
                    arrayList2.addAll(auc.a(xmlPullParser));
                } else {
                    aue.d(xmlPullParser);
                }
            }
        }
        if (TextUtils.isEmpty(attributeValue)) {
            throw new avd("Empty version attribute");
        }
        com.yandex.mobile.ads.video.models.vmap.a.a(arrayList, avg.a(arrayList2));
        return com.yandex.mobile.ads.video.models.vmap.d.a(attributeValue, arrayList, arrayList2);
    }
}
