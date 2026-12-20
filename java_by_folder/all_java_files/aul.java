package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.video.models.ad.VideoAd;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class aul implements atz<VideoAd> {
    private final aur a = new aur();
    private final aue b = new aue();

    aul() {
    }

    @Override // com.yandex.mobile.ads.impl.atz
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final VideoAd a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        aue.a(xmlPullParser, "InLine");
        VideoAd.a aVar = new VideoAd.a(false);
        while (aue.b(xmlPullParser)) {
            if (aue.a(xmlPullParser)) {
                this.a.a(xmlPullParser, aVar);
            }
        }
        VideoAd videoAdA = aVar.a();
        if (videoAdA.getCreatives().isEmpty()) {
            return null;
        }
        return videoAdA;
    }
}
