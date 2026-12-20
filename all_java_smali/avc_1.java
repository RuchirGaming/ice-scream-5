package com.yandex.mobile.ads.impl;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class avc {
    private final aue a = new aue();
    private final aud b = new aud();

    avc() {
    }

    static Map<String, List<String>> a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        aue.a(xmlPullParser, "TrackingEvents");
        HashMap map = new HashMap();
        while (aue.b(xmlPullParser)) {
            if (aue.a(xmlPullParser)) {
                if ("Tracking".equals(xmlPullParser.getName())) {
                    com.yandex.mobile.ads.video.models.common.b bVarB = aud.b(xmlPullParser);
                    if (bVarB != null) {
                        String strA = bVarB.a();
                        String strB = bVarB.b();
                        if (!map.containsKey(strA)) {
                            map.put(strA, new ArrayList());
                        }
                        ((List) map.get(strA)).add(strB);
                    }
                } else {
                    aue.d(xmlPullParser);
                }
            }
        }
        return map;
    }
}
