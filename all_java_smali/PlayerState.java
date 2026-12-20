package com.iab.omid.library.adcolony.adsession.media;

import com.yandex.mobile.ads.video.tracking.Tracker;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public enum PlayerState {
    MINIMIZED("minimized"),
    COLLAPSED("collapsed"),
    NORMAL("normal"),
    EXPANDED("expanded"),
    FULLSCREEN(Tracker.Events.CREATIVE_FULLSCREEN);

    private final String a;

    PlayerState(String str) {
        this.a = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.a;
    }
}
