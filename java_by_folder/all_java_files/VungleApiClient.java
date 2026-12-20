package com.vungle.warren;

import android.app.UiModeManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.provider.Settings;
import android.security.NetworkSecurityPolicy;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.WindowManager;
import android.webkit.URLUtil;
import android.webkit.WebSettings;
import androidx.core.content.PermissionChecker;
import com.applovin.sdk.AppLovinEventTypes;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.common.net.HttpHeaders;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyConstants;
import com.vungle.warren.error.VungleException;
import com.vungle.warren.model.AdvertisementDBAdapter;
import com.vungle.warren.model.Cookie;
import com.vungle.warren.model.JsonUtil;
import com.vungle.warren.network.APIFactory;
import com.vungle.warren.network.Call;
import com.vungle.warren.network.VungleApi;
import com.vungle.warren.omsdk.OMInjector;
import com.vungle.warren.persistence.CacheManager;
import com.vungle.warren.persistence.DatabaseHelper;
import com.vungle.warren.persistence.Repository;
import com.vungle.warren.utility.TimeoutProvider;
import com.vungle.warren.utility.ViewUtility;
import java.io.File;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSink;
import okio.GzipSink;
import okio.Okio;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class VungleApiClient {
    private static String BASE_URL = null;
    private static final String ID = "id";
    static final String MANUFACTURER_AMAZON = "Amazon";
    private static final String TAG = VungleApiClient.class.getCanonicalName();
    protected static WrapperFramework WRAPPER_FRAMEWORK_SELECTED;
    private static String headerUa;
    private static Set<Interceptor> logInterceptors;
    private static Set<Interceptor> networkInterceptors;
    private VungleApi api;
    private JsonObject appBody;
    private CacheManager cacheManager;
    private OkHttpClient client;
    private Context context;
    private boolean defaultIdFallbackDisabled;
    private JsonObject deviceBody;
    private boolean enableOm;
    private VungleApi gzipApi;
    private Boolean isGooglePlayServicesAvailable;
    private String logEndpoint;
    private String newEndpoint;
    private final boolean okHttpSupported;
    private final OMInjector omInjector;
    private String reportAdEndpoint;
    private Repository repository;
    private String requestAdEndpoint;
    private String riEndpoint;
    private VungleApi timeoutApi;
    private TimeoutProvider timeoutProvider;
    private JsonObject userBody;
    private boolean willPlayAdEnabled;
    private String willPlayAdEndpoint;
    private int willPlayAdTimeout;
    private Map<String, Long> retryAfterDataMap = new ConcurrentHashMap();
    private String uaString = System.getProperty("http.agent");

    /* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface ConnectionTypeDetail {
        public static final String CDMA_1XRTT = "cdma_1xrtt";
        public static final String CDMA_EVDO_0 = "cdma_evdo_0";
        public static final String CDMA_EVDO_A = "cdma_evdo_a";
        public static final String CDMA_EVDO_B = "cdma_evdo_b";
        public static final String EDGE = "edge";
        public static final String GPRS = "gprs";
        public static final String HRPD = "hrpd";
        public static final String HSDPA = "hsdpa";
        public static final String HSUPA = "hsupa";
        public static final String LTE = "LTE";
        public static final String UNKNOWN = "unknown";
        public static final String WCDMA = "wcdma";
    }

    public enum WrapperFramework {
        admob,
        air,
        cocos2dx,
        corona,
        dfp,
        heyzap,
        marmalade,
        mopub,
        unity,
        fyber,
        ironsource,
        upsight,
        appodeal,
        aerserv,
        adtoapp,
        tapdaq,
        vunglehbs,
        max,
        none
    }

    private String getConnectionTypeDetail(int i) {
        switch (i) {
            case 1:
                return ConnectionTypeDetail.GPRS;
            case 2:
                return ConnectionTypeDetail.EDGE;
            case 3:
            case 10:
            case 11:
            default:
                return "unknown";
            case 4:
                return ConnectionTypeDetail.WCDMA;
            case 5:
                return ConnectionTypeDetail.CDMA_EVDO_0;
            case 6:
                return ConnectionTypeDetail.CDMA_EVDO_A;
            case 7:
                return ConnectionTypeDetail.CDMA_1XRTT;
            case 8:
                return ConnectionTypeDetail.HSDPA;
            case 9:
                return ConnectionTypeDetail.HSUPA;
            case 12:
                return ConnectionTypeDetail.CDMA_EVDO_B;
            case 13:
                return ConnectionTypeDetail.LTE;
            case 14:
                return ConnectionTypeDetail.HRPD;
        }
    }

    static {
        StringBuilder sb = new StringBuilder();
        sb.append(MANUFACTURER_AMAZON.equals(Build.MANUFACTURER) ? "VungleAmazon/" : "VungleDroid/");
        sb.append("6.9.1");
        headerUa = sb.toString();
        BASE_URL = "https://ads.api.vungle.com/";
        networkInterceptors = new HashSet();
        logInterceptors = new HashSet();
    }

    VungleApiClient(Context context, CacheManager cacheManager, Repository repository, OMInjector oMInjector) {
        this.cacheManager = cacheManager;
        this.context = context.getApplicationContext();
        this.repository = repository;
        this.omInjector = oMInjector;
        OkHttpClient.Builder builderAddInterceptor = new OkHttpClient.Builder().addInterceptor(new Interceptor() { // from class: com.vungle.warren.VungleApiClient.1
            @Override // okhttp3.Interceptor
            public Response intercept(Interceptor.Chain chain) throws IOException {
                int iCode;
                Request request = chain.request();
                String strEncodedPath = request.url().encodedPath();
                Long l = (Long) VungleApiClient.this.retryAfterDataMap.get(strEncodedPath);
                if (l != null) {
                    long seconds = TimeUnit.MILLISECONDS.toSeconds(l.longValue() - System.currentTimeMillis());
                    if (seconds <= 0) {
                        VungleApiClient.this.retryAfterDataMap.remove(strEncodedPath);
                    } else {
                        return new Response.Builder().request(request).addHeader(HttpHeaders.RETRY_AFTER, String.valueOf(seconds)).code(TJAdUnitConstants.DEFAULT_VOLUME_CHECK_INTERVAL).protocol(Protocol.HTTP_1_1).message("Server is busy").body(ResponseBody.create(MediaType.parse("application/json; charset=utf-8"), "{\"Error\":\"Retry-After\"}")).build();
                    }
                }
                Response responseProceed = chain.proceed(request);
                if (responseProceed != null && ((iCode = responseProceed.code()) == 429 || iCode == 500 || iCode == 502 || iCode == 503)) {
                    String str = responseProceed.headers().get(HttpHeaders.RETRY_AFTER);
                    if (!TextUtils.isEmpty(str)) {
                        try {
                            long j = Long.parseLong(str);
                            if (j > 0) {
                                VungleApiClient.this.retryAfterDataMap.put(strEncodedPath, Long.valueOf((j * 1000) + System.currentTimeMillis()));
                            }
                        } catch (NumberFormatException unused) {
                            Log.d(VungleApiClient.TAG, "Retry-After value is not an valid value");
                        }
                    }
                }
                return responseProceed;
            }
        });
        try {
            this.client = builderAddInterceptor.build();
            this.okHttpSupported = true;
            OkHttpClient okHttpClientBuild = builderAddInterceptor.addInterceptor(new GzipRequestInterceptor()).build();
            this.api = new APIFactory(this.client, BASE_URL).createAPI();
            this.gzipApi = new APIFactory(okHttpClientBuild, BASE_URL).createAPI();
            this.timeoutProvider = (TimeoutProvider) ServiceLocator.getInstance(context).getService(TimeoutProvider.class);
        } catch (ExceptionInInitializerError | NoClassDefFoundError e) {
            Log.e(TAG, "Can't init OKHttp", e);
            this.okHttpSupported = false;
        }
    }

    public static String getHeaderUa() {
        return headerUa;
    }

    public static void setHeaderUa(String str) {
        headerUa = str;
    }

    public boolean platformIsNotSupported() {
        return !this.okHttpSupported;
    }

    public void init() {
        init(this.context);
    }

    static class GzipRequestInterceptor implements Interceptor {
        private static final String CONTENT_ENCODING = "Content-Encoding";
        private static final String GZIP = "gzip";

        GzipRequestInterceptor() {
        }

        @Override // okhttp3.Interceptor
        public Response intercept(Interceptor.Chain chain) throws IOException {
            Request request = chain.request();
            if (request.body() == null || request.header("Content-Encoding") != null) {
                return chain.proceed(request);
            }
            return chain.proceed(request.newBuilder().header("Content-Encoding", GZIP).method(request.method(), gzip(request.body())).build());
        }

        private RequestBody gzip(final RequestBody requestBody) throws IOException {
            final Buffer buffer = new Buffer();
            BufferedSink bufferedSinkBuffer = Okio.buffer(new GzipSink(buffer));
            requestBody.writeTo(bufferedSinkBuffer);
            bufferedSinkBuffer.close();
            return new RequestBody() { // from class: com.vungle.warren.VungleApiClient.GzipRequestInterceptor.1
                @Override // okhttp3.RequestBody
                public MediaType contentType() {
                    return requestBody.contentType();
                }

                @Override // okhttp3.RequestBody
                public long contentLength() {
                    return buffer.size();
                }

                @Override // okhttp3.RequestBody
                public void writeTo(BufferedSink bufferedSink) throws IOException {
                    bufferedSink.write(buffer.snapshot());
                }
            };
        }
    }

    public void setDefaultIdFallbackDisabled(boolean z) {
        this.defaultIdFallbackDisabled = z;
    }

    synchronized void init(final Context context) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(TJAdUnitConstants.String.BUNDLE, context.getPackageName());
        String str = null;
        try {
            str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (str == null) {
            str = "1.0";
        }
        jsonObject.addProperty("ver", str);
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("make", Build.MANUFACTURER);
        jsonObject2.addProperty("model", Build.MODEL);
        jsonObject2.addProperty("osv", Build.VERSION.RELEASE);
        jsonObject2.addProperty("carrier", ((TelephonyManager) context.getSystemService("phone")).getNetworkOperatorName());
        jsonObject2.addProperty("os", MANUFACTURER_AMAZON.equals(Build.MANUFACTURER) ? "amazon" : TapjoyConstants.TJC_DEVICE_PLATFORM_TYPE);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        jsonObject2.addProperty("w", Integer.valueOf(displayMetrics.widthPixels));
        jsonObject2.addProperty("h", Integer.valueOf(displayMetrics.heightPixels));
        JsonObject jsonObject3 = new JsonObject();
        jsonObject3.add("vungle", new JsonObject());
        jsonObject2.add("ext", jsonObject3);
        try {
            if (Build.VERSION.SDK_INT >= 17) {
                this.uaString = getUserAgentFromCookie();
                initUserAgentLazy();
            } else if (Looper.getMainLooper() == Looper.myLooper()) {
                this.uaString = ViewUtility.getWebView(context.getApplicationContext()).getSettings().getUserAgentString();
            } else {
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.vungle.warren.VungleApiClient.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            VungleApiClient.this.uaString = ViewUtility.getWebView(context.getApplicationContext()).getSettings().getUserAgentString();
                        } catch (InstantiationException e) {
                            Log.e(VungleApiClient.TAG, "Cannot Get UserAgent. Setting Default Device UserAgent." + e.getLocalizedMessage());
                        }
                        countDownLatch.countDown();
                    }
                });
                if (!countDownLatch.await(2L, TimeUnit.SECONDS)) {
                    Log.e(TAG, "Unable to get User Agent String in specified time");
                }
            }
        } catch (Exception e) {
            Log.e(TAG, "Cannot Get UserAgent. Setting Default Device UserAgent." + e.getLocalizedMessage());
        }
        jsonObject2.addProperty("ua", this.uaString);
        this.deviceBody = jsonObject2;
        this.appBody = jsonObject;
        this.isGooglePlayServicesAvailable = getPlayServicesAvailabilityFromAPI();
    }

    void setAppId(String str) {
        setAppId(str, this.appBody);
    }

    private void setAppId(String str, JsonObject jsonObject) {
        jsonObject.addProperty("id", str);
    }

    private void initUserAgentLazy() {
        new Thread(new Runnable() { // from class: com.vungle.warren.VungleApiClient.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    VungleApiClient.this.uaString = WebSettings.getDefaultUserAgent(VungleApiClient.this.context);
                    VungleApiClient.this.deviceBody.addProperty("ua", VungleApiClient.this.uaString);
                    VungleApiClient.this.addUserAgentInCookie(VungleApiClient.this.uaString);
                } catch (Exception e) {
                    Log.e(VungleApiClient.TAG, "Cannot Get UserAgent. Setting Default Device UserAgent." + e.getLocalizedMessage());
                }
            }
        }).start();
    }

    public com.vungle.warren.network.Response config() throws IOException, VungleException {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("device", getDeviceBody());
        jsonObject.add(TapjoyConstants.TJC_APP_PLACEMENT, this.appBody);
        jsonObject.add("user", getUserBody());
        com.vungle.warren.network.Response<JsonObject> responseExecute = this.api.config(getHeaderUa(), jsonObject).execute();
        if (!responseExecute.isSuccessful()) {
            return responseExecute;
        }
        JsonObject jsonObjectBody = responseExecute.body();
        Log.d(TAG, "Config Response: " + jsonObjectBody);
        if (JsonUtil.hasNonNull(jsonObjectBody, "sleep")) {
            String asString = JsonUtil.hasNonNull(jsonObjectBody, TJAdUnitConstants.String.VIDEO_INFO) ? jsonObjectBody.get(TJAdUnitConstants.String.VIDEO_INFO).getAsString() : "";
            Log.e(TAG, "Error Initializing Vungle. Please try again. " + asString);
            throw new VungleException(3);
        }
        if (!JsonUtil.hasNonNull(jsonObjectBody, "endpoints")) {
            Log.e(TAG, "Error Initializing Vungle. Please try again. ");
            throw new VungleException(3);
        }
        JsonObject asJsonObject = jsonObjectBody.getAsJsonObject("endpoints");
        HttpUrl httpUrl = HttpUrl.parse(asJsonObject.get("new").getAsString());
        HttpUrl httpUrl2 = HttpUrl.parse(asJsonObject.get("ads").getAsString());
        HttpUrl httpUrl3 = HttpUrl.parse(asJsonObject.get("will_play_ad").getAsString());
        HttpUrl httpUrl4 = HttpUrl.parse(asJsonObject.get("report_ad").getAsString());
        HttpUrl httpUrl5 = HttpUrl.parse(asJsonObject.get("ri").getAsString());
        HttpUrl httpUrl6 = HttpUrl.parse(asJsonObject.get("log").getAsString());
        if (httpUrl == null || httpUrl2 == null || httpUrl3 == null || httpUrl4 == null || httpUrl5 == null || httpUrl6 == null) {
            Log.e(TAG, "Error Initializing Vungle. Please try again. ");
            throw new VungleException(3);
        }
        this.newEndpoint = httpUrl.toString();
        this.requestAdEndpoint = httpUrl2.toString();
        this.willPlayAdEndpoint = httpUrl3.toString();
        this.reportAdEndpoint = httpUrl4.toString();
        this.riEndpoint = httpUrl5.toString();
        this.logEndpoint = httpUrl6.toString();
        JsonObject asJsonObject2 = jsonObjectBody.getAsJsonObject("will_play_ad");
        this.willPlayAdTimeout = asJsonObject2.get("request_timeout").getAsInt();
        this.willPlayAdEnabled = asJsonObject2.get("enabled").getAsBoolean();
        this.enableOm = JsonUtil.getAsBoolean(jsonObjectBody.getAsJsonObject("viewability"), "om", false);
        if (this.willPlayAdEnabled) {
            Log.v(TAG, "willPlayAd is enabled, generating a timeout client.");
            this.timeoutApi = new APIFactory(this.client.newBuilder().readTimeout(this.willPlayAdTimeout, TimeUnit.MILLISECONDS).build(), "https://api.vungle.com/").createAPI();
        }
        if (getOmEnabled()) {
            this.omInjector.init();
        }
        return responseExecute;
    }

    public Call<JsonObject> reportNew() throws IllegalStateException {
        if (this.newEndpoint == null) {
            throw new IllegalStateException("API Client not configured yet! Must call /config first.");
        }
        HashMap map = new HashMap(2);
        JsonElement jsonElement = this.appBody.get("id");
        JsonElement jsonElement2 = this.deviceBody.get("ifa");
        map.put("app_id", jsonElement != null ? jsonElement.getAsString() : "");
        map.put("ifa", jsonElement2 != null ? jsonElement2.getAsString() : "");
        return this.api.reportNew(getHeaderUa(), this.newEndpoint, map);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public Call<JsonObject> requestAd(String str, String str2, boolean z, JsonObject jsonObject) throws IllegalStateException {
        if (this.requestAdEndpoint == null) {
            throw new IllegalStateException("API Client not configured yet! Must call /config first.");
        }
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.add("device", getDeviceBody());
        jsonObject2.add(TapjoyConstants.TJC_APP_PLACEMENT, this.appBody);
        JsonObject userBody = getUserBody();
        if (jsonObject != null) {
            userBody.add("vision", jsonObject);
        }
        jsonObject2.add("user", userBody);
        JsonObject jsonObject3 = new JsonObject();
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(str);
        jsonObject3.add("placements", jsonArray);
        jsonObject3.addProperty("header_bidding", Boolean.valueOf(z));
        if (!TextUtils.isEmpty(str2)) {
            jsonObject3.addProperty("ad_size", str2);
        }
        jsonObject2.add("request", jsonObject3);
        return this.gzipApi.ads(getHeaderUa(), this.requestAdEndpoint, jsonObject2);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    Call<JsonObject> willPlayAd(String str, boolean z, String str2) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("device", getDeviceBody());
        jsonObject.add(TapjoyConstants.TJC_APP_PLACEMENT, this.appBody);
        jsonObject.add("user", getUserBody());
        JsonObject jsonObject2 = new JsonObject();
        JsonObject jsonObject3 = new JsonObject();
        jsonObject3.addProperty("reference_id", str);
        jsonObject3.addProperty("is_auto_cached", Boolean.valueOf(z));
        jsonObject2.add("placement", jsonObject3);
        jsonObject2.addProperty(AdvertisementDBAdapter.AdvertisementColumns.COLUMN_AD_TOKEN, str2);
        jsonObject.add("request", jsonObject2);
        return this.timeoutApi.willPlayAd(getHeaderUa(), this.willPlayAdEndpoint, jsonObject);
    }

    boolean canCallWillPlayAd() {
        return this.willPlayAdEnabled && !TextUtils.isEmpty(this.willPlayAdEndpoint);
    }

    public Call<JsonObject> reportAd(JsonObject jsonObject) {
        if (this.reportAdEndpoint == null) {
            throw new IllegalStateException("API Client not configured yet! Must call /config first.");
        }
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.add("device", getDeviceBody());
        jsonObject2.add(TapjoyConstants.TJC_APP_PLACEMENT, this.appBody);
        jsonObject2.add("request", jsonObject);
        jsonObject2.add("user", getUserBody());
        return this.gzipApi.reportAd(getHeaderUa(), this.reportAdEndpoint, jsonObject2);
    }

    public Call<JsonObject> sendLog(JsonObject jsonObject) {
        if (this.logEndpoint == null) {
            throw new IllegalStateException("API Client not configured yet! Must call /config first.");
        }
        return this.gzipApi.sendLog(getHeaderUa(), this.logEndpoint, jsonObject);
    }

    public Call<JsonObject> ri(JsonObject jsonObject) {
        if (this.riEndpoint == null) {
            throw new IllegalStateException("API Client not configured yet! Must call /config first.");
        }
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.add("device", getDeviceBody());
        jsonObject2.add(TapjoyConstants.TJC_APP_PLACEMENT, this.appBody);
        jsonObject2.add("request", jsonObject);
        return this.api.ri(getHeaderUa(), this.riEndpoint, jsonObject2);
    }

    public boolean pingTPAT(String str) throws MalformedURLException, ClearTextTrafficException {
        boolean zIsCleartextTrafficPermitted;
        if (!TextUtils.isEmpty(str) && HttpUrl.parse(str) != null) {
            try {
                String host = new URL(str).getHost();
                if (Build.VERSION.SDK_INT >= 24) {
                    zIsCleartextTrafficPermitted = NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(host);
                } else {
                    zIsCleartextTrafficPermitted = Build.VERSION.SDK_INT >= 23 ? NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted() : true;
                }
                if (!zIsCleartextTrafficPermitted && URLUtil.isHttpUrl(str)) {
                    throw new ClearTextTrafficException("Clear Text Traffic is blocked");
                }
                try {
                    this.api.pingTPAT(this.uaString, str).execute();
                    return true;
                } catch (IOException unused) {
                    Log.d(TAG, "Error on pinging TPAT");
                    return false;
                }
            } catch (MalformedURLException unused2) {
                throw new MalformedURLException("Invalid URL : " + str);
            }
        }
        throw new MalformedURLException("Invalid URL : " + str);
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:115:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:117:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:119:0x01e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x01e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:123:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:124:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:126:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:129:0x0239  */
    /* JADX WARN: Code duplicated, block: B:131:0x024f  */
    /* JADX WARN: Code duplicated, block: B:132:0x0251  */
    /* JADX WARN: Code duplicated, block: B:141:0x0287  */
    /* JADX WARN: Code duplicated, block: B:142:0x0298  */
    /* JADX WARN: Code duplicated, block: B:156:0x02f1 A[Catch: SettingNotFoundException -> 0x031b, TryCatch #2 {SettingNotFoundException -> 0x031b, blocks: (B:154:0x02eb, B:156:0x02f1, B:158:0x02fb, B:159:0x030b), top: B:175:0x02eb }] */
    /* JADX WARN: Code duplicated, block: B:158:0x02fb A[Catch: SettingNotFoundException -> 0x031b, TryCatch #2 {SettingNotFoundException -> 0x031b, blocks: (B:154:0x02eb, B:156:0x02f1, B:158:0x02fb, B:159:0x030b), top: B:175:0x02eb }] */
    /* JADX WARN: Code duplicated, block: B:159:0x030b A[Catch: SettingNotFoundException -> 0x031b, TRY_LEAVE, TryCatch #2 {SettingNotFoundException -> 0x031b, blocks: (B:154:0x02eb, B:156:0x02f1, B:158:0x02fb, B:159:0x030b), top: B:175:0x02eb }] */
    /* JADX WARN: Code duplicated, block: B:161:0x0319  */
    /* JADX WARN: Code duplicated, block: B:166:0x0361  */
    /* JADX WARN: Code duplicated, block: B:167:0x0364  */
    /* JADX WARN: Code duplicated, block: B:41:0x0094  */
    /* JADX WARN: Code duplicated, block: B:43:0x009c  */
    /* JADX WARN: Code duplicated, block: B:44:0x009f  */
    /* JADX WARN: Code duplicated, block: B:46:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:62:0x0108  */
    /* JADX WARN: Code duplicated, block: B:69:0x012e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0137  */
    /* JADX WARN: Code duplicated, block: B:76:0x013f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0141 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x0143  */
    /* JADX WARN: Code duplicated, block: B:79:0x0146  */
    /* JADX WARN: Code duplicated, block: B:80:0x0149  */
    /* JADX WARN: Code duplicated, block: B:81:0x014c  */
    /* JADX WARN: Code duplicated, block: B:82:0x014f  */
    /* JADX WARN: Code duplicated, block: B:85:0x015b  */
    /* JADX WARN: Code duplicated, block: B:90:0x016f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0184  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v5, types: [int] */
    private JsonObject getDeviceBody() throws IllegalStateException {
        String id;
        boolean zIsLimitAdTrackingEnabled;
        boolean z;
        ?? r8;
        String string;
        String string2;
        String str;
        Intent intentRegisterReceiver;
        String str2;
        String str3;
        AudioManager audioManager;
        File cache;
        boolean zHasSystemFeature;
        String str4;
        int streamVolume;
        int i;
        ConnectivityManager connectivityManager;
        String str5;
        int restrictBackgroundStatus;
        NetworkInfo activeNetworkInfo;
        PowerManager powerManager;
        int i2;
        int intExtra;
        int intExtra2;
        int intExtra3;
        int intExtra4;
        String str6;
        boolean z2;
        JsonObject jsonObject = new JsonObject();
        boolean zCanRequestPackageInstalls = false;
        try {
            if (MANUFACTURER_AMAZON.equals(Build.MANUFACTURER)) {
                try {
                    ContentResolver contentResolver = this.context.getContentResolver();
                    z2 = Settings.Secure.getInt(contentResolver, "limit_ad_tracking") == 1;
                    try {
                        try {
                            string = Settings.Secure.getString(contentResolver, TapjoyConstants.TJC_ADVERTISING_ID);
                            r8 = z2;
                        } catch (Settings.SettingNotFoundException e) {
                            e = e;
                            Log.w(TAG, "Error getting Amazon advertising info", e);
                            string = null;
                            r8 = z2;
                        }
                    } catch (Exception unused) {
                        zIsLimitAdTrackingEnabled = z2;
                        id = null;
                        Log.e(TAG, "Cannot load Advertising ID");
                        z = zIsLimitAdTrackingEnabled;
                        String str7 = id;
                        r8 = z;
                        string = str7;
                    }
                } catch (Settings.SettingNotFoundException e2) {
                    e = e2;
                    z2 = true;
                }
            } else {
                try {
                    AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.context);
                    if (advertisingIdInfo != null) {
                        id = advertisingIdInfo.getId();
                        try {
                            zIsLimitAdTrackingEnabled = advertisingIdInfo.isLimitAdTrackingEnabled();
                            try {
                                try {
                                    this.deviceBody.addProperty("ifa", id);
                                    z = zIsLimitAdTrackingEnabled;
                                } catch (NoClassDefFoundError e3) {
                                    e = e3;
                                    Log.e(TAG, "Play services Not available: " + e.getLocalizedMessage());
                                    String string3 = Settings.Secure.getString(this.context.getContentResolver(), TapjoyConstants.TJC_ADVERTISING_ID);
                                    r8 = zIsLimitAdTrackingEnabled ? 1 : 0;
                                    string = string3;
                                }
                            } catch (Exception unused2) {
                                Log.e(TAG, "Cannot load Advertising ID");
                                z = zIsLimitAdTrackingEnabled;
                            }
                        } catch (Exception unused3) {
                            zIsLimitAdTrackingEnabled = true;
                            Log.e(TAG, "Cannot load Advertising ID");
                            z = zIsLimitAdTrackingEnabled;
                        } catch (NoClassDefFoundError e4) {
                            e = e4;
                            zIsLimitAdTrackingEnabled = true;
                            Log.e(TAG, "Play services Not available: " + e.getLocalizedMessage());
                            String string4 = Settings.Secure.getString(this.context.getContentResolver(), TapjoyConstants.TJC_ADVERTISING_ID);
                            r8 = zIsLimitAdTrackingEnabled ? 1 : 0;
                            string = string4;
                            if (string != null) {
                                if (MANUFACTURER_AMAZON.equals(Build.MANUFACTURER)) {
                                    str6 = "amazon_advertising_id";
                                } else {
                                    str6 = "gaid";
                                }
                                jsonObject.addProperty(str6, string);
                                this.deviceBody.addProperty("ifa", string);
                            } else {
                                string2 = Settings.Secure.getString(this.context.getContentResolver(), TapjoyConstants.TJC_ANDROID_ID);
                                JsonObject jsonObject2 = this.deviceBody;
                                if (this.defaultIdFallbackDisabled) {
                                    str = "";
                                } else {
                                    str = string2;
                                }
                                jsonObject2.addProperty("ifa", str);
                                if (!TextUtils.isEmpty(string2)) {
                                    jsonObject.addProperty(TapjoyConstants.TJC_ANDROID_ID, string2);
                                }
                            }
                            this.deviceBody.addProperty("lmt", Integer.valueOf((int) r8));
                            jsonObject.addProperty("is_google_play_services_available", Boolean.valueOf(Boolean.TRUE.equals(isGooglePlayServicesAvailable())));
                            Context context = this.context;
                            intentRegisterReceiver = context != null ? context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED")) : null;
                            str2 = "UNKNOWN";
                            if (intentRegisterReceiver != null) {
                                intExtra = intentRegisterReceiver.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1);
                                intExtra2 = intentRegisterReceiver.getIntExtra("scale", -1);
                                if (intExtra > 0) {
                                    jsonObject.addProperty("battery_level", Float.valueOf(intExtra / intExtra2));
                                }
                                intExtra3 = intentRegisterReceiver.getIntExtra("status", -1);
                                if (intExtra3 == -1) {
                                    str3 = "UNKNOWN";
                                } else if (intExtra3 != 2) {
                                    intExtra4 = intentRegisterReceiver.getIntExtra("plugged", -1);
                                    if (intExtra4 == 1) {
                                        str3 = "BATTERY_PLUGGED_AC";
                                    } else if (intExtra4 == 2) {
                                        str3 = "BATTERY_PLUGGED_USB";
                                    } else if (intExtra4 != 4) {
                                        str3 = "BATTERY_PLUGGED_OTHERS";
                                    } else {
                                        str3 = "BATTERY_PLUGGED_WIRELESS";
                                    }
                                } else {
                                    intExtra4 = intentRegisterReceiver.getIntExtra("plugged", -1);
                                    if (intExtra4 == 1) {
                                        str3 = "BATTERY_PLUGGED_AC";
                                    } else if (intExtra4 == 2) {
                                        str3 = "BATTERY_PLUGGED_USB";
                                    } else if (intExtra4 != 4) {
                                        str3 = "BATTERY_PLUGGED_OTHERS";
                                    } else {
                                        str3 = "BATTERY_PLUGGED_WIRELESS";
                                    }
                                }
                            } else {
                                str3 = "UNKNOWN";
                            }
                            jsonObject.addProperty("battery_state", str3);
                            if (Build.VERSION.SDK_INT >= 21) {
                                powerManager = (PowerManager) this.context.getSystemService("power");
                                if (powerManager == null) {
                                    i2 = 0;
                                } else {
                                    i2 = 0;
                                }
                                jsonObject.addProperty("battery_saver_enabled", Integer.valueOf(i2));
                            }
                            if (PermissionChecker.checkCallingOrSelfPermission(this.context, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                                connectivityManager = (ConnectivityManager) this.context.getSystemService("connectivity");
                                String connectionTypeDetail = "unknown";
                                if (connectivityManager != null) {
                                    str5 = "NONE";
                                } else {
                                    str5 = "NONE";
                                }
                                jsonObject.addProperty(TapjoyConstants.TJC_CONNECTION_TYPE, str5);
                                jsonObject.addProperty("connection_type_detail", connectionTypeDetail);
                                if (Build.VERSION.SDK_INT >= 24) {
                                    if (connectivityManager.isActiveNetworkMetered()) {
                                        restrictBackgroundStatus = connectivityManager.getRestrictBackgroundStatus();
                                        if (restrictBackgroundStatus != 1) {
                                            str2 = "DISABLED";
                                        } else if (restrictBackgroundStatus != 2) {
                                            str2 = "WHITELISTED";
                                        } else if (restrictBackgroundStatus == 3) {
                                            str2 = "ENABLED";
                                        }
                                        jsonObject.addProperty("data_saver_status", str2);
                                        jsonObject.addProperty("network_metered", (Number) 1);
                                    } else {
                                        jsonObject.addProperty("data_saver_status", "NOT_APPLICABLE");
                                        jsonObject.addProperty("network_metered", (Number) 0);
                                    }
                                }
                            }
                            jsonObject.addProperty("locale", Locale.getDefault().toString());
                            jsonObject.addProperty("language", Locale.getDefault().getLanguage());
                            jsonObject.addProperty("time_zone", TimeZone.getDefault().getID());
                            audioManager = (AudioManager) this.context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
                            if (audioManager != null) {
                                int streamMaxVolume = audioManager.getStreamMaxVolume(3);
                                streamVolume = audioManager.getStreamVolume(3);
                                jsonObject.addProperty("volume_level", Float.valueOf(streamVolume / streamMaxVolume));
                                if (streamVolume > 0) {
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                jsonObject.addProperty("sound_enabled", Integer.valueOf(i));
                            }
                            cache = this.cacheManager.getCache();
                            cache.getPath();
                            if (cache.exists()) {
                                jsonObject.addProperty("storage_bytes_available", Long.valueOf(this.cacheManager.getBytesAvailable()));
                            }
                            if (MANUFACTURER_AMAZON.equals(Build.MANUFACTURER)) {
                                zHasSystemFeature = this.context.getApplicationContext().getPackageManager().hasSystemFeature("amazon.hardware.fire_tv");
                            } else {
                                zHasSystemFeature = Build.VERSION.SDK_INT >= 23 ? true : true;
                            }
                            jsonObject.addProperty("is_tv", Boolean.valueOf(zHasSystemFeature));
                            jsonObject.addProperty("os_api_level", Integer.valueOf(Build.VERSION.SDK_INT));
                            if (Build.VERSION.SDK_INT >= 26) {
                                if (this.context.checkCallingOrSelfPermission("android.permission.REQUEST_INSTALL_PACKAGES") == 0) {
                                    zCanRequestPackageInstalls = this.context.getApplicationContext().getPackageManager().canRequestPackageInstalls();
                                }
                            } else if (Settings.Secure.getInt(this.context.getContentResolver(), "install_non_market_apps") == 1) {
                                zCanRequestPackageInstalls = true;
                            }
                            jsonObject.addProperty("is_sideload_enabled", Boolean.valueOf(zCanRequestPackageInstalls));
                            jsonObject.addProperty("sd_card_available", Integer.valueOf(Environment.getExternalStorageState().equals("mounted") ? 1 : 0));
                            jsonObject.addProperty("os_name", Build.FINGERPRINT);
                            jsonObject.addProperty("vduid", "");
                            JsonObject asJsonObject = this.deviceBody.getAsJsonObject("ext").getAsJsonObject("vungle");
                            if (MANUFACTURER_AMAZON.equals(Build.MANUFACTURER)) {
                                str4 = "amazon";
                            } else {
                                str4 = TapjoyConstants.TJC_DEVICE_PLATFORM_TYPE;
                            }
                            asJsonObject.add(str4, jsonObject);
                            return this.deviceBody;
                        }
                        String str8 = id;
                        r8 = z;
                        string = str8;
                    } else {
                        string = null;
                        r8 = 1;
                    }
                } catch (NoClassDefFoundError e5) {
                    e = e5;
                    id = null;
                }
            }
        } catch (Exception unused4) {
            id = null;
        }
        if (string != null) {
            if (MANUFACTURER_AMAZON.equals(Build.MANUFACTURER)) {
                str6 = "amazon_advertising_id";
            } else {
                str6 = "gaid";
            }
            jsonObject.addProperty(str6, string);
            this.deviceBody.addProperty("ifa", string);
        } else {
            string2 = Settings.Secure.getString(this.context.getContentResolver(), TapjoyConstants.TJC_ANDROID_ID);
            JsonObject jsonObject3 = this.deviceBody;
            if (this.defaultIdFallbackDisabled && !TextUtils.isEmpty(string2)) {
                str = string2;
            } else {
                str = "";
            }
            jsonObject3.addProperty("ifa", str);
            if (!TextUtils.isEmpty(string2) && !this.defaultIdFallbackDisabled) {
                jsonObject.addProperty(TapjoyConstants.TJC_ANDROID_ID, string2);
            }
        }
        this.deviceBody.addProperty("lmt", Integer.valueOf((int) r8));
        jsonObject.addProperty("is_google_play_services_available", Boolean.valueOf(Boolean.TRUE.equals(isGooglePlayServicesAvailable())));
        Context context2 = this.context;
        if (context2 != null) {
        }
        str2 = "UNKNOWN";
        if (intentRegisterReceiver != null) {
            intExtra = intentRegisterReceiver.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1);
            intExtra2 = intentRegisterReceiver.getIntExtra("scale", -1);
            if (intExtra > 0 && intExtra2 > 0) {
                jsonObject.addProperty("battery_level", Float.valueOf(intExtra / intExtra2));
            }
            intExtra3 = intentRegisterReceiver.getIntExtra("status", -1);
            if (intExtra3 == -1) {
                str3 = "UNKNOWN";
            } else if (intExtra3 != 2 || intExtra3 == 5) {
                intExtra4 = intentRegisterReceiver.getIntExtra("plugged", -1);
                if (intExtra4 == 1) {
                    str3 = "BATTERY_PLUGGED_AC";
                } else if (intExtra4 == 2) {
                    str3 = "BATTERY_PLUGGED_USB";
                } else if (intExtra4 != 4) {
                    str3 = "BATTERY_PLUGGED_OTHERS";
                } else {
                    str3 = "BATTERY_PLUGGED_WIRELESS";
                }
            } else {
                str3 = "NOT_CHARGING";
            }
        } else {
            str3 = "UNKNOWN";
        }
        jsonObject.addProperty("battery_state", str3);
        if (Build.VERSION.SDK_INT >= 21) {
            powerManager = (PowerManager) this.context.getSystemService("power");
            if (powerManager == null && powerManager.isPowerSaveMode()) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            jsonObject.addProperty("battery_saver_enabled", Integer.valueOf(i2));
        }
        if (PermissionChecker.checkCallingOrSelfPermission(this.context, "android.permission.ACCESS_NETWORK_STATE") == 0) {
            connectivityManager = (ConnectivityManager) this.context.getSystemService("connectivity");
            String connectionTypeDetail2 = "unknown";
            if (connectivityManager != null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
                str5 = "NONE";
            } else {
                int type = activeNetworkInfo.getType();
                if (type == 0) {
                    connectionTypeDetail2 = getConnectionTypeDetail(activeNetworkInfo.getSubtype());
                    str5 = "MOBILE";
                } else if (type == 1 || type == 6) {
                    str5 = "WIFI";
                } else if (type != 7) {
                    str5 = type != 9 ? "UNKNOWN" : "ETHERNET";
                } else {
                    str5 = "BLUETOOTH";
                }
            }
            jsonObject.addProperty(TapjoyConstants.TJC_CONNECTION_TYPE, str5);
            jsonObject.addProperty("connection_type_detail", connectionTypeDetail2);
            if (Build.VERSION.SDK_INT >= 24) {
                if (connectivityManager.isActiveNetworkMetered()) {
                    restrictBackgroundStatus = connectivityManager.getRestrictBackgroundStatus();
                    if (restrictBackgroundStatus != 1) {
                        str2 = "DISABLED";
                    } else if (restrictBackgroundStatus != 2) {
                        str2 = "WHITELISTED";
                    } else if (restrictBackgroundStatus == 3) {
                        str2 = "ENABLED";
                    }
                    jsonObject.addProperty("data_saver_status", str2);
                    jsonObject.addProperty("network_metered", (Number) 1);
                } else {
                    jsonObject.addProperty("data_saver_status", "NOT_APPLICABLE");
                    jsonObject.addProperty("network_metered", (Number) 0);
                }
            }
        }
        jsonObject.addProperty("locale", Locale.getDefault().toString());
        jsonObject.addProperty("language", Locale.getDefault().getLanguage());
        jsonObject.addProperty("time_zone", TimeZone.getDefault().getID());
        audioManager = (AudioManager) this.context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        if (audioManager != null) {
            int streamMaxVolume2 = audioManager.getStreamMaxVolume(3);
            streamVolume = audioManager.getStreamVolume(3);
            jsonObject.addProperty("volume_level", Float.valueOf(streamVolume / streamMaxVolume2));
            if (streamVolume > 0) {
                i = 1;
            } else {
                i = 0;
            }
            jsonObject.addProperty("sound_enabled", Integer.valueOf(i));
        }
        cache = this.cacheManager.getCache();
        cache.getPath();
        if (cache.exists() && cache.isDirectory()) {
            jsonObject.addProperty("storage_bytes_available", Long.valueOf(this.cacheManager.getBytesAvailable()));
        }
        if (MANUFACTURER_AMAZON.equals(Build.MANUFACTURER)) {
            zHasSystemFeature = this.context.getApplicationContext().getPackageManager().hasSystemFeature("amazon.hardware.fire_tv");
        } else if (Build.VERSION.SDK_INT >= 23 ? !(this.context.getApplicationContext().getPackageManager().hasSystemFeature("com.google.android.tv") || !this.context.getApplicationContext().getPackageManager().hasSystemFeature("android.hardware.touchscreen")) : ((UiModeManager) this.context.getSystemService("uimode")).getCurrentModeType() != 4) {
            zHasSystemFeature = false;
        }
        jsonObject.addProperty("is_tv", Boolean.valueOf(zHasSystemFeature));
        jsonObject.addProperty("os_api_level", Integer.valueOf(Build.VERSION.SDK_INT));
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                if (this.context.checkCallingOrSelfPermission("android.permission.REQUEST_INSTALL_PACKAGES") == 0) {
                    zCanRequestPackageInstalls = this.context.getApplicationContext().getPackageManager().canRequestPackageInstalls();
                }
            } else if (Settings.Secure.getInt(this.context.getContentResolver(), "install_non_market_apps") == 1) {
                zCanRequestPackageInstalls = true;
            }
        } catch (Settings.SettingNotFoundException e6) {
            Log.e(TAG, "isInstallNonMarketAppsEnabled Settings not found", e6);
        }
        jsonObject.addProperty("is_sideload_enabled", Boolean.valueOf(zCanRequestPackageInstalls));
        jsonObject.addProperty("sd_card_available", Integer.valueOf(Environment.getExternalStorageState().equals("mounted") ? 1 : 0));
        jsonObject.addProperty("os_name", Build.FINGERPRINT);
        jsonObject.addProperty("vduid", "");
        JsonObject asJsonObject2 = this.deviceBody.getAsJsonObject("ext").getAsJsonObject("vungle");
        if (MANUFACTURER_AMAZON.equals(Build.MANUFACTURER)) {
            str4 = "amazon";
        } else {
            str4 = TapjoyConstants.TJC_DEVICE_PLATFORM_TYPE;
        }
        asJsonObject2.add(str4, jsonObject);
        return this.deviceBody;
    }

    private JsonObject getUserBody() {
        long jLongValue;
        String string;
        String string2;
        String string3;
        JsonObject jsonObject = new JsonObject();
        Cookie cookie = (Cookie) this.repository.load(Cookie.CONSENT_COOKIE, Cookie.class).get(this.timeoutProvider.getTimeout(), TimeUnit.MILLISECONDS);
        if (cookie != null) {
            string = cookie.getString("consent_status");
            string2 = cookie.getString("consent_source");
            jLongValue = cookie.getLong("timestamp").longValue();
            string3 = cookie.getString("consent_message_version");
        } else {
            jLongValue = 0;
            string = "unknown";
            string2 = "no_interaction";
            string3 = "";
        }
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("consent_status", string);
        jsonObject2.addProperty("consent_source", string2);
        jsonObject2.addProperty("consent_timestamp", Long.valueOf(jLongValue));
        jsonObject2.addProperty("consent_message_version", TextUtils.isEmpty(string3) ? "" : string3);
        jsonObject.add("gdpr", jsonObject2);
        Cookie cookie2 = (Cookie) this.repository.load(Cookie.CCPA_COOKIE, Cookie.class).get();
        String string4 = cookie2 != null ? cookie2.getString(Cookie.CCPA_CONSENT_STATUS) : Cookie.CONSENT_STATUS_OPTED_IN;
        JsonObject jsonObject3 = new JsonObject();
        jsonObject3.addProperty("status", string4);
        jsonObject.add("ccpa", jsonObject3);
        return jsonObject;
    }

    public boolean getOmEnabled() {
        return this.enableOm;
    }

    private String getUserAgentFromCookie() {
        Cookie cookie = (Cookie) this.repository.load("userAgent", Cookie.class).get();
        if (cookie == null) {
            return System.getProperty("http.agent");
        }
        String string = cookie.getString("userAgent");
        return TextUtils.isEmpty(string) ? System.getProperty("http.agent") : string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addUserAgentInCookie(String str) throws DatabaseHelper.DBException {
        Cookie cookie = new Cookie("userAgent");
        cookie.putValue("userAgent", str);
        this.repository.save(cookie);
    }

    public long getRetryAfterHeaderValue(com.vungle.warren.network.Response response) {
        try {
            return Long.parseLong(response.headers().get(HttpHeaders.RETRY_AFTER)) * 1000;
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    public static class ClearTextTrafficException extends IOException {
        ClearTextTrafficException(String str) {
            super(str);
        }
    }

    void overrideApi(VungleApi vungleApi) {
        this.api = vungleApi;
    }

    public Boolean isGooglePlayServicesAvailable() {
        if (this.isGooglePlayServicesAvailable == null) {
            this.isGooglePlayServicesAvailable = getPlayServicesAvailabilityFromCookie();
        }
        if (this.isGooglePlayServicesAvailable == null) {
            this.isGooglePlayServicesAvailable = getPlayServicesAvailabilityFromAPI();
        }
        return this.isGooglePlayServicesAvailable;
    }

    Boolean getPlayServicesAvailabilityFromCookie() {
        Cookie cookie = (Cookie) this.repository.load(Cookie.IS_PLAY_SERVICE_AVAILABLE, Cookie.class).get(this.timeoutProvider.getTimeout(), TimeUnit.MILLISECONDS);
        if (cookie != null) {
            return cookie.getBoolean(Cookie.IS_PLAY_SERVICE_AVAILABLE);
        }
        return null;
    }

    Boolean getPlayServicesAvailabilityFromAPI() {
        Boolean boolValueOf = null;
        try {
            GoogleApiAvailabilityLight googleApiAvailabilityLight = GoogleApiAvailabilityLight.getInstance();
            if (googleApiAvailabilityLight == null) {
                return null;
            }
            boolValueOf = Boolean.valueOf(googleApiAvailabilityLight.isGooglePlayServicesAvailable(this.context) == 0);
            addPlaySvcAvailabilityInCookie(boolValueOf.booleanValue());
            return boolValueOf;
        } catch (Exception unused) {
            Log.w(TAG, "Unexpected exception from Play services lib.");
            return boolValueOf;
        } catch (NoClassDefFoundError unused2) {
            Log.w(TAG, "Play services Not available");
            Boolean bool = false;
            try {
                addPlaySvcAvailabilityInCookie(bool.booleanValue());
                return bool;
            } catch (DatabaseHelper.DBException unused3) {
                Log.w(TAG, "Failure to write GPS availability to DB");
                return bool;
            }
        }
    }

    void addPlaySvcAvailabilityInCookie(boolean z) throws DatabaseHelper.DBException {
        Cookie cookie = new Cookie(Cookie.IS_PLAY_SERVICE_AVAILABLE);
        cookie.putValue(Cookie.IS_PLAY_SERVICE_AVAILABLE, Boolean.valueOf(z));
        this.repository.save(cookie);
    }
}
