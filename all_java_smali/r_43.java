package com.fyber.inneractive.sdk.g.a;

import com.tapjoy.TJAdUnitConstants;
import com.yandex.mobile.ads.video.tracking.Tracker;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public enum r {
    EVENT_FINAL_RETURN("finalReturn"),
    EVENT_IMPRESSION("impression"),
    EVENT_START("start"),
    EVENT_FIRSTQ("firstQuartile"),
    EVENT_MID("midpoint"),
    EVENT_THIRDQ("thirdQuartile"),
    EVENT_COMPLETE("complete"),
    EVENT_MUTE("mute"),
    EVENT_UNMUTE("unmute"),
    EVENT_PAUSE(Tracker.Events.CREATIVE_PAUSE),
    EVENT_RESUME(Tracker.Events.CREATIVE_RESUME),
    EVENT_FULLSCREEN(Tracker.Events.CREATIVE_FULLSCREEN),
    EVENT_EXIT_FULLSCREEN("exitFullscreen"),
    EVENT_CREATIVE_VIEW(Tracker.Events.CREATIVE_VIEW),
    EVENT_CLICK(TJAdUnitConstants.String.CLICK),
    EVENT_ERROR("error"),
    EVENT_REWIND("rewind"),
    EVENT_CLOSE("close"),
    EVENT_EXPAND(Tracker.Events.CREATIVE_EXPAND),
    EVENT_COLLAPSE(Tracker.Events.CREATIVE_COLLAPSE),
    EVENT_CLOSE_LINEAR("closeLinear"),
    UNKNOWN("UnkownEvent");

    private static final Map<String, r> x = new HashMap();
    public final String w;

    static {
        for (r rVar : values()) {
            x.put(rVar.w, rVar);
        }
    }

    r(String str) {
        this.w = str;
    }

    public static r a(String str) {
        return x.containsKey(str) ? x.get(str) : UNKNOWN;
    }
}
