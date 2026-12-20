package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import com.yandex.mobile.ads.video.models.vmap.AdBreak;
import com.yandex.mobile.ads.video.models.vmap.AdSource;
import com.yandex.mobile.ads.video.models.vmap.TimeOffset;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class auw {
    private final aue a;
    private final aux b;
    private final auc d;
    private final auz c = new auz();
    private final ava e = new ava();
    private final avb f = new avb();
    private final avc g = new avc();

    public auw(aue aueVar, auc aucVar) {
        this.a = aueVar;
        this.d = aucVar;
        this.b = new aux(aueVar);
    }

    static AdBreak a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        aue.a(xmlPullParser, "AdBreak");
        String attributeValue = xmlPullParser.getAttributeValue(null, "breakId");
        Long lA = ava.a(xmlPullParser);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "timeOffset");
        TimeOffset timeOffsetA = !TextUtils.isEmpty(attributeValue2) ? com.yandex.mobile.ads.video.models.vmap.d.a(attributeValue2) : null;
        List<String> listA = auz.a(xmlPullParser);
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        AdSource adSourceA = null;
        while (aue.b(xmlPullParser)) {
            if (aue.a(xmlPullParser)) {
                String name = xmlPullParser.getName();
                if ("AdSource".equals(name)) {
                    adSourceA = aux.a(xmlPullParser);
                } else if ("Extensions".equals(name)) {
                    arrayList.addAll(auc.a(xmlPullParser));
                } else if ("TrackingEvents".equals(name)) {
                    map.putAll(avc.a(xmlPullParser));
                } else {
                    aue.d(xmlPullParser);
                }
            }
        }
        if (adSourceA == null || timeOffsetA == null || listA.isEmpty()) {
            return null;
        }
        return com.yandex.mobile.ads.video.models.vmap.d.a(adSourceA, attributeValue, lA, timeOffsetA, listA, arrayList, map);
    }
}
