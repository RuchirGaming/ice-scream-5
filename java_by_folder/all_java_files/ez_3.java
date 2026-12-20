package com.inmobi.media;

import android.graphics.Color;
import android.text.TextUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import com.google.android.exoplayer2.util.MimeTypes;
import com.inmobi.commons.utils.json.Constructor;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: AdConfig.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ez extends fa {
    private static final String ALLOWED_CONTENT_TYPE = "allowedContentType";
    private static final String DEFAULT_AD_SERVER_URL = "https://ads.inmobi.com/sdk";
    private static final boolean DEFAULT_CCT_ENABLED = true;
    private static final int DEFAULT_FETCH_TIMEOUT = 60;
    private static final int DEFAULT_MAX_POOL_SIZE = 10;
    private static final int DEFAULT_MINIMUM_REFRESH_INTERVAL = 20;
    private static final int DEFAULT_REFRESH_INTERVAL = 60;
    private static final String TAG = ez.class.getSimpleName();
    public a assetCache;
    private Map<String, c> cache;
    public boolean cctEnabled;
    public int defaultRefreshInterval;
    public int fetchTimeout;
    public d imai;
    public int maxPoolSize;
    public int minimumRefreshInterval;
    public e mraid;
    public g rendering;
    public io timeouts;
    public String url;
    public i vastVideo;
    public k viewability;

    /* JADX INFO: compiled from: AdConfig.java */
    public static final class a {
        public int maxRetries = 3;
        public int retryInterval = 1;
        int maxCachedAssets = 10;
        public long maxCacheSize = 104857600;
        public long timeToLive = 259200;
    }

    /* JADX INFO: compiled from: AdConfig.java */
    public static final class b {
        public boolean bitrate_mandatory = false;
        public int headerTimeout = 2000;
    }

    /* JADX INFO: compiled from: AdConfig.java */
    public static final class d {
        public int maxRetries = 3;
        public int pingInterval = 60;
        public int pingTimeout = 120;
        public int maxDbEvents = TJAdUnitConstants.DEFAULT_VOLUME_CHECK_INTERVAL;
        public int maxEventBatch = 10;
        public long pingCacheExpiry = 10800;
    }

    /* JADX INFO: compiled from: AdConfig.java */
    public static final class e {
        public long expiry = 432000;
        public int maxRetries = 3;
        public int retryInterval = 60;
        public String url = "https://i.l.inmobicdn.net/sdk/sdk/500/android/mraid.js";
    }

    /* JADX INFO: compiled from: AdConfig.java */
    public static final class f {
        public long expiry = 432000;
        public int maxRetries = 3;
        public int retryInterval = 60;
        public String partnerKey = "Inmobi";
        public String url = "https://i.l.inmobicdn.net/sdk/sdk/OMID/omsdk-v1.js";
        public boolean omidEnabled = true;
        public long webViewRetainTime = 1000;
    }

    /* JADX INFO: compiled from: AdConfig.java */
    public static final class h {
        long maxSaveSize = CacheDataSink.DEFAULT_FRAGMENT_SIZE;
        List<String> allowedContentType = new ArrayList(Collections.singletonList(MimeTypes.VIDEO_MP4));
    }

    /* JADX INFO: compiled from: AdConfig.java */
    public static final class j {
        public int impressionMinPercentageViewed = 50;
        public int impressionMinTimeViewed = 2000;
        public int videoMinPercentagePlay = 50;
    }

    /* JADX INFO: compiled from: AdConfig.java */
    public static final class k {
        static final int MIN_IMPRESSION_POLL_INTERVAL_MILLIS = 50;
        static final int MIN_VISIBILITY_THROTTLE_INTERVAL_MILLIS = 50;
        public int impressionMinPercentageViewed = 50;
        public int impressionMinTimeViewed = 1000;
        public int visibilityThrottleMillis = 100;
        public int impressionPollIntervalMillis = 250;
        public int displayMinPercentageAnimate = 67;
        public j video = new j();
        public l web = new l();
        public f omidConfig = new f();
        public boolean moatEnabled = true;
    }

    /* JADX INFO: compiled from: AdConfig.java */
    public static final class l {
        public int impressionMinPercentageViewed = 50;
        public int impressionPollIntervalMillis = 1000;
    }

    @Override // com.inmobi.media.fa
    public final String b() {
        return "ads";
    }

    public static hq<ez> a() {
        return new hq().a(new hv("cache", ez.class), (hu) new ht(new Constructor<Map<String, c>>() { // from class: com.inmobi.media.ez.3
            @Override // com.inmobi.commons.utils.json.Constructor
            public final /* synthetic */ Map<String, c> construct() {
                return new HashMap();
            }
        }, c.class)).a(new hv(ALLOWED_CONTENT_TYPE, h.class), (hu) new hs(new Constructor<List<String>>() { // from class: com.inmobi.media.ez.2
            @Override // com.inmobi.commons.utils.json.Constructor
            public final /* synthetic */ List<String> construct() {
                return new ArrayList();
            }
        }, String.class)).a(new hv(ALLOWED_CONTENT_TYPE, i.class), (hu) new hs(new Constructor<List<String>>() { // from class: com.inmobi.media.ez.1
            @Override // com.inmobi.commons.utils.json.Constructor
            public final /* synthetic */ List<String> construct() {
                return new ArrayList();
            }
        }, String.class));
    }

    ez(String str) {
        super(str);
        this.maxPoolSize = 10;
        this.url = DEFAULT_AD_SERVER_URL;
        this.minimumRefreshInterval = 20;
        this.defaultRefreshInterval = 60;
        this.fetchTimeout = 60;
        this.cctEnabled = true;
        this.timeouts = io.a();
        this.imai = new d();
        this.rendering = new g();
        this.mraid = new e();
        this.viewability = new k();
        this.vastVideo = new i();
        this.assetCache = new a();
        HashMap map = new HashMap();
        this.cache = map;
        map.put(TtmlNode.RUBY_BASE, new c());
        this.cache.put("banner", new c());
        this.cache.put("int", new c());
        this.cache.put(TapjoyConstants.TJC_PLUGIN_NATIVE, new c());
    }

    @Override // com.inmobi.media.fa
    public final JSONObject c() {
        return a().a(this);
    }

    /* JADX WARN: Code duplicated, block: B:150:0x0219  */
    @Override // com.inmobi.media.fa
    public final boolean d() {
        int i2;
        int i3;
        boolean z;
        boolean z2;
        if (this.maxPoolSize <= 0) {
            return false;
        }
        this.timeouts.j();
        if ((this.url.startsWith("http://") || this.url.startsWith("https://")) && (i2 = this.minimumRefreshInterval) >= 0 && (i3 = this.defaultRefreshInterval) >= 0 && i2 <= i3 && this.fetchTimeout > 0) {
            Iterator<Map.Entry<String, c>> it = this.cache.entrySet().iterator();
            do {
                z = true;
                if (it.hasNext()) {
                    if (it.next().getValue().timeToLive < 0) {
                        z = false;
                    }
                } else if (this.imai.maxDbEvents >= 0 && this.imai.maxEventBatch >= 0 && this.imai.maxRetries >= 0 && this.imai.pingInterval >= 0 && this.imai.pingTimeout > 0 && this.imai.pingCacheExpiry > 0 && this.mraid.expiry >= 0 && this.mraid.retryInterval >= 0 && this.mraid.maxRetries >= 0 && ((this.mraid.url.startsWith("http://") || this.mraid.url.startsWith("https://")) && this.timeouts.h() >= 0 && this.timeouts.b() >= 0 && this.timeouts.c() >= 0 && this.timeouts.d() >= 0 && this.timeouts.e() >= 0 && this.timeouts.f() >= 0 && this.timeouts.g() >= 0 && this.timeouts.i() >= 0 && this.rendering.picHeight >= 0 && this.rendering.picWidth >= 0 && this.rendering.picQuality >= 0 && this.rendering.maxVibrationDuration >= 0 && this.rendering.maxVibrationPatternLength >= 0 && this.rendering.savecontent.maxSaveSize >= 0 && this.rendering.webviewBackground != null && this.rendering.webviewBackground.trim().length() != 0 && this.rendering.delayedRedirection > 0 && this.rendering.userTouchResetTime >= 0)) {
                    try {
                        Color.parseColor(this.rendering.webviewBackground);
                        if (this.mraid.maxRetries >= 0 && this.mraid.retryInterval >= 0 && this.mraid.url != null && this.mraid.url.trim().length() != 0) {
                            if (this.viewability.impressionMinPercentageViewed <= 0 || this.viewability.impressionMinPercentageViewed > 100 || this.viewability.impressionMinTimeViewed < 0 || this.viewability.displayMinPercentageAnimate <= 0 || this.viewability.displayMinPercentageAnimate > 100 || this.viewability.video.impressionMinPercentageViewed <= 0 || this.viewability.video.impressionMinPercentageViewed > 100 || this.viewability.web.impressionMinPercentageViewed <= 0 || this.viewability.web.impressionMinPercentageViewed > 100 || this.viewability.web.impressionPollIntervalMillis <= 0 || this.viewability.video.impressionMinTimeViewed < 0 || this.viewability.video.videoMinPercentagePlay <= 0 || this.viewability.video.videoMinPercentagePlay > 100 || this.viewability.visibilityThrottleMillis < 50 || this.viewability.visibilityThrottleMillis * 5 > this.viewability.impressionMinTimeViewed || this.viewability.impressionPollIntervalMillis < 50 || this.viewability.impressionPollIntervalMillis * 4 > this.viewability.impressionMinTimeViewed) {
                                z2 = true;
                            } else {
                                f fVar = this.viewability.omidConfig;
                                if (fVar == null || fVar.maxRetries < 0 || fVar.retryInterval < 0 || fVar.url == null || fVar.url.trim().length() == 0 || TextUtils.isEmpty(fVar.partnerKey)) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            }
                            if (!z2 && this.vastVideo.optimalVastVideoSize <= 31457280 && this.vastVideo.optimalVastVideoSize > 0 && this.vastVideo.maxWrapperLimit >= 0 && this.vastVideo.vastMaxAssetSize > 0 && this.vastVideo.vastMaxAssetSize <= 31457280 && this.assetCache.retryInterval >= 0 && this.assetCache.maxCachedAssets <= 20 && this.assetCache.maxCachedAssets >= 0 && this.assetCache.timeToLive >= 0 && this.assetCache.maxCacheSize >= 0 && this.assetCache.maxRetries >= 0) {
                                return true;
                            }
                        }
                    } catch (IllegalArgumentException unused) {
                    }
                }
            } while (z);
            return false;
        }
        return false;
    }

    public final c a(String str) {
        c cVar = this.cache.get(str);
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = this.cache.get(TtmlNode.RUBY_BASE);
        return cVar2 == null ? new c() : cVar2;
    }

    /* JADX INFO: compiled from: AdConfig.java */
    public static final class c {
        public long timeToLive = 3300;

        c() {
        }
    }

    /* JADX INFO: compiled from: AdConfig.java */
    public static final class g {
        static final short DEFAULT_NETWORK_LOAD_LIMIT = 50;
        public static final int DEFAULT_TOUCH_RESET_TIME = 4;
        public static final byte NETWORK_LOAD_LIMIT_DISABLED = -1;
        int picWidth = 320;
        int picHeight = 480;
        int picQuality = 100;
        String webviewBackground = "#00000000";
        public boolean autoRedirectionEnforcement = true;
        long userTouchResetTime = 4;
        int maxVibrationDuration = 5;
        int maxVibrationPatternLength = 20;
        long delayedRedirection = 5;
        h savecontent = new h();
        public boolean shouldRenderPopup = false;
        public boolean enablePubMuteControl = false;
        public int bannerNetworkLoadsLimit = 50;
        public int otherNetworkLoadsLimit = -1;

        public final long b() {
            return this.userTouchResetTime * 1000;
        }

        public final int a() {
            try {
                return Color.parseColor(this.webviewBackground);
            } catch (IllegalArgumentException unused) {
                String unused2 = ez.TAG;
                return Color.parseColor("#00000000");
            }
        }
    }

    /* JADX INFO: compiled from: AdConfig.java */
    public static final class i {
        public int maxWrapperLimit = 3;
        public long optimalVastVideoSize = 3145728;
        public long vastMaxAssetSize = 31457280;
        public b bitRate = new b();
        public List<String> allowedContentType = new ArrayList(Arrays.asList(MimeTypes.VIDEO_MP4, MimeTypes.IMAGE_JPEG, "image/jpg", "image/gif", "image/png"));
    }
}
