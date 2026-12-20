package com.inmobi.media;

import com.iab.omid.library.inmobi.adsession.AdEvents;
import com.iab.omid.library.inmobi.adsession.AdSession;
import com.iab.omid.library.inmobi.adsession.video.VideoEvents;

/* JADX INFO: compiled from: AdEventHandler.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class dt {
    VideoEvents a;
    private AdEvents b;

    public dt(AdSession adSession, String str) {
        if (((str.hashCode() == -1191784049 && str.equals("native_video_ad")) ? (byte) 0 : (byte) -1) == 0) {
            this.a = VideoEvents.createVideoEvents(adSession);
        }
        this.b = AdEvents.createAdEvents(adSession);
    }

    public final void a() {
        AdEvents adEvents = this.b;
        if (adEvents == null) {
            return;
        }
        adEvents.impressionOccurred();
    }
}
