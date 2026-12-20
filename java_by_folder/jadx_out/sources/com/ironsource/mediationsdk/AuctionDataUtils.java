package com.ironsource.mediationsdk;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import android.text.TextUtils;
import com.ironsource.environment.ApplicationContext;
import com.ironsource.environment.DeviceStatus;
import com.ironsource.environment.TokenConstants;
import com.ironsource.eventsmodule.EventData;
import com.ironsource.mediationsdk.events.RewardedVideoEventsManager;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.AuctionSettings;
import com.ironsource.mediationsdk.utils.ContextProvider;
import com.ironsource.mediationsdk.utils.IronSourceAES;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.tapjoy.TapjoyConstants;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class AuctionDataUtils {
    private static final String ADVERTISING_ID = "advId";
    private static final String ADVERTISING_ID_TYPE = "advIdType";
    private static final String APPLICATION_KEY = "applicationKey";
    private static final String APPLICATION_USER_ID = "applicationUserId";
    private static final String APPLICATION_VERSION_NAME = "appVersion";
    private static final String AUCTION_DATA = "auctionData";
    public static final String AUCTION_LOSS_MACRO = "${AUCTION_LOSS}";
    public static final String AUCTION_MBR_MACRO = "${AUCTION_MBR}";
    public static final String AUCTION_PRICE_MACRO = "${AUCTION_PRICE}";
    public static final String AUCTION_RESPONSE_KEY_AD_MARKUP = "adMarkup";
    public static final String AUCTION_RESPONSE_KEY_AUCTION_ID = "auctionId";
    public static final String AUCTION_RESPONSE_KEY_BURL = "burl";
    public static final String AUCTION_RESPONSE_KEY_GENERIC_PARAMS = "genericParams";
    public static final String AUCTION_RESPONSE_KEY_IMPRESSION_DATA = "armData";
    public static final String AUCTION_RESPONSE_KEY_INSTANCE = "instance";
    public static final String AUCTION_RESPONSE_KEY_LURL = "lurl";
    public static final String AUCTION_RESPONSE_KEY_NOTIFICATIONS = "notifications";
    public static final String AUCTION_RESPONSE_KEY_NURL = "nurl";
    public static final String AUCTION_RESPONSE_KEY_PRICE = "price";
    public static final String AUCTION_RESPONSE_KEY_SERVER_DATA = "serverData";
    public static final String AUCTION_RESPONSE_KEY_SETTINGS = "settings";
    public static final String AUCTION_RESPONSE_KEY_WATERFALL = "waterfall";
    private static final String AUCTION_RESPONSE_SERVER_DATA_ADM_KEY = "adMarkup";
    private static final String AUCTION_RESPONSE_SERVER_DATA_MARKET_PLACE_DEMAND_TYPE_KEY = "dynamicDemandSource";
    private static final String AUCTION_RESPONSE_SERVER_DATA_PARAMS_KEY = "params";
    private static final String AUID = "auid";
    private static final String BANNER_HEIGHT = "bannerHeight";
    private static final String BANNER_SIZE = "bannerSize";
    private static final String BANNER_WIDTH = "bannerWidth";
    private static final String BIDDING_ADDITIONAL_DATA = "biddingAdditionalData";
    private static final String BROWSER_UER_AGENT = "browserUserAgent";
    private static final String BUNDLE_ID = "bundleId";
    private static final String CLIENT_PARAMS = "clientParams";
    private static final String CLIENT_TIMESTAMP = "clientTimestamp";
    private static final String CONNECTION_TYPE = "connectionType";
    private static final String CONSENT = "consent";
    private static final String DEVICE_HEIGHT = "deviceHeight";
    private static final String DEVICE_LANG = "deviceLang";
    private static final String DEVICE_MAKE = "deviceMake";
    private static final String DEVICE_MODEL = "deviceModel";
    private static final String DEVICE_OS = "deviceOS";
    private static final String DEVICE_OS_VERSION = "deviceOSVersion";
    private static final String DEVICE_TYPE = "deviceType";
    private static final String DEVICE_WIDTH = "deviceWidth";
    public static final String DYNAMIC_DEMAND_SOURCE_MACRO = "${DYNAMIC_DEMAND_SOURCE}";
    private static final String FIRST_SESSION = "fs";
    private static final String INSTANCES = "instances";
    public static final String INSTANCE_NAME_MACRO = "${INSTANCE}";
    private static final String INSTANCE_TYPE = "instanceType";
    public static final String INSTANCE_TYPE_MACRO = "${INSTANCE_TYPE}";
    private static final String LIMITED_AD_TRACKING = "isLimitAdTrackingEnabled";
    private static final String META_DATA = "metaData";
    private static final String MOBILE_CARRIER = "mobileCarrier";
    private static final String PERFORMANCE = "performance";
    public static final String PLACEMENT_NAME_MACRO = "${PLACEMENT_NAME}";
    private static final String SDK_VERSION = "SDKVersion";
    private static final String SECURE = "secure";
    private static final String SESSION_DEPTH = "sessionDepth";
    private static final String SESSION_ID = "sessionId";
    private static final String TAG = "AuctionDataUtils";
    private static AuctionDataUtils sInstance = new AuctionDataUtils();

    private enum SecureFlag {
        NOT_SECURE,
        SECURE
    }

    public static AuctionDataUtils getInstance() {
        return sInstance;
    }

    AuctionData getAuctionDataFromResponse(JSONObject jSONObject) throws JSONException {
        AuctionData auctionData = new AuctionData();
        auctionData.mAuctionId = jSONObject.getString("auctionId");
        JSONObject jSONObjectOptJSONObject = null;
        if (jSONObject.has(AUCTION_RESPONSE_KEY_SETTINGS)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(AUCTION_RESPONSE_KEY_SETTINGS);
            auctionData.mGenericNotifications = new AuctionResponseItem(jSONObject2);
            jSONObjectOptJSONObject = jSONObject2.has(AUCTION_RESPONSE_KEY_IMPRESSION_DATA) ? jSONObject2.optJSONObject(AUCTION_RESPONSE_KEY_IMPRESSION_DATA) : null;
            if (jSONObject2.has("genericParams")) {
                auctionData.mGenericParams = jSONObject2.optJSONObject("genericParams");
            }
        }
        auctionData.mWaterfall = new ArrayList();
        JSONArray jSONArray = jSONObject.getJSONArray(AUCTION_RESPONSE_KEY_WATERFALL);
        for (int i = 0; i < jSONArray.length(); i++) {
            AuctionResponseItem auctionResponseItem = new AuctionResponseItem(jSONArray.getJSONObject(i), jSONObjectOptJSONObject);
            if (auctionResponseItem.isValid()) {
                auctionData.mWaterfall.add(auctionResponseItem);
            } else {
                auctionData.mErrorCode = 1002;
                auctionData.mErrorMessage = "waterfall " + i;
                throw new JSONException("invalid response");
            }
        }
        return auctionData;
    }

    private String getDeviceLang() {
        String language = Locale.getDefault().getLanguage();
        IronLog.INTERNAL.verbose("lang = " + language);
        return language;
    }

    private SecureFlag getAuctionSecureFlag() {
        SecureFlag secureFlag;
        SecureFlag secureFlag2 = SecureFlag.SECURE;
        if (Build.VERSION.SDK_INT >= 28) {
            secureFlag = NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted() ? SecureFlag.NOT_SECURE : SecureFlag.SECURE;
        } else if (Build.VERSION.SDK_INT >= 23) {
            secureFlag = (ContextProvider.getInstance().getApplicationContext().getApplicationInfo().flags & 134217728) != 0 ? SecureFlag.NOT_SECURE : SecureFlag.SECURE;
        } else {
            secureFlag = SecureFlag.NOT_SECURE;
        }
        IronLog.INTERNAL.verbose("secureFlag = " + secureFlag);
        return secureFlag;
    }

    public AuctionResponseItem getAuctionResponseItem(String str, List<AuctionResponseItem> list) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getInstanceName().equals(str)) {
                return list.get(i);
            }
        }
        return null;
    }

    JSONObject enrichToken(Context context, Map<String, Object> map, List<String> list, AuctionHistory auctionHistory, int i, String str, AuctionSettings auctionSettings, ISBannerSize iSBannerSize) throws JSONException {
        Object storedPerformanceForInstance;
        String orGenerateOnceUniqueIdentifier;
        JSONObject jSONObject = new JSONObject();
        Iterator<String> it = map.keySet().iterator();
        while (true) {
            storedPerformanceForInstance = "";
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("instanceType", 2);
            jSONObject2.put(BIDDING_ADDITIONAL_DATA, new JSONObject((Map) map.get(next)));
            if (auctionHistory != null) {
                storedPerformanceForInstance = auctionHistory.getStoredPerformanceForInstance(next);
            }
            jSONObject2.put(PERFORMANCE, storedPerformanceForInstance);
            jSONObject.put(next, jSONObject2);
        }
        if (list != null) {
            for (String str2 : list) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("instanceType", 1);
                jSONObject3.put(PERFORMANCE, auctionHistory != null ? auctionHistory.getStoredPerformanceForInstance(str2) : "");
                jSONObject.put(str2, jSONObject3);
            }
        }
        ConcurrentHashMap<String, List<String>> metaData = AdapterRepository.getInstance().getMetaData();
        metaData.putAll(IronsourceObjectPublisherDataHolder.getInstance().getMediationMetaData());
        JSONObject jSONObject4 = new JSONObject();
        for (Map.Entry<String, List<String>> entry : metaData.entrySet()) {
            jSONObject4.put(entry.getKey(), TextUtils.join(",", entry.getValue()));
        }
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put("applicationUserId", IronSourceObject.getInstance().getIronSourceUserId());
        Boolean consent = IronSourceObject.getInstance().getConsent();
        if (consent != null) {
            jSONObject5.put("consent", consent.booleanValue() ? 1 : 0);
        }
        jSONObject5.put("mobileCarrier", DeviceStatus.getMobileCarrier(context));
        jSONObject5.put("connectionType", IronSourceUtils.getConnectionType(context));
        jSONObject5.put("deviceOS", TapjoyConstants.TJC_DEVICE_PLATFORM_TYPE);
        jSONObject5.put("deviceWidth", context.getResources().getConfiguration().screenWidthDp);
        jSONObject5.put("deviceHeight", context.getResources().getConfiguration().screenHeightDp);
        jSONObject5.put("deviceOSVersion", Build.VERSION.SDK_INT + "(" + Build.VERSION.RELEASE + ")");
        jSONObject5.put("deviceModel", Build.MODEL);
        jSONObject5.put("deviceMake", Build.MANUFACTURER);
        jSONObject5.put("bundleId", context.getPackageName());
        jSONObject5.put("appVersion", ApplicationContext.getPublisherApplicationVersion(context, context.getPackageName()));
        jSONObject5.put("clientTimestamp", new Date().getTime());
        jSONObject5.put(FIRST_SESSION, IronSourceUtils.getFirstSession(context) ? 1 : 0);
        jSONObject5.put(BROWSER_UER_AGENT, IronSourceUtils.getInstance().getBrowserUserAgent());
        jSONObject5.put(DEVICE_TYPE, IronSourceUtils.getDeviceType(context));
        jSONObject5.put(DEVICE_LANG, getDeviceLang());
        jSONObject5.put(SECURE, getAuctionSecureFlag().ordinal());
        if (iSBannerSize != null) {
            jSONObject5.put(BANNER_SIZE, iSBannerSize.getDescription());
            jSONObject5.put(BANNER_WIDTH, iSBannerSize.getWidth());
            jSONObject5.put(BANNER_HEIGHT, iSBannerSize.getHeight());
        }
        boolean zBooleanValue = false;
        try {
            String[] advertisingIdInfo = DeviceStatus.getAdvertisingIdInfo(context);
            if (advertisingIdInfo == null || advertisingIdInfo.length != 2) {
                orGenerateOnceUniqueIdentifier = "";
            } else {
                orGenerateOnceUniqueIdentifier = !TextUtils.isEmpty(advertisingIdInfo[0]) ? advertisingIdInfo[0] : "";
                try {
                    zBooleanValue = Boolean.valueOf(advertisingIdInfo[1]).booleanValue();
                } catch (Exception unused) {
                }
            }
        } catch (Exception unused2) {
        }
        if (TextUtils.isEmpty(orGenerateOnceUniqueIdentifier)) {
            orGenerateOnceUniqueIdentifier = DeviceStatus.getOrGenerateOnceUniqueIdentifier(context);
            if (!TextUtils.isEmpty(orGenerateOnceUniqueIdentifier)) {
                storedPerformanceForInstance = IronSourceConstants.TYPE_UUID;
            }
        } else {
            storedPerformanceForInstance = IronSourceConstants.TYPE_GAID;
        }
        if (!TextUtils.isEmpty(orGenerateOnceUniqueIdentifier)) {
            jSONObject5.put("advId", orGenerateOnceUniqueIdentifier);
            jSONObject5.put("advIdType", storedPerformanceForInstance);
            jSONObject5.put("isLimitAdTrackingEnabled", zBooleanValue ? "true" : "false");
        }
        String appUserID = DeviceStatus.getAppUserID(context);
        if (!TextUtils.isEmpty(appUserID)) {
            jSONObject5.put("auid", appUserID);
        }
        JSONObject jSONObject6 = new JSONObject();
        jSONObject6.put("applicationKey", IronSourceObject.getInstance().getIronSourceAppKey());
        jSONObject6.put("SDKVersion", IronSourceUtils.getSDKVersion());
        jSONObject6.put(CLIENT_PARAMS, jSONObject5);
        jSONObject6.put("sessionDepth", i);
        jSONObject6.put("sessionId", str);
        jSONObject6.put(INSTANCES, jSONObject);
        jSONObject6.put(AUCTION_DATA, auctionSettings.getAuctionData());
        jSONObject6.put(META_DATA, jSONObject4);
        return jSONObject6;
    }

    String getModifiedKeyForToken(JSONObject jSONObject, String str) {
        if (!jSONObject.has(str)) {
            return str;
        }
        int i = 0;
        String str2 = str;
        while (jSONObject.has(str2)) {
            i++;
            str2 = str + "_" + i;
        }
        return str2;
    }

    void mergeNewParametersToToken(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                jSONObject.put(getModifiedKeyForToken(jSONObject, next), jSONObject2.opt(next));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    JSONObject createToken(JSONObject jSONObject, JSONObject jSONObject2, List<String> list) {
        JSONObject jSONObjectFetchNativeKeysListFromMinimizedToken = fetchNativeKeysListFromMinimizedToken(TokenDataService.getInstance().getTokenData(), list);
        mergeNewParametersToToken(jSONObjectFetchNativeKeysListFromMinimizedToken, getPlayerTokenWithMinimizedKeyParams(jSONObject, list));
        mergeNewParametersToToken(jSONObjectFetchNativeKeysListFromMinimizedToken, getGenericTokenWithMinimizedKeyParams(jSONObject2, list));
        return jSONObjectFetchNativeKeysListFromMinimizedToken;
    }

    String getMinimizedKeyParamFromMap(HashMap<String, String> map, String str) {
        return map.containsKey(str) ? map.get(str) : str;
    }

    private JSONObject getTokenParamsAccordingToKeysList(JSONObject jSONObject, List<String> list) {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    if (list.contains(next)) {
                        jSONObject2.put(next, jSONObject.opt(next));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return jSONObject2;
    }

    private JSONObject getPlayerTokenWithMinimizedKeyParams(JSONObject jSONObject, List<String> list) {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    String minimizedKeyParamFromMap = getMinimizedKeyParamFromMap(TokenConstants.minimizedTokenKeyNames, next);
                    if ((list.isEmpty() && !TokenConstants.defaultNativeTokenKeysToInclude.contains(minimizedKeyParamFromMap) && !minimizedKeyParamFromMap.startsWith(TokenConstants.METADATA_KEY_PREFIX)) || list.contains(minimizedKeyParamFromMap)) {
                        jSONObject2.put(minimizedKeyParamFromMap, jSONObject.opt(next));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return jSONObject2;
    }

    private JSONObject getGenericTokenWithMinimizedKeyParams(JSONObject jSONObject, List<String> list) {
        return list.isEmpty() ? jSONObject : getTokenParamsAccordingToKeysList(jSONObject, list);
    }

    private JSONObject fetchNativeKeysListFromMinimizedToken(JSONObject jSONObject, List<String> list) {
        if (list.isEmpty()) {
            list = TokenConstants.defaultNativeTokenKeysToInclude;
        }
        return getTokenParamsAccordingToKeysList(jSONObject, list);
    }

    String encryptToken(JSONObject jSONObject) {
        return IronSourceAES.encode(IronSourceUtils.KEY, jSONObject.toString());
    }

    JSONObject decodeAdmResponse(String str) {
        try {
            return new JSONObject(IronSourceAES.decode(IronSourceUtils.KEY, str));
        } catch (Exception unused) {
            return null;
        }
    }

    public String enrichNotificationURL(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7) {
        return str.replace(AUCTION_PRICE_MACRO, str4).replace(AUCTION_LOSS_MACRO, str6).replace(AUCTION_MBR_MACRO, str5).replace(INSTANCE_NAME_MACRO, str2).replace(INSTANCE_TYPE_MACRO, Integer.toString(i)).replace(DYNAMIC_DEMAND_SOURCE_MACRO, str3).replace(PLACEMENT_NAME_MACRO, str7);
    }

    public String enrichNotificationURL(String str, int i, AuctionResponseItem auctionResponseItem, String str2, String str3, String str4) {
        String price = auctionResponseItem.getPrice();
        return enrichNotificationURL(str, auctionResponseItem.getInstanceName(), i, getInstance().getDynamicDemandSourceIdFromServerData(auctionResponseItem.getServerData()), price, getInstance().getBidRatio(price, str2), str3, str4);
    }

    void sendResponse(String str, String str2, String str3) {
        new ImpressionHttpTask(str, str2, str3).execute(str3);
    }

    public static class AuctionData {
        private String mAuctionId;
        private int mErrorCode;
        private String mErrorMessage;
        private AuctionResponseItem mGenericNotifications;
        private JSONObject mGenericParams;
        private List<AuctionResponseItem> mWaterfall;

        public String getAuctionId() {
            return this.mAuctionId;
        }

        public List<AuctionResponseItem> getWaterfall() {
            return this.mWaterfall;
        }

        public AuctionResponseItem getGenericNotifications() {
            return this.mGenericNotifications;
        }

        public JSONObject getGenericParams() {
            return this.mGenericParams;
        }

        public int getErrorCode() {
            return this.mErrorCode;
        }

        public String getErrorMessage() {
            return this.mErrorMessage;
        }
    }

    static class ImpressionHttpTask extends AsyncTask<String, Void, Boolean> {
        private static final int SERVER_REQUEST_TIMEOUT = 15000;
        private String mInstanceName;
        private String mMethodName;
        private String mURL;

        public ImpressionHttpTask(String str, String str2, String str3) {
            this.mMethodName = str;
            this.mInstanceName = str2;
            this.mURL = str3;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Boolean doInBackground(String... strArr) {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(strArr[0]).openConnection();
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setReadTimeout(15000);
                httpURLConnection.setConnectTimeout(15000);
                httpURLConnection.connect();
                int responseCode = httpURLConnection.getResponseCode();
                httpURLConnection.disconnect();
                return Boolean.valueOf(responseCode == 200);
            } catch (Exception unused) {
                return false;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(Boolean bool) {
            if (bool.booleanValue()) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                String str = this.mMethodName + ";" + this.mInstanceName + ";" + this.mURL;
                jSONObject.put(IronSourceConstants.EVENTS_PROVIDER, "Mediation");
                jSONObject.put(IronSourceConstants.EVENTS_PROGRAMMATIC, 1);
                jSONObject.put(IronSourceConstants.EVENTS_EXT1, str);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            RewardedVideoEventsManager.getInstance().log(new EventData(IronSourceConstants.TROUBLESHOOTING_FAILED_TO_SEND_AUCTION_URL, jSONObject));
        }
    }

    public Map<String, String> getAuctionResponseServerDataParams(String str) {
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("params")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("params");
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object obj = jSONObject2.get(next);
                    if (obj instanceof String) {
                        map.put(next, (String) obj);
                    }
                }
            }
        } catch (JSONException unused) {
        }
        return map;
    }

    public String getAdmFromServerData(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return jSONObject.has("adMarkup") ? jSONObject.getString("adMarkup") : str;
        } catch (JSONException unused) {
            return str;
        }
    }

    public String getDynamicDemandSourceIdFromServerData(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("params")) {
                return "";
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("params");
            return jSONObject2.has("dynamicDemandSource") ? jSONObject2.getString("dynamicDemandSource") : "";
        } catch (JSONException unused) {
            return "";
        }
    }

    private String getBidRatio(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return "";
        }
        double d = Double.parseDouble(str);
        double d2 = Double.parseDouble(str2);
        if (d2 == 0.0d) {
            return "";
        }
        double dRound = Math.round((d / d2) * 1000.0d);
        Double.isNaN(dRound);
        return String.valueOf(dRound / 1000.0d);
    }
}
