package com.vungle.warren.model;

import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.webkit.URLUtil;
import com.google.common.base.Ascii;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.tapjoy.TJAdUnitConstants;
import com.vungle.warren.AdConfig;
import com.vungle.warren.analytics.AnalyticsEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import okhttp3.HttpUrl;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Advertisement {
    public static final int DONE = 3;
    public static final int ERROR = 4;
    private static final String FILE_SCHEME = "file://";
    public static final String KEY_POSTROLL = "postroll";
    public static final String KEY_TEMPLATE = "template";
    public static final String KEY_VIDEO = "video";
    public static final int LANDSCAPE = 1;
    public static final int NEW = 0;
    public static final int PORTRAIT = 0;
    public static final int READY = 1;
    static final String START_MUTED = "START_MUTED";
    private static final String TAG = "Advertisement";
    public static final int TYPE_VUNGLE_LOCAL = 0;
    public static final int TYPE_VUNGLE_MRAID = 1;
    private static final String UNKNOWN = "unknown";
    public static final int VIEWING = 2;
    AdConfig adConfig;
    String adMarketId;
    public long adRequestStartTime;
    String adToken;
    int adType;
    String appID;
    public long assetDownloadDuration;
    public long assetDownloadStartTime;
    String bidToken;
    Map<String, Pair<String, String>> cacheableAssets;
    String campaign;
    List<Checkpoint> checkpoints;
    String[] clickUrls;
    String[] closeUrls;
    int countdown;
    boolean ctaClickArea;
    String ctaDestinationUrl;
    boolean ctaOverlayEnabled;
    String ctaUrl;
    int delay;
    boolean enableOm;
    long expireTime;
    String identifier;
    String md5;
    Map<String, String> mraidFiles;
    String[] muteUrls;
    String omExtraVast;
    String placementId;
    String[] postRollClickUrls;
    String[] postRollViewUrls;
    String postrollBundleUrl;
    boolean requiresNonMarketInstall;
    int retryCount;
    int showCloseDelay;
    int showCloseIncentivized;
    int state;
    String templateId;
    Map<String, String> templateSettings;
    String templateType;
    String templateUrl;
    long ttDownload;
    String[] unmuteUrls;
    String[] videoClickUrls;
    int videoHeight;
    String videoIdentifier;
    String videoUrl;
    int videoWidth;

    /* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
    public @interface AdType {
    }

    /* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
    public @interface CacheKey {
    }

    /* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
    public @interface Orientation {
    }

    /* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
    public @interface State {
    }

    Advertisement() {
        this.ctaClickArea = true;
        this.mraidFiles = new HashMap();
        this.cacheableAssets = new HashMap();
        this.state = 0;
    }

    public long getTtDownload() {
        return this.ttDownload;
    }

    public String getPlacementId() {
        return this.placementId;
    }

    public void setPlacementId(String str) {
        this.placementId = str;
    }

    public void setAssetDownloadStartTime(long j) {
        this.assetDownloadStartTime = j;
    }

    public void setFinishedDownloadingTime(long j) {
        this.assetDownloadDuration = j - this.assetDownloadStartTime;
        this.ttDownload = j - this.adRequestStartTime;
    }

    public void setAdRequestStartTime(long j) {
        this.adRequestStartTime = j;
    }

    public long getAssetDownloadDuration() {
        return this.assetDownloadDuration;
    }

    public boolean isCtaOverlayEnabled() {
        return this.ctaOverlayEnabled;
    }

    public boolean getCtaClickArea() {
        return this.ctaClickArea;
    }

    public boolean isRequiresNonMarketInstall() {
        return this.requiresNonMarketInstall;
    }

    public Advertisement(JsonObject jsonObject) throws IllegalArgumentException {
        String asString;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        this.ctaClickArea = true;
        this.mraidFiles = new HashMap();
        this.cacheableAssets = new HashMap();
        this.state = 0;
        if (!JsonUtil.hasNonNull(jsonObject, "ad_markup")) {
            throw new IllegalArgumentException("JSON does not contain ad markup!");
        }
        JsonObject asJsonObject = jsonObject.getAsJsonObject("ad_markup");
        if (JsonUtil.hasNonNull(asJsonObject, "adType")) {
            String asString2 = asJsonObject.get("adType").getAsString();
            byte b = -1;
            int iHashCode = asString2.hashCode();
            if (iHashCode != -1852456483) {
                if (iHashCode == -1851445271 && asString2.equals("vungle_mraid")) {
                    b = 1;
                }
            } else if (asString2.equals("vungle_local")) {
                b = 0;
            }
            if (b == 0) {
                this.adType = 0;
                this.postrollBundleUrl = JsonUtil.hasNonNull(asJsonObject, "postBundle") ? asJsonObject.get("postBundle").getAsString() : "";
                asString = JsonUtil.hasNonNull(asJsonObject, "url") ? asJsonObject.get("url").getAsString() : "";
                this.templateSettings = new HashMap();
                this.templateUrl = "";
                this.templateId = "";
                this.templateType = "";
            } else if (b == 1) {
                this.adType = 1;
                this.postrollBundleUrl = "";
                if (JsonUtil.hasNonNull(asJsonObject, "templateSettings")) {
                    this.templateSettings = new HashMap();
                    JsonObject asJsonObject2 = asJsonObject.getAsJsonObject("templateSettings");
                    if (JsonUtil.hasNonNull(asJsonObject2, "normal_replacements")) {
                        for (Map.Entry<String, JsonElement> entry : asJsonObject2.getAsJsonObject("normal_replacements").entrySet()) {
                            if (!TextUtils.isEmpty(entry.getKey())) {
                                this.templateSettings.put(entry.getKey(), (entry.getValue() == null || entry.getValue().isJsonNull()) ? null : entry.getValue().getAsString());
                            }
                        }
                    }
                    if (JsonUtil.hasNonNull(asJsonObject2, "cacheable_replacements")) {
                        asString = "";
                        for (Map.Entry<String, JsonElement> entry2 : asJsonObject2.getAsJsonObject("cacheable_replacements").entrySet()) {
                            if (!TextUtils.isEmpty(entry2.getKey()) && entry2.getValue() != null && JsonUtil.hasNonNull(entry2.getValue(), "url") && JsonUtil.hasNonNull(entry2.getValue(), "extension")) {
                                String asString3 = entry2.getValue().getAsJsonObject().get("url").getAsString();
                                this.cacheableAssets.put(entry2.getKey(), new Pair<>(asString3, entry2.getValue().getAsJsonObject().get("extension").getAsString()));
                                if (entry2.getKey().equalsIgnoreCase("MAIN_VIDEO")) {
                                    asString = asString3;
                                }
                            }
                        }
                    } else {
                        asString = "";
                    }
                    if (JsonUtil.hasNonNull(asJsonObject, "templateId")) {
                        this.templateId = asJsonObject.get("templateId").getAsString();
                        if (JsonUtil.hasNonNull(asJsonObject, "template_type")) {
                            this.templateType = asJsonObject.get("template_type").getAsString();
                            if (JsonUtil.hasNonNull(asJsonObject, "templateURL")) {
                                this.templateUrl = asJsonObject.get("templateURL").getAsString();
                            } else {
                                throw new IllegalArgumentException("Template URL missing!");
                            }
                        } else {
                            throw new IllegalArgumentException("Template Type missing!");
                        }
                    } else {
                        throw new IllegalArgumentException("Missing templateID!");
                    }
                } else {
                    throw new IllegalArgumentException("Missing template adConfig!");
                }
            } else {
                throw new IllegalArgumentException("Unknown Ad Type " + asString2 + "! Please add this ad type");
            }
            if (!TextUtils.isEmpty(asString)) {
                this.videoUrl = asString;
            } else {
                this.videoUrl = "";
            }
            if (JsonUtil.hasNonNull(asJsonObject, "id")) {
                this.identifier = asJsonObject.get("id").getAsString();
                if (JsonUtil.hasNonNull(asJsonObject, "campaign")) {
                    this.campaign = asJsonObject.get("campaign").getAsString();
                    if (JsonUtil.hasNonNull(asJsonObject, "app_id")) {
                        this.appID = asJsonObject.get("app_id").getAsString();
                        if (JsonUtil.hasNonNull(asJsonObject, "expiry") && !asJsonObject.get("expiry").isJsonNull()) {
                            long asLong = asJsonObject.get("expiry").getAsLong();
                            if (asLong > 0) {
                                this.expireTime = asLong;
                            } else {
                                this.expireTime = System.currentTimeMillis() / 1000;
                            }
                        } else {
                            this.expireTime = System.currentTimeMillis() / 1000;
                        }
                        if (JsonUtil.hasNonNull(asJsonObject, "tpat")) {
                            JsonObject asJsonObject3 = asJsonObject.getAsJsonObject("tpat");
                            this.checkpoints = new ArrayList(5);
                            int i = this.adType;
                            if (i != 0) {
                                if (i != 1) {
                                    throw new IllegalArgumentException("Unknown Ad Type!");
                                }
                                for (int i2 = 0; i2 < 5; i2++) {
                                    int i3 = i2 * 25;
                                    String str6 = String.format(Locale.ENGLISH, "checkpoint.%d", Integer.valueOf(i3));
                                    this.checkpoints.add(i2, JsonUtil.hasNonNull(asJsonObject3, str6) ? new Checkpoint(asJsonObject3.getAsJsonArray(str6), (byte) i3) : null);
                                }
                            } else if (JsonUtil.hasNonNull(asJsonObject3, "play_percentage")) {
                                JsonArray asJsonArray = asJsonObject3.getAsJsonArray("play_percentage");
                                for (int i4 = 0; i4 < asJsonArray.size(); i4++) {
                                    if (asJsonArray.get(i4) != null) {
                                        this.checkpoints.add(new Checkpoint(asJsonArray.get(i4).getAsJsonObject()));
                                    }
                                }
                                Collections.sort(this.checkpoints);
                            }
                            if (JsonUtil.hasNonNull(asJsonObject3, "clickUrl")) {
                                JsonArray asJsonArray2 = asJsonObject3.getAsJsonArray("clickUrl");
                                this.clickUrls = new String[asJsonArray2.size()];
                                Iterator<JsonElement> it = asJsonArray2.iterator();
                                int i5 = 0;
                                while (it.hasNext()) {
                                    this.clickUrls[i5] = it.next().getAsString();
                                    i5++;
                                }
                            } else {
                                this.clickUrls = new String[0];
                            }
                            if (JsonUtil.hasNonNull(asJsonObject3, AnalyticsEvent.Ad.videoClick)) {
                                JsonArray asJsonArray3 = asJsonObject3.getAsJsonArray(AnalyticsEvent.Ad.videoClick);
                                this.videoClickUrls = new String[asJsonArray3.size()];
                                for (int i6 = 0; i6 < asJsonArray3.size(); i6++) {
                                    if (asJsonArray3.get(i6) == null || "null".equalsIgnoreCase(asJsonArray3.get(i6).toString())) {
                                        this.videoClickUrls[i6] = "";
                                    } else {
                                        this.videoClickUrls[i6] = asJsonArray3.get(i6).getAsString();
                                    }
                                }
                            } else {
                                this.videoClickUrls = new String[0];
                            }
                            int i7 = this.adType;
                            if (i7 == 0) {
                                str = "mute";
                                str2 = "unmute";
                                str3 = AnalyticsEvent.Ad.videoClose;
                                str4 = AnalyticsEvent.Ad.postrollClick;
                                str5 = AnalyticsEvent.Ad.postrollView;
                            } else {
                                if (i7 != 1) {
                                    throw new IllegalArgumentException("Unknown AdType!");
                                }
                                str = "video.mute";
                                str2 = "video.unmute";
                                str3 = "video.close";
                                str4 = "postroll.click";
                                str5 = "postroll.view";
                            }
                            if (JsonUtil.hasNonNull(asJsonObject3, str)) {
                                JsonArray asJsonArray4 = asJsonObject3.getAsJsonArray(str);
                                this.muteUrls = new String[asJsonArray4.size()];
                                for (int i8 = 0; i8 < asJsonArray4.size(); i8++) {
                                    if (asJsonArray4.get(i8) == null || "null".equalsIgnoreCase(asJsonArray4.get(i8).toString())) {
                                        this.muteUrls[i8] = "";
                                    } else {
                                        this.muteUrls[i8] = asJsonArray4.get(i8).getAsString();
                                    }
                                }
                            } else {
                                this.muteUrls = new String[0];
                            }
                            if (JsonUtil.hasNonNull(asJsonObject3, str2)) {
                                JsonArray asJsonArray5 = asJsonObject3.getAsJsonArray(str2);
                                this.unmuteUrls = new String[asJsonArray5.size()];
                                for (int i9 = 0; i9 < asJsonArray5.size(); i9++) {
                                    if (asJsonArray5.get(i9) == null || "null".equalsIgnoreCase(asJsonArray5.get(i9).toString())) {
                                        this.unmuteUrls[i9] = "";
                                    } else {
                                        this.unmuteUrls[i9] = asJsonArray5.get(i9).getAsString();
                                    }
                                }
                            } else {
                                this.unmuteUrls = new String[0];
                            }
                            if (JsonUtil.hasNonNull(asJsonObject3, str3)) {
                                JsonArray asJsonArray6 = asJsonObject3.getAsJsonArray(str3);
                                this.closeUrls = new String[asJsonArray6.size()];
                                for (int i10 = 0; i10 < asJsonArray6.size(); i10++) {
                                    if (asJsonArray6.get(i10) == null || "null".equalsIgnoreCase(asJsonArray6.get(i10).toString())) {
                                        this.closeUrls[i10] = "";
                                    } else {
                                        this.closeUrls[i10] = asJsonArray6.get(i10).getAsString();
                                    }
                                }
                            } else {
                                this.closeUrls = new String[0];
                            }
                            if (JsonUtil.hasNonNull(asJsonObject3, str4)) {
                                JsonArray asJsonArray7 = asJsonObject3.getAsJsonArray(str4);
                                this.postRollClickUrls = new String[asJsonArray7.size()];
                                for (int i11 = 0; i11 < asJsonArray7.size(); i11++) {
                                    if (asJsonArray7.get(i11) == null || "null".equalsIgnoreCase(asJsonArray7.get(i11).toString())) {
                                        this.postRollClickUrls[i11] = "";
                                    } else {
                                        this.postRollClickUrls[i11] = asJsonArray7.get(i11).getAsString();
                                    }
                                }
                            } else {
                                this.postRollClickUrls = new String[0];
                            }
                            if (JsonUtil.hasNonNull(asJsonObject3, str5)) {
                                JsonArray asJsonArray8 = asJsonObject3.getAsJsonArray(str5);
                                this.postRollViewUrls = new String[asJsonArray8.size()];
                                for (int i12 = 0; i12 < asJsonArray8.size(); i12++) {
                                    if (asJsonArray8.get(i12) == null || "null".equalsIgnoreCase(asJsonArray8.get(i12).toString())) {
                                        this.postRollViewUrls[i12] = "";
                                    } else {
                                        this.postRollViewUrls[i12] = asJsonArray8.get(i12).getAsString();
                                    }
                                }
                            } else {
                                this.postRollViewUrls = new String[0];
                            }
                        } else {
                            this.checkpoints = new ArrayList();
                            this.muteUrls = new String[0];
                            this.closeUrls = new String[0];
                            this.unmuteUrls = new String[0];
                            this.postRollViewUrls = new String[0];
                            this.postRollClickUrls = new String[0];
                            this.clickUrls = new String[0];
                            this.videoClickUrls = new String[0];
                        }
                        if (JsonUtil.hasNonNull(asJsonObject, AdvertisementDBAdapter.AdvertisementColumns.COLUMN_DELAY)) {
                            this.delay = asJsonObject.get(AdvertisementDBAdapter.AdvertisementColumns.COLUMN_DELAY).getAsInt();
                        } else {
                            this.delay = 0;
                        }
                        if (JsonUtil.hasNonNull(asJsonObject, "showClose")) {
                            this.showCloseDelay = asJsonObject.get("showClose").getAsInt();
                        } else {
                            this.showCloseDelay = 0;
                        }
                        if (JsonUtil.hasNonNull(asJsonObject, "showCloseIncentivized")) {
                            this.showCloseIncentivized = asJsonObject.get("showCloseIncentivized").getAsInt();
                        } else {
                            this.showCloseIncentivized = 0;
                        }
                        if (JsonUtil.hasNonNull(asJsonObject, AdvertisementDBAdapter.AdvertisementColumns.COLUMN_COUNTDOWN)) {
                            this.countdown = asJsonObject.get(AdvertisementDBAdapter.AdvertisementColumns.COLUMN_COUNTDOWN).getAsInt();
                        } else {
                            this.countdown = 0;
                        }
                        if (JsonUtil.hasNonNull(asJsonObject, TJAdUnitConstants.String.VIDEO_WIDTH)) {
                            this.videoWidth = asJsonObject.get(TJAdUnitConstants.String.VIDEO_WIDTH).getAsInt();
                            if (JsonUtil.hasNonNull(asJsonObject, TJAdUnitConstants.String.VIDEO_HEIGHT)) {
                                this.videoHeight = asJsonObject.get(TJAdUnitConstants.String.VIDEO_HEIGHT).getAsInt();
                                if (JsonUtil.hasNonNull(asJsonObject, AdvertisementDBAdapter.AdvertisementColumns.COLUMN_MD5)) {
                                    this.md5 = asJsonObject.get(AdvertisementDBAdapter.AdvertisementColumns.COLUMN_MD5).getAsString();
                                } else {
                                    this.md5 = "";
                                }
                                if (JsonUtil.hasNonNull(asJsonObject, "cta_overlay")) {
                                    JsonObject asJsonObject4 = asJsonObject.getAsJsonObject("cta_overlay");
                                    if (JsonUtil.hasNonNull(asJsonObject4, "enabled")) {
                                        this.ctaOverlayEnabled = asJsonObject4.get("enabled").getAsBoolean();
                                    } else {
                                        this.ctaOverlayEnabled = false;
                                    }
                                    if (JsonUtil.hasNonNull(asJsonObject4, "click_area") && !asJsonObject4.get("click_area").getAsString().isEmpty() && asJsonObject4.get("click_area").getAsDouble() == 0.0d) {
                                        this.ctaClickArea = false;
                                    }
                                } else {
                                    this.ctaOverlayEnabled = false;
                                }
                                this.ctaDestinationUrl = JsonUtil.hasNonNull(asJsonObject, "callToActionDest") ? asJsonObject.get("callToActionDest").getAsString() : "";
                                this.ctaUrl = JsonUtil.hasNonNull(asJsonObject, "callToActionUrl") ? asJsonObject.get("callToActionUrl").getAsString() : "";
                                if (JsonUtil.hasNonNull(asJsonObject, "retryCount")) {
                                    this.retryCount = asJsonObject.get("retryCount").getAsInt();
                                } else {
                                    this.retryCount = 1;
                                }
                                if (JsonUtil.hasNonNull(asJsonObject, AdvertisementDBAdapter.AdvertisementColumns.COLUMN_AD_TOKEN)) {
                                    this.adToken = asJsonObject.get(AdvertisementDBAdapter.AdvertisementColumns.COLUMN_AD_TOKEN).getAsString();
                                    if (JsonUtil.hasNonNull(asJsonObject, "video_object_id")) {
                                        this.videoIdentifier = asJsonObject.get("video_object_id").getAsString();
                                    } else {
                                        this.videoIdentifier = "";
                                    }
                                    if (JsonUtil.hasNonNull(asJsonObject, "requires_sideloading")) {
                                        this.requiresNonMarketInstall = asJsonObject.get("requires_sideloading").getAsBoolean();
                                    } else {
                                        this.requiresNonMarketInstall = false;
                                    }
                                    if (JsonUtil.hasNonNull(asJsonObject, AdvertisementDBAdapter.AdvertisementColumns.COLUMN_AD_MARKET_ID)) {
                                        this.adMarketId = asJsonObject.get(AdvertisementDBAdapter.AdvertisementColumns.COLUMN_AD_MARKET_ID).getAsString();
                                    } else {
                                        this.adMarketId = "";
                                    }
                                    if (JsonUtil.hasNonNull(asJsonObject, AdvertisementDBAdapter.AdvertisementColumns.COLUMN_BID_TOKEN)) {
                                        this.bidToken = asJsonObject.get(AdvertisementDBAdapter.AdvertisementColumns.COLUMN_BID_TOKEN).getAsString();
                                    } else {
                                        this.bidToken = "";
                                    }
                                    JsonObject asObject = JsonUtil.getAsObject(JsonUtil.getAsObject(asJsonObject, "viewability"), "om");
                                    this.enableOm = JsonUtil.getAsBoolean(asObject, "is_enabled", false);
                                    this.omExtraVast = JsonUtil.getAsString(asObject, "extra_vast", null);
                                    this.adConfig = new AdConfig();
                                    return;
                                }
                                throw new IllegalArgumentException("AdToken missing!");
                            }
                            throw new IllegalArgumentException("Missing video height!");
                        }
                        throw new IllegalArgumentException("Missing video width!");
                    }
                    throw new IllegalArgumentException("Missing app Id, cannot process advertisement!");
                }
                throw new IllegalArgumentException("Missing campaign information, cannot process advertisement!");
            }
            throw new IllegalArgumentException("Missing identifier, cannot process advertisement!");
        }
        throw new IllegalArgumentException("Advertisement did not contain an adType!");
    }

    public int getAdType() {
        return this.adType;
    }

    public List<Checkpoint> getCheckpoints() {
        return this.checkpoints;
    }

    public void configure(AdConfig adConfig) {
        if (adConfig == null) {
            this.adConfig = new AdConfig();
        } else {
            this.adConfig = adConfig;
        }
    }

    public AdConfig getAdConfig() {
        return this.adConfig;
    }

    public int getOrientation() {
        return this.videoWidth > this.videoHeight ? 1 : 0;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Advertisement)) {
            return false;
        }
        Advertisement advertisement = (Advertisement) obj;
        if (advertisement.adType != this.adType || advertisement.delay != this.delay || advertisement.showCloseDelay != this.showCloseDelay || advertisement.showCloseIncentivized != this.showCloseIncentivized || advertisement.countdown != this.countdown || advertisement.videoWidth != this.videoWidth || advertisement.videoHeight != this.videoHeight || advertisement.ctaOverlayEnabled != this.ctaOverlayEnabled || advertisement.ctaClickArea != this.ctaClickArea || advertisement.retryCount != this.retryCount || advertisement.enableOm != this.enableOm || advertisement.requiresNonMarketInstall != this.requiresNonMarketInstall || advertisement.state != this.state || (str = advertisement.identifier) == null || (str2 = this.identifier) == null || !str.equals(str2) || !advertisement.campaign.equals(this.campaign) || !advertisement.videoUrl.equals(this.videoUrl) || !advertisement.md5.equals(this.md5) || !advertisement.postrollBundleUrl.equals(this.postrollBundleUrl) || !advertisement.ctaDestinationUrl.equals(this.ctaDestinationUrl) || !advertisement.ctaUrl.equals(this.ctaUrl) || !advertisement.adToken.equals(this.adToken) || !advertisement.videoIdentifier.equals(this.videoIdentifier)) {
            return false;
        }
        String str3 = advertisement.omExtraVast;
        if (str3 == null ? this.omExtraVast != null : !str3.equals(this.omExtraVast)) {
            return false;
        }
        if (!advertisement.adMarketId.equals(this.adMarketId) || !advertisement.bidToken.equals(this.bidToken) || advertisement.checkpoints.size() != this.checkpoints.size()) {
            return false;
        }
        for (int i = 0; i < this.checkpoints.size(); i++) {
            if (!advertisement.checkpoints.get(i).equals(this.checkpoints.get(i))) {
                return false;
            }
        }
        if (advertisement.muteUrls.length != this.muteUrls.length) {
            return false;
        }
        int i2 = 0;
        while (true) {
            String[] strArr = this.muteUrls;
            if (i2 < strArr.length) {
                if (!advertisement.muteUrls[i2].equals(strArr[i2])) {
                    return false;
                }
                i2++;
            } else {
                if (advertisement.unmuteUrls.length != this.unmuteUrls.length) {
                    return false;
                }
                int i3 = 0;
                while (true) {
                    String[] strArr2 = this.unmuteUrls;
                    if (i3 < strArr2.length) {
                        if (!advertisement.unmuteUrls[i3].equals(strArr2[i3])) {
                            return false;
                        }
                        i3++;
                    } else {
                        if (advertisement.closeUrls.length != this.closeUrls.length) {
                            return false;
                        }
                        int i4 = 0;
                        while (true) {
                            String[] strArr3 = this.closeUrls;
                            if (i4 < strArr3.length) {
                                if (!advertisement.closeUrls[i4].equals(strArr3[i4])) {
                                    return false;
                                }
                                i4++;
                            } else {
                                if (advertisement.postRollClickUrls.length != this.postRollClickUrls.length) {
                                    return false;
                                }
                                int i5 = 0;
                                while (true) {
                                    String[] strArr4 = this.postRollClickUrls;
                                    if (i5 < strArr4.length) {
                                        if (!advertisement.postRollClickUrls[i5].equals(strArr4[i5])) {
                                            return false;
                                        }
                                        i5++;
                                    } else {
                                        if (advertisement.postRollViewUrls.length != this.postRollViewUrls.length) {
                                            return false;
                                        }
                                        int i6 = 0;
                                        while (true) {
                                            String[] strArr5 = this.postRollViewUrls;
                                            if (i6 < strArr5.length) {
                                                if (!advertisement.postRollViewUrls[i6].equals(strArr5[i6])) {
                                                    return false;
                                                }
                                                i6++;
                                            } else {
                                                if (advertisement.videoClickUrls.length != this.videoClickUrls.length) {
                                                    return false;
                                                }
                                                int i7 = 0;
                                                while (true) {
                                                    String[] strArr6 = this.videoClickUrls;
                                                    if (i7 >= strArr6.length) {
                                                        return true;
                                                    }
                                                    if (!advertisement.videoClickUrls[i7].equals(strArr6[i7])) {
                                                        return false;
                                                    }
                                                    i7++;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((((((((((((((((((((((((((this.adType * 31) + this.identifier.hashCode()) * 31) + this.checkpoints.hashCode()) * 31) + Arrays.hashCode(this.muteUrls)) * 31) + Arrays.hashCode(this.unmuteUrls)) * 31) + Arrays.hashCode(this.closeUrls)) * 31) + Arrays.hashCode(this.postRollClickUrls)) * 31) + Arrays.hashCode(this.postRollViewUrls)) * 31) + Arrays.hashCode(this.videoClickUrls)) * 31) + this.delay) * 31) + this.campaign.hashCode()) * 31) + this.showCloseDelay) * 31) + this.showCloseIncentivized) * 31) + this.countdown) * 31) + this.videoUrl.hashCode()) * 31) + this.videoWidth) * 31) + this.videoHeight) * 31) + this.md5.hashCode()) * 31) + this.postrollBundleUrl.hashCode()) * 31) + (this.ctaOverlayEnabled ? 1 : 0)) * 31) + (this.ctaClickArea ? 1 : 0)) * 31) + this.ctaDestinationUrl.hashCode()) * 31) + this.ctaUrl.hashCode()) * 31) + this.retryCount) * 31) + this.adToken.hashCode()) * 31) + this.videoIdentifier.hashCode()) * 31) + (this.enableOm ? 1 : 0)) * 31;
        String str = this.omExtraVast;
        return ((((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + (this.requiresNonMarketInstall ? 1 : 0)) * 31) + this.adMarketId.hashCode()) * 31) + this.bidToken.hashCode()) * 31) + this.state;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:35:0x0084  */
    /* JADX WARN: Code duplicated, block: B:79:0x012f  */
    public String[] getTpatUrls(String str) {
        int i = this.adType;
        if (i == 0) {
            switch (str) {
                case "postroll_view":
                    return (String[]) this.postRollViewUrls.clone();
                case "postroll_click":
                    return (String[]) this.postRollClickUrls.clone();
                case "mute":
                    return (String[]) this.muteUrls.clone();
                case "unmute":
                    return (String[]) this.unmuteUrls.clone();
                case "video_close":
                    return (String[]) this.closeUrls.clone();
                case "click_url":
                    return (String[]) this.clickUrls.clone();
                case "video_click":
                    return (String[]) this.videoClickUrls.clone();
                default:
                    throw new IllegalArgumentException("Unknown TPAT Event " + str);
            }
        }
        if (i == 1) {
            if (str.startsWith("checkpoint")) {
                String[] strArr = new String[0];
                Checkpoint checkpoint = this.checkpoints.get(Integer.parseInt(str.split("\\.")[1]) / 25);
                return checkpoint != null ? checkpoint.getUrls() : strArr;
            }
            switch (str.hashCode()) {
                case -1663300692:
                    if (!str.equals("video.mute")) {
                    }
                    break;
                case -1293192841:
                    if (!str.equals("postroll.click")) {
                    }
                    break;
                case -481751803:
                    if (!str.equals("video.unmute")) {
                    }
                    break;
                case -32221499:
                    if (!str.equals("video.close")) {
                    }
                    break;
                case 906443463:
                    if (!str.equals("clickUrl")) {
                    }
                    break;
                case 1370600644:
                    if (!str.equals(AnalyticsEvent.Ad.videoClick)) {
                    }
                    break;
                case 1621415126:
                    if (!str.equals("postroll.view")) {
                    }
                    break;
                default:
                    break;
            }
            /*  JADX ERROR: Method code generation error
                java.lang.NullPointerException: Switch insn not found in header
                	at java.base/java.util.Objects.requireNonNull(Objects.java:259)
                	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                */
            /*
                Method dump skipped, instruction units count: 488
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.vungle.warren.model.Advertisement.getTpatUrls(java.lang.String):java.lang.String[]");
        }

        public String getId() {
            String str = this.identifier;
            return str == null ? "" : str;
        }

        public String getAdToken() {
            return this.adToken;
        }

        public String getAppID() {
            return this.appID;
        }

        String getUrl() {
            return this.videoUrl;
        }

        public String getCampaign() {
            return this.campaign;
        }

        String getTemplateId() {
            return this.templateId;
        }

        public String getTemplateType() {
            return this.templateType;
        }

        public int getShowCloseDelay(boolean z) {
            int i;
            if (z) {
                i = this.showCloseIncentivized;
            } else {
                i = this.showCloseDelay;
            }
            return i * 1000;
        }

        public boolean getOmEnabled() {
            return this.enableOm;
        }

        public String getOmExtraVast() {
            return this.omExtraVast;
        }

        public long getExpireTime() {
            return this.expireTime * 1000;
        }

        public JsonObject createMRAIDArgs() {
            if (this.templateSettings == null) {
                throw new IllegalArgumentException("Advertisement does not have MRAID Arguments!");
            }
            HashMap map = new HashMap(this.templateSettings);
            for (Map.Entry<String, Pair<String, String>> entry : this.cacheableAssets.entrySet()) {
                map.put(entry.getKey(), entry.getValue().first);
            }
            if (!this.mraidFiles.isEmpty()) {
                map.putAll(this.mraidFiles);
            }
            if (!"true".equalsIgnoreCase((String) map.get(START_MUTED))) {
                map.put(START_MUTED, (getAdConfig().getSettings() & 1) == 0 ? "false" : "true");
            }
            JsonObject jsonObject = new JsonObject();
            for (Map.Entry entry2 : map.entrySet()) {
                jsonObject.addProperty((String) entry2.getKey(), (String) entry2.getValue());
            }
            return jsonObject;
        }

        public String getCTAURL(boolean z) {
            int i = this.adType;
            if (i == 0) {
                return z ? this.ctaUrl : this.ctaDestinationUrl;
            }
            if (i == 1) {
                return this.ctaUrl;
            }
            throw new IllegalArgumentException("Unknown AdType " + this.adType);
        }

        public boolean hasPostroll() {
            return !TextUtils.isEmpty(this.postrollBundleUrl);
        }

        public Map<String, String> getDownloadableUrls() {
            HashMap map = new HashMap();
            int i = this.adType;
            if (i == 0) {
                map.put("video", this.videoUrl);
                if (!TextUtils.isEmpty(this.postrollBundleUrl)) {
                    map.put("postroll", this.postrollBundleUrl);
                }
            } else if (i == 1) {
                map.put(KEY_TEMPLATE, this.templateUrl);
                Iterator<Map.Entry<String, Pair<String, String>>> it = this.cacheableAssets.entrySet().iterator();
                while (it.hasNext()) {
                    String str = (String) it.next().getValue().first;
                    if (isValidUrl(str)) {
                        map.put(URLUtil.guessFileName(str, null, null), str);
                    }
                }
            } else {
                throw new IllegalStateException("Advertisement created without adType!");
            }
            return map;
        }

        private boolean isValidUrl(String str) {
            return (TextUtils.isEmpty(str) || HttpUrl.parse(str) == null) ? false : true;
        }

        public void setMraidAssetDir(File file) {
            for (Map.Entry<String, Pair<String, String>> entry : this.cacheableAssets.entrySet()) {
                String str = (String) entry.getValue().first;
                if (isValidUrl(str)) {
                    File file2 = new File(file, URLUtil.guessFileName(str, null, null));
                    if (file2.exists()) {
                        this.mraidFiles.put(entry.getKey(), FILE_SCHEME + file2.getPath());
                    }
                }
            }
        }

        public void setState(int i) {
            this.state = i;
        }

        public int getState() {
            return this.state;
        }

        public String getAdMarketId() {
            return this.adMarketId;
        }

        public String getBidToken() {
            return this.bidToken;
        }

        public static class Checkpoint implements Comparable<Checkpoint> {

            @SerializedName("percentage")
            private byte percentage;

            @SerializedName("urls")
            private String[] urls;

            public Checkpoint(JsonObject jsonObject) throws IllegalArgumentException {
                if (JsonUtil.hasNonNull(jsonObject, "checkpoint")) {
                    this.percentage = (byte) (jsonObject.get("checkpoint").getAsFloat() * 100.0f);
                    if (JsonUtil.hasNonNull(jsonObject, "urls")) {
                        JsonArray asJsonArray = jsonObject.getAsJsonArray("urls");
                        this.urls = new String[asJsonArray.size()];
                        for (int i = 0; i < asJsonArray.size(); i++) {
                            if (asJsonArray.get(i) == null || "null".equalsIgnoreCase(asJsonArray.get(i).toString())) {
                                this.urls[i] = "";
                            } else {
                                this.urls[i] = asJsonArray.get(i).getAsString();
                            }
                        }
                        return;
                    }
                    throw new IllegalArgumentException("Checkpoint missing reporting URL!");
                }
                throw new IllegalArgumentException("Checkpoint missing percentage!");
            }

            public Checkpoint(JsonArray jsonArray, byte b) {
                if (jsonArray.size() == 0) {
                    throw new IllegalArgumentException("Empty URLS!");
                }
                this.urls = new String[jsonArray.size()];
                for (int i = 0; i < jsonArray.size(); i++) {
                    this.urls[i] = jsonArray.get(i).getAsString();
                }
                this.percentage = b;
            }

            public String[] getUrls() {
                return (String[]) this.urls.clone();
            }

            public byte getPercentage() {
                return this.percentage;
            }

            @Override // java.lang.Comparable
            public int compareTo(Checkpoint checkpoint) {
                return Float.compare(this.percentage, checkpoint.percentage);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Checkpoint)) {
                    return false;
                }
                Checkpoint checkpoint = (Checkpoint) obj;
                if (checkpoint.percentage != this.percentage || checkpoint.urls.length != this.urls.length) {
                    return false;
                }
                int i = 0;
                while (true) {
                    String[] strArr = this.urls;
                    if (i >= strArr.length) {
                        return true;
                    }
                    if (!checkpoint.urls[i].equals(strArr[i])) {
                        return false;
                    }
                    i++;
                }
            }

            public int hashCode() {
                int i = this.percentage * Ascii.US;
                String[] strArr = this.urls;
                return ((i + strArr.length) * 31) + Arrays.hashCode(strArr);
            }
        }

        public String toString() {
            return "Advertisement{adType=" + this.adType + ", identifier='" + this.identifier + "', appID='" + this.appID + "', expireTime=" + this.expireTime + ", checkpoints=" + this.checkpoints + ", muteUrls=" + Arrays.toString(this.muteUrls) + ", unmuteUrls=" + Arrays.toString(this.unmuteUrls) + ", closeUrls=" + Arrays.toString(this.closeUrls) + ", postRollClickUrls=" + Arrays.toString(this.postRollClickUrls) + ", postRollViewUrls=" + Arrays.toString(this.postRollViewUrls) + ", videoClickUrls=" + Arrays.toString(this.videoClickUrls) + ", clickUrls=" + Arrays.toString(this.clickUrls) + ", delay=" + this.delay + ", campaign='" + this.campaign + "', showCloseDelay=" + this.showCloseDelay + ", showCloseIncentivized=" + this.showCloseIncentivized + ", countdown=" + this.countdown + ", videoUrl='" + this.videoUrl + "', videoWidth=" + this.videoWidth + ", videoHeight=" + this.videoHeight + ", md5='" + this.md5 + "', postrollBundleUrl='" + this.postrollBundleUrl + "', ctaOverlayEnabled=" + this.ctaOverlayEnabled + ", ctaClickArea=" + this.ctaClickArea + ", ctaDestinationUrl='" + this.ctaDestinationUrl + "', ctaUrl='" + this.ctaUrl + "', adConfig=" + this.adConfig + ", retryCount=" + this.retryCount + ", adToken='" + this.adToken + "', videoIdentifier='" + this.videoIdentifier + "', templateUrl='" + this.templateUrl + "', templateSettings=" + this.templateSettings + ", mraidFiles=" + this.mraidFiles + ", cacheableAssets=" + this.cacheableAssets + ", templateId='" + this.templateId + "', templateType='" + this.templateType + "', enableOm=" + this.enableOm + ", oMSDKExtraVast='" + this.omExtraVast + "', requiresNonMarketInstall=" + this.requiresNonMarketInstall + ", adMarketId='" + this.adMarketId + "', bidToken='" + this.bidToken + "', state=" + this.state + "', assetDownloadStartTime='" + this.assetDownloadStartTime + "', assetDownloadDuration='" + this.assetDownloadDuration + "', adRequestStartTime='" + this.adRequestStartTime + '}';
        }

        public String getAdvertiserAppId() {
            String appID = getAppID();
            String appID2 = getAppID();
            if (appID2 != null && appID2.length() > 3) {
                try {
                    JSONObject jSONObject = new JSONObject(appID2.substring(3));
                    appID = jSONObject.isNull("app_id") ? null : jSONObject.optString("app_id", null);
                } catch (JSONException e) {
                    Log.e(TAG, "JsonException : ", e);
                }
            }
            return TextUtils.isEmpty(appID) ? "unknown" : appID;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0018  */
        public String getCampaignId() {
            String str;
            String campaign = getCampaign();
            if (TextUtils.isEmpty(campaign)) {
                str = null;
            } else {
                String[] strArrSplit = campaign.split("\\|");
                if (strArrSplit.length >= 1) {
                    str = strArrSplit[0];
                } else {
                    str = null;
                }
            }
            return TextUtils.isEmpty(str) ? "unknown" : str;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0018  */
        public String getCreativeId() {
            String str;
            String campaign = getCampaign();
            if (TextUtils.isEmpty(campaign)) {
                str = null;
            } else {
                String[] strArrSplit = campaign.split("\\|");
                if (strArrSplit.length >= 2) {
                    str = strArrSplit[1];
                } else {
                    str = null;
                }
            }
            return TextUtils.isEmpty(str) ? "unknown" : str;
        }
    }
