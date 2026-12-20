package com.yandex.mobile.ads.impl;

import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class auf<T> implements atz<T> {
    private final aue a = new aue();
    private final atz<T> b;

    auf(atz<T> atzVar) {
        this.b = atzVar;
    }

    @Override // com.yandex.mobile.ads.impl.atz
    public final T a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        aue.a(xmlPullParser, "CreativeExtension");
        T tA = null;
        while (aue.b(xmlPullParser)) {
            if (aue.a(xmlPullParser)) {
                tA = this.b.a(xmlPullParser);
            }
        }
        return tA;
    }
}
