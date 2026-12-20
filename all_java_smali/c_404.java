package com.inmobi.media;

import android.os.Handler;
import android.os.Message;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.controllers.PublisherCallbacks;

/* JADX INFO: compiled from: BannerRefreshHandler.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class c extends Handler {
    private static final String a = c.class.getSimpleName();
    private InMobiBanner b;

    public c(InMobiBanner inMobiBanner) {
        this.b = inMobiBanner;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message.what == 1) {
            InMobiBanner inMobiBanner = this.b;
            inMobiBanner.a((PublisherCallbacks) inMobiBanner.e, true);
        } else {
            int i = message.what;
        }
    }
}
