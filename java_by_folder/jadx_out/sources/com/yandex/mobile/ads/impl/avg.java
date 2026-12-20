package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.video.models.common.Extension;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class avg {
    public static avf a(List<Extension> list) {
        avf.a aVar = new avf.a();
        for (Extension extension : list) {
            String type = extension.getType();
            String value = extension.getValue();
            if ("PageID".equals(type)) {
                aVar.a(value);
            } else if ("SessionID".equals(type)) {
                aVar.b(value);
            }
        }
        return new avf(aVar, (byte) 0);
    }
}
