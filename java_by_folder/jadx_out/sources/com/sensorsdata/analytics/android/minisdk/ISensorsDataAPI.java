package com.sensorsdata.analytics.android.minisdk;

import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
interface ISensorsDataAPI {
    void clearGPSLocation();

    void clearSuperProperties();

    void clearTrackTimer();

    void enableLog(boolean z);

    void enableTrackScreenOrientation(boolean z);

    void flush();

    void flushSync();

    String getAnonymousId();

    @Deprecated
    String getDistinctId();

    int getFlushBulkSize();

    int getFlushInterval();

    String getLoginId();

    long getMaxCacheSize();

    JSONObject getPresetProperties();

    String getScreenOrientation();

    JSONObject getSuperProperties();

    void identify(String str);

    boolean isDebugMode();

    void login(String str);

    void logout();

    void profileAppend(String str, String str2);

    void profileAppend(String str, Set<String> set);

    void profileDelete();

    void profileIncrement(String str, Number number);

    void profileIncrement(Map<String, ? extends Number> map);

    void profileSet(String str, Object obj);

    void profileSet(JSONObject jSONObject);

    void profileSetOnce(String str, Object obj);

    void profileSetOnce(JSONObject jSONObject);

    void profileUnset(String str);

    void registerSuperProperties(JSONObject jSONObject);

    void resetAnonymousId();

    void resumeTrackScreenOrientation();

    void setFlushBulkSize(int i);

    void setFlushInterval(int i);

    void setFlushNetworkPolicy(int i);

    void setGPSLocation(double d, double d2);

    void setMaxCacheSize(long j);

    void setServerUrl(String str);

    void stopTrackScreenOrientation();

    void track(String str);

    void track(String str, JSONObject jSONObject);

    void trackAppCrash();

    void trackTimerEnd(String str);

    void trackTimerEnd(String str, JSONObject jSONObject);

    void trackTimerStart(String str);

    void unregisterSuperProperty(String str);
}
