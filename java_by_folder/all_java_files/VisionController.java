package com.vungle.warren;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.vungle.warren.model.Cookie;
import com.vungle.warren.model.VisionData;
import com.vungle.warren.model.VisionDataDBAdapter;
import com.vungle.warren.persistence.DatabaseHelper;
import com.vungle.warren.persistence.Repository;
import com.vungle.warren.utility.NetworkProvider;
import com.vungle.warren.vision.VisionAggregationData;
import com.vungle.warren.vision.VisionAggregationInfo;
import com.vungle.warren.vision.VisionConfig;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class VisionController {
    static final String ADVERTISER_DETAILS = "advertiser_details";
    static final String AGGREGATE = "aggregate";
    static final String CAMPAIGN_DETAILS = "campaign_details";
    static final String CREATIVE_DETAILS = "creative_details";
    static final String DATA_SCIENCE_CACHE = "data_science_cache";
    static final String FILTER_ID = "_id";
    static final String LAST_TIME_VIEWED = "last_time_viewed";
    static final String LAST_VIEWED_ADVERTISER_ID = "last_viewed_advertiser_id";
    static final String LAST_VIEWED_CAMPAIGN_ID = "last_viewed_campaign_id";
    static final String LAST_VIEWED_CREATIVE_ID = "last_viewed_creative_id";
    static final String TOTAL_VIEW_COUNT = "total_view_count";
    static final String VIEW_COUNT = "view_count";
    static final String VISION = "vision";
    static final String VISION_COOKIE = "visionCookie";
    static final String WINDOW = "window";
    private VisionConfig config = new VisionConfig();
    private final NetworkProvider networkProvider;
    private final Repository repository;

    VisionController(Repository repository, NetworkProvider networkProvider) {
        this.repository = repository;
        this.networkProvider = networkProvider;
    }

    private String getDataScienceCache() {
        Cookie cookie = (Cookie) this.repository.load(VISION_COOKIE, Cookie.class).get();
        if (cookie == null) {
            return null;
        }
        return cookie.getString(DATA_SCIENCE_CACHE);
    }

    void setDataScienceCache(String str) throws DatabaseHelper.DBException {
        Cookie cookie = new Cookie(VISION_COOKIE);
        if (str != null) {
            cookie.putValue(DATA_SCIENCE_CACHE, str);
        }
        this.repository.save(cookie);
    }

    void setConfig(VisionConfig visionConfig) throws DatabaseHelper.DBException {
        this.config = visionConfig;
        if (visionConfig.enabled) {
            this.repository.trimVisionData(visionConfig.viewLimit != null ? visionConfig.viewLimit.device : 0);
        }
    }

    void reportData(String str, String str2, String str3) throws DatabaseHelper.DBException {
        this.repository.save(new VisionData(System.currentTimeMillis(), str, str2, str3));
        this.repository.trimVisionData(this.config.viewLimit != null ? this.config.viewLimit.device : 0);
    }

    void clearData() throws DatabaseHelper.DBException {
        this.repository.trimVisionData(0);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0043  */
    /* JADX WARN: Code duplicated, block: B:25:0x004a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0051  */
    /* JADX WARN: Code duplicated, block: B:28:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x0060  */
    public JsonObject getPayload() {
        int i;
        VisionController visionController = this;
        JsonObject jsonObject = new JsonObject();
        String dataScienceCache = getDataScienceCache();
        if (dataScienceCache != null) {
            jsonObject.addProperty(DATA_SCIENCE_CACHE, dataScienceCache);
        }
        if (visionController.config.viewLimit != null) {
            int currentNetworkType = visionController.networkProvider.getCurrentNetworkType();
            if (currentNetworkType == 0) {
                if (visionController.config.viewLimit.mobile > 0) {
                    i = visionController.config.viewLimit.mobile;
                } else {
                    i = visionController.config.viewLimit.device;
                }
            } else if (currentNetworkType == 1) {
                if (visionController.config.viewLimit.wifi > 0) {
                    i = visionController.config.viewLimit.wifi;
                } else {
                    i = visionController.config.viewLimit.device;
                }
            } else if (currentNetworkType == 4) {
                if (visionController.config.viewLimit.mobile > 0) {
                    i = visionController.config.viewLimit.mobile;
                } else {
                    i = visionController.config.viewLimit.device;
                }
            } else if (currentNetworkType == 9) {
                if (visionController.config.viewLimit.wifi > 0) {
                    i = visionController.config.viewLimit.wifi;
                } else {
                    i = visionController.config.viewLimit.device;
                }
            } else if (currentNetworkType == 17) {
                if (visionController.config.viewLimit.mobile > 0) {
                    i = visionController.config.viewLimit.mobile;
                } else {
                    i = visionController.config.viewLimit.device;
                }
            } else if (currentNetworkType != 6) {
                if (currentNetworkType == 7) {
                    if (visionController.config.viewLimit.mobile > 0) {
                        i = visionController.config.viewLimit.mobile;
                    } else {
                        i = visionController.config.viewLimit.device;
                    }
                } else {
                    i = visionController.config.viewLimit.device;
                }
            } else if (visionController.config.viewLimit.wifi > 0) {
                i = visionController.config.viewLimit.wifi;
            } else {
                i = visionController.config.viewLimit.device;
            }
        } else {
            i = 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        JsonArray jsonArray = new JsonArray();
        jsonObject.add(AGGREGATE, jsonArray);
        if (visionController.config.aggregationTimeWindows != null) {
            int[] iArr = visionController.config.aggregationTimeWindows;
            int length = iArr.length;
            int i2 = 0;
            while (i2 < length) {
                int i3 = iArr[i2];
                long millis = jCurrentTimeMillis - TimeUnit.DAYS.toMillis(i3);
                VisionAggregationInfo visionAggregationInfo = visionController.repository.getVisionAggregationInfo(millis).get();
                JsonObject jsonObject2 = new JsonObject();
                jsonObject2.addProperty(WINDOW, Integer.valueOf(i3));
                jsonObject2.addProperty(LAST_VIEWED_CREATIVE_ID, visionAggregationInfo != null ? visionAggregationInfo.lastCreative : null);
                jsonObject2.addProperty(TOTAL_VIEW_COUNT, Integer.valueOf(visionAggregationInfo != null ? visionAggregationInfo.totalCount : 0));
                if (visionController.config.aggregationFilters != null) {
                    String[] strArr = visionController.config.aggregationFilters;
                    int length2 = strArr.length;
                    int i4 = 0;
                    while (i4 < length2) {
                        String str = strArr[i4];
                        long j = jCurrentTimeMillis;
                        JsonArray jsonArray2 = new JsonArray();
                        jsonObject2.add(str, jsonArray2);
                        String filterName = visionController.getFilterName(str);
                        List<VisionAggregationData> list = visionController.repository.getVisionAggregationData(millis, i, filterName).get();
                        if (list != null) {
                            Iterator<VisionAggregationData> it = list.iterator();
                            while (it.hasNext()) {
                                VisionAggregationData next = it.next();
                                int i5 = i;
                                JsonObject jsonObject3 = new JsonObject();
                                jsonObject3.addProperty(filterName + "_id", next.id);
                                jsonObject3.addProperty(VIEW_COUNT, Integer.valueOf(next.viewCount));
                                jsonObject3.addProperty(LAST_TIME_VIEWED, Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(next.lastTimeStamp)));
                                jsonArray2.add(jsonObject3);
                                iArr = iArr;
                                i = i5;
                                it = it;
                                filterName = filterName;
                                length = length;
                            }
                        }
                        i4++;
                        visionController = this;
                        iArr = iArr;
                        jCurrentTimeMillis = j;
                        i = i;
                        length = length;
                    }
                }
                jsonArray.add(jsonObject2);
                i2++;
                visionController = this;
                iArr = iArr;
                jCurrentTimeMillis = jCurrentTimeMillis;
                i = i;
                length = length;
            }
        }
        return jsonObject;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0034  */
    String getFilterName(String str) {
        byte b;
        int iHashCode = str.hashCode();
        if (iHashCode != -1329100269) {
            if (iHashCode != 1272113586) {
                if (iHashCode == 1845893934 && str.equals(ADVERTISER_DETAILS)) {
                    b = 2;
                } else {
                    b = -1;
                }
            } else if (str.equals(CREATIVE_DETAILS)) {
                b = 0;
            } else {
                b = -1;
            }
        } else if (str.equals(CAMPAIGN_DETAILS)) {
            b = 1;
        } else {
            b = -1;
        }
        if (b == 0) {
            return VisionDataDBAdapter.VisionDataColumns.COLUMN_CREATIVE;
        }
        if (b == 1) {
            return "campaign";
        }
        if (b != 2) {
            return null;
        }
        return VisionDataDBAdapter.VisionDataColumns.COLUMN_ADVERTISER;
    }

    VisionConfig getVisionConfig() {
        return this.config;
    }

    boolean isEnabled() {
        return this.config.enabled;
    }
}
