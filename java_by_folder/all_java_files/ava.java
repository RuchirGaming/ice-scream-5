package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import java.text.SimpleDateFormat;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ava {
    ava() {
    }

    static Long a(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "repeatAfter");
        if (TextUtils.isEmpty(attributeValue)) {
            return null;
        }
        return a(attributeValue);
    }

    private static Long a(String str) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss", Locale.US);
            return Long.valueOf(simpleDateFormat.parse(str).getTime() - simpleDateFormat.parse("00:00:00").getTime());
        } catch (Exception unused) {
            return null;
        }
    }
}
