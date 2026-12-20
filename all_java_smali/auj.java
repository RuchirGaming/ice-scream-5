package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import com.tapjoy.TJAdUnitConstants;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class auj implements atz<ev> {
    private final aue a = new aue();

    @Override // com.yandex.mobile.ads.impl.atz
    public final /* synthetic */ ev a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        aue.a(xmlPullParser, "FalseClick");
        Long lC = aue.c(xmlPullParser, TJAdUnitConstants.String.INTERVAL);
        String strC = aue.c(xmlPullParser);
        if (TextUtils.isEmpty(strC) || lC == null) {
            return null;
        }
        return new ev(strC, lC.longValue());
    }
}
