package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import com.yandex.mobile.ads.video.models.ad.Creative;
import com.yandex.mobile.ads.video.models.ad.Icon;
import com.yandex.mobile.ads.video.models.ad.MediaFile;
import com.yandex.mobile.ads.video.models.ad.SkipOffset;
import com.yandex.mobile.ads.video.tracking.Tracker;
import java.io.IOException;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class aum {
    private final aue a = new aue();
    private final aua d = new aua();
    private final aty<Icon> f = new aty<>(new auk(), "Icons", "Icon");
    private final aty<MediaFile> e = new aty<>(new aun(), "MediaFiles", "MediaFile");
    private final aty<com.yandex.mobile.ads.video.models.common.b> g = new aty<>(new aud(), "TrackingEvents", "Tracking");
    private final aut b = new aut();
    private final aui c = new aui();

    aum() {
    }

    final void a(XmlPullParser xmlPullParser, Creative.a aVar) throws XmlPullParserException, IOException {
        aue.a(xmlPullParser, "Linear");
        String attributeValue = xmlPullParser.getAttributeValue(null, "skipoffset");
        aVar.a(TextUtils.isEmpty(attributeValue) ? null : new SkipOffset.a(attributeValue).a());
        while (aue.b(xmlPullParser)) {
            if (aue.a(xmlPullParser)) {
                String name = xmlPullParser.getName();
                if (!"Duration".equals(name)) {
                    if (!"TrackingEvents".equals(name)) {
                        if ("MediaFiles".equals(name)) {
                            aVar.a(this.e.a(xmlPullParser));
                        } else if ("VideoClicks".equals(name)) {
                            com.yandex.mobile.ads.video.models.ad.d dVarB = aut.b(xmlPullParser);
                            aVar.b(dVarB.a());
                            Iterator<String> it = dVarB.b().iterator();
                            while (it.hasNext()) {
                                aVar.a(Tracker.Events.CREATIVE_CLICK_TRACKING, it.next());
                            }
                        } else if ("Icons".equals(name)) {
                            aVar.b(this.f.a(xmlPullParser));
                        } else {
                            aue.d(xmlPullParser);
                        }
                    } else {
                        for (com.yandex.mobile.ads.video.models.common.b bVar : this.g.a(xmlPullParser)) {
                            aVar.a(bVar.a(), bVar.b());
                        }
                    }
                } else {
                    aue.a(xmlPullParser, "Duration");
                    Long lA = asy.a(aue.c(xmlPullParser));
                    aVar.a(lA != null ? lA.intValue() : 0);
                }
            }
        }
    }
}
