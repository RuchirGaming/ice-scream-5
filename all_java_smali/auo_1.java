package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import com.unity3d.ads.metadata.MediationMetaData;
import com.yandex.mobile.ads.video.models.ad.VideoAd;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class auo {
    private final aue a = new aue();
    private final aus b = new aus();

    auo() {
    }

    final atf a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String strD = aue.d(xmlPullParser, MediationMetaData.KEY_VERSION);
        ArrayList arrayList = new ArrayList();
        while (aue.b(xmlPullParser)) {
            if (aue.a(xmlPullParser)) {
                if ("Ad".equals(xmlPullParser.getName())) {
                    VideoAd videoAdA = this.b.a(xmlPullParser);
                    if (videoAdA != null) {
                        arrayList.add(videoAdA);
                    }
                } else {
                    aue.d(xmlPullParser);
                }
            }
        }
        if (TextUtils.isEmpty(strD) || arrayList.isEmpty()) {
            return null;
        }
        return new atf(strD, arrayList);
    }
}
