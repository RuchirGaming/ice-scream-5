package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class auz {
    auz() {
    }

    static List<String> a(XmlPullParser xmlPullParser) {
        ArrayList arrayList = new ArrayList();
        try {
            String attributeValue = xmlPullParser.getAttributeValue(null, "breakType");
            return !TextUtils.isEmpty(attributeValue) ? Arrays.asList(attributeValue.split(",")) : arrayList;
        } catch (Exception unused) {
            return arrayList;
        }
    }
}
