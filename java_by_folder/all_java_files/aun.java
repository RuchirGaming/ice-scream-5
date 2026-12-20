package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.video.models.ad.MediaFile;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class aun implements atz<MediaFile> {
    private final aue a = new aue();

    aun() {
    }

    @Override // com.yandex.mobile.ads.impl.atz
    public final /* synthetic */ MediaFile a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        aue.a(xmlPullParser, "MediaFile");
        String strD = aue.d(xmlPullParser, "delivery");
        String strD2 = aue.d(xmlPullParser, "type");
        String strD3 = aue.d(xmlPullParser, "height");
        String strD4 = aue.d(xmlPullParser, "width");
        String strD5 = aue.d(xmlPullParser, "bitrate");
        String strD6 = aue.d(xmlPullParser, "id");
        return new MediaFile.a().a(strD6).c(strD).e(strD3).d(strD4).f(strD5).g(strD2).b(aue.c(xmlPullParser)).a();
    }
}
