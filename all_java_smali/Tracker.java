package com.yandex.mobile.ads.video.tracking;

import android.content.Context;
import com.yandex.mobile.ads.impl.atc;
import com.yandex.mobile.ads.video.VideoAdError;
import com.yandex.mobile.ads.video.models.ad.Creative;
import com.yandex.mobile.ads.video.models.ad.VideoAd;
import com.yandex.mobile.ads.video.models.vmap.AdBreak;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Tracker {
    private final Context a;
    private ErrorListener b;

    public interface ErrorListener {
        void onTrackingError(VideoAdError videoAdError);
    }

    public static class Events {
        public static final String AD_BREAK_END = "breakEnd";
        public static final String AD_BREAK_ERROR = "error";
        public static final String AD_BREAK_START = "breakStart";
        public static final String AD_IMPRESSION = "impression";
        public static final String CREATIVE_CLICK_TRACKING = "clickTracking";
        public static final String CREATIVE_CLOSE = "close";
        public static final String CREATIVE_COLLAPSE = "collapse";
        public static final String CREATIVE_COMPLETE = "complete";
        public static final String CREATIVE_EXPAND = "expand";
        public static final String CREATIVE_FIRST_QUARTILE = "firstQuartile";
        public static final String CREATIVE_FULLSCREEN = "fullscreen";
        public static final String CREATIVE_MIDPOINT = "midpoint";
        public static final String CREATIVE_MUTE = "mute";
        public static final String CREATIVE_PAUSE = "pause";
        public static final String CREATIVE_RESUME = "resume";
        public static final String CREATIVE_SKIP = "skip";
        public static final String CREATIVE_START = "start";
        public static final String CREATIVE_THIRD_QUARTILE = "thirdQuartile";
        public static final String CREATIVE_UNMUTE = "unmute";
        public static final String CREATIVE_VIEW = "creativeView";
    }

    public Tracker(Context context) {
        this.a = context.getApplicationContext();
    }

    public void trackAdBreakEvent(AdBreak adBreak, String str) {
        a(str, adBreak.getTrackingEvents());
    }

    public void trackAdEvent(VideoAd videoAd, String str) {
        a(str, videoAd.getTrackingEvents());
    }

    public void trackCreativeEvent(Creative creative, String str) {
        a(str, creative.getTrackingEvents());
    }

    private void a(String str, Map<String, List<String>> map) {
        List<String> list = map.get(str);
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                atc.a(this.a).a(it.next(), this.b);
            }
        } else {
            ErrorListener errorListener = this.b;
            if (errorListener != null) {
                errorListener.onTrackingError(VideoAdError.createInternalError(String.format("For %s there are no events.", str)));
            }
        }
    }

    public void setErrorListener(ErrorListener errorListener) {
        this.b = errorListener;
    }
}
